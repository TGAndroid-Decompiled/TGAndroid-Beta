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
public final class qq6 implements uq6, yx, kv2, m37, md, lg7, bc9, qf3, g03, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, afb {
    public final byte a;
    public final Object b;
    public final Object c;

    public qq6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        dr4 dr4Var = (dr4) this.c;
        mq6 mq6Var = (mq6) obj;
        String str = mq6Var.b;
        if ((!str.equals(dr4Var.t) && !str.equals(vq6.c(dr4Var))) || !mq6Var.c(context, dr4Var, false) || !mq6Var.d(dr4Var)) {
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
                p37 p37Var = (p37) obj3;
                a8c a8cVar = (a8c) obj2;
                ul8 ul8Var = (ul8) obj;
                ns5 ns5Var = a8cVar.H;
                if (!ns5Var.isEmpty()) {
                    z7c c = a8cVar.a().c();
                    vfc n = ns5Var.values().n();
                    while (n.hasNext()) {
                        x7c x7cVar = (x7c) n.next();
                        r7c r7cVar = (r7c) p37Var.d.n.get(x7cVar.a.b);
                        if (r7cVar != null && x7cVar.a.a == r7cVar.a) {
                            c.a(new x7c(r7cVar, x7cVar.b));
                        } else {
                            c.a(x7cVar);
                        }
                    }
                    a8cVar = c.b();
                }
                ul8Var.M(a8cVar);
                return;
            case 3:
                p37 p37Var2 = (p37) obj3;
                Surface surface = (Surface) obj2;
                ul8 ul8Var2 = (ul8) obj;
                ((v17) p37Var2.a.get()).getClass();
                if (surface == null) {
                    ul8Var2.Q(null);
                    p37Var2.n = null;
                    return;
                }
                n37 n37Var = new n37(surface);
                p37Var2.n = n37Var;
                ul8Var2.Q(n37Var);
                return;
            case 4:
            case 5:
            default:
                wp wpVar = (wp) obj3;
                ((w37) obj).j(wpVar.b, (s37) wpVar.c, (gx6) obj2);
                return;
            case 6:
                u07 u07Var = (u07) obj2;
                ul8 ul8Var3 = (ul8) obj;
                v17 v17Var = (v17) ((p37) obj3).a.get();
                if (v17Var != null && !v17Var.i()) {
                    xr5 c2 = eue.c(Boolean.TRUE);
                    r17 r17Var = new r17(v17Var, u07Var, false);
                    c2.b(new pv4(c2, r17Var, (byte) 0), new fg2(v17Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final vb6 apply(Object obj) {
        s07 s07Var = (s07) obj;
        ((v17) this.b).s((u07) this.c, s07Var);
        return eue.c(s07Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        lv2 lv2Var = (lv2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (lv2Var != null) {
            lv2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(qfb qfbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, ieb iebVar, ocb ocbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 27:
                ob8 ob8Var = (ob8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = zg7.s1(ob8Var.w2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = qfbVar.b;
                ConnectionsManager.getInstance(ob8Var.w2).sendRequest(tL_stories_editStory, new yu0(ob8Var, iebVar, storyItem, qfbVar, (byte) 14));
                return;
            default:
                ib8 ib8Var = (ib8) obj2;
                sfb sfbVar = (sfb) obj;
                ob8 ob8Var2 = ib8Var.x;
                nb8 nb8Var = ob8Var2.I1;
                TL_stories.StoryItem storyItem2 = nb8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    zg7.s1(ob8Var2.w2).O1().r0(ob8Var2.v1, ob8Var2.p1, z3, null);
                }
                TL_stories.StoryItem storyItem3 = nb8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(ob8Var2.w2).sendRequest(togglegroupcallsettings, new rp7(ib8Var, sfbVar, (byte) 7));
                        return;
                    }
                    return;
                }
                return;
        }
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
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.c).k0((Context) this.b, view, i, f, f2);
    }

    @Override
    public final void i(f29 f29Var) {
        ((qf3) this.b).i(f29Var);
        ((qf3) this.c).i(f29Var);
    }

    @Override
    public final void k(d03 d03Var) {
        b68 b68Var = (b68) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = b68Var.Z[intValue];
        String str = d03Var.d;
        if (intValue == 5) {
            b68Var.s = str;
        } else {
            b68Var.w = str;
        }
        editTextBoldCursor.setText(d03Var.a);
    }

    @Override
    public final Object l(v17 v17Var, u07 u07Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        m37 m37Var = (m37) this.b;
        switch (b) {
            case 4:
                b37 b37Var = (b37) obj;
                if (v17Var.i()) {
                    return eue.c(new tfa(-100));
                }
                return hic.h0((vb6) m37Var.l(v17Var, u07Var, i), new bw2(v17Var, u07Var, b37Var, (byte) 16));
            default:
                k37 k37Var = (k37) obj;
                if (v17Var.i()) {
                    return eue.c(new tfa(-100));
                }
                return hic.h0((vb6) m37Var.l(v17Var, u07Var, i), new bw2(v17Var, u07Var, k37Var, (byte) 17));
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((boolean[]) obj)[0] = true;
                ((p57) obj2).Q();
                return;
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                ib8 ib8Var = (ib8) obj2;
                xd6 xd6Var = ((hib) obj).B0;
                if (xd6Var != null) {
                    if (!xd6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = xd6Var.f;
                        ConnectionsManager.getInstance(xd6Var.e).sendRequest(discardgroupcall, new ud6(xd6Var, (byte) 2));
                        xd6Var.h();
                        return;
                    }
                    return;
                }
                ib8Var.x.w0();
                return;
            case 12:
                b68 b68Var = (b68) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!b68Var.w0) {
                    b68Var.t1.clear();
                }
                b68Var.u1.clear();
                i58 i58Var = b68Var.C1;
                i58Var.d.c1(b68Var.F, b68Var.G, b68Var.H, zArr[0], null, null, i58Var.b);
                b68Var.finishFragment();
                return;
            case 13:
                int[] iArr = ((b68) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(pf6.M0(2131747208, null));
                return;
            case 15:
                ((b68) obj2).u1((TLRPC.TL_auth_passwordRecovery) obj);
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
    public final void run() {
        ((PeerConnection) this.b).lambda$setLocalDescription$6((SdpObserver) this.c);
    }

    public qq6(Object obj, Object obj2, byte b) {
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
    public final void J(View view, float f, float f2) {
    }
}
