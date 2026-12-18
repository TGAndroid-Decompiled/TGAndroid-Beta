package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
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
import org.telegram.ui.Components.s;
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
        TLRPC.Document document;
        TLRPC.PhotoSize x;
        TLRPC.Photo photo;
        TLRPC.Document document2;
        TLRPC.Document document3;
        int i;
        int indexOf;
        int K;
        View view = null;
        r12 = false;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                by9 by9Var = (by9) this.b;
                mm0 mm0Var = (mm0) this.c;
                if (mm0Var != null) {
                    view = by9Var.e.J1(mm0Var);
                }
                if (view instanceof g2a) {
                    g2a g2aVar = (g2a) view;
                    g2aVar.A();
                    g2aVar.getEditText().setSelection(g2aVar.getEditText().length());
                    return;
                }
                return;
            case 1:
                nz9 nz9Var = (nz9) this.b;
                TLObject tLObject = (TLObject) this.c;
                boolean z2 = nz9Var.e;
                boolean z3 = nz9Var.d;
                mz9 mz9Var = nz9Var.s;
                if (!nz9Var.x) {
                    nz9Var.H = 0;
                    if (!nz9Var.c && !z3 && !z2) {
                        if ((tLObject instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject).photo) != null) {
                            nz9Var.y = true;
                            nz9Var.e();
                            mz9Var.c(photo);
                            return;
                        }
                    } else if ((tLObject instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject).document) != null) {
                        if (z2) {
                            int i5 = nz9Var.a;
                            if (document.id != 0 && document.access_hash != 0) {
                                nz9Var.y = true;
                                nz9Var.e();
                                if (!TextUtils.isEmpty(nz9Var.J) && ug7.b3(document) && (x = kj4.x(document.thumbs, 320, false, null, false)) != null) {
                                    kj4.H(i5).g0(nz9Var.J, x);
                                    File file = new File(nz9Var.J);
                                    kj4.H(i5);
                                    cm.F(file, kj4.L(x, null, true, true));
                                }
                                mz9Var.e(document);
                                return;
                            }
                            nz9Var.y = true;
                            nz9Var.e();
                            mz9Var.a();
                            return;
                        } else if (z3) {
                            nz9Var.y = true;
                            nz9Var.e();
                            mz9Var.f(document);
                            return;
                        } else {
                            nz9Var.y = true;
                            nz9Var.e();
                            mz9Var.d(document);
                            return;
                        }
                    }
                    nz9Var.y = true;
                    nz9Var.e();
                    mz9Var.a();
                    return;
                }
                return;
            case 2:
                nz9 nz9Var2 = (nz9) this.b;
                String str = (String) this.c;
                if (!nz9Var2.x && !nz9Var2.y) {
                    nz9Var2.a(str);
                    return;
                }
                return;
            case 3:
                w1a m = ((t1a) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m != null) {
                    yv9 yv9Var = m.a;
                    yv9Var.P();
                    yv9Var.setSelection(yv9Var.length());
                    return;
                }
                return;
            case 4:
                t2a t2aVar = (t2a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    if (tLObject2 instanceof TL_account.TL_savedRingtonesNotModified) {
                        t2aVar.f(true);
                    } else if (tLObject2 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject2;
                        ArrayList<TLRPC.Document> arrayList = tL_savedRingtones.ringtones;
                        ArrayList arrayList2 = t2aVar.e;
                        if (!t2aVar.f) {
                            t2aVar.f(false);
                            t2aVar.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList2.get(i6);
                            i6++;
                            s2a s2aVar = (s2a) obj;
                            if (s2aVar.b != null && (document2 = s2aVar.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), s2aVar.b);
                            }
                        }
                        arrayList2.clear();
                        SharedPreferences d = t2aVar.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList.size());
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            TLRPC.Document document4 = arrayList.get(i7);
                            String str2 = (String) hashMap.get(Long.valueOf(document4.id));
                            SerializedData serializedData = new SerializedData(document4.getObjectSize());
                            document4.serializeToStream(serializedData);
                            edit.putString("tone_document" + i7, Utilities.f(serializedData.toByteArray()));
                            if (str2 != null) {
                                edit.putString("tone_local_path" + i7, str2);
                            }
                            ?? obj2 = new Object();
                            obj2.a = document4;
                            obj2.b = str2;
                            int i8 = t2aVar.d;
                            t2aVar.d = i8 + 1;
                            obj2.c = i8;
                            arrayList2.add(obj2);
                        }
                        edit.apply();
                        v18.f(t2aVar.c).k(313, new Object[0]);
                        SharedPreferences.Editor edit2 = t2aVar.d().edit();
                        long j = tL_savedRingtones.hash;
                        t2a.g = j;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j);
                        long currentTimeMillis = System.currentTimeMillis();
                        t2a.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    t2aVar.b();
                    return;
                }
                return;
            case 5:
                t2a t2aVar2 = (t2a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                    s2a s2aVar2 = (s2a) arrayList3.get(i9);
                    if (s2aVar2 != null && ((TextUtils.isEmpty(s2aVar2.b) || !new File(s2aVar2.b).exists()) && (document3 = s2aVar2.a) != null)) {
                        kj4.H(t2aVar2.c);
                        File K2 = kj4.K(document3);
                        if (K2 == null || !K2.exists()) {
                            cm.f3(new ay9(t2aVar2, document3, (byte) 6));
                        }
                    }
                }
                return;
            case 6:
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                kj4.H(((t2a) this.b).c).Z(document5, document5, 0, 0);
                return;
            case 7:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i10 = ((v2a) this.b).a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    v18.e().k(298, 4, on6.a0("TooLongError", null, 2131743562, new Object[0]), on6.a0("ErrorRingtoneDurationTooLong", null, 2131751063, Integer.valueOf(ep7.s1(i10).q4.c1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    v18.e().k(298, 4, on6.a0("TooLargeError", null, 2131743563, new Object[0]), on6.a0("ErrorRingtoneSizeTooBig", null, 2131751061, Integer.valueOf(ep7.s1(i10).q4.b1.f() / 1024)));
                    return;
                } else {
                    v18.e().k(298, 4, on6.a0("InvalidFormatError", null, 2131748866, new Object[0]), on6.M0(2131751062, null));
                    return;
                }
            case 8:
                o3a o3aVar = (o3a) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                o3aVar.f();
                q3a q3aVar = o3aVar.w;
                if (q3aVar != null) {
                    long r = q3aVar.r();
                    g4a g4aVar = o3aVar.v;
                    if (g4aVar != null && r != Long.MAX_VALUE) {
                        g4aVar.A = Math.max(0L, r) * 1000;
                        Handler handler = g4aVar.E;
                        if (handler != null) {
                            handler.removeCallbacks(g4aVar.d1);
                        }
                    }
                }
                o3aVar.m(o3aVar.N());
                q3a q3aVar2 = o3aVar.w;
                if (q3aVar2 != null) {
                    q3aVar2.w();
                    o3aVar.w = null;
                }
                if (o3aVar.z0 > 0) {
                    o3aVar.j.b("release waits for camera open results: pending=" + o3aVar.z0);
                    o3aVar.A0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 9:
                ((o3a) this.b).b0((k5a) this.c);
                return;
            case 10:
                g4a g4aVar2 = (g4a) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                g4aVar2.getClass();
                try {
                    try {
                        g4aVar2.m();
                        g4aVar2.W0 = true;
                    } catch (RuntimeException e) {
                        g4aVar2.c1 = e;
                        g4aVar2.s();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 11:
                be1 be1Var = (be1) this.b;
                d6a d6aVar = (d6a) this.c;
                w4a w4aVar = be1Var.a;
                if (d6aVar.getWidth() <= 0) {
                    w4aVar.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new w0a(be1Var, (byte) 5)).start();
                    return;
                }
                float width = d6aVar.getWidth() / w4aVar.getWidth();
                ValueAnimator valueAnimator = be1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                be1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                be1Var.x.addUpdateListener(new vm(be1Var, w4aVar.getScaleX(), width, ((d6aVar.getWidth() / 2.0f) + d6aVar.getX()) - ((w4aVar.getWidth() / 2.0f) + w4aVar.getX()), ((d6aVar.getHeight() / 2.0f) + d6aVar.getY()) - ((w4aVar.getHeight() / 2.0f) + w4aVar.getY()), (byte) 4));
                be1Var.x.addListener(new sf8((Object) be1Var, (Object) d6aVar, (byte) 14));
                be1Var.x.setDuration(320L);
                be1Var.x.setInterpolator(i83.h);
                be1Var.w = d6aVar;
                be1Var.x.start();
                return;
            case 12:
                k5a k5aVar = (k5a) this.c;
                r5a r5aVar = (r5a) ((pf9) this.b).b;
                r5aVar.Z++;
                r5aVar.D = true;
                r5aVar.o.b("camera switch started: target=" + k5aVar);
                s sVar = (s) r5aVar.d.a;
                sVar.x0 = sVar.x0 + 1;
                ValueAnimator valueAnimator2 = sVar.j0;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                    sVar.j0.cancel();
                    sVar.j0 = null;
                }
                sVar.s0 = true;
                sVar.t0 = false;
                sVar.u0 = false;
                sVar.v0 = false;
                sVar.w0 = SystemClock.elapsedRealtime();
                int i11 = sVar.x0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                sVar.j0 = ofFloat;
                ofFloat.setDuration(580L);
                sVar.j0.addListener(new fo(sVar, i11, (byte) 4));
                sVar.j0.start();
                pj4.b("RoundVideo camera flip started: facing=" + k5aVar + ", minimumDurationMs=580");
                sVar.X();
                r5aVar.u();
                return;
            case 13:
                q6a q6aVar = (q6a) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!q6aVar.w && q6aVar.S == nativeInstance) {
                    pj4.b("[LivePlayer] broadcast asks to rejoin");
                    q6aVar.c0 = true;
                    q6aVar.S.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 14:
                q6a q6aVar2 = (q6a) this.b;
                q6aVar2.d0 = (String) this.c;
                q6aVar2.N();
                return;
            case 15:
                ArrayList arrayList4 = (ArrayList) this.c;
                q6a q6aVar3 = ((p6a) this.b).a;
                if (!q6aVar3.w) {
                    if (arrayList4.isEmpty()) {
                        q6aVar3.C(true);
                        return;
                    } else if (q6aVar3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        q6aVar3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = ep7.s1(q6aVar3.e).y1(q6aVar3.b);
                        q6aVar3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size2 = arrayList4.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                        }
                        q6aVar3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = q6aVar3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                x6a x6aVar = (x6a) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!x6aVar.w && x6aVar.S) {
                    pj4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                    x6aVar.K();
                    return;
                }
                return;
            case 17:
                ArrayList arrayList5 = (ArrayList) this.c;
                x6a x6aVar2 = ((v6a) this.b).a;
                if (!x6aVar2.w) {
                    if (arrayList5.isEmpty()) {
                        x6aVar2.C(true);
                        return;
                    }
                    x6aVar2.C(false);
                    if (x6aVar2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        x6aVar2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = ep7.s1(x6aVar2.e).y1(x6aVar2.b);
                        x6aVar2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size3 = arrayList5.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList5.get(i3);
                            i3++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj4).channel));
                        }
                        x6aVar2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = x6aVar2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 18:
                caa caaVar = (caa) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((sr7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                cm.f3(new z9a(caaVar, (byte) 0));
                return;
            case 19:
                bca bcaVar = (bca) this.b;
                String str3 = (String) this.c;
                bcaVar.M = str3;
                if (bcaVar.r) {
                    bcaVar.f.g(str3, true, false, bcaVar.s, bcaVar.w, bcaVar.y, bcaVar.x, -1, 1);
                }
                int i12 = ztc.w0;
                ArrayList arrayList6 = new ArrayList(gz2.r(i12).i0);
                bcaVar.H = true;
                int i13 = bcaVar.J;
                bcaVar.J = i13 + 1;
                bcaVar.I = i13;
                bcaVar.f();
                Utilities.g.b(new g11(bcaVar, str3, i13, arrayList6, i12, (byte) 8));
                return;
            case 20:
                ArrayList arrayList7 = (ArrayList) this.c;
                int i14 = ((ica) this.b).m;
                try {
                    sr7.a0(i14).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = sr7.a0(i14).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList7.size() && i2 != 100) {
                            gca gcaVar = (gca) arrayList7.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, gcaVar.a);
                            executeFast2.bindInteger(2, gcaVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList7.size() > 100) {
                        SQLitePreparedStatement executeFast3 = sr7.a0(i14).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList7.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((gca) arrayList7.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    sr7.a0(i14).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
            case 21:
                wda wdaVar = (wda) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList8 = wdaVar.O;
                if (!arrayList8.isEmpty() && (indexOf = arrayList8.indexOf(tL_sponsoredPeer)) >= 0 && (K = wdaVar.K()) < wdaVar.b()) {
                    arrayList8.remove(indexOf);
                    wdaVar.s(K + 1 + indexOf);
                    int size4 = wdaVar.n0.e.size();
                    int size5 = arrayList8.size();
                    if (wdaVar.K0) {
                        size4 = Math.min(3, size4);
                    }
                    if (size5 + size4 <= 0) {
                        wdaVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ((wda) this.b).S();
                d51.b0((bp3) this.c).c(on6.M0(2131754481, null)).j();
                return;
            case 23:
                lea leaVar = (lea) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                message.send_state = 2;
                leaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                leaVar.getSendMessagesHelper().c0(message.id);
                leaVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 24:
                ((SecretMediaViewer) this.b).O = false;
                ((qs8) this.c).a.u0(false, true);
                return;
            case 25:
                ((SecretMediaViewer) ((bb4) this.b).c).i((File) this.c);
                return;
            case 26:
                ((kfa) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 27:
                iia iiaVar = (iia) this.b;
                iiaVar.u(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, iiaVar.P0));
                yha yhaVar = iiaVar.Y1;
                if (yhaVar != null) {
                    yhaVar.run();
                    return;
                }
                return;
            case 28:
                mia miaVar = (mia) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList9 = miaVar.W1;
                miaVar.o2 = false;
                miaVar.n2 = false;
                if (tLObject3 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                    ep7.s1(miaVar.a).k4(messages_messages.users, false);
                    ep7.s1(miaVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList10 = messages_messages.messages;
                    int size6 = arrayList10.size();
                    int i15 = 0;
                    while (i15 < size6) {
                        TLRPC.Message message2 = arrayList10.get(i15);
                        i15++;
                        arrayList9.add(new ug7(miaVar.a, message2, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList9.size() < messages_messages.count) {
                        z = true;
                    }
                    miaVar.m2 = z;
                    miaVar.l2 = messages_messages.next_rate;
                } else {
                    miaVar.m2 = false;
                    miaVar.l2 = 0;
                }
                miaVar.i2.O(true);
                return;
            default:
                mia miaVar2 = (mia) this.b;
                miaVar2.D2 = false;
                miaVar2.V1.addAll((ArrayList) this.c);
                miaVar2.i2.O(true);
                return;
        }
    }
}
