package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stories;
import org.webrtc.VideoSink;
public final class g0a extends wg6 implements AudioManager.OnAudioFocusChangeListener {
    public boolean R;
    public NativeInstance S;
    public final e0a T;
    public boolean U;
    public long V;
    public boolean W;
    public final HashSet X;
    public p1a Y;
    public q1a Z;
    public boolean a0;
    public y11 b0;
    public volatile boolean c0;
    public String d0;
    public VideoSink e0;

    public g0a(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, y6c y6cVar, boolean z2, boolean z3) {
        super(context, i, storyItem, j, i2, z, y6cVar, z2);
        this.R = false;
        this.X = new HashSet();
        this.U = z3;
        e0a e0aVar = new e0a(this);
        this.T = e0aVar;
        if (z2) {
            this.V = NativeInstance.createVideoCapturer(e0aVar, z3 ? 1 : 0);
        }
        I();
    }

    public static NativeInstance.SsrcGroup[] J(v3c v3cVar) {
        if (v3cVar.source_groups.isEmpty()) {
            return null;
        }
        int size = v3cVar.source_groups.size();
        NativeInstance.SsrcGroup[] ssrcGroupArr = new NativeInstance.SsrcGroup[size];
        for (int i = 0; i < size; i++) {
            ssrcGroupArr[i] = new NativeInstance.SsrcGroup();
            w3c w3cVar = v3cVar.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = w3cVar.semantics;
            ssrcGroup.ssrcs = new int[w3cVar.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = w3cVar.sources.get(i2).intValue();
                    i2++;
                }
            }
        }
        return ssrcGroupArr;
    }

    @Override
    public final void D(boolean z) {
        if (this.n && this.R != z) {
            this.R = z;
            NativeInstance nativeInstance = this.S;
            if (nativeInstance != null) {
                nativeInstance.setMuteMicrophone(z);
            }
        }
    }

    @Override
    public final void H() {
        if (!this.n) {
            return;
        }
        long j = this.V;
        boolean z = !this.U;
        this.U = z;
        NativeInstance.switchCameraCapturer(j, z);
    }

    public final void I() {
        boolean z;
        CallAudioDevice.setPlayoutUsage(1);
        AudioManager audioManager = (AudioManager) this.d.getSystemService("audio");
        if (this.h) {
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        } else if (this.n) {
            audioManager.setMode(3);
            if (audioManager.requestAudioFocus(this, 0, 2) == 1) {
                z = true;
            } else {
                z = false;
            }
            this.W = z;
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            audioManager.setBluetoothScoOn(false);
            voipAudioManager.setSpeakerphoneOn(true);
        }
    }

    public final void K(NativeInstance.SsrcGroup[] ssrcGroupArr) {
        int length;
        int i = 0;
        while (true) {
            if (ssrcGroupArr == null) {
                length = 0;
            } else {
                length = ssrcGroupArr.length;
            }
            if (i >= length) {
                break;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    this.X.add(Integer.valueOf(iArr[i2]));
                    i2++;
                }
            }
            i++;
        }
        if (!this.w) {
            a();
        }
    }

    public final void L(VideoSink videoSink) {
        if (this.e0 == videoSink) {
            return;
        }
        this.e0 = videoSink;
        this.T.setTarget(videoSink);
    }

    public final void M() {
        zff zffVar;
        y11 y11Var = this.b0;
        if (y11Var != null) {
            y11Var.k();
            this.b0 = null;
        }
        this.c0 = false;
        if (this.S != null) {
            js3 js3Var = Utilities.e;
            NativeInstance nativeInstance = this.S;
            Objects.requireNonNull(nativeInstance);
            js3Var.b(new a0a(nativeInstance, (byte) 0));
            this.X.clear();
            this.S = null;
        }
        p1a p1aVar = this.Y;
        if (p1aVar != null) {
            q1a q1aVar = this.Z;
            if (q1aVar != null) {
                zffVar = new zff(q1aVar, (byte) 14);
            } else {
                zffVar = null;
            }
            if (!p1aVar.b.post(new i1a(p1aVar, zffVar, (byte) 1)) && zffVar != null) {
                zffVar.run();
            }
            this.Y = null;
            this.Z = null;
        }
        this.a0 = false;
    }

    public final void N() {
        if (this.b0 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = this.d0;
        if (str != null) {
            arrayList.add(new m11(str, 2));
        }
        y11 y11Var = this.b0;
        y11Var.getClass();
        y11Var.b.post(new j20(y11Var, new ArrayList(arrayList), (byte) 28));
    }

    @Override
    public final void a() {
        p1a p1aVar = this.Y;
        if (p1aVar != null) {
            p1aVar.b.post(new su(p1aVar, this.K, (byte) 6));
        }
        if (this.S != null) {
            Iterator it = this.X.iterator();
            while (it.hasNext()) {
                this.S.setVolume(((Integer) it.next()).intValue(), this.K);
            }
        }
    }

    @Override
    public final boolean b() {
        r3c r3cVar;
        if (!this.w && !this.n && this.r && wg6.Q == null && (r3cVar = this.s) != null && !r3cVar.rtmp_stream && r3cVar.creator) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        if (this.S != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void d() {
        L(null);
    }

    @Override
    public final void f() {
        if (this.n) {
            return;
        }
        String[] strArr = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        gyh.b(strArr, strArr, new fq9(this, (byte) 2));
    }

    @Override
    public final void n() {
        if (this.w) {
            return;
        }
        NativeInstance makeGroup = NativeInstance.makeGroup(ulf.d("live_" + this.f.id), 0L, false, apa.E0, new d0a(this), new yu9((byte) 7), new d0a(this), false, CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.e), OpusDred.GroupSettings.NONE);
        this.S = makeGroup;
        makeGroup.setBroadcastStateCallback(new b0a(this, makeGroup));
        this.S.setOnStateUpdatedListener(new f0a(this));
        this.S.resetGroupInstance(false, false);
    }

    @Override
    public final boolean r() {
        if (this.n && this.R) {
            return true;
        }
        return false;
    }

    @Override
    public final void t() {
        if (this.n) {
            this.T.setTarget(null);
            NativeInstance.destroyVideoCapturer(this.V);
        }
        M();
        if (this.W) {
            ((AudioManager) this.d.getSystemService("audio")).abandonAudioFocus(this);
            this.W = false;
        }
        if (this.n) {
            VoipAudioManager.get().setSpeakerphoneOn(false);
        }
    }

    @Override
    public final void u() {
        if (this.c0) {
            this.c0 = false;
            y11 y11Var = this.b0;
            if (y11Var != null) {
                Handler handler = y11Var.b;
                p11 p11Var = y11Var.d;
                Objects.requireNonNull(p11Var);
                handler.post(new y01(p11Var, (byte) 7));
            }
        }
    }

    @Override
    public final void x() {
        M();
        n();
    }

    @Override
    public final void y(d0c d0cVar, boolean z) {
        if (d0cVar != null && !d0cVar.data.startsWith("{\"stream\":true")) {
            NativeInstance nativeInstance = this.S;
            if (nativeInstance != null) {
                nativeInstance.setJoinResponsePayload(d0cVar.data);
            }
        } else {
            NativeInstance nativeInstance2 = this.S;
            if (nativeInstance2 != null) {
                nativeInstance2.prepareForStream(z);
            }
        }
        if (this.n) {
            this.S.setMuteMicrophone(this.R);
            this.S.activateVideoCapturer(this.V);
            this.S.setupOutgoingVideoCreated(this.V);
        } else if (z) {
            nm.h3(new c0a(this, (byte) 0));
        } else if (!this.c0) {
            u3c u3cVar = this.y;
            if (u3cVar == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.call = this.f;
                tLMethod.limit = 10;
                ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new yj5(this, (byte) 28));
                return;
            }
            v3c v3cVar = u3cVar.video;
            if (v3cVar != null) {
                NativeInstance nativeInstance3 = this.S;
                String str = v3cVar.endpoint;
                NativeInstance.SsrcGroup[] J = J(v3cVar);
                K(J);
                nativeInstance3.addIncomingVideoOutput(2, str, J, this.T, gj3.n(this.y.peer));
                nm.h3(new po9(this, this.y.video.endpoint, (byte) 18));
                return;
            }
            nm.h3(new c0a(this, (byte) 1));
        }
    }

    @Override
    public final void z(boolean z) {
        p1a p1aVar = this.Y;
        if (p1aVar != null) {
            p1aVar.k(z);
        }
        y11 y11Var = this.b0;
        if (y11Var != null) {
            y11Var.b.post(new s9f(y11Var, z, (byte) 6));
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
    }
}
