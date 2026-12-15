package defpackage;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AudioSource;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.StatsObserver;
import org.webrtc.VideoSource;
public final class et6 implements j1c, lt6, ky, ew2, q57, vd, ti7, pf9, mg3, a13, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, zib {
    public final byte a;
    public final Object b;
    public final Object c;

    public et6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        fs4 fs4Var = (fs4) this.c;
        dt6 dt6Var = (dt6) obj;
        String str = dt6Var.b;
        if ((!str.equals(fs4Var.t) && !str.equals(mt6.c(fs4Var))) || !dt6Var.c(context, fs4Var, false) || !dt6Var.d(fs4Var)) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                t57 t57Var = (t57) obj3;
                bcc bccVar = (bcc) obj2;
                fp8 fp8Var = (fp8) obj;
                av5 av5Var = bccVar.H;
                if (!av5Var.isEmpty()) {
                    acc c = bccVar.a().c();
                    ujc n = av5Var.values().n();
                    while (n.hasNext()) {
                        ybc ybcVar = (ybc) n.next();
                        sbc sbcVar = (sbc) t57Var.d.n.get(ybcVar.a.b);
                        if (sbcVar != null && ybcVar.a.a == sbcVar.a) {
                            c.a(new ybc(sbcVar, ybcVar.b));
                        } else {
                            c.a(ybcVar);
                        }
                    }
                    bccVar = c.b();
                }
                fp8Var.M(bccVar);
                return;
            case 4:
                t57 t57Var2 = (t57) obj3;
                Surface surface = (Surface) obj2;
                fp8 fp8Var2 = (fp8) obj;
                ((a47) t57Var2.a.get()).getClass();
                if (surface == null) {
                    fp8Var2.Q(null);
                    t57Var2.n = null;
                    return;
                }
                r57 r57Var = new r57(surface);
                t57Var2.n = r57Var;
                fp8Var2.Q(r57Var);
                return;
            case 5:
            case 6:
            default:
                kq kqVar = (kq) obj3;
                ((a67) obj).i(kqVar.b, (w57) kqVar.c, (lz6) obj2);
                return;
            case 7:
                x27 x27Var = (x27) obj2;
                fp8 fp8Var3 = (fp8) obj;
                a47 a47Var = (a47) ((t57) obj3).a.get();
                if (a47Var != null && !a47Var.i()) {
                    ku5 c2 = dye.c(Boolean.TRUE);
                    w37 w37Var = new w37(a47Var, x27Var, false);
                    c2.b(new tw4(c2, w37Var, (byte) 0), new wg2(a47Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final le6 apply(Object obj) {
        v27 v27Var = (v27) obj;
        ((a47) this.b).s((x27) this.c, v27Var);
        return dye.c(v27Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        fw2 fw2Var = (fw2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (fw2Var != null) {
            fw2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(pjb pjbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, efb efbVar, u8b u8bVar) {
        bf8 bf8Var = (bf8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
        tL_stories_editStory.peer = ij7.s1(bf8Var.d2).j1(storyItem.dialogId);
        tL_stories_editStory.id = storyItem.id;
        tL_stories_editStory.flags |= 4;
        tL_stories_editStory.privacy_rules = pjbVar.b;
        ConnectionsManager.getInstance(bf8Var.d2).sendRequest(tL_stories_editStory, new jv0(bf8Var, efbVar, storyItem, pjbVar, (byte) 15));
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$getStats$31;
        RtpSender lambda$addTrack$24;
        RtpTransceiver lambda$addTransceiver$28;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 20:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 22:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 25:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 27:
                return PeerConnectionFactory.l((AudioSource) obj2, (String) obj, j);
            default:
                return PeerConnectionFactory.h((VideoSource) obj2, (String) obj, j);
        }
    }

    @Override
    public final void d(x59 x59Var) {
        ((mg3) this.b).d(x59Var);
        ((mg3) this.c).d(x59Var);
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).l0((Context) this.c, view, i, f, f2);
    }

    @Override
    public final Object k(a47 a47Var, x27 x27Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        q57 q57Var = (q57) this.b;
        switch (b) {
            case 5:
                f57 f57Var = (f57) obj;
                if (a47Var.i()) {
                    return dye.c(new jja(-100));
                }
                return gmc.h0((le6) q57Var.k(a47Var, x27Var, i), new ww2(a47Var, x27Var, f57Var, (byte) 16));
            default:
                o57 o57Var = (o57) obj;
                if (a47Var.i()) {
                    return dye.c(new jja(-100));
                }
                return gmc.h0((le6) q57Var.k(a47Var, x27Var, i), new ww2(a47Var, x27Var, o57Var, (byte) 17));
        }
    }

    @Override
    public final void m(x03 x03Var) {
        o98 o98Var = (o98) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = o98Var.Z[intValue];
        String str = x03Var.d;
        if (intValue == 5) {
            o98Var.s = str;
        } else {
            o98Var.w = str;
        }
        editTextBoldCursor.setText(x03Var.a);
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                ((boolean[]) obj)[0] = true;
                ((t77) obj2).Q();
                return;
            case 10:
            case 11:
            case 13:
            case 16:
            default:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.Q0();
                return;
            case 12:
                ((j18) obj2).a((TL_stars.TL_starGiftUnique) obj);
                return;
            case 14:
                o98 o98Var = (o98) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!o98Var.w0) {
                    o98Var.t1.clear();
                }
                o98Var.u1.clear();
                u88 u88Var = o98Var.C1;
                u88Var.d.d1(o98Var.F, o98Var.G, o98Var.H, zArr[0], null, null, u88Var.b);
                o98Var.finishFragment();
                return;
            case 15:
                int[] iArr = ((o98) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(fi6.M0(2131747136, null));
                return;
            case 17:
                ((o98) obj2).v1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ht6 ht6Var = (ht6) obj2;
                ht6Var.T.set(ht6Var.A((oq4) obj, ht6Var.N, 0));
                return;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final Object call() {
        Boolean lambda$removeTrack$27;
        Boolean lambda$setConfiguration$12;
        Boolean lambda$removeIceCandidates$15;
        Boolean lambda$addIceCandidate$13;
        byte b = this.a;
        Object obj = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 19:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 20:
            case 22:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 21:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 23:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
