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
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;
public final class ep9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ep9(Object obj, Object obj2, byte b) {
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
                gp9 gp9Var = (gp9) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    if (tLObject instanceof TL_account.TL_savedRingtonesNotModified) {
                        gp9Var.f(true);
                    } else if (tLObject instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject;
                        ArrayList<TLRPC.Document> arrayList = tL_savedRingtones.ringtones;
                        ArrayList arrayList2 = gp9Var.e;
                        if (!gp9Var.f) {
                            gp9Var.f(false);
                            gp9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList2.get(i5);
                            i5++;
                            fp9 fp9Var = (fp9) obj;
                            if (fp9Var.b != null && (document = fp9Var.a) != null) {
                                hashMap.put(Long.valueOf(document.id), fp9Var.b);
                            }
                        }
                        arrayList2.clear();
                        SharedPreferences d = gp9Var.d();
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
                            int i7 = gp9Var.d;
                            gp9Var.d = i7 + 1;
                            obj2.c = i7;
                            arrayList2.add(obj2);
                        }
                        edit.apply();
                        ep7.f(gp9Var.c).k(311, new Object[0]);
                        SharedPreferences.Editor edit2 = gp9Var.d().edit();
                        long j = tL_savedRingtones.hash;
                        gp9.g = j;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j);
                        long currentTimeMillis = System.currentTimeMillis();
                        gp9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    gp9Var.b();
                    return;
                }
                return;
            case 1:
                gp9 gp9Var2 = (gp9) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    fp9 fp9Var2 = (fp9) arrayList3.get(i8);
                    if (fp9Var2 != null && ((TextUtils.isEmpty(fp9Var2.b) || !new File(fp9Var2.b).exists()) && (document2 = fp9Var2.a) != null)) {
                        tc4.H(gp9Var2.c);
                        File J = tc4.J(document2);
                        if (J == null || !J.exists()) {
                            gl.d3(new ep9(gp9Var2, document2, (byte) 2));
                        }
                    }
                }
                return;
            case 2:
                TLRPC.Document document4 = (TLRPC.Document) this.c;
                tc4.H(((gp9) this.b).c).Y(document4, document4, 0, 0);
                return;
            case 3:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = ((ip9) this.b).a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    ep7.e().k(296, 4, sc6.a0("TooLongError", null, 2131743687, new Object[0]), sc6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(ce7.s1(i9).l4.a1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    ep7.e().k(296, 4, sc6.a0("TooLargeError", null, 2131743688, new Object[0]), sc6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(ce7.s1(i9).l4.Z0.f() / 1024)));
                    return;
                } else {
                    ep7.e().k(296, 4, sc6.a0("InvalidFormatError", null, 2131748927, new Object[0]), sc6.M0(2131751060, null));
                    return;
                }
            case 4:
                ((yp9) this.b).Y((mr9) this.c);
                return;
            case 5:
                yp9 yp9Var = (yp9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                yp9Var.f();
                bq9 bq9Var = yp9Var.w;
                if (bq9Var != null) {
                    long p = bq9Var.p();
                    hq9 hq9Var = yp9Var.v;
                    if (hq9Var != null && p != Long.MAX_VALUE) {
                        hq9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = hq9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(hq9Var.y0);
                        }
                    }
                }
                yp9Var.j();
                bq9 bq9Var2 = yp9Var.w;
                if (bq9Var2 != null) {
                    bq9Var2.u();
                    yp9Var.w = null;
                }
                if (yp9Var.w0 > 0) {
                    yp9Var.j.b("release waits for camera open results: pending=" + yp9Var.w0);
                    yp9Var.x0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 6:
                hq9 hq9Var2 = (hq9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                hq9Var2.getClass();
                try {
                    try {
                        hq9Var2.f();
                        hq9Var2.r0 = true;
                    } catch (RuntimeException e) {
                        hq9Var2.x0 = e;
                        hq9Var2.i();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 7:
                zb1 zb1Var = (zb1) this.b;
                zr9 zr9Var = (zr9) this.c;
                yq9 yq9Var = zb1Var.a;
                if (zr9Var.getWidth() <= 0) {
                    yq9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new d89(zb1Var, (byte) 17)).start();
                    return;
                }
                float width = zr9Var.getWidth() / yq9Var.getWidth();
                ValueAnimator valueAnimator = zb1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                zb1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                zb1Var.x.addUpdateListener(new zl(zb1Var, yq9Var.getScaleX(), width, ((zr9Var.getWidth() / 2.0f) + zr9Var.getX()) - ((yq9Var.getWidth() / 2.0f) + yq9Var.getX()), ((zr9Var.getHeight() / 2.0f) + zr9Var.getY()) - ((yq9Var.getHeight() / 2.0f) + yq9Var.getY()), (byte) 4));
                zb1Var.x.addListener(new xf8((Object) zb1Var, (Object) zr9Var, (byte) 12));
                zb1Var.x.setDuration(320L);
                zb1Var.x.setInterpolator(t43.h);
                zb1Var.w = zr9Var;
                zb1Var.x.start();
                return;
            case 8:
                mr9 mr9Var = (mr9) this.c;
                tr9 tr9Var = (tr9) ((us8) this.b).b;
                tr9Var.S++;
                tr9Var.z = true;
                tr9Var.m.b("camera switch started: target=" + mr9Var);
                r rVar = (r) tr9Var.d.b;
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
                tr5 tr5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    tr5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    tr5Var.animate().cancel();
                    tr5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i10 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(t43.h);
                rVar.e0.addUpdateListener(new dx0(rVar, i10, (byte) 2));
                rVar.e0.addListener(new cn(rVar, i10, (byte) 5));
                rVar.e0.start();
                yc4.b("RoundVideo camera flip started: facing=" + mr9Var + ", minimumDurationMs=580");
                rVar.z();
                tr9Var.o();
                return;
            case 9:
                ns9 ns9Var = (ns9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!ns9Var.w && ns9Var.P == nativeInstance) {
                    yc4.b("[LivePlayer] broadcast asks to rejoin");
                    ns9Var.Z = true;
                    ns9Var.P.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 10:
                ns9 ns9Var2 = (ns9) this.b;
                ns9Var2.a0 = (String) this.c;
                ns9Var2.N();
                return;
            case 11:
                ArrayList arrayList4 = (ArrayList) this.c;
                ns9 ns9Var3 = ((ms9) this.b).a;
                if (!ns9Var3.w) {
                    if (arrayList4.isEmpty()) {
                        ns9Var3.C(true);
                        return;
                    } else if (ns9Var3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        ns9Var3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = ce7.s1(ns9Var3.e).y1(ns9Var3.b);
                        ns9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size2 = arrayList4.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                        }
                        ns9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = ns9Var3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 12:
                us9 us9Var = (us9) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!us9Var.w && us9Var.P) {
                    yc4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                    us9Var.K();
                    return;
                }
                return;
            case 13:
                ArrayList arrayList5 = (ArrayList) this.c;
                us9 us9Var2 = ((ss9) this.b).a;
                if (!us9Var2.w) {
                    if (arrayList5.isEmpty()) {
                        us9Var2.C(true);
                        return;
                    }
                    us9Var2.C(false);
                    if (us9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        us9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = ce7.s1(us9Var2.e).y1(us9Var2.b);
                        us9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size3 = arrayList5.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList5.get(i3);
                            i3++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj4).channel));
                        }
                        us9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = us9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 14:
                wv9 wv9Var = (wv9) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((rg7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
                gl.d3(new uv9(wv9Var, (byte) 0));
                return;
            case 15:
                vx9 vx9Var = (vx9) this.b;
                String str2 = (String) this.c;
                vx9Var.J = str2;
                if (vx9Var.r) {
                    vx9Var.f.g(str2, true, false, vx9Var.s, vx9Var.w, vx9Var.y, vx9Var.x, -1, 1);
                }
                int i11 = pdc.t0;
                ArrayList arrayList6 = new ArrayList(uv2.r(i11).f0);
                vx9Var.E = true;
                int i12 = vx9Var.G;
                vx9Var.G = i12 + 1;
                vx9Var.F = i12;
                vx9Var.f();
                Utilities.g.c(new iz0(vx9Var, str2, i12, arrayList6, i11, (byte) 8));
                return;
            case 16:
                ArrayList arrayList7 = (ArrayList) this.c;
                int i13 = ((cy9) this.b).m;
                try {
                    rg7.a0(i13).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = rg7.a0(i13).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList7.size() && i2 != 100) {
                            ay9 ay9Var = (ay9) arrayList7.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, ay9Var.a);
                            executeFast2.bindInteger(2, ay9Var.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList7.size() > 100) {
                        SQLitePreparedStatement executeFast3 = rg7.a0(i13).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList7.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((ay9) arrayList7.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    rg7.a0(i13).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    return;
                }
            case 17:
                sz9 sz9Var = (sz9) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList8 = sz9Var.L;
                if (!arrayList8.isEmpty() && (indexOf = arrayList8.indexOf(tL_sponsoredPeer)) >= 0 && (K = sz9Var.K()) < sz9Var.b()) {
                    arrayList8.remove(indexOf);
                    sz9Var.s(K + 1 + indexOf);
                    int size4 = sz9Var.k0.e.size();
                    int size5 = arrayList8.size();
                    if (sz9Var.H0) {
                        size4 = Math.min(3, size4);
                    }
                    if (size5 + size4 <= 0) {
                        sz9Var.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((sz9) this.b).S();
                e31.b0((dk3) this.c).c(sc6.M0(2131754481, null)).j();
                return;
            case 19:
                h0a h0aVar = (h0a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                h0aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                h0aVar.getSendMessagesHelper().c0(message2.id);
                h0aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 20:
                ((SecretMediaViewer) this.b).L = false;
                ((ff8) this.c).a.v0(false, true);
                return;
            case 21:
                ((SecretMediaViewer) ((rn4) this.b).c).i((File) this.c);
                return;
            case 22:
                ((d1a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 23:
                y3a y3aVar = (y3a) this.b;
                y3aVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, y3aVar.M0));
                n3a n3aVar = y3aVar.V1;
                if (n3aVar != null) {
                    n3aVar.run();
                    return;
                }
                return;
            case 24:
                c4a c4aVar = (c4a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = c4aVar.X1;
                c4aVar.p2 = false;
                c4aVar.o2 = false;
                if (tLObject2 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    ce7.s1(c4aVar.a).j4(messages_messages.users, false);
                    ce7.s1(c4aVar.a).c4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList10 = messages_messages.messages;
                    int size6 = arrayList10.size();
                    int i14 = 0;
                    while (i14 < size6) {
                        TLRPC.Message message3 = arrayList10.get(i14);
                        i14++;
                        arrayList9.add(new y57(c4aVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList9.size() < messages_messages.count) {
                        z = true;
                    }
                    c4aVar.n2 = z;
                    c4aVar.m2 = messages_messages.next_rate;
                } else {
                    c4aVar.n2 = false;
                    c4aVar.m2 = 0;
                }
                c4aVar.j2.O(true);
                return;
            case 25:
                c4a c4aVar2 = (c4a) this.b;
                c4aVar2.E2 = false;
                c4aVar2.W1.addAll((ArrayList) this.c);
                c4aVar2.j2.O(true);
                return;
            case 26:
                x5a x5aVar = (x5a) this.b;
                x5aVar.f = null;
                k6a k6aVar = x5aVar.h;
                k6aVar.R = false;
                k6aVar.P.c = ((String) this.c).toLowerCase();
                k6aVar.e();
                return;
            case 27:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((eaa) this.b).getMessagesController().W3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            case 28:
                eaa eaaVar = (eaa) this.b;
                y57 y57Var = (y57) this.c;
                if (y57Var != null && (message = y57Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        eaaVar.getNotificationCenter().k(50, Long.valueOf(y57.B0(y57Var.k)), me4.t(y57Var));
                        return;
                    }
                    return;
                }
                return;
            default:
                u9a u9aVar = ((s9a) this.b).b;
                HashSet hashSet = u9aVar.c;
                hashSet.remove((String) this.c);
                eaa eaaVar2 = u9aVar.q;
                eaaVar2.getNotificationCenter().k(111, Long.valueOf(u9aVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = u9aVar.g;
                    tL_messages_startHistoryImport.import_id = u9aVar.k;
                    eaaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new t9a(u9aVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
        }
    }
}
