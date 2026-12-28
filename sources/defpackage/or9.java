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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;
public final class or9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public or9(Object obj, Object obj2, byte b) {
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
        r12 = false;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                qr9 qr9Var = (qr9) this.b;
                TLObject tLObject = (TLObject) this.c;
                boolean z2 = qr9Var.e;
                boolean z3 = qr9Var.d;
                pr9 pr9Var = qr9Var.s;
                if (!qr9Var.x) {
                    qr9Var.H = 0;
                    if (!qr9Var.c && !z3 && !z2) {
                        if ((tLObject instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject).photo) != null) {
                            qr9Var.y = true;
                            qr9Var.e();
                            pr9Var.c(photo);
                            return;
                        }
                    } else if ((tLObject instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject).document) != null) {
                        if (z2) {
                            int i5 = qr9Var.a;
                            if (document.id != 0 && document.access_hash != 0) {
                                qr9Var.y = true;
                                qr9Var.e();
                                if (!TextUtils.isEmpty(qr9Var.J) && xa7.j3(document) && (y = og4.y(document.thumbs, 320, false, null, false)) != null) {
                                    og4.I(i5).h0(qr9Var.J, y);
                                    File file = new File(qr9Var.J);
                                    og4.I(i5);
                                    nm.F(file, og4.M(y, null, true, true));
                                }
                                pr9Var.e(document);
                                return;
                            }
                            qr9Var.y = true;
                            qr9Var.e();
                            pr9Var.a();
                            return;
                        } else if (z3) {
                            qr9Var.y = true;
                            qr9Var.e();
                            pr9Var.f(document);
                            return;
                        } else {
                            qr9Var.y = true;
                            qr9Var.e();
                            pr9Var.d(document);
                            return;
                        }
                    }
                    qr9Var.y = true;
                    qr9Var.e();
                    pr9Var.a();
                    return;
                }
                return;
            case 1:
                qr9 qr9Var2 = (qr9) this.b;
                String str = (String) this.c;
                if (!qr9Var2.x && !qr9Var2.y) {
                    qr9Var2.a(str);
                    return;
                }
                return;
            case 2:
                xt9 m = ((ut9) this.b).w.m((qhc) this.c);
                if (m != null) {
                    do9 do9Var = m.a;
                    do9Var.P();
                    do9Var.setSelection(do9Var.length());
                    return;
                }
                return;
            case 3:
                uu9 uu9Var = (uu9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    if (tLObject2 instanceof i4d) {
                        uu9Var.f(true);
                    } else if (tLObject2 instanceof h4d) {
                        h4d h4dVar = (h4d) tLObject2;
                        ArrayList<TLRPC.Document> arrayList = h4dVar.ringtones;
                        ArrayList arrayList2 = uu9Var.e;
                        if (!uu9Var.f) {
                            uu9Var.f(false);
                            uu9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList2.get(i6);
                            i6++;
                            tu9 tu9Var = (tu9) obj;
                            if (tu9Var.b != null && (document2 = tu9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), tu9Var.b);
                            }
                        }
                        arrayList2.clear();
                        SharedPreferences d = uu9Var.d();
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
                            int i8 = uu9Var.d;
                            uu9Var.d = i8 + 1;
                            obj2.c = i8;
                            arrayList2.add(obj2);
                        }
                        edit.apply();
                        yv7.f(uu9Var.c).k(317, new Object[0]);
                        SharedPreferences.Editor edit2 = uu9Var.d().edit();
                        long j = h4dVar.hash;
                        uu9.g = j;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j);
                        long currentTimeMillis = System.currentTimeMillis();
                        uu9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    uu9Var.b();
                    return;
                }
                return;
            case 4:
                uu9 uu9Var2 = (uu9) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                    tu9 tu9Var2 = (tu9) arrayList3.get(i9);
                    if (tu9Var2 != null && ((TextUtils.isEmpty(tu9Var2.b) || !new File(tu9Var2.b).exists()) && (document3 = tu9Var2.a) != null)) {
                        og4.I(uu9Var2.c);
                        File L = og4.L(document3);
                        if (L == null || !L.exists()) {
                            nm.h3(new or9(uu9Var2, document3, (byte) 5));
                        }
                    }
                }
                return;
            case 5:
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                og4.I(((uu9) this.b).c).a0(document5, document5, 0, 0);
                return;
            case 6:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i10 = ((vu9) this.b).a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    yv7.e().k(302, 4, ki6.a0("TooLongError", null, 2131743489, new Object[0]), ki6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(gj7.w1(i10).r4.i1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    yv7.e().k(302, 4, ki6.a0("TooLargeError", null, 2131743490, new Object[0]), ki6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(gj7.w1(i10).r4.h1.f() / 1024)));
                    return;
                } else {
                    yv7.e().k(302, 4, ki6.a0("InvalidFormatError", null, 2131748823, new Object[0]), ki6.M0(2131751026, null));
                    return;
                }
            case 7:
                ov9 ov9Var = (ov9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                ov9Var.f();
                qv9 qv9Var = ov9Var.w;
                if (qv9Var != null) {
                    long r = qv9Var.r();
                    ew9 ew9Var = ov9Var.v;
                    if (ew9Var != null && r != Long.MAX_VALUE) {
                        ew9Var.A = Math.max(0L, r) * 1000;
                        Handler handler = ew9Var.E;
                        if (handler != null) {
                            handler.removeCallbacks(ew9Var.d1);
                        }
                    }
                }
                ov9Var.m(ov9Var.P());
                qv9 qv9Var2 = ov9Var.w;
                if (qv9Var2 != null) {
                    qv9Var2.w();
                    ov9Var.w = null;
                }
                if (ov9Var.A0 > 0) {
                    ov9Var.j.b("release waits for camera open results: pending=" + ov9Var.A0);
                    ov9Var.B0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 8:
                ((ov9) this.b).d0((ix9) this.c);
                return;
            case 9:
                ew9 ew9Var2 = (ew9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                ew9Var2.getClass();
                try {
                    try {
                        ew9Var2.p();
                        ew9Var2.W0 = true;
                    } catch (RuntimeException e) {
                        ew9Var2.c1 = e;
                        ew9Var2.v();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 10:
                md1 md1Var = (md1) this.b;
                by9 by9Var = (by9) this.c;
                uw9 uw9Var = md1Var.a;
                if (by9Var.getWidth() <= 0) {
                    uw9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new vm9(md1Var, (byte) 13)).start();
                    return;
                }
                float width = by9Var.getWidth() / uw9Var.getWidth();
                ValueAnimator valueAnimator = md1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                md1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                md1Var.x.addUpdateListener(new gn(md1Var, uw9Var.getScaleX(), width, ((by9Var.getWidth() / 2.0f) + by9Var.getX()) - ((uw9Var.getWidth() / 2.0f) + uw9Var.getX()), ((by9Var.getHeight() / 2.0f) + by9Var.getY()) - ((uw9Var.getHeight() / 2.0f) + uw9Var.getY()), (byte) 4));
                md1Var.x.addListener(new e98((Object) md1Var, (Object) by9Var, (byte) 15));
                md1Var.x.setDuration(320L);
                md1Var.x.setInterpolator(h63.h);
                md1Var.w = by9Var;
                md1Var.x.start();
                return;
            case 11:
                ix9 ix9Var = (ix9) this.c;
                ox9 ox9Var = (ox9) ((p77) this.b).b;
                ox9Var.Z++;
                ox9Var.D = true;
                ox9Var.o.b("camera switch started: target=" + ix9Var);
                s sVar = (s) ox9Var.d.a;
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
                sVar.j0.addListener(new qo(sVar, i11, (byte) 4));
                sVar.j0.start();
                tg4.b("RoundVideo camera flip started: facing=" + ix9Var + ", minimumDurationMs=580");
                sVar.a0();
                ox9Var.v();
                return;
            case 12:
                ny9 ny9Var = (ny9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!ny9Var.w && ny9Var.S == nativeInstance) {
                    tg4.b("[LivePlayer] broadcast asks to rejoin");
                    ny9Var.c0 = true;
                    ny9Var.S.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 13:
                ny9 ny9Var2 = (ny9) this.b;
                ny9Var2.d0 = (String) this.c;
                ny9Var2.N();
                return;
            case 14:
                ArrayList arrayList4 = (ArrayList) this.c;
                ny9 ny9Var3 = (ny9) ((f98) this.b).b;
                if (!ny9Var3.w) {
                    if (arrayList4.isEmpty()) {
                        ny9Var3.C(true);
                        return;
                    } else if (ny9Var3.y == null) {
                        ?? tLObject3 = new TLObject();
                        ny9Var3.y = tLObject3;
                        tLObject3.peer = gj7.w1(ny9Var3.e).C1(ny9Var3.b);
                        ny9Var3.y.video = new e1c();
                        f1c f1cVar = new f1c();
                        f1cVar.semantics = "SIM";
                        int size2 = arrayList4.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            f1cVar.sources.add(Integer.valueOf(((i1c) obj3).channel));
                        }
                        ny9Var3.y.video.source_groups.add(f1cVar);
                        d1c d1cVar = ny9Var3.y;
                        d1cVar.video.endpoint = "unified";
                        d1cVar.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 15:
                ty9 ty9Var = (ty9) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!ty9Var.w && ty9Var.S) {
                    tg4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                    ty9Var.K();
                    return;
                }
                return;
            case 16:
                ArrayList arrayList5 = (ArrayList) this.c;
                ty9 ty9Var2 = (ty9) ((q19) this.b).b;
                if (!ty9Var2.w) {
                    if (arrayList5.isEmpty()) {
                        ty9Var2.C(true);
                        return;
                    }
                    ty9Var2.C(false);
                    if (ty9Var2.y == null) {
                        ?? tLObject4 = new TLObject();
                        ty9Var2.y = tLObject4;
                        tLObject4.peer = gj7.w1(ty9Var2.e).C1(ty9Var2.b);
                        ty9Var2.y.video = new e1c();
                        f1c f1cVar2 = new f1c();
                        f1cVar2.semantics = "SIM";
                        int size3 = arrayList5.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList5.get(i3);
                            i3++;
                            f1cVar2.sources.add(Integer.valueOf(((i1c) obj4).channel));
                        }
                        ty9Var2.y.video.source_groups.add(f1cVar2);
                        d1c d1cVar2 = ty9Var2.y;
                        d1cVar2.video.endpoint = "unified";
                        d1cVar2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 17:
                s1a s1aVar = (s1a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((xl7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                nm.h3(new q1a(s1aVar, (byte) 0));
                return;
            case 18:
                o3a o3aVar = (o3a) this.b;
                String str3 = (String) this.c;
                o3aVar.M = str3;
                if (o3aVar.r) {
                    o3aVar.f.g(str3, true, false, o3aVar.s, o3aVar.w, o3aVar.y, o3aVar.x, -1, 1);
                }
                int i12 = b6f.w0;
                ArrayList arrayList6 = new ArrayList(hx2.r(i12).i0);
                o3aVar.H = true;
                int i13 = o3aVar.J;
                o3aVar.J = i13 + 1;
                o3aVar.I = i13;
                o3aVar.f();
                Utilities.g.b(new y01(o3aVar, str3, i13, arrayList6, i12, (byte) 8));
                return;
            case 19:
                ArrayList arrayList7 = (ArrayList) this.c;
                int i14 = ((v3a) this.b).m;
                try {
                    xl7.b0(i14).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = xl7.b0(i14).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList7.size() && i2 != 100) {
                            t3a t3aVar = (t3a) arrayList7.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, t3aVar.a);
                            executeFast2.bindInteger(2, t3aVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList7.size() > 100) {
                        SQLitePreparedStatement executeFast3 = xl7.b0(i14).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList7.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((t3a) arrayList7.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    xl7.b0(i14).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
            case 20:
                i5a i5aVar = (i5a) this.b;
                dpc dpcVar = (dpc) this.c;
                ArrayList arrayList8 = i5aVar.O;
                if (!arrayList8.isEmpty() && (indexOf = arrayList8.indexOf(dpcVar)) >= 0 && (K = i5aVar.K()) < i5aVar.b()) {
                    arrayList8.remove(indexOf);
                    i5aVar.s(K + 1 + indexOf);
                    int size4 = i5aVar.n0.e.size();
                    int size5 = arrayList8.size();
                    if (i5aVar.K0) {
                        size4 = Math.min(3, size4);
                    }
                    if (size5 + size4 <= 0) {
                        i5aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((i5a) this.b).S();
                u41.b0((zm3) this.c).c(ki6.M0(2131754481, null)).j();
                return;
            case 22:
                y5a y5aVar = (y5a) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                message.send_state = 2;
                y5aVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                y5aVar.getSendMessagesHelper().c0(message.id);
                y5aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 23:
                ((SecretMediaViewer) this.b).O = false;
                ((ol8) this.c).a.t0(false, true);
                return;
            case 24:
                ((SecretMediaViewer) ((cj9) this.b).c).i((File) this.c);
                return;
            case 25:
                ((y6a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 26:
                v9a v9aVar = (v9a) this.b;
                v9aVar.u(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, v9aVar.P0));
                l9a l9aVar = v9aVar.Y1;
                if (l9aVar != null) {
                    l9aVar.run();
                    return;
                }
                return;
            case 27:
                z9a z9aVar = (z9a) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList9 = z9aVar.W1;
                z9aVar.o2 = false;
                z9aVar.n2 = false;
                if (tLObject5 instanceof pcd) {
                    pcd pcdVar = (pcd) tLObject5;
                    gj7.w1(z9aVar.a).q4(pcdVar.users, false);
                    gj7.w1(z9aVar.a).j4(pcdVar.chats, false);
                    ArrayList<TLRPC.Message> arrayList10 = pcdVar.messages;
                    int size6 = arrayList10.size();
                    int i15 = 0;
                    while (i15 < size6) {
                        TLRPC.Message message2 = arrayList10.get(i15);
                        i15++;
                        arrayList9.add(new xa7(z9aVar.a, message2, false, true));
                    }
                    if ((pcdVar instanceof tcd) && arrayList9.size() < pcdVar.count) {
                        z = true;
                    }
                    z9aVar.m2 = z;
                    z9aVar.l2 = pcdVar.next_rate;
                } else {
                    z9aVar.m2 = false;
                    z9aVar.l2 = 0;
                }
                z9aVar.i2.O(true);
                return;
            case 28:
                z9a z9aVar2 = (z9a) this.b;
                z9aVar2.D2 = false;
                z9aVar2.V1.addAll((ArrayList) this.c);
                z9aVar2.i2.O(true);
                return;
            default:
                pba pbaVar = (pba) this.b;
                pbaVar.f = null;
                cca ccaVar = pbaVar.h;
                ccaVar.U = false;
                ccaVar.S.c = ((String) this.c).toLowerCase();
                ccaVar.e();
                return;
        }
    }
}
