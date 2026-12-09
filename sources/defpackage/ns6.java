package defpackage;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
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
public final class ns6 implements rs6, ky, uv2, h57, vd, ji7, we9, ag3, q03, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, shb {
    public final byte a;
    public final Object b;
    public final Object c;

    public ns6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override
    public final void G(n03 n03Var) {
        w88 w88Var = (w88) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = w88Var.Z[intValue];
        String str = n03Var.d;
        if (intValue == 5) {
            w88Var.s = str;
        } else {
            w88Var.w = str;
        }
        editTextBoldCursor.setText(n03Var.a);
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        ur4 ur4Var = (ur4) this.c;
        js6 js6Var = (js6) obj;
        String str = js6Var.b;
        if ((!str.equals(ur4Var.t) && !str.equals(ss6.c(ur4Var))) || !js6Var.c(context, ur4Var, false) || !js6Var.d(ur4Var)) {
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
            case 2:
                k57 k57Var = (k57) obj3;
                oac oacVar = (oac) obj2;
                po8 po8Var = (po8) obj;
                gu5 gu5Var = oacVar.H;
                if (!gu5Var.isEmpty()) {
                    nac c = oacVar.a().c();
                    lic n = gu5Var.values().n();
                    while (n.hasNext()) {
                        lac lacVar = (lac) n.next();
                        fac facVar = (fac) k57Var.d.n.get(lacVar.a.b);
                        if (facVar != null && lacVar.a.a == facVar.a) {
                            c.a(new lac(facVar, lacVar.b));
                        } else {
                            c.a(lacVar);
                        }
                    }
                    oacVar = c.b();
                }
                po8Var.M(oacVar);
                return;
            case 3:
                k57 k57Var2 = (k57) obj3;
                Surface surface = (Surface) obj2;
                po8 po8Var2 = (po8) obj;
                ((q37) k57Var2.a.get()).getClass();
                if (surface == null) {
                    po8Var2.Q(null);
                    k57Var2.n = null;
                    return;
                }
                i57 i57Var = new i57(surface);
                k57Var2.n = i57Var;
                po8Var2.Q(i57Var);
                return;
            case 4:
            case 5:
            default:
                jq jqVar = (jq) obj3;
                ((r57) obj).j(jqVar.b, (n57) jqVar.c, (cz6) obj2);
                return;
            case 6:
                p27 p27Var = (p27) obj2;
                po8 po8Var3 = (po8) obj;
                q37 q37Var = (q37) ((k57) obj3).a.get();
                if (q37Var != null && !q37Var.i()) {
                    qt5 c2 = rwe.c(Boolean.TRUE);
                    m37 m37Var = new m37(q37Var, p27Var, false);
                    c2.b(new iw4(c2, m37Var, (byte) 0), new og2(q37Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final qd6 apply(Object obj) {
        n27 n27Var = (n27) obj;
        ((q37) this.b).s((p27) this.c, n27Var);
        return rwe.c(n27Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        vv2 vv2Var = (vv2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (vv2Var != null) {
            vv2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.c).k0((Context) this.b, view, i, f, f2);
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
            case 18:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 20:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 23:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 25:
                return PeerConnectionFactory.l((AudioSource) obj2, (String) obj, j);
            default:
                return PeerConnectionFactory.h((VideoSource) obj2, (String) obj, j);
        }
    }

    @Override
    public final void d(iib iibVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, xdb xdbVar, n7b n7bVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 27:
                ie8 ie8Var = (ie8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = xi7.s1(ie8Var.c2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = iibVar.b;
                ConnectionsManager.getInstance(ie8Var.c2).sendRequest(tL_stories_editStory, new jv0(ie8Var, xdbVar, storyItem, iibVar, (byte) 15));
                return;
            default:
                de8 de8Var = (de8) obj2;
                kib kibVar = (kib) obj;
                ie8 ie8Var2 = de8Var.x;
                he8 he8Var = ie8Var2.o1;
                TL_stories.StoryItem storyItem2 = he8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    xi7.s1(ie8Var2.c2).O1().r0(ie8Var2.b1, ie8Var2.V0, z3, null);
                }
                TL_stories.StoryItem storyItem3 = he8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(ie8Var2.c2).sendRequest(togglegroupcallsettings, new qr7(de8Var, kibVar, (byte) 7));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(g59 g59Var) {
        ((ag3) this.b).e(g59Var);
        ((ag3) this.c).e(g59Var);
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((boolean[]) obj)[0] = true;
                ((k77) obj2).Q();
                return;
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                de8 de8Var = (de8) obj2;
                sf6 sf6Var = ((zkb) obj).B0;
                if (sf6Var != null) {
                    if (!sf6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = sf6Var.f;
                        ConnectionsManager.getInstance(sf6Var.e).sendRequest(discardgroupcall, new pf6(sf6Var, (byte) 2));
                        sf6Var.h();
                        return;
                    }
                    return;
                }
                de8Var.x.o0();
                return;
            case 12:
                w88 w88Var = (w88) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!w88Var.w0) {
                    w88Var.t1.clear();
                }
                w88Var.u1.clear();
                e88 e88Var = w88Var.C1;
                e88Var.d.c1(w88Var.F, w88Var.G, w88Var.H, zArr[0], null, null, e88Var.b);
                w88Var.finishFragment();
                return;
            case 13:
                int[] iArr = ((w88) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(kh6.M0(2131747160, null));
                return;
            case 15:
                ((w88) obj2).u1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
            case 16:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.P0();
                return;
        }
    }

    @Override
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        h57 h57Var = (h57) this.b;
        switch (b) {
            case 4:
                w47 w47Var = (w47) obj;
                if (q37Var.i()) {
                    return rwe.c(new gia(-100));
                }
                return wkc.h0((qd6) h57Var.n(q37Var, p27Var, i), new lw2(q37Var, p27Var, w47Var, (byte) 16));
            default:
                f57 f57Var = (f57) obj;
                if (q37Var.i()) {
                    return rwe.c(new gia(-100));
                }
                return wkc.h0((qd6) h57Var.n(q37Var, p27Var, i), new lw2(q37Var, p27Var, f57Var, (byte) 17));
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void run() {
        ((PeerConnection) this.b).lambda$setLocalDescription$6((SdpObserver) this.c);
    }

    public ns6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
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
            case 17:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 18:
            case 20:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 19:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 21:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
