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
public final class ko9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ko9(Object obj, Object obj2, byte b) {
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
                mo9 mo9Var = (mo9) this.b;
                String str = (String) this.c;
                if (!mo9Var.x && !mo9Var.y) {
                    mo9Var.a(str);
                    return;
                }
                return;
            case 1:
                uq9 m = ((rq9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m != null) {
                    xk9 xk9Var = m.a;
                    xk9Var.O();
                    xk9Var.setSelection(xk9Var.length());
                    return;
                }
                return;
            case 2:
                rr9 rr9Var = (rr9) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    if (tLObject instanceof TL_account.TL_savedRingtonesNotModified) {
                        rr9Var.f(true);
                    } else if (tLObject instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject;
                        ArrayList<TLRPC.Document> arrayList = tL_savedRingtones.ringtones;
                        ArrayList arrayList2 = rr9Var.e;
                        if (!rr9Var.f) {
                            rr9Var.f(false);
                            rr9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList2.get(i5);
                            i5++;
                            qr9 qr9Var = (qr9) obj;
                            if (qr9Var.b != null && (document = qr9Var.a) != null) {
                                hashMap.put(Long.valueOf(document.id), qr9Var.b);
                            }
                        }
                        arrayList2.clear();
                        SharedPreferences d = rr9Var.d();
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
                            int i7 = rr9Var.d;
                            rr9Var.d = i7 + 1;
                            obj2.c = i7;
                            arrayList2.add(obj2);
                        }
                        edit.apply();
                        or7.f(rr9Var.c).k(311, new Object[0]);
                        SharedPreferences.Editor edit2 = rr9Var.d().edit();
                        long j = tL_savedRingtones.hash;
                        rr9.g = j;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j);
                        long currentTimeMillis = System.currentTimeMillis();
                        rr9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    rr9Var.b();
                    return;
                }
                return;
            case 3:
                rr9 rr9Var2 = (rr9) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    qr9 qr9Var2 = (qr9) arrayList3.get(i8);
                    if (qr9Var2 != null && ((TextUtils.isEmpty(qr9Var2.b) || !new File(qr9Var2.b).exists()) && (document2 = qr9Var2.a) != null)) {
                        ud4.H(rr9Var2.c);
                        File J = ud4.J(document2);
                        if (J == null || !J.exists()) {
                            gl.d3(new ko9(rr9Var2, document2, (byte) 4));
                        }
                    }
                }
                return;
            case 4:
                TLRPC.Document document4 = (TLRPC.Document) this.c;
                ud4.H(((rr9) this.b).c).Z(document4, document4, 0, 0);
                return;
            case 5:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = ((tr9) this.b).a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    or7.e().k(296, 4, ue6.a0("TooLongError", null, 2131743685, new Object[0]), ue6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(fg7.s1(i9).l4.b1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    or7.e().k(296, 4, ue6.a0("TooLargeError", null, 2131743686, new Object[0]), ue6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(fg7.s1(i9).l4.a1.f() / 1024)));
                    return;
                } else {
                    or7.e().k(296, 4, ue6.a0("InvalidFormatError", null, 2131748927, new Object[0]), ue6.M0(2131751060, null));
                    return;
                }
            case 6:
                ((ks9) this.b).Y((wt9) this.c);
                return;
            case 7:
                ks9 ks9Var = (ks9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                ks9Var.f();
                ns9 ns9Var = ks9Var.w;
                if (ns9Var != null) {
                    long p = ns9Var.p();
                    ts9 ts9Var = ks9Var.v;
                    if (ts9Var != null && p != Long.MAX_VALUE) {
                        ts9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = ts9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(ts9Var.y0);
                        }
                    }
                }
                ks9Var.j();
                ns9 ns9Var2 = ks9Var.w;
                if (ns9Var2 != null) {
                    ns9Var2.u();
                    ks9Var.w = null;
                }
                if (ks9Var.w0 > 0) {
                    ks9Var.j.b("release waits for camera open results: pending=" + ks9Var.w0);
                    ks9Var.x0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 8:
                ts9 ts9Var2 = (ts9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                ts9Var2.getClass();
                try {
                    try {
                        ts9Var2.f();
                        ts9Var2.r0 = true;
                    } catch (RuntimeException e) {
                        ts9Var2.x0 = e;
                        ts9Var2.i();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 9:
                kc1 kc1Var = (kc1) this.b;
                ju9 ju9Var = (ju9) this.c;
                jt9 jt9Var = kc1Var.a;
                if (ju9Var.getWidth() <= 0) {
                    jt9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new v89(kc1Var, (byte) 21)).start();
                    return;
                }
                float width = ju9Var.getWidth() / jt9Var.getWidth();
                ValueAnimator valueAnimator = kc1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                kc1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                kc1Var.x.addUpdateListener(new zl(kc1Var, jt9Var.getScaleX(), width, ((ju9Var.getWidth() / 2.0f) + ju9Var.getX()) - ((jt9Var.getWidth() / 2.0f) + jt9Var.getX()), ((ju9Var.getHeight() / 2.0f) + ju9Var.getY()) - ((jt9Var.getHeight() / 2.0f) + jt9Var.getY()), (byte) 4));
                kc1Var.x.addListener(new ki8((Object) kc1Var, (Object) ju9Var, (byte) 12));
                kc1Var.x.setDuration(320L);
                kc1Var.x.setInterpolator(q53.h);
                kc1Var.w = ju9Var;
                kc1Var.x.start();
                return;
            case 10:
                wt9 wt9Var = (wt9) this.c;
                du9 du9Var = (du9) ((xm8) this.b).b;
                du9Var.S++;
                du9Var.z = true;
                du9Var.m.b("camera switch started: target=" + wt9Var);
                r rVar = (r) du9Var.d.b;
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
                tt5 tt5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    tt5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    tt5Var.animate().cancel();
                    tt5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i10 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(q53.h);
                rVar.e0.addUpdateListener(new ox0(rVar, i10, (byte) 2));
                rVar.e0.addListener(new cn(rVar, i10, (byte) 4));
                rVar.e0.start();
                zd4.b("RoundVideo camera flip started: facing=" + wt9Var + ", minimumDurationMs=580");
                rVar.z();
                du9Var.o();
                return;
            case 11:
                xu9 xu9Var = (xu9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!xu9Var.w && xu9Var.P == nativeInstance) {
                    zd4.b("[LivePlayer] broadcast asks to rejoin");
                    xu9Var.Z = true;
                    xu9Var.P.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 12:
                xu9 xu9Var2 = (xu9) this.b;
                xu9Var2.a0 = (String) this.c;
                xu9Var2.N();
                return;
            case 13:
                ArrayList arrayList4 = (ArrayList) this.c;
                xu9 xu9Var3 = ((wu9) this.b).a;
                if (!xu9Var3.w) {
                    if (arrayList4.isEmpty()) {
                        xu9Var3.C(true);
                        return;
                    } else if (xu9Var3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        xu9Var3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = fg7.s1(xu9Var3.e).y1(xu9Var3.b);
                        xu9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size2 = arrayList4.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                        }
                        xu9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = xu9Var3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                ev9 ev9Var = (ev9) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!ev9Var.w && ev9Var.P) {
                    zd4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                    ev9Var.K();
                    return;
                }
                return;
            case 15:
                ArrayList arrayList5 = (ArrayList) this.c;
                ev9 ev9Var2 = ((cv9) this.b).a;
                if (!ev9Var2.w) {
                    if (arrayList5.isEmpty()) {
                        ev9Var2.C(true);
                        return;
                    }
                    ev9Var2.C(false);
                    if (ev9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        ev9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = fg7.s1(ev9Var2.e).y1(ev9Var2.b);
                        ev9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size3 = arrayList5.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList5.get(i3);
                            i3++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj4).channel));
                        }
                        ev9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = ev9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 16:
                hy9 hy9Var = (hy9) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((vi7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                gl.d3(new fy9(hy9Var, (byte) 0));
                return;
            case 17:
                f0a f0aVar = (f0a) this.b;
                String str3 = (String) this.c;
                f0aVar.J = str3;
                if (f0aVar.r) {
                    f0aVar.f.g(str3, true, false, f0aVar.s, f0aVar.w, f0aVar.y, f0aVar.x, -1, 1);
                }
                int i11 = dgc.t0;
                ArrayList arrayList6 = new ArrayList(pw2.r(i11).f0);
                f0aVar.E = true;
                int i12 = f0aVar.G;
                f0aVar.G = i12 + 1;
                f0aVar.F = i12;
                f0aVar.f();
                Utilities.g.c(new tz0(f0aVar, str3, i12, arrayList6, i11, (byte) 8));
                return;
            case 18:
                ArrayList arrayList7 = (ArrayList) this.c;
                int i13 = ((m0a) this.b).m;
                try {
                    vi7.a0(i13).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = vi7.a0(i13).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList7.size() && i2 != 100) {
                            k0a k0aVar = (k0a) arrayList7.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, k0aVar.a);
                            executeFast2.bindInteger(2, k0aVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList7.size() > 100) {
                        SQLitePreparedStatement executeFast3 = vi7.a0(i13).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList7.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((k0a) arrayList7.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    vi7.a0(i13).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            case 19:
                c2a c2aVar = (c2a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList8 = c2aVar.L;
                if (!arrayList8.isEmpty() && (indexOf = arrayList8.indexOf(tL_sponsoredPeer)) >= 0 && (K = c2aVar.K()) < c2aVar.b()) {
                    arrayList8.remove(indexOf);
                    c2aVar.s(K + 1 + indexOf);
                    int size4 = c2aVar.k0.e.size();
                    int size5 = arrayList8.size();
                    if (c2aVar.H0) {
                        size4 = Math.min(3, size4);
                    }
                    if (size5 + size4 <= 0) {
                        c2aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                ((c2a) this.b).S();
                p31.b0((yk3) this.c).c(ue6.M0(2131754481, null)).j();
                return;
            case 21:
                r2a r2aVar = (r2a) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                message.send_state = 2;
                r2aVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                r2aVar.getSendMessagesHelper().c0(message.id);
                r2aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 22:
                ((SecretMediaViewer) this.b).L = false;
                ((sh8) this.c).a.v0(false, true);
                return;
            case 23:
                ((SecretMediaViewer) ((zo4) this.b).c).i((File) this.c);
                return;
            case 24:
                ((n3a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 25:
                i6a i6aVar = (i6a) this.b;
                i6aVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, i6aVar.M0));
                x5a x5aVar = i6aVar.V1;
                if (x5aVar != null) {
                    x5aVar.run();
                    return;
                }
                return;
            case 26:
                m6a m6aVar = (m6a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = m6aVar.T1;
                m6aVar.l2 = false;
                m6aVar.k2 = false;
                if (tLObject2 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    fg7.s1(m6aVar.a).j4(messages_messages.users, false);
                    fg7.s1(m6aVar.a).c4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList10 = messages_messages.messages;
                    int size6 = arrayList10.size();
                    int i14 = 0;
                    while (i14 < size6) {
                        TLRPC.Message message2 = arrayList10.get(i14);
                        i14++;
                        arrayList9.add(new z77(m6aVar.a, message2, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList9.size() < messages_messages.count) {
                        z = true;
                    }
                    m6aVar.j2 = z;
                    m6aVar.i2 = messages_messages.next_rate;
                } else {
                    m6aVar.j2 = false;
                    m6aVar.i2 = 0;
                }
                m6aVar.f2.O(true);
                return;
            case 27:
                m6a m6aVar2 = (m6a) this.b;
                m6aVar2.A2 = false;
                m6aVar2.S1.addAll((ArrayList) this.c);
                m6aVar2.f2.O(true);
                return;
            case 28:
                i8a i8aVar = (i8a) this.b;
                i8aVar.f = null;
                v8a v8aVar = i8aVar.h;
                v8aVar.R = false;
                v8aVar.P.c = ((String) this.c).toLowerCase();
                v8aVar.e();
                return;
            default:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((oca) this.b).getMessagesController().W3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
        }
    }
}
