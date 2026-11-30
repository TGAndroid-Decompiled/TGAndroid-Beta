package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;
public final class fp9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public fp9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLRPC.Document document;
        TLRPC.Document document2;
        int i;
        int indexOf;
        int K;
        TLRPC.Message message;
        r14 = false;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                qp9 m = ((np9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m != null) {
                    tj9 tj9Var = m.a;
                    tj9Var.O();
                    tj9Var.setSelection(tj9Var.length());
                    return;
                }
                return;
            case 1:
                nq9 nq9Var = (nq9) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    if (tLObject instanceof TL_account.TL_savedRingtonesNotModified) {
                        nq9Var.f(true);
                    } else if (tLObject instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject;
                        ArrayList<TLRPC.Document> arrayList = tL_savedRingtones.ringtones;
                        ArrayList arrayList2 = nq9Var.e;
                        if (!nq9Var.f) {
                            nq9Var.f(false);
                            nq9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList2.get(i5);
                            i5++;
                            mq9 mq9Var = (mq9) obj;
                            if (mq9Var.b != null && (document = mq9Var.a) != null) {
                                hashMap.put(Long.valueOf(document.id), mq9Var.b);
                            }
                        }
                        arrayList2.clear();
                        SharedPreferences d = nq9Var.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList.size());
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            TLRPC.Document document3 = arrayList.get(i6);
                            String str = (String) hashMap.get(Long.valueOf(document3.id));
                            SerializedData serializedData = new SerializedData(document3.getObjectSize());
                            document3.serializeToStream(serializedData);
                            edit.putString("tone_document" + i6, Utilities.f(serializedData.toByteArray()));
                            if (str != null) {
                                edit.putString("tone_local_path" + i6, str);
                            }
                            ?? obj2 = new Object();
                            obj2.a = document3;
                            obj2.b = str;
                            int i7 = nq9Var.d;
                            nq9Var.d = i7 + 1;
                            obj2.c = i7;
                            arrayList2.add(obj2);
                        }
                        edit.apply();
                        lq7.f(nq9Var.c).k(311, new Object[0]);
                        SharedPreferences.Editor edit2 = nq9Var.d().edit();
                        long j = tL_savedRingtones.hash;
                        nq9.g = j;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j);
                        long currentTimeMillis = System.currentTimeMillis();
                        nq9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    nq9Var.b();
                    return;
                }
                return;
            case 2:
                nq9 nq9Var2 = (nq9) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    mq9 mq9Var2 = (mq9) arrayList3.get(i8);
                    if (mq9Var2 != null && ((TextUtils.isEmpty(mq9Var2.b) || !new File(mq9Var2.b).exists()) && (document2 = mq9Var2.a) != null)) {
                        zc4.H(nq9Var2.c);
                        File J = zc4.J(document2);
                        if (J == null || !J.exists()) {
                            hl.d3(new fp9(nq9Var2, document2, (byte) 3));
                        }
                    }
                }
                return;
            case 3:
                TLRPC.Document document4 = (TLRPC.Document) this.c;
                zc4.H(((nq9) this.b).c).Y(document4, document4, 0, 0);
                return;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = ((pq9) this.b).a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    lq7.e().k(296, 4, xd6.a0("TooLongError", null, 2131743687, new Object[0]), xd6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(ef7.s1(i9).l4.b1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    lq7.e().k(296, 4, xd6.a0("TooLargeError", null, 2131743688, new Object[0]), xd6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(ef7.s1(i9).l4.a1.f() / 1024)));
                    return;
                } else {
                    lq7.e().k(296, 4, xd6.a0("InvalidFormatError", null, 2131748927, new Object[0]), xd6.M0(2131751060, null));
                    return;
                }
            case 5:
                ((gr9) this.b).Y((ts9) this.c);
                return;
            case 6:
                gr9 gr9Var = (gr9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                gr9Var.f();
                jr9 jr9Var = gr9Var.w;
                if (jr9Var != null) {
                    long p = jr9Var.p();
                    pr9 pr9Var = gr9Var.v;
                    if (pr9Var != null && p != Long.MAX_VALUE) {
                        pr9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = pr9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(pr9Var.y0);
                        }
                    }
                }
                gr9Var.j();
                jr9 jr9Var2 = gr9Var.w;
                if (jr9Var2 != null) {
                    jr9Var2.u();
                    gr9Var.w = null;
                }
                if (gr9Var.w0 > 0) {
                    gr9Var.j.b("release waits for camera open results: pending=" + gr9Var.w0);
                    gr9Var.x0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 7:
                pr9 pr9Var2 = (pr9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                pr9Var2.getClass();
                try {
                    try {
                        pr9Var2.f();
                        pr9Var2.r0 = true;
                    } finally {
                        countDownLatch.countDown();
                    }
                } catch (RuntimeException e) {
                    pr9Var2.x0 = e;
                    pr9Var2.i();
                }
                return;
            case 8:
                zb1 zb1Var = (zb1) this.b;
                gt9 gt9Var = (gt9) this.c;
                fs9 fs9Var = zb1Var.a;
                if (gt9Var.getWidth() <= 0) {
                    fs9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new j99(zb1Var, (byte) 17)).start();
                    return;
                }
                float width = gt9Var.getWidth() / fs9Var.getWidth();
                ValueAnimator valueAnimator = zb1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                zb1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                zb1Var.x.addUpdateListener(new am(zb1Var, fs9Var.getScaleX(), width, ((gt9Var.getWidth() / 2.0f) + gt9Var.getX()) - ((fs9Var.getWidth() / 2.0f) + fs9Var.getX()), ((gt9Var.getHeight() / 2.0f) + gt9Var.getY()) - ((fs9Var.getHeight() / 2.0f) + fs9Var.getY()), (byte) 4));
                zb1Var.x.addListener(new fh8((Object) zb1Var, (Object) gt9Var, (byte) 12));
                zb1Var.x.setDuration(320L);
                zb1Var.x.setInterpolator(v43.h);
                zb1Var.w = gt9Var;
                zb1Var.x.start();
                return;
            case 9:
                ts9 ts9Var = (ts9) this.c;
                at9 at9Var = (at9) ((du8) this.b).b;
                at9Var.S++;
                at9Var.z = true;
                at9Var.m.b("camera switch started: target=" + ts9Var);
                r rVar = (r) at9Var.d.b;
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
                ws5 ws5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    ws5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    ws5Var.animate().cancel();
                    ws5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i10 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(v43.h);
                rVar.e0.addUpdateListener(new dx0(rVar, i10, (byte) 2));
                rVar.e0.addListener(new dn(rVar, i10, (byte) 5));
                rVar.e0.start();
                ed4.b("RoundVideo camera flip started: facing=" + ts9Var + ", minimumDurationMs=580");
                rVar.z();
                at9Var.o();
                return;
            case 10:
                ut9 ut9Var = (ut9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!ut9Var.w && ut9Var.P == nativeInstance) {
                    ed4.b("[LivePlayer] broadcast asks to rejoin");
                    ut9Var.Z = true;
                    ut9Var.P.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 11:
                ut9 ut9Var2 = (ut9) this.b;
                ut9Var2.a0 = (String) this.c;
                ut9Var2.N();
                return;
            case 12:
                ArrayList arrayList4 = (ArrayList) this.c;
                ut9 ut9Var3 = ((tt9) this.b).a;
                if (!ut9Var3.w) {
                    if (arrayList4.isEmpty()) {
                        ut9Var3.C(true);
                        return;
                    } else if (ut9Var3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        ut9Var3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = ef7.s1(ut9Var3.e).y1(ut9Var3.b);
                        ut9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size2 = arrayList4.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                        }
                        ut9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = ut9Var3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                bu9 bu9Var = (bu9) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!bu9Var.w && bu9Var.P) {
                    ed4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                    bu9Var.K();
                    return;
                }
                return;
            case 14:
                ArrayList arrayList5 = (ArrayList) this.c;
                bu9 bu9Var2 = ((zt9) this.b).a;
                if (!bu9Var2.w) {
                    if (arrayList5.isEmpty()) {
                        bu9Var2.C(true);
                        return;
                    }
                    bu9Var2.C(false);
                    if (bu9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        bu9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = ef7.s1(bu9Var2.e).y1(bu9Var2.b);
                        bu9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size3 = arrayList5.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList5.get(i3);
                            i3++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj4).channel));
                        }
                        bu9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = bu9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ex9 ex9Var = (ex9) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((uh7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
                hl.d3(new cx9(ex9Var, (byte) 0));
                return;
            case 16:
                cz9 cz9Var = (cz9) this.b;
                String str2 = (String) this.c;
                cz9Var.J = str2;
                if (cz9Var.r) {
                    cz9Var.f.g(str2, true, false, cz9Var.s, cz9Var.w, cz9Var.y, cz9Var.x, -1, 1);
                }
                int i11 = wec.t0;
                ArrayList arrayList6 = new ArrayList(wv2.r(i11).f0);
                cz9Var.E = true;
                int i12 = cz9Var.G;
                cz9Var.G = i12 + 1;
                cz9Var.F = i12;
                cz9Var.f();
                Utilities.g.c(new iz0(cz9Var, str2, i12, arrayList6, i11, (byte) 8));
                return;
            case 17:
                ArrayList arrayList7 = (ArrayList) this.c;
                int i13 = ((jz9) this.b).m;
                try {
                    uh7.a0(i13).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = uh7.a0(i13).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList7.size() && i2 != 100) {
                            hz9 hz9Var = (hz9) arrayList7.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, hz9Var.a);
                            executeFast2.bindInteger(2, hz9Var.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList7.size() > 100) {
                        SQLitePreparedStatement executeFast3 = uh7.a0(i13).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList7.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((hz9) arrayList7.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    uh7.a0(i13).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                    return;
                }
            case 18:
                z0a z0aVar = (z0a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList8 = z0aVar.L;
                if (!arrayList8.isEmpty() && (indexOf = arrayList8.indexOf(tL_sponsoredPeer)) >= 0 && (K = z0aVar.K()) < z0aVar.b()) {
                    arrayList8.remove(indexOf);
                    z0aVar.s(K + 1 + indexOf);
                    int size4 = z0aVar.k0.e.size();
                    int size5 = arrayList8.size();
                    if (z0aVar.H0) {
                        size4 = Math.min(3, size4);
                    }
                    if (size5 + size4 <= 0) {
                        z0aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((z0a) this.b).S();
                e31.b0((gk3) this.c).c(xd6.M0(2131754481, null)).j();
                return;
            case 20:
                o1a o1aVar = (o1a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                o1aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                o1aVar.getSendMessagesHelper().c0(message2.id);
                o1aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 21:
                ((SecretMediaViewer) this.b).L = false;
                ((ng8) this.c).a.v0(false, true);
                return;
            case 22:
                ((SecretMediaViewer) ((wn4) this.b).c).i((File) this.c);
                return;
            case 23:
                ((k2a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 24:
                f5a f5aVar = (f5a) this.b;
                f5aVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, f5aVar.M0));
                u4a u4aVar = f5aVar.V1;
                if (u4aVar != null) {
                    u4aVar.run();
                    return;
                }
                return;
            case 25:
                j5a j5aVar = (j5a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = j5aVar.X1;
                j5aVar.p2 = false;
                j5aVar.o2 = false;
                if (tLObject2 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    ef7.s1(j5aVar.a).j4(messages_messages.users, false);
                    ef7.s1(j5aVar.a).c4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList10 = messages_messages.messages;
                    int size6 = arrayList10.size();
                    int i14 = 0;
                    while (i14 < size6) {
                        TLRPC.Message message3 = arrayList10.get(i14);
                        i14++;
                        arrayList9.add(new a77(j5aVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList9.size() < messages_messages.count) {
                        z = true;
                    }
                    j5aVar.n2 = z;
                    j5aVar.m2 = messages_messages.next_rate;
                } else {
                    j5aVar.n2 = false;
                    j5aVar.m2 = 0;
                }
                j5aVar.j2.O(true);
                return;
            case 26:
                j5a j5aVar2 = (j5a) this.b;
                j5aVar2.E2 = false;
                j5aVar2.W1.addAll((ArrayList) this.c);
                j5aVar2.j2.O(true);
                return;
            case 27:
                e7a e7aVar = (e7a) this.b;
                e7aVar.f = null;
                r7a r7aVar = e7aVar.h;
                r7aVar.R = false;
                r7aVar.P.c = ((String) this.c).toLowerCase();
                r7aVar.e();
                return;
            case 28:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((kba) this.b).getMessagesController().W3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            default:
                kba kbaVar = (kba) this.b;
                a77 a77Var = (a77) this.c;
                if (a77Var != null && (message = a77Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        kbaVar.getNotificationCenter().k(50, Long.valueOf(a77.B0(a77Var.k)), se4.u(a77Var));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
