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
public final class ap9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ap9(Object obj, Object obj2, byte b) {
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
        r13 = false;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                cp9 cp9Var = (cp9) this.b;
                String str = (String) this.c;
                if (!cp9Var.x && !cp9Var.y) {
                    cp9Var.a(str);
                    return;
                }
                return;
            case 1:
                kr9 m = ((hr9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m != null) {
                    nl9 nl9Var = m.a;
                    nl9Var.P();
                    nl9Var.setSelection(nl9Var.length());
                    return;
                }
                return;
            case 2:
                hs9 hs9Var = (hs9) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    if (tLObject instanceof TL_account.TL_savedRingtonesNotModified) {
                        hs9Var.f(true);
                    } else if (tLObject instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject;
                        ArrayList<TLRPC.Document> arrayList = tL_savedRingtones.ringtones;
                        ArrayList arrayList2 = hs9Var.e;
                        if (!hs9Var.f) {
                            hs9Var.f(false);
                            hs9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList2.get(i5);
                            i5++;
                            gs9 gs9Var = (gs9) obj;
                            if (gs9Var.b != null && (document = gs9Var.a) != null) {
                                hashMap.put(Long.valueOf(document.id), gs9Var.b);
                            }
                        }
                        arrayList2.clear();
                        SharedPreferences d = hs9Var.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList.size());
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            TLRPC.Document document3 = arrayList.get(i6);
                            String str2 = (String) hashMap.get(Long.valueOf(document3.id));
                            SerializedData serializedData = new SerializedData(document3.getObjectSize());
                            document3.serializeToStream(serializedData);
                            edit.putString("tone_document" + i6, Utilities.f(serializedData.toByteArray()));
                            if (str2 != null) {
                                edit.putString("tone_local_path" + i6, str2);
                            }
                            ?? obj2 = new Object();
                            obj2.a = document3;
                            obj2.b = str2;
                            int i7 = hs9Var.d;
                            hs9Var.d = i7 + 1;
                            obj2.c = i7;
                            arrayList2.add(obj2);
                        }
                        edit.apply();
                        es7.f(hs9Var.c).k(311, new Object[0]);
                        SharedPreferences.Editor edit2 = hs9Var.d().edit();
                        long j = tL_savedRingtones.hash;
                        hs9.g = j;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j);
                        long currentTimeMillis = System.currentTimeMillis();
                        hs9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    hs9Var.b();
                    return;
                }
                return;
            case 3:
                hs9 hs9Var2 = (hs9) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    gs9 gs9Var2 = (gs9) arrayList3.get(i8);
                    if (gs9Var2 != null && ((TextUtils.isEmpty(gs9Var2.b) || !new File(gs9Var2.b).exists()) && (document2 = gs9Var2.a) != null)) {
                        qe4.H(hs9Var2.c);
                        File J = qe4.J(document2);
                        if (J == null || !J.exists()) {
                            ol.d3(new ap9(hs9Var2, document2, (byte) 4));
                        }
                    }
                }
                return;
            case 4:
                TLRPC.Document document4 = (TLRPC.Document) this.c;
                qe4.H(((hs9) this.b).c).Z(document4, document4, 0, 0);
                return;
            case 5:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = ((js9) this.b).a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    es7.e().k(296, 4, pf6.a0("TooLongError", null, 2131743681, new Object[0]), pf6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(zg7.s1(i9).l4.b1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    es7.e().k(296, 4, pf6.a0("TooLargeError", null, 2131743682, new Object[0]), pf6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(zg7.s1(i9).l4.a1.f() / 1024)));
                    return;
                } else {
                    es7.e().k(296, 4, pf6.a0("InvalidFormatError", null, 2131748927, new Object[0]), pf6.M0(2131751060, null));
                    return;
                }
            case 6:
                ((at9) this.b).Y((mu9) this.c);
                return;
            case 7:
                at9 at9Var = (at9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                at9Var.f();
                dt9 dt9Var = at9Var.w;
                if (dt9Var != null) {
                    long p = dt9Var.p();
                    jt9 jt9Var = at9Var.v;
                    if (jt9Var != null && p != Long.MAX_VALUE) {
                        jt9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = jt9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(jt9Var.y0);
                        }
                    }
                }
                at9Var.j();
                dt9 dt9Var2 = at9Var.w;
                if (dt9Var2 != null) {
                    dt9Var2.u();
                    at9Var.w = null;
                }
                if (at9Var.w0 > 0) {
                    at9Var.j.b("release waits for camera open results: pending=" + at9Var.w0);
                    at9Var.x0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 8:
                jt9 jt9Var2 = (jt9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                jt9Var2.getClass();
                try {
                    try {
                        jt9Var2.f();
                        jt9Var2.r0 = true;
                    } catch (RuntimeException e) {
                        jt9Var2.x0 = e;
                        jt9Var2.i();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 9:
                wc1 wc1Var = (wc1) this.b;
                zu9 zu9Var = (zu9) this.c;
                zt9 zt9Var = wc1Var.a;
                if (zu9Var.getWidth() <= 0) {
                    zt9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new ua9(wc1Var, (byte) 20)).start();
                    return;
                }
                float width = zu9Var.getWidth() / zt9Var.getWidth();
                ValueAnimator valueAnimator = wc1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                wc1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                wc1Var.x.addUpdateListener(new hm(wc1Var, zt9Var.getScaleX(), width, ((zu9Var.getWidth() / 2.0f) + zu9Var.getX()) - ((zt9Var.getWidth() / 2.0f) + zt9Var.getX()), ((zu9Var.getHeight() / 2.0f) + zu9Var.getY()) - ((zt9Var.getHeight() / 2.0f) + zt9Var.getY()), (byte) 4));
                wc1Var.x.addListener(new aj8((Object) wc1Var, (Object) zu9Var, (byte) 12));
                wc1Var.x.setDuration(320L);
                wc1Var.x.setInterpolator(j63.h);
                wc1Var.w = zu9Var;
                wc1Var.x.start();
                return;
            case 10:
                mu9 mu9Var = (mu9) this.c;
                tu9 tu9Var = (tu9) ((yc9) this.b).b;
                tu9Var.S++;
                tu9Var.z = true;
                tu9Var.m.b("camera switch started: target=" + mu9Var);
                r rVar = (r) tu9Var.d.b;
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
                ou5 ou5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    ou5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    ou5Var.animate().cancel();
                    ou5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i10 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(j63.h);
                rVar.e0.addUpdateListener(new ay0(rVar, i10, (byte) 2));
                rVar.e0.addListener(new pn(rVar, i10, (byte) 4));
                rVar.e0.start();
                ve4.b("RoundVideo camera flip started: facing=" + mu9Var + ", minimumDurationMs=580");
                rVar.z();
                tu9Var.o();
                return;
            case 11:
                nv9 nv9Var = (nv9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!nv9Var.w && nv9Var.P == nativeInstance) {
                    ve4.b("[LivePlayer] broadcast asks to rejoin");
                    nv9Var.Z = true;
                    nv9Var.P.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 12:
                nv9 nv9Var2 = (nv9) this.b;
                nv9Var2.a0 = (String) this.c;
                nv9Var2.N();
                return;
            case 13:
                ArrayList arrayList4 = (ArrayList) this.c;
                nv9 nv9Var3 = ((mv9) this.b).a;
                if (!nv9Var3.w) {
                    if (arrayList4.isEmpty()) {
                        nv9Var3.C(true);
                        return;
                    } else if (nv9Var3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        nv9Var3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = zg7.s1(nv9Var3.e).y1(nv9Var3.b);
                        nv9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size2 = arrayList4.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                        }
                        nv9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = nv9Var3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                uv9 uv9Var = (uv9) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!uv9Var.w && uv9Var.P) {
                    ve4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                    uv9Var.K();
                    return;
                }
                return;
            case 15:
                ArrayList arrayList5 = (ArrayList) this.c;
                uv9 uv9Var2 = ((sv9) this.b).a;
                if (!uv9Var2.w) {
                    if (arrayList5.isEmpty()) {
                        uv9Var2.C(true);
                        return;
                    }
                    uv9Var2.C(false);
                    if (uv9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        uv9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = zg7.s1(uv9Var2.e).y1(uv9Var2.b);
                        uv9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size3 = arrayList5.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList5.get(i3);
                            i3++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj4).channel));
                        }
                        uv9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = uv9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 16:
                xy9 xy9Var = (xy9) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((pj7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                ol.d3(new vy9(xy9Var, (byte) 0));
                return;
            case 17:
                v0a v0aVar = (v0a) this.b;
                String str3 = (String) this.c;
                v0aVar.J = str3;
                if (v0aVar.r) {
                    v0aVar.f.g(str3, true, false, v0aVar.s, v0aVar.w, v0aVar.y, v0aVar.x, -1, 1);
                }
                int i11 = ygc.t0;
                ArrayList arrayList6 = new ArrayList(ix2.r(i11).f0);
                v0aVar.E = true;
                int i12 = v0aVar.G;
                v0aVar.G = i12 + 1;
                v0aVar.F = i12;
                v0aVar.f();
                Utilities.g.c(new f01(v0aVar, str3, i12, arrayList6, i11, (byte) 8));
                return;
            case 18:
                ArrayList arrayList7 = (ArrayList) this.c;
                int i13 = ((c1a) this.b).m;
                try {
                    pj7.a0(i13).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = pj7.a0(i13).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList7.size() && i2 != 100) {
                            a1a a1aVar = (a1a) arrayList7.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, a1aVar.a);
                            executeFast2.bindInteger(2, a1aVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList7.size() > 100) {
                        SQLitePreparedStatement executeFast3 = pj7.a0(i13).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList7.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((a1a) arrayList7.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    pj7.a0(i13).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            case 19:
                s2a s2aVar = (s2a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList8 = s2aVar.L;
                if (!arrayList8.isEmpty() && (indexOf = arrayList8.indexOf(tL_sponsoredPeer)) >= 0 && (K = s2aVar.K()) < s2aVar.b()) {
                    arrayList8.remove(indexOf);
                    s2aVar.s(K + 1 + indexOf);
                    int size4 = s2aVar.k0.e.size();
                    int size5 = arrayList8.size();
                    if (s2aVar.H0) {
                        size4 = Math.min(3, size4);
                    }
                    if (size5 + size4 <= 0) {
                        s2aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                ((s2a) this.b).S();
                b41.b0((rl3) this.c).c(pf6.M0(2131754481, null)).j();
                return;
            case 21:
                h3a h3aVar = (h3a) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                message.send_state = 2;
                h3aVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                h3aVar.getSendMessagesHelper().c0(message.id);
                h3aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 22:
                ((SecretMediaViewer) this.b).L = false;
                ((ii8) this.c).a.v0(false, true);
                return;
            case 23:
                ((SecretMediaViewer) ((tp4) this.b).c).i((File) this.c);
                return;
            case 24:
                ((d4a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 25:
                y6a y6aVar = (y6a) this.b;
                y6aVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, y6aVar.M0));
                n6a n6aVar = y6aVar.V1;
                if (n6aVar != null) {
                    n6aVar.run();
                    return;
                }
                return;
            case 26:
                c7a c7aVar = (c7a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = c7aVar.T1;
                c7aVar.l2 = false;
                c7aVar.k2 = false;
                if (tLObject2 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    zg7.s1(c7aVar.a).i4(messages_messages.users, false);
                    zg7.s1(c7aVar.a).b4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList10 = messages_messages.messages;
                    int size6 = arrayList10.size();
                    int i14 = 0;
                    while (i14 < size6) {
                        TLRPC.Message message2 = arrayList10.get(i14);
                        i14++;
                        arrayList9.add(new t87(c7aVar.a, message2, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList9.size() < messages_messages.count) {
                        z = true;
                    }
                    c7aVar.j2 = z;
                    c7aVar.i2 = messages_messages.next_rate;
                } else {
                    c7aVar.j2 = false;
                    c7aVar.i2 = 0;
                }
                c7aVar.f2.O(true);
                return;
            case 27:
                c7a c7aVar2 = (c7a) this.b;
                c7aVar2.A2 = false;
                c7aVar2.S1.addAll((ArrayList) this.c);
                c7aVar2.f2.O(true);
                return;
            case 28:
                x8a x8aVar = (x8a) this.b;
                x8aVar.f = null;
                k9a k9aVar = x8aVar.h;
                k9aVar.R = false;
                k9aVar.P.c = ((String) this.c).toLowerCase();
                k9aVar.e();
                return;
            default:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((dda) this.b).getMessagesController().V3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
        }
    }
}
