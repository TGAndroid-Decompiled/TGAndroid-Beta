package defpackage;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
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
public final class ms6 implements qs6, jy, sv2, v47, ud, wh7, ne9, zf3, n03, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, nhb {
    public final byte a;
    public final Object b;
    public final Object c;

    public ms6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override
    public final void D(k03 k03Var) {
        m88 m88Var = (m88) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = m88Var.Z[intValue];
        String str = k03Var.d;
        if (intValue == 5) {
            m88Var.s = str;
        } else {
            m88Var.w = str;
        }
        editTextBoldCursor.setText(k03Var.a);
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        sr4 sr4Var = (sr4) this.c;
        is6 is6Var = (is6) obj;
        String str = is6Var.b;
        if ((!str.equals(sr4Var.t) && !str.equals(rs6.c(sr4Var))) || !is6Var.c(context, sr4Var, false) || !is6Var.d(sr4Var)) {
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
                y47 y47Var = (y47) obj3;
                iac iacVar = (iac) obj2;
                fo8 fo8Var = (fo8) obj;
                fu5 fu5Var = iacVar.H;
                if (!fu5Var.isEmpty()) {
                    hac c = iacVar.a().c();
                    bic n = fu5Var.values().n();
                    while (n.hasNext()) {
                        fac facVar = (fac) n.next();
                        z9c z9cVar = (z9c) y47Var.d.n.get(facVar.a.b);
                        if (z9cVar != null && facVar.a.a == z9cVar.a) {
                            c.a(new fac(z9cVar, facVar.b));
                        } else {
                            c.a(facVar);
                        }
                    }
                    iacVar = c.b();
                }
                fo8Var.M(iacVar);
                return;
            case 3:
                y47 y47Var2 = (y47) obj3;
                Surface surface = (Surface) obj2;
                fo8 fo8Var2 = (fo8) obj;
                ((e37) y47Var2.a.get()).getClass();
                if (surface == null) {
                    fo8Var2.Q(null);
                    y47Var2.n = null;
                    return;
                }
                w47 w47Var = new w47(surface);
                y47Var2.n = w47Var;
                fo8Var2.Q(w47Var);
                return;
            case 4:
            case 5:
            default:
                jq jqVar = (jq) obj3;
                ((f57) obj).j(jqVar.b, (b57) jqVar.c, (qy6) obj2);
                return;
            case 6:
                d27 d27Var = (d27) obj2;
                fo8 fo8Var3 = (fo8) obj;
                e37 e37Var = (e37) ((y47) obj3).a.get();
                if (e37Var != null && !e37Var.i()) {
                    pt5 c2 = jwe.c(Boolean.TRUE);
                    a37 a37Var = new a37(e37Var, d27Var, false);
                    c2.b(new gw4(c2, a37Var, (byte) 0), new ng2(e37Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final pd6 apply(Object obj) {
        b27 b27Var = (b27) obj;
        ((e37) this.b).s((d27) this.c, b27Var);
        return jwe.c(b27Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        tv2 tv2Var = (tv2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (tv2Var != null) {
            tv2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.c).l0((Context) this.b, view, i, f, f2);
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
            case 19:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 21:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 24:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 26:
                return PeerConnectionFactory.l((AudioSource) obj2, (String) obj, j);
            default:
                return PeerConnectionFactory.h((VideoSource) obj2, (String) obj, j);
        }
    }

    @Override
    public final void d(cib cibVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, sdb sdbVar, lab labVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 28:
                zd8 zd8Var = (zd8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = li7.s1(zd8Var.c2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = cibVar.b;
                ConnectionsManager.getInstance(zd8Var.c2).sendRequest(tL_stories_editStory, new jv0(zd8Var, sdbVar, storyItem, cibVar, (byte) 15));
                return;
            default:
                ud8 ud8Var = (ud8) obj2;
                eib eibVar = (eib) obj;
                zd8 zd8Var2 = ud8Var.x;
                yd8 yd8Var = zd8Var2.o1;
                TL_stories.StoryItem storyItem2 = yd8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    li7.s1(zd8Var2.c2).O1().r0(zd8Var2.b1, zd8Var2.V0, z3, null);
                }
                TL_stories.StoryItem storyItem3 = yd8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(zd8Var2.c2).sendRequest(togglegroupcallsettings, new dr7(ud8Var, eibVar, (byte) 7));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(v49 v49Var) {
        ((zf3) this.b).e(v49Var);
        ((zf3) this.c).e(v49Var);
    }

    @Override
    public final Object n(e37 e37Var, d27 d27Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        v47 v47Var = (v47) this.b;
        switch (b) {
            case 4:
                k47 k47Var = (k47) obj;
                if (e37Var.i()) {
                    return jwe.c(new yha(-100));
                }
                return nkc.h0((pd6) v47Var.n(e37Var, d27Var, i), new jw2(e37Var, d27Var, k47Var, (byte) 16));
            default:
                t47 t47Var = (t47) obj;
                if (e37Var.i()) {
                    return jwe.c(new yha(-100));
                }
                return nkc.h0((pd6) v47Var.n(e37Var, d27Var, i), new jw2(e37Var, d27Var, t47Var, (byte) 17));
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((boolean[]) obj)[0] = true;
                ((y67) obj2).Q();
                return;
            case 9:
            case 10:
            case 12:
            case 15:
            default:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.Q0();
                return;
            case 11:
                ((e08) obj2).a((TL_stars.TL_starGiftUnique) obj);
                return;
            case 13:
                m88 m88Var = (m88) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!m88Var.w0) {
                    m88Var.t1.clear();
                }
                m88Var.u1.clear();
                t78 t78Var = m88Var.C1;
                t78Var.d.d1(m88Var.F, m88Var.G, m88Var.H, zArr[0], null, null, t78Var.b);
                m88Var.finishFragment();
                return;
            case 14:
                int[] iArr = ((m88) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(jh6.M0(2131747152, null));
                return;
            case 16:
                ((m88) obj2).v1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
        }
    }

    @Override
    public final void run() {
        ((PeerConnection) this.b).lambda$setLocalDescription$6((SdpObserver) this.c);
    }

    public ms6(Object obj, Object obj2, byte b) {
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
            case 18:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 19:
            case 21:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 20:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 22:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
