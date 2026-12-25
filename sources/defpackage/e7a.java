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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.webrtc.VideoSink;
public final class e7a extends cn6 implements AudioManager.OnAudioFocusChangeListener {
    public boolean R;
    public NativeInstance S;
    public final b7a T;
    public boolean U;
    public long V;
    public boolean W;
    public final HashSet X;
    public s8a Y;
    public t8a Z;
    public boolean a0;
    public d31 b0;
    public volatile boolean c0;
    public String d0;
    public VideoSink e0;

    public e7a(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2, boolean z3) {
        super(context, i, storyItem, j, i2, z, inputGroupCall, z2);
        this.R = false;
        this.X = new HashSet();
        this.U = z3;
        b7a b7aVar = new b7a(this);
        this.T = b7aVar;
        if (z2) {
            this.V = NativeInstance.createVideoCapturer(b7aVar, z3 ? 1 : 0);
        }
        I();
    }

    public static NativeInstance.SsrcGroup[] J(TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo) {
        if (tL_groupCallParticipantVideo.source_groups.isEmpty()) {
            return null;
        }
        int size = tL_groupCallParticipantVideo.source_groups.size();
        NativeInstance.SsrcGroup[] ssrcGroupArr = new NativeInstance.SsrcGroup[size];
        for (int i = 0; i < size; i++) {
            ssrcGroupArr[i] = new NativeInstance.SsrcGroup();
            TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = tL_groupCallParticipantVideo.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = tL_groupCallParticipantVideoSourceGroup.semantics;
            ssrcGroup.ssrcs = new int[tL_groupCallParticipantVideoSourceGroup.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = tL_groupCallParticipantVideoSourceGroup.sources.get(i2).intValue();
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
        z5d z5dVar;
        d31 d31Var = this.b0;
        if (d31Var != null) {
            d31Var.k();
            this.b0 = null;
        }
        this.c0 = false;
        if (this.S != null) {
            nv3 nv3Var = Utilities.e;
            NativeInstance nativeInstance = this.S;
            Objects.requireNonNull(nativeInstance);
            nv3Var.b(new x6a(nativeInstance, (byte) 0));
            this.X.clear();
            this.S = null;
        }
        s8a s8aVar = this.Y;
        if (s8aVar != null) {
            t8a t8aVar = this.Z;
            if (t8aVar != null) {
                z5dVar = new z5d(t8aVar, (byte) 5);
            } else {
                z5dVar = null;
            }
            if (!s8aVar.b.post(new k8a(s8aVar, z5dVar, (byte) 1)) && z5dVar != null) {
                z5dVar.run();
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
            arrayList.add(new r21(str, 2));
        }
        d31 d31Var = this.b0;
        d31Var.getClass();
        d31Var.b.post(new a30(d31Var, new ArrayList(arrayList), (byte) 28));
    }

    @Override
    public final void a() {
        s8a s8aVar = this.Y;
        if (s8aVar != null) {
            s8aVar.b.post(new iv(s8aVar, this.K, (byte) 6));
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
        TLRPC.GroupCall groupCall;
        if (!this.w && !this.n && this.r && cn6.Q == null && (groupCall = this.s) != null && !groupCall.rtmp_stream && groupCall.creator) {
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
        zif.b(strArr, strArr, new yw9(this, (byte) 2));
    }

    @Override
    public final void n() {
        if (this.w) {
            return;
        }
        NativeInstance makeGroup = NativeInstance.makeGroup(t6d.d("live_" + this.f.id), 0L, false, xwa.E0, new a7a(this), new ou9((byte) 8), new a7a(this), false, CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.e), OpusDred.GroupSettings.NONE);
        this.S = makeGroup;
        makeGroup.setBroadcastStateCallback(new y6a(this, makeGroup));
        this.S.setOnStateUpdatedListener(new c7a(this));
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
            d31 d31Var = this.b0;
            if (d31Var != null) {
                Handler handler = d31Var.b;
                u21 u21Var = d31Var.d;
                Objects.requireNonNull(u21Var);
                handler.post(new d21(u21Var, (byte) 7));
            }
        }
    }

    @Override
    public final void x() {
        M();
        n();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        if (tL_dataJSON != null && !tL_dataJSON.data.startsWith("{\"stream\":true")) {
            NativeInstance nativeInstance = this.S;
            if (nativeInstance != null) {
                nativeInstance.setJoinResponsePayload(tL_dataJSON.data);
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
            cn.g3(new z6a(this, (byte) 0));
        } else if (!this.c0) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.y;
            if (groupCallParticipant == null) {
                TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
                tLMethod_phone_getGroupCall.call = this.f;
                tLMethod_phone_getGroupCall.limit = 10;
                ConnectionsManager.getInstance(this.e).sendRequest(tLMethod_phone_getGroupCall, new qk5(this, (byte) 29));
                return;
            }
            TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = groupCallParticipant.video;
            if (tL_groupCallParticipantVideo != null) {
                NativeInstance nativeInstance3 = this.S;
                String str = tL_groupCallParticipantVideo.endpoint;
                NativeInstance.SsrcGroup[] J = J(tL_groupCallParticipantVideo);
                K(J);
                nativeInstance3.addIncomingVideoOutput(2, str, J, this.T, im3.n(this.y.peer));
                cn.g3(new qy9(this, this.y.video.endpoint, (byte) 14));
                return;
            }
            cn.g3(new z6a(this, (byte) 1));
        }
    }

    @Override
    public final void z(boolean z) {
        s8a s8aVar = this.Y;
        if (s8aVar != null) {
            s8aVar.k(z);
        }
        d31 d31Var = this.b0;
        if (d31Var != null) {
            d31Var.b.post(new xuc((byte) 6, d31Var, z));
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
    }
}
