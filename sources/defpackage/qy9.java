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
public final class qy9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public qy9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLRPC.Document document;
        TLRPC.PhotoSize y;
        TLRPC.Photo photo;
        TLRPC.Document document2;
        TLRPC.Document document3;
        int i;
        int indexOf;
        int K;
        View view = null;
        r11 = false;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ry9 ry9Var = (ry9) this.b;
                mn0 mn0Var = (mn0) this.c;
                if (mn0Var != null) {
                    view = ry9Var.e.L1(mn0Var);
                }
                if (view instanceof v2a) {
                    v2a v2aVar = (v2a) view;
                    v2aVar.A();
                    v2aVar.getEditText().setSelection(v2aVar.getEditText().length());
                    return;
                }
                return;
            case 1:
                d0a d0aVar = (d0a) this.b;
                TLObject tLObject = (TLObject) this.c;
                boolean z2 = d0aVar.e;
                boolean z3 = d0aVar.d;
                c0a c0aVar = d0aVar.s;
                if (!d0aVar.x) {
                    d0aVar.H = 0;
                    if (!d0aVar.c && !z3 && !z2) {
                        if ((tLObject instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject).photo) != null) {
                            d0aVar.y = true;
                            d0aVar.e();
                            c0aVar.c(photo);
                            return;
                        }
                    } else if ((tLObject instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject).document) != null) {
                        if (z2) {
                            int i5 = d0aVar.a;
                            if (document.id != 0 && document.access_hash != 0) {
                                d0aVar.y = true;
                                d0aVar.e();
                                if (!TextUtils.isEmpty(d0aVar.J) && qh7.i3(document) && (y = mk4.y(document.thumbs, 320, false, null, false)) != null) {
                                    mk4.I(i5).h0(d0aVar.J, y);
                                    File file = new File(d0aVar.J);
                                    mk4.I(i5);
                                    cn.F(file, mk4.M(y, null, true, true));
                                }
                                c0aVar.e(document);
                                return;
                            }
                            d0aVar.y = true;
                            d0aVar.e();
                            c0aVar.a();
                            return;
                        } else if (z3) {
                            d0aVar.y = true;
                            d0aVar.e();
                            c0aVar.f(document);
                            return;
                        } else {
                            d0aVar.y = true;
                            d0aVar.e();
                            c0aVar.d(document);
                            return;
                        }
                    }
                    d0aVar.y = true;
                    d0aVar.e();
                    c0aVar.a();
                    return;
                }
                return;
            case 2:
                d0a d0aVar2 = (d0a) this.b;
                String str = (String) this.c;
                if (!d0aVar2.x && !d0aVar2.y) {
                    d0aVar2.a(str);
                    return;
                }
                return;
            case 3:
                l2a m = ((i2a) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m != null) {
                    pw9 pw9Var = m.a;
                    pw9Var.P();
                    pw9Var.setSelection(pw9Var.length());
                    return;
                }
                return;
            case 4:
                i3a i3aVar = (i3a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    if (tLObject2 instanceof TL_account.TL_savedRingtonesNotModified) {
                        i3aVar.f(true);
                    } else if (tLObject2 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject2;
                        ArrayList<TLRPC.Document> arrayList = tL_savedRingtones.ringtones;
                        ArrayList arrayList2 = i3aVar.e;
                        if (!i3aVar.f) {
                            i3aVar.f(false);
                            i3aVar.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList2.get(i6);
                            i6++;
                            h3a h3aVar = (h3a) obj;
                            if (h3aVar.b != null && (document2 = h3aVar.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), h3aVar.b);
                            }
                        }
                        arrayList2.clear();
                        SharedPreferences d = i3aVar.d();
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
                            int i8 = i3aVar.d;
                            i3aVar.d = i8 + 1;
                            obj2.c = i8;
                            arrayList2.add(obj2);
                        }
                        edit.apply();
                        v28.f(i3aVar.c).k(317, new Object[0]);
                        SharedPreferences.Editor edit2 = i3aVar.d().edit();
                        long j = tL_savedRingtones.hash;
                        i3a.g = j;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j);
                        long currentTimeMillis = System.currentTimeMillis();
                        i3a.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    i3aVar.b();
                    return;
                }
                return;
            case 5:
                i3a i3aVar2 = (i3a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                    h3a h3aVar2 = (h3a) arrayList3.get(i9);
                    if (h3aVar2 != null && ((TextUtils.isEmpty(h3aVar2.b) || !new File(h3aVar2.b).exists()) && (document3 = h3aVar2.a) != null)) {
                        mk4.I(i3aVar2.c);
                        File L = mk4.L(document3);
                        if (L == null || !L.exists()) {
                            cn.g3(new qy9(i3aVar2, document3, (byte) 6));
                        }
                    }
                }
                return;
            case 6:
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                mk4.I(((i3a) this.b).c).a0(document5, document5, 0, 0);
                return;
            case 7:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i10 = ((j3a) this.b).a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    v28.e().k(302, 4, uo6.a0("TooLongError", null, 2131743489, new Object[0]), uo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(cq7.w1(i10).r4.h1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    v28.e().k(302, 4, uo6.a0("TooLargeError", null, 2131743490, new Object[0]), uo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(cq7.w1(i10).r4.g1.f() / 1024)));
                    return;
                } else {
                    v28.e().k(302, 4, uo6.a0("InvalidFormatError", null, 2131748823, new Object[0]), uo6.M0(2131751026, null));
                    return;
                }
            case 8:
                c4a c4aVar = (c4a) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                c4aVar.f();
                e4a e4aVar = c4aVar.w;
                if (e4aVar != null) {
                    long r = e4aVar.r();
                    u4a u4aVar = c4aVar.v;
                    if (u4aVar != null && r != Long.MAX_VALUE) {
                        u4aVar.A = Math.max(0L, r) * 1000;
                        Handler handler = u4aVar.E;
                        if (handler != null) {
                            handler.removeCallbacks(u4aVar.d1);
                        }
                    }
                }
                c4aVar.m(c4aVar.P());
                e4a e4aVar2 = c4aVar.w;
                if (e4aVar2 != null) {
                    e4aVar2.w();
                    c4aVar.w = null;
                }
                if (c4aVar.A0 > 0) {
                    c4aVar.j.b("release waits for camera open results: pending=" + c4aVar.A0);
                    c4aVar.B0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 9:
                ((c4a) this.b).d0((y5a) this.c);
                return;
            case 10:
                u4a u4aVar2 = (u4a) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                u4aVar2.getClass();
                try {
                    try {
                        u4aVar2.p();
                        u4aVar2.W0 = true;
                    } catch (RuntimeException e) {
                        u4aVar2.c1 = e;
                        u4aVar2.v();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 11:
                ze1 ze1Var = (ze1) this.b;
                r6a r6aVar = (r6a) this.c;
                k5a k5aVar = ze1Var.a;
                if (r6aVar.getWidth() <= 0) {
                    k5aVar.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new ov9(ze1Var, (byte) 12)).start();
                    return;
                }
                float width = r6aVar.getWidth() / k5aVar.getWidth();
                ValueAnimator valueAnimator = ze1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ze1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                ze1Var.x.addUpdateListener(new vn(ze1Var, k5aVar.getScaleX(), width, ((r6aVar.getWidth() / 2.0f) + r6aVar.getX()) - ((k5aVar.getWidth() / 2.0f) + k5aVar.getX()), ((r6aVar.getHeight() / 2.0f) + r6aVar.getY()) - ((k5aVar.getHeight() / 2.0f) + k5aVar.getY()), (byte) 4));
                ze1Var.x.addListener(new fg8((Object) ze1Var, (Object) r6aVar, (byte) 14));
                ze1Var.x.setDuration(320L);
                ze1Var.x.setInterpolator(k93.h);
                ze1Var.w = r6aVar;
                ze1Var.x.start();
                return;
            case 12:
                y5a y5aVar = (y5a) this.c;
                f6a f6aVar = (f6a) ((ap8) this.b).b;
                f6aVar.Z++;
                f6aVar.D = true;
                f6aVar.o.b("camera switch started: target=" + y5aVar);
                s sVar = (s) f6aVar.d.b;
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
                sVar.j0.addListener(new fp(sVar, i11, (byte) 4));
                sVar.j0.start();
                rk4.b("RoundVideo camera flip started: facing=" + y5aVar + ", minimumDurationMs=580");
                sVar.a0();
                f6aVar.v();
                return;
            case 13:
                e7a e7aVar = (e7a) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!e7aVar.w && e7aVar.S == nativeInstance) {
                    rk4.b("[LivePlayer] broadcast asks to rejoin");
                    e7aVar.c0 = true;
                    e7aVar.S.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 14:
                e7a e7aVar2 = (e7a) this.b;
                e7aVar2.d0 = (String) this.c;
                e7aVar2.N();
                return;
            case 15:
                ArrayList arrayList4 = (ArrayList) this.c;
                e7a e7aVar3 = ((d7a) this.b).a;
                if (!e7aVar3.w) {
                    if (arrayList4.isEmpty()) {
                        e7aVar3.C(true);
                        return;
                    } else if (e7aVar3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        e7aVar3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = cq7.w1(e7aVar3.e).C1(e7aVar3.b);
                        e7aVar3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size2 = arrayList4.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                        }
                        e7aVar3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = e7aVar3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                l7a l7aVar = (l7a) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!l7aVar.w && l7aVar.S) {
                    rk4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                    l7aVar.K();
                    return;
                }
                return;
            case 17:
                ArrayList arrayList5 = (ArrayList) this.c;
                l7a l7aVar2 = ((j7a) this.b).a;
                if (!l7aVar2.w) {
                    if (arrayList5.isEmpty()) {
                        l7aVar2.C(true);
                        return;
                    }
                    l7aVar2.C(false);
                    if (l7aVar2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        l7aVar2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = cq7.w1(l7aVar2.e).C1(l7aVar2.b);
                        l7aVar2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size3 = arrayList5.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList5.get(i3);
                            i3++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj4).channel));
                        }
                        l7aVar2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = l7aVar2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 18:
                qaa qaaVar = (qaa) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((qs7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
                cn.g3(new oaa(qaaVar, (byte) 0));
                return;
            case 19:
                ez2 ez2Var = (ez2) this.b;
                String str3 = (String) this.c;
                ez2Var.M = str3;
                if (ez2Var.r) {
                    ez2Var.f.g(str3, true, false, ez2Var.s, ez2Var.w, ez2Var.y, ez2Var.x, -1, 1);
                }
                int i12 = yuc.w0;
                ArrayList arrayList6 = new ArrayList(h03.r(i12).i0);
                ez2Var.H = true;
                int i13 = ez2Var.J;
                ez2Var.J = i13 + 1;
                ez2Var.I = i13;
                ez2Var.f();
                Utilities.g.b(new e21(ez2Var, str3, i13, arrayList6, i12, (byte) 8));
                return;
            case 20:
                ArrayList arrayList7 = (ArrayList) this.c;
                int i14 = ((wca) this.b).m;
                try {
                    qs7.a0(i14).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = qs7.a0(i14).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList7.size() && i2 != 100) {
                            uca ucaVar = (uca) arrayList7.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, ucaVar.a);
                            executeFast2.bindInteger(2, ucaVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList7.size() > 100) {
                        SQLitePreparedStatement executeFast3 = qs7.a0(i14).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList7.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((uca) arrayList7.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    qs7.a0(i14).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
            case 21:
                lea leaVar = (lea) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList8 = leaVar.O;
                if (!arrayList8.isEmpty() && (indexOf = arrayList8.indexOf(tL_sponsoredPeer)) >= 0 && (K = leaVar.K()) < leaVar.b()) {
                    arrayList8.remove(indexOf);
                    leaVar.s(K + 1 + indexOf);
                    int size4 = leaVar.n0.e.size();
                    int size5 = arrayList8.size();
                    if (leaVar.K0) {
                        size4 = Math.min(3, size4);
                    }
                    if (size5 + size4 <= 0) {
                        leaVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ((lea) this.b).S();
                b61.b0((eq3) this.c).c(uo6.M0(2131754481, null)).j();
                return;
            case 23:
                bfa bfaVar = (bfa) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                message.send_state = 2;
                bfaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                bfaVar.getSendMessagesHelper().c0(message.id);
                bfaVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 24:
                ((SecretMediaViewer) this.b).O = false;
                ((dt8) this.c).a.u0(false, true);
                return;
            case 25:
                ((SecretMediaViewer) ((at4) this.b).c).i((File) this.c);
                return;
            case 26:
                ((bga) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 27:
                xia xiaVar = (xia) this.b;
                xiaVar.u(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, xiaVar.P0));
                nia niaVar = xiaVar.Y1;
                if (niaVar != null) {
                    niaVar.run();
                    return;
                }
                return;
            case 28:
                cja cjaVar = (cja) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList9 = cjaVar.W1;
                cjaVar.o2 = false;
                cjaVar.n2 = false;
                if (tLObject3 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                    cq7.w1(cjaVar.a).p4(messages_messages.users, false);
                    cq7.w1(cjaVar.a).i4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList10 = messages_messages.messages;
                    int size6 = arrayList10.size();
                    int i15 = 0;
                    while (i15 < size6) {
                        TLRPC.Message message2 = arrayList10.get(i15);
                        i15++;
                        arrayList9.add(new qh7(cjaVar.a, message2, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList9.size() < messages_messages.count) {
                        z = true;
                    }
                    cjaVar.m2 = z;
                    cjaVar.l2 = messages_messages.next_rate;
                } else {
                    cjaVar.m2 = false;
                    cjaVar.l2 = 0;
                }
                cjaVar.i2.O(true);
                return;
            default:
                cja cjaVar2 = (cja) this.b;
                cjaVar2.D2 = false;
                cjaVar2.V1.addAll((ArrayList) this.c);
                cjaVar2.i2.O(true);
                return;
        }
    }
}
