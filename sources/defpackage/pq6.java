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
public final class pq6 implements tq6, yx, kv2, l37, md, kg7, ac9, qf3, g03, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, zeb {
    public final byte a;
    public final Object b;
    public final Object c;

    public pq6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        cr4 cr4Var = (cr4) this.c;
        lq6 lq6Var = (lq6) obj;
        String str = lq6Var.b;
        if ((!str.equals(cr4Var.t) && !str.equals(uq6.c(cr4Var))) || !lq6Var.c(context, cr4Var, false) || !lq6Var.d(cr4Var)) {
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
                o37 o37Var = (o37) obj3;
                z7c z7cVar = (z7c) obj2;
                tl8 tl8Var = (tl8) obj;
                ms5 ms5Var = z7cVar.H;
                if (!ms5Var.isEmpty()) {
                    y7c c = z7cVar.a().c();
                    ufc n = ms5Var.values().n();
                    while (n.hasNext()) {
                        w7c w7cVar = (w7c) n.next();
                        q7c q7cVar = (q7c) o37Var.d.n.get(w7cVar.a.b);
                        if (q7cVar != null && w7cVar.a.a == q7cVar.a) {
                            c.a(new w7c(q7cVar, w7cVar.b));
                        } else {
                            c.a(w7cVar);
                        }
                    }
                    z7cVar = c.b();
                }
                tl8Var.M(z7cVar);
                return;
            case 3:
                o37 o37Var2 = (o37) obj3;
                Surface surface = (Surface) obj2;
                tl8 tl8Var2 = (tl8) obj;
                ((u17) o37Var2.a.get()).getClass();
                if (surface == null) {
                    tl8Var2.Q(null);
                    o37Var2.n = null;
                    return;
                }
                m37 m37Var = new m37(surface);
                o37Var2.n = m37Var;
                tl8Var2.Q(m37Var);
                return;
            case 4:
            case 5:
            default:
                wp wpVar = (wp) obj3;
                ((v37) obj).j(wpVar.b, (r37) wpVar.c, (fx6) obj2);
                return;
            case 6:
                t07 t07Var = (t07) obj2;
                tl8 tl8Var3 = (tl8) obj;
                u17 u17Var = (u17) ((o37) obj3).a.get();
                if (u17Var != null && !u17Var.i()) {
                    wr5 c2 = due.c(Boolean.TRUE);
                    q17 q17Var = new q17(u17Var, t07Var, false);
                    c2.b(new ov4(c2, q17Var, (byte) 0), new fg2(u17Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final ub6 apply(Object obj) {
        r07 r07Var = (r07) obj;
        ((u17) this.b).s((t07) this.c, r07Var);
        return due.c(r07Var);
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
    public final void c(pfb pfbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, heb hebVar, ncb ncbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 27:
                nb8 nb8Var = (nb8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = yg7.s1(nb8Var.w2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = pfbVar.b;
                ConnectionsManager.getInstance(nb8Var.w2).sendRequest(tL_stories_editStory, new yu0(nb8Var, hebVar, storyItem, pfbVar, (byte) 14));
                return;
            default:
                hb8 hb8Var = (hb8) obj2;
                rfb rfbVar = (rfb) obj;
                nb8 nb8Var2 = hb8Var.x;
                mb8 mb8Var = nb8Var2.I1;
                TL_stories.StoryItem storyItem2 = mb8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    yg7.s1(nb8Var2.w2).O1().r0(nb8Var2.v1, nb8Var2.p1, z3, null);
                }
                TL_stories.StoryItem storyItem3 = mb8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(nb8Var2.w2).sendRequest(togglegroupcallsettings, new qp7(hb8Var, rfbVar, (byte) 7));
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
    public final void i(e29 e29Var) {
        ((qf3) this.b).i(e29Var);
        ((qf3) this.c).i(e29Var);
    }

    @Override
    public final void k(d03 d03Var) {
        a68 a68Var = (a68) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = a68Var.Z[intValue];
        String str = d03Var.d;
        if (intValue == 5) {
            a68Var.s = str;
        } else {
            a68Var.w = str;
        }
        editTextBoldCursor.setText(d03Var.a);
    }

    @Override
    public final Object l(u17 u17Var, t07 t07Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        l37 l37Var = (l37) this.b;
        switch (b) {
            case 4:
                a37 a37Var = (a37) obj;
                if (u17Var.i()) {
                    return due.c(new sfa(-100));
                }
                return gic.h0((ub6) l37Var.l(u17Var, t07Var, i), new bw2(u17Var, t07Var, a37Var, (byte) 16));
            default:
                j37 j37Var = (j37) obj;
                if (u17Var.i()) {
                    return due.c(new sfa(-100));
                }
                return gic.h0((ub6) l37Var.l(u17Var, t07Var, i), new bw2(u17Var, t07Var, j37Var, (byte) 17));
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
                ((o57) obj2).Q();
                return;
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                hb8 hb8Var = (hb8) obj2;
                wd6 wd6Var = ((gib) obj).B0;
                if (wd6Var != null) {
                    if (!wd6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = wd6Var.f;
                        ConnectionsManager.getInstance(wd6Var.e).sendRequest(discardgroupcall, new td6(wd6Var, (byte) 2));
                        wd6Var.h();
                        return;
                    }
                    return;
                }
                hb8Var.x.w0();
                return;
            case 12:
                a68 a68Var = (a68) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!a68Var.w0) {
                    a68Var.t1.clear();
                }
                a68Var.u1.clear();
                h58 h58Var = a68Var.C1;
                h58Var.d.c1(a68Var.F, a68Var.G, a68Var.H, zArr[0], null, null, h58Var.b);
                a68Var.finishFragment();
                return;
            case 13:
                int[] iArr = ((a68) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(of6.M0(2131747208, null));
                return;
            case 15:
                ((a68) obj2).u1((TLRPC.TL_auth_passwordRecovery) obj);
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

    public pq6(Object obj, Object obj2, byte b) {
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
