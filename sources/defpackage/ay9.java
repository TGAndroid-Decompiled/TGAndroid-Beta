package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;
public final class ay9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ay9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        int i;
        int indexOf;
        int K;
        TLRPC.Message message;
        int i2 = 0;
        r13 = false;
        boolean z = false;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ky9 ky9Var = (ky9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                ky9Var.f();
                ny9 ny9Var = ky9Var.w;
                if (ny9Var != null) {
                    long p = ny9Var.p();
                    ty9 ty9Var = ky9Var.v;
                    if (ty9Var != null && p != Long.MAX_VALUE) {
                        ty9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = ty9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(ty9Var.y0);
                        }
                    }
                }
                ky9Var.k();
                ny9 ny9Var2 = ky9Var.w;
                if (ny9Var2 != null) {
                    ny9Var2.u();
                    ky9Var.w = null;
                }
                if (ky9Var.y0 > 0) {
                    ky9Var.j.b("release waits for camera open results: pending=" + ky9Var.y0);
                    ky9Var.z0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 1:
                ((ky9) this.b).a0((vz9) this.c);
                return;
            case 2:
                ty9 ty9Var2 = (ty9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                ty9Var2.getClass();
                try {
                    try {
                        ty9Var2.f();
                        ty9Var2.r0 = true;
                    } catch (RuntimeException e) {
                        ty9Var2.x0 = e;
                        ty9Var2.i();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 3:
                hd1 hd1Var = (hd1) this.b;
                k0a k0aVar = (k0a) this.c;
                jz9 jz9Var = hd1Var.a;
                if (k0aVar.getWidth() <= 0) {
                    jz9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new gx9(hd1Var, (byte) 2)).start();
                    return;
                }
                float width = k0aVar.getWidth() / jz9Var.getWidth();
                ValueAnimator valueAnimator = hd1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                hd1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                hd1Var.x.addUpdateListener(new um(hd1Var, jz9Var.getScaleX(), width, ((k0aVar.getWidth() / 2.0f) + k0aVar.getX()) - ((jz9Var.getWidth() / 2.0f) + jz9Var.getX()), ((k0aVar.getHeight() / 2.0f) + k0aVar.getY()) - ((jz9Var.getHeight() / 2.0f) + jz9Var.getY()), (byte) 4));
                hd1Var.x.addListener(new sa8((Object) hd1Var, (Object) k0aVar, (byte) 14));
                hd1Var.x.setDuration(320L);
                hd1Var.x.setInterpolator(a73.h);
                hd1Var.w = k0aVar;
                hd1Var.x.start();
                return;
            case 4:
                vz9 vz9Var = (vz9) this.c;
                c0a c0aVar = (c0a) ((k59) this.b).b;
                c0aVar.S++;
                c0aVar.z = true;
                c0aVar.m.b("camera switch started: target=" + vz9Var);
                r rVar = (r) c0aVar.d.b;
                FrameLayout frameLayout = rVar.y;
                rVar.v0++;
                ValueAnimator valueAnimator2 = rVar.e0;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                    rVar.e0.cancel();
                    rVar.e0 = null;
                }
                rVar.q0 = true;
                rVar.r0 = false;
                rVar.s0 = false;
                rVar.t0 = false;
                rVar.u0 = SystemClock.elapsedRealtime();
                qx5 qx5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    qx5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    qx5Var.animate().cancel();
                    qx5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i5 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(a73.h);
                rVar.e0.addUpdateListener(new hy0(rVar, i5, (byte) 2));
                rVar.e0.addListener(new eo(rVar, i5, (byte) 4));
                rVar.e0.start();
                zf4.b("RoundVideo camera flip started: facing=" + vz9Var + ", minimumDurationMs=580");
                rVar.z();
                c0aVar.o();
                return;
            case 5:
                x0a x0aVar = (x0a) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!x0aVar.w && x0aVar.P == nativeInstance) {
                    zf4.b("[LivePlayer] broadcast asks to rejoin");
                    x0aVar.Z = true;
                    x0aVar.P.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 6:
                x0a x0aVar2 = (x0a) this.b;
                x0aVar2.a0 = (String) this.c;
                x0aVar2.N();
                return;
            case 7:
                ArrayList arrayList = (ArrayList) this.c;
                x0a x0aVar3 = ((w0a) this.b).a;
                if (!x0aVar3.w) {
                    if (arrayList.isEmpty()) {
                        x0aVar3.C(true);
                        return;
                    } else if (x0aVar3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        x0aVar3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = pk7.u1(x0aVar3.e).A1(x0aVar3.b);
                        x0aVar3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj).channel));
                        }
                        x0aVar3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = x0aVar3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 8:
                e1a e1aVar = (e1a) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!e1aVar.w && e1aVar.P) {
                    zf4.b("[LivePlayer] rejoin failed: " + tL_error.text);
                    e1aVar.K();
                    return;
                }
                return;
            case 9:
                ArrayList arrayList2 = (ArrayList) this.c;
                e1a e1aVar2 = ((c1a) this.b).a;
                if (!e1aVar2.w) {
                    if (arrayList2.isEmpty()) {
                        e1aVar2.C(true);
                        return;
                    }
                    e1aVar2.C(false);
                    if (e1aVar2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        e1aVar2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = pk7.u1(e1aVar2.e).A1(e1aVar2.b);
                        e1aVar2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj2 = arrayList2.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj2).channel));
                        }
                        e1aVar2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = e1aVar2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 10:
                h4a h4aVar = (h4a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((en7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                bm.g3(new e4a(h4aVar, (byte) 0));
                return;
            case 11:
                f6a f6aVar = (f6a) this.b;
                String str = (String) this.c;
                f6aVar.J = str;
                if (f6aVar.r) {
                    f6aVar.f.g(str, true, false, f6aVar.s, f6aVar.w, f6aVar.y, f6aVar.x, -1, 1);
                }
                int i6 = znc.t0;
                ArrayList arrayList3 = new ArrayList(yx2.r(i6).f0);
                f6aVar.E = true;
                int i7 = f6aVar.G;
                f6aVar.G = i7 + 1;
                f6aVar.F = i7;
                f6aVar.f();
                Utilities.g.b(new n01(f6aVar, str, i7, arrayList3, i6, (byte) 8));
                return;
            case 12:
                ArrayList arrayList4 = (ArrayList) this.c;
                int i8 = ((m6a) this.b).m;
                try {
                    en7.a0(i8).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = en7.a0(i8).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i3 < arrayList4.size() && i3 != 100) {
                            k6a k6aVar = (k6a) arrayList4.get(i3);
                            executeFast2.requery();
                            executeFast2.bindString(1, k6aVar.a);
                            executeFast2.bindInteger(2, k6aVar.b);
                            executeFast2.step();
                            i3++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList4.size() > 100) {
                        SQLitePreparedStatement executeFast3 = en7.a0(i8).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList4.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((k6a) arrayList4.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    en7.a0(i8).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 13:
                b8a b8aVar = (b8a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList5 = b8aVar.L;
                if (!arrayList5.isEmpty() && (indexOf = arrayList5.indexOf(tL_sponsoredPeer)) >= 0 && (K = b8aVar.K()) < b8aVar.b()) {
                    arrayList5.remove(indexOf);
                    b8aVar.s(K + 1 + indexOf);
                    int size3 = b8aVar.k0.e.size();
                    int size4 = arrayList5.size();
                    if (b8aVar.H0) {
                        size3 = Math.min(3, size3);
                    }
                    if (size4 + size3 <= 0) {
                        b8aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ((b8a) this.b).S();
                j41.b0((om3) this.c).c(wi6.M0(2131754481, null)).j();
                return;
            case 15:
                q8a q8aVar = (q8a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                q8aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                q8aVar.getSendMessagesHelper().c0(message2.id);
                q8aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 16:
                ((SecretMediaViewer) this.b).L = false;
                ((rn8) this.c).a.t0(false, true);
                return;
            case 17:
                ((SecretMediaViewer) ((xq4) this.b).c).i((File) this.c);
                return;
            case 18:
                ((o9a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 19:
                jca jcaVar = (jca) this.b;
                jcaVar.u(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, jcaVar.M0));
                yba ybaVar = jcaVar.V1;
                if (ybaVar != null) {
                    ybaVar.run();
                    return;
                }
                return;
            case 20:
                oca ocaVar = (oca) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList6 = ocaVar.T1;
                ocaVar.l2 = false;
                ocaVar.k2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    pk7.u1(ocaVar.a).m4(messages_messages.users, false);
                    pk7.u1(ocaVar.a).f4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList7 = messages_messages.messages;
                    int size5 = arrayList7.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        TLRPC.Message message3 = arrayList7.get(i9);
                        i9++;
                        arrayList6.add(new fc7(ocaVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList6.size() < messages_messages.count) {
                        z = true;
                    }
                    ocaVar.j2 = z;
                    ocaVar.i2 = messages_messages.next_rate;
                } else {
                    ocaVar.j2 = false;
                    ocaVar.i2 = 0;
                }
                ocaVar.f2.O(true);
                return;
            case 21:
                oca ocaVar2 = (oca) this.b;
                ocaVar2.A2 = false;
                ocaVar2.S1.addAll((ArrayList) this.c);
                ocaVar2.f2.O(true);
                return;
            case 22:
                jea jeaVar = (jea) this.b;
                jeaVar.f = null;
                wea weaVar = jeaVar.h;
                weaVar.R = false;
                weaVar.P.c = ((String) this.c).toLowerCase();
                weaVar.e();
                return;
            case 23:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((pia) this.b).getMessagesController().Z3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            case 24:
                pia piaVar = (pia) this.b;
                fc7 fc7Var = (fc7) this.c;
                if (fc7Var != null && (message = fc7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        piaVar.getNotificationCenter().k(52, Long.valueOf(fc7.E0(fc7Var.k)), ho4.t(fc7Var));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                gia giaVar = ((eia) this.b).b;
                HashSet hashSet = giaVar.c;
                hashSet.remove((String) this.c);
                pia piaVar2 = giaVar.q;
                piaVar2.getNotificationCenter().k(113, Long.valueOf(giaVar.j));
                if (hashSet.isEmpty()) {
                    TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport = new TLMethod_messages_startHistoryImport();
                    tLMethod_messages_startHistoryImport.peer = giaVar.g;
                    tLMethod_messages_startHistoryImport.import_id = giaVar.k;
                    piaVar2.getConnectionsManager().sendRequest(tLMethod_messages_startHistoryImport, new fia(giaVar, tLMethod_messages_startHistoryImport));
                    return;
                }
                return;
            case 26:
                kia kiaVar = (kia) this.b;
                HashMap hashMap = kiaVar.a;
                hashMap.remove((String) this.c);
                kiaVar.o.getNotificationCenter().k(114, kiaVar.e);
                if (hashMap.isEmpty()) {
                    kiaVar.b();
                    return;
                }
                return;
            case 27:
                zia ziaVar = (zia) this.b;
                zv1 zv1Var = (zv1) this.c;
                if (zv1Var != null) {
                    zv1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ziaVar.dismiss();
                    return;
                }
                return;
            case 28:
                ((WindowManager) this.c).removeView(((zia) this.b).C);
                return;
            default:
                bm.g((String) this.c);
                j41.b0((bna) this.b).k(false).j();
                return;
        }
    }
}
