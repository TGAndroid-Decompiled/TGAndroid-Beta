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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.webrtc.VideoSink;
public final class cy9 extends sf6 implements AudioManager.OnAudioFocusChangeListener {
    public boolean O;
    public NativeInstance P;
    public final zx9 Q;
    public boolean R;
    public long S;
    public boolean T;
    public final HashSet U;
    public pz9 V;
    public qz9 W;
    public boolean X;
    public p11 Y;
    public volatile boolean Z;
    public String a0;
    public VideoSink b0;

    public cy9(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2, boolean z3) {
        super(context, i, storyItem, j, i2, z, inputGroupCall, z2);
        this.O = false;
        this.U = new HashSet();
        this.R = z3;
        zx9 zx9Var = new zx9(this);
        this.Q = zx9Var;
        if (z2) {
            this.S = NativeInstance.createVideoCapturer(zx9Var, z3 ? 1 : 0);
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
        if (this.n && this.O != z) {
            this.O = z;
            NativeInstance nativeInstance = this.P;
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
        long j = this.S;
        boolean z = !this.R;
        this.R = z;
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
            this.T = z;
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
                    this.U.add(Integer.valueOf(iArr[i2]));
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
        if (this.b0 == videoSink) {
            return;
        }
        this.b0 = videoSink;
        this.Q.setTarget(videoSink);
    }

    public final void M() {
        inc incVar;
        p11 p11Var = this.Y;
        if (p11Var != null) {
            p11Var.k();
            this.Y = null;
        }
        this.Z = false;
        if (this.P != null) {
            dr3 dr3Var = Utilities.e;
            NativeInstance nativeInstance = this.P;
            Objects.requireNonNull(nativeInstance);
            dr3Var.b(new tx9(nativeInstance, (byte) 0));
            this.U.clear();
            this.P = null;
        }
        pz9 pz9Var = this.V;
        if (pz9Var != null) {
            qz9 qz9Var = this.W;
            if (qz9Var != null) {
                incVar = new inc(qz9Var, (byte) 17);
            } else {
                incVar = null;
            }
            if (!pz9Var.b.post(new iz9(pz9Var, incVar, (byte) 1)) && incVar != null) {
                incVar.run();
            }
            this.V = null;
            this.W = null;
        }
        this.X = false;
    }

    public final void N() {
        if (this.Y == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = this.a0;
        if (str != null) {
            arrayList.add(new d11(str, 2));
        }
        p11 p11Var = this.Y;
        p11Var.getClass();
        p11Var.b.post(new f40(p11Var, new ArrayList(arrayList), (byte) 26));
    }

    @Override
    public final void a() {
        pz9 pz9Var = this.V;
        if (pz9Var != null) {
            pz9Var.b.post(new fu(pz9Var, this.H, (byte) 5));
        }
        if (this.P != null) {
            Iterator it = this.U.iterator();
            while (it.hasNext()) {
                this.P.setVolume(((Integer) it.next()).intValue(), this.H);
            }
        }
    }

    @Override
    public final boolean b() {
        TLRPC.GroupCall groupCall;
        if (!this.w && !this.n && this.r && sf6.N == null && (groupCall = this.s) != null && !groupCall.rtmp_stream && groupCall.creator) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        if (this.P != null) {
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
        c5f.b(strArr, strArr, new xx9(this, (byte) 0));
    }

    @Override
    public final void n() {
        if (this.w) {
            return;
        }
        NativeInstance makeGroup = NativeInstance.makeGroup(ptc.d("live_" + this.f.id), 0L, false, bna.D0, new yx9(this), new gx9((byte) 2), new yx9(this), false, CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.e), OpusDred.GroupSettings.NONE);
        this.P = makeGroup;
        makeGroup.setBroadcastStateCallback(new ux9(this, makeGroup));
        this.P.setOnStateUpdatedListener(new ay9(this));
        this.P.resetGroupInstance(false, false);
    }

    @Override
    public final boolean r() {
        if (this.n && this.O) {
            return true;
        }
        return false;
    }

    @Override
    public final void t() {
        if (this.n) {
            this.Q.setTarget(null);
            NativeInstance.destroyVideoCapturer(this.S);
        }
        M();
        if (this.T) {
            ((AudioManager) this.d.getSystemService("audio")).abandonAudioFocus(this);
            this.T = false;
        }
        if (this.n) {
            VoipAudioManager.get().setSpeakerphoneOn(false);
        }
    }

    @Override
    public final void u() {
        if (this.Z) {
            this.Z = false;
            p11 p11Var = this.Y;
            if (p11Var != null) {
                Handler handler = p11Var.b;
                g11 g11Var = p11Var.d;
                Objects.requireNonNull(g11Var);
                handler.post(new p01(g11Var, (byte) 7));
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
            NativeInstance nativeInstance = this.P;
            if (nativeInstance != null) {
                nativeInstance.setJoinResponsePayload(tL_dataJSON.data);
            }
        } else {
            NativeInstance nativeInstance2 = this.P;
            if (nativeInstance2 != null) {
                nativeInstance2.prepareForStream(z);
            }
        }
        if (this.n) {
            this.P.setMuteMicrophone(this.O);
            this.P.activateVideoCapturer(this.S);
            this.P.setupOutgoingVideoCreated(this.S);
        } else if (z) {
            bm.f3(new vx9(this, (byte) 0));
        } else if (!this.Z) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.y;
            if (groupCallParticipant == null) {
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = this.f;
                getgroupcall.limit = 10;
                ConnectionsManager.getInstance(this.e).sendRequest(getgroupcall, new uu9(this, (byte) 1));
                return;
            }
            TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = groupCallParticipant.video;
            if (tL_groupCallParticipantVideo != null) {
                NativeInstance nativeInstance3 = this.P;
                String str = tL_groupCallParticipantVideo.endpoint;
                NativeInstance.SsrcGroup[] J = J(tL_groupCallParticipantVideo);
                K(J);
                nativeInstance3.addIncomingVideoOutput(2, str, J, this.Q, gi3.n(this.y.peer));
                bm.f3(new wx9(this, this.y.video.endpoint, (byte) 0));
                return;
            }
            bm.f3(new vx9(this, (byte) 1));
        }
    }

    @Override
    public final void z(boolean z) {
        pz9 pz9Var = this.V;
        if (pz9Var != null) {
            pz9Var.k(z);
        }
        p11 p11Var = this.Y;
        if (p11Var != null) {
            p11Var.b.post(new mjc((byte) 6, p11Var, z));
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
    }
}
