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
public final class gt6 implements q1c, nt6, ky, ew2, t57, vd, wi7, sf9, mg3, a13, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, gjb {
    public final byte a;
    public final Object b;
    public final Object c;

    public gt6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        hs4 hs4Var = (hs4) this.c;
        ft6 ft6Var = (ft6) obj;
        String str = ft6Var.b;
        if ((!str.equals(hs4Var.t) && !str.equals(ot6.c(hs4Var))) || !ft6Var.c(context, hs4Var, false) || !ft6Var.d(hs4Var)) {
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
                w57 w57Var = (w57) obj3;
                icc iccVar = (icc) obj2;
                ip8 ip8Var = (ip8) obj;
                cv5 cv5Var = iccVar.H;
                if (!cv5Var.isEmpty()) {
                    hcc c = iccVar.a().c();
                    bkc n = cv5Var.values().n();
                    while (n.hasNext()) {
                        fcc fccVar = (fcc) n.next();
                        zbc zbcVar = (zbc) w57Var.d.n.get(fccVar.a.b);
                        if (zbcVar != null && fccVar.a.a == zbcVar.a) {
                            c.a(new fcc(zbcVar, fccVar.b));
                        } else {
                            c.a(fccVar);
                        }
                    }
                    iccVar = c.b();
                }
                ip8Var.M(iccVar);
                return;
            case 4:
                w57 w57Var2 = (w57) obj3;
                Surface surface = (Surface) obj2;
                ip8 ip8Var2 = (ip8) obj;
                ((d47) w57Var2.a.get()).getClass();
                if (surface == null) {
                    ip8Var2.Q(null);
                    w57Var2.n = null;
                    return;
                }
                u57 u57Var = new u57(surface);
                w57Var2.n = u57Var;
                ip8Var2.Q(u57Var);
                return;
            case 5:
            case 6:
            default:
                kq kqVar = (kq) obj3;
                ((d67) obj).i(kqVar.b, (z57) kqVar.c, (oz6) obj2);
                return;
            case 7:
                a37 a37Var = (a37) obj2;
                ip8 ip8Var3 = (ip8) obj;
                d47 d47Var = (d47) ((w57) obj3).a.get();
                if (d47Var != null && !d47Var.i()) {
                    mu5 c2 = nye.c(Boolean.TRUE);
                    z37 z37Var = new z37(d47Var, a37Var, false);
                    c2.b(new vw4(c2, z37Var, (byte) 0), new wg2(d47Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final ne6 apply(Object obj) {
        y27 y27Var = (y27) obj;
        ((d47) this.b).s((a37) this.c, y27Var);
        return nye.c(y27Var);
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
    public final void c(wjb wjbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, seb sebVar, x8b x8bVar) {
        ef8 ef8Var = (ef8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
        tL_stories_editStory.peer = lj7.s1(ef8Var.d2).j1(storyItem.dialogId);
        tL_stories_editStory.id = storyItem.id;
        tL_stories_editStory.flags |= 4;
        tL_stories_editStory.privacy_rules = wjbVar.b;
        ConnectionsManager.getInstance(ef8Var.d2).sendRequest(tL_stories_editStory, new jv0(ef8Var, sebVar, storyItem, wjbVar, (byte) 15));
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
    public final void d(a69 a69Var) {
        ((mg3) this.b).d(a69Var);
        ((mg3) this.c).d(a69Var);
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).l0((Context) this.c, view, i, f, f2);
    }

    @Override
    public final Object k(d47 d47Var, a37 a37Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        t57 t57Var = (t57) this.b;
        switch (b) {
            case 5:
                i57 i57Var = (i57) obj;
                if (d47Var.i()) {
                    return nye.c(new mja(-100));
                }
                return nmc.h0((ne6) t57Var.k(d47Var, a37Var, i), new ww2(d47Var, a37Var, i57Var, (byte) 16));
            default:
                r57 r57Var = (r57) obj;
                if (d47Var.i()) {
                    return nye.c(new mja(-100));
                }
                return nmc.h0((ne6) t57Var.k(d47Var, a37Var, i), new ww2(d47Var, a37Var, r57Var, (byte) 17));
        }
    }

    @Override
    public final void m(x03 x03Var) {
        r98 r98Var = (r98) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = r98Var.Z[intValue];
        String str = x03Var.d;
        if (intValue == 5) {
            r98Var.s = str;
        } else {
            r98Var.w = str;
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
                ((w77) obj2).Q();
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
                ((m18) obj2).a((TL_stars.TL_starGiftUnique) obj);
                return;
            case 14:
                r98 r98Var = (r98) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!r98Var.w0) {
                    r98Var.t1.clear();
                }
                r98Var.u1.clear();
                x88 x88Var = r98Var.C1;
                x88Var.d.d1(r98Var.F, r98Var.G, r98Var.H, zArr[0], null, null, x88Var.b);
                r98Var.finishFragment();
                return;
            case 15:
                int[] iArr = ((r98) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(hi6.M0(2131747136, null));
                return;
            case 17:
                ((r98) obj2).v1((TLRPC.TL_auth_passwordRecovery) obj);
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
                jt6 jt6Var = (jt6) obj2;
                jt6Var.T.set(jt6Var.A((qq4) obj, jt6Var.N, 0));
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
