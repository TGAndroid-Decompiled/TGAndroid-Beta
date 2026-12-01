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
public final class iq9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public iq9(Object obj, Object obj2, byte b) {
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
        r13 = false;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                tq9 m = ((qq9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m != null) {
                    wk9 wk9Var = m.a;
                    wk9Var.O();
                    wk9Var.setSelection(wk9Var.length());
                    return;
                }
                return;
            case 1:
                qr9 qr9Var = (qr9) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    if (tLObject instanceof TL_account.TL_savedRingtonesNotModified) {
                        qr9Var.f(true);
                    } else if (tLObject instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject;
                        ArrayList<TLRPC.Document> arrayList = tL_savedRingtones.ringtones;
                        ArrayList arrayList2 = qr9Var.e;
                        if (!qr9Var.f) {
                            qr9Var.f(false);
                            qr9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList2.get(i5);
                            i5++;
                            pr9 pr9Var = (pr9) obj;
                            if (pr9Var.b != null && (document = pr9Var.a) != null) {
                                hashMap.put(Long.valueOf(document.id), pr9Var.b);
                            }
                        }
                        arrayList2.clear();
                        SharedPreferences d = qr9Var.d();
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
                            int i7 = qr9Var.d;
                            qr9Var.d = i7 + 1;
                            obj2.c = i7;
                            arrayList2.add(obj2);
                        }
                        edit.apply();
                        nr7.f(qr9Var.c).k(311, new Object[0]);
                        SharedPreferences.Editor edit2 = qr9Var.d().edit();
                        long j = tL_savedRingtones.hash;
                        qr9.g = j;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j);
                        long currentTimeMillis = System.currentTimeMillis();
                        qr9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    qr9Var.b();
                    return;
                }
                return;
            case 2:
                qr9 qr9Var2 = (qr9) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    pr9 pr9Var2 = (pr9) arrayList3.get(i8);
                    if (pr9Var2 != null && ((TextUtils.isEmpty(pr9Var2.b) || !new File(pr9Var2.b).exists()) && (document2 = pr9Var2.a) != null)) {
                        vd4.H(qr9Var2.c);
                        File J = vd4.J(document2);
                        if (J == null || !J.exists()) {
                            gl.d3(new iq9(qr9Var2, document2, (byte) 3));
                        }
                    }
                }
                return;
            case 3:
                TLRPC.Document document4 = (TLRPC.Document) this.c;
                vd4.H(((qr9) this.b).c).Z(document4, document4, 0, 0);
                return;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = ((rr9) this.b).a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    nr7.e().k(296, 4, ve6.a0("TooLongError", null, 2131743687, new Object[0]), ve6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(fg7.s1(i9).l4.b1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    nr7.e().k(296, 4, ve6.a0("TooLargeError", null, 2131743688, new Object[0]), ve6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(fg7.s1(i9).l4.a1.f() / 1024)));
                    return;
                } else {
                    nr7.e().k(296, 4, ve6.a0("InvalidFormatError", null, 2131748927, new Object[0]), ve6.M0(2131751060, null));
                    return;
                }
            case 5:
                ((is9) this.b).Y((vt9) this.c);
                return;
            case 6:
                is9 is9Var = (is9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                is9Var.f();
                ls9 ls9Var = is9Var.w;
                if (ls9Var != null) {
                    long p = ls9Var.p();
                    ss9 ss9Var = is9Var.v;
                    if (ss9Var != null && p != Long.MAX_VALUE) {
                        ss9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = ss9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(ss9Var.y0);
                        }
                    }
                }
                is9Var.j();
                ls9 ls9Var2 = is9Var.w;
                if (ls9Var2 != null) {
                    ls9Var2.u();
                    is9Var.w = null;
                }
                if (is9Var.w0 > 0) {
                    is9Var.j.b("release waits for camera open results: pending=" + is9Var.w0);
                    is9Var.x0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 7:
                ss9 ss9Var2 = (ss9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                ss9Var2.getClass();
                try {
                    try {
                        ss9Var2.f();
                        ss9Var2.r0 = true;
                    } catch (RuntimeException e) {
                        ss9Var2.x0 = e;
                        ss9Var2.i();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 8:
                kc1 kc1Var = (kc1) this.b;
                iu9 iu9Var = (iu9) this.c;
                it9 it9Var = kc1Var.a;
                if (iu9Var.getWidth() <= 0) {
                    it9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new ba9(kc1Var, (byte) 19)).start();
                    return;
                }
                float width = iu9Var.getWidth() / it9Var.getWidth();
                ValueAnimator valueAnimator = kc1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                kc1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                kc1Var.x.addUpdateListener(new zl(kc1Var, it9Var.getScaleX(), width, ((iu9Var.getWidth() / 2.0f) + iu9Var.getX()) - ((it9Var.getWidth() / 2.0f) + it9Var.getX()), ((iu9Var.getHeight() / 2.0f) + iu9Var.getY()) - ((it9Var.getHeight() / 2.0f) + it9Var.getY()), (byte) 4));
                kc1Var.x.addListener(new ji8((Object) kc1Var, (Object) iu9Var, (byte) 12));
                kc1Var.x.setDuration(320L);
                kc1Var.x.setInterpolator(q53.h);
                kc1Var.w = iu9Var;
                kc1Var.x.start();
                return;
            case 9:
                vt9 vt9Var = (vt9) this.c;
                cu9 cu9Var = (cu9) ((wm8) this.b).b;
                cu9Var.S++;
                cu9Var.z = true;
                cu9Var.m.b("camera switch started: target=" + vt9Var);
                r rVar = (r) cu9Var.d.b;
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
                ut5 ut5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    ut5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    ut5Var.animate().cancel();
                    ut5Var.setAlpha(1.0f);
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
                ae4.b("RoundVideo camera flip started: facing=" + vt9Var + ", minimumDurationMs=580");
                rVar.z();
                cu9Var.o();
                return;
            case 10:
                wu9 wu9Var = (wu9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!wu9Var.w && wu9Var.P == nativeInstance) {
                    ae4.b("[LivePlayer] broadcast asks to rejoin");
                    wu9Var.Z = true;
                    wu9Var.P.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 11:
                wu9 wu9Var2 = (wu9) this.b;
                wu9Var2.a0 = (String) this.c;
                wu9Var2.N();
                return;
            case 12:
                ArrayList arrayList4 = (ArrayList) this.c;
                wu9 wu9Var3 = ((vu9) this.b).a;
                if (!wu9Var3.w) {
                    if (arrayList4.isEmpty()) {
                        wu9Var3.C(true);
                        return;
                    } else if (wu9Var3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        wu9Var3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = fg7.s1(wu9Var3.e).y1(wu9Var3.b);
                        wu9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size2 = arrayList4.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                        }
                        wu9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = wu9Var3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                dv9 dv9Var = (dv9) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!dv9Var.w && dv9Var.P) {
                    ae4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                    dv9Var.K();
                    return;
                }
                return;
            case 14:
                ArrayList arrayList5 = (ArrayList) this.c;
                dv9 dv9Var2 = ((bv9) this.b).a;
                if (!dv9Var2.w) {
                    if (arrayList5.isEmpty()) {
                        dv9Var2.C(true);
                        return;
                    }
                    dv9Var2.C(false);
                    if (dv9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        dv9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = fg7.s1(dv9Var2.e).y1(dv9Var2.b);
                        dv9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size3 = arrayList5.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList5.get(i3);
                            i3++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj4).channel));
                        }
                        dv9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = dv9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 15:
                gy9 gy9Var = (gy9) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((vi7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
                gl.d3(new ey9(gy9Var, (byte) 0));
                return;
            case 16:
                e0a e0aVar = (e0a) this.b;
                String str2 = (String) this.c;
                e0aVar.J = str2;
                if (e0aVar.r) {
                    e0aVar.f.g(str2, true, false, e0aVar.s, e0aVar.w, e0aVar.y, e0aVar.x, -1, 1);
                }
                int i11 = bgc.t0;
                ArrayList arrayList6 = new ArrayList(pw2.r(i11).f0);
                e0aVar.E = true;
                int i12 = e0aVar.G;
                e0aVar.G = i12 + 1;
                e0aVar.F = i12;
                e0aVar.f();
                Utilities.g.c(new tz0(e0aVar, str2, i12, arrayList6, i11, (byte) 8));
                return;
            case 17:
                ArrayList arrayList7 = (ArrayList) this.c;
                int i13 = ((l0a) this.b).m;
                try {
                    vi7.a0(i13).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = vi7.a0(i13).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList7.size() && i2 != 100) {
                            j0a j0aVar = (j0a) arrayList7.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, j0aVar.a);
                            executeFast2.bindInteger(2, j0aVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList7.size() > 100) {
                        SQLitePreparedStatement executeFast3 = vi7.a0(i13).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList7.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((j0a) arrayList7.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    vi7.a0(i13).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                    return;
                }
            case 18:
                b2a b2aVar = (b2a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList8 = b2aVar.L;
                if (!arrayList8.isEmpty() && (indexOf = arrayList8.indexOf(tL_sponsoredPeer)) >= 0 && (K = b2aVar.K()) < b2aVar.b()) {
                    arrayList8.remove(indexOf);
                    b2aVar.s(K + 1 + indexOf);
                    int size4 = b2aVar.k0.e.size();
                    int size5 = arrayList8.size();
                    if (b2aVar.H0) {
                        size4 = Math.min(3, size4);
                    }
                    if (size5 + size4 <= 0) {
                        b2aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((b2a) this.b).S();
                p31.b0((yk3) this.c).c(ve6.M0(2131754481, null)).j();
                return;
            case 20:
                q2a q2aVar = (q2a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                q2aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                q2aVar.getSendMessagesHelper().c0(message2.id);
                q2aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 21:
                ((SecretMediaViewer) this.b).L = false;
                ((rh8) this.c).a.v0(false, true);
                return;
            case 22:
                ((SecretMediaViewer) ((ap4) this.b).c).i((File) this.c);
                return;
            case 23:
                ((m3a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 24:
                h6a h6aVar = (h6a) this.b;
                h6aVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, h6aVar.M0));
                w5a w5aVar = h6aVar.V1;
                if (w5aVar != null) {
                    w5aVar.run();
                    return;
                }
                return;
            case 25:
                l6a l6aVar = (l6a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = l6aVar.T1;
                l6aVar.l2 = false;
                l6aVar.k2 = false;
                if (tLObject2 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    fg7.s1(l6aVar.a).j4(messages_messages.users, false);
                    fg7.s1(l6aVar.a).c4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList10 = messages_messages.messages;
                    int size6 = arrayList10.size();
                    int i14 = 0;
                    while (i14 < size6) {
                        TLRPC.Message message3 = arrayList10.get(i14);
                        i14++;
                        arrayList9.add(new a87(l6aVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList9.size() < messages_messages.count) {
                        z = true;
                    }
                    l6aVar.j2 = z;
                    l6aVar.i2 = messages_messages.next_rate;
                } else {
                    l6aVar.j2 = false;
                    l6aVar.i2 = 0;
                }
                l6aVar.f2.O(true);
                return;
            case 26:
                l6a l6aVar2 = (l6a) this.b;
                l6aVar2.A2 = false;
                l6aVar2.S1.addAll((ArrayList) this.c);
                l6aVar2.f2.O(true);
                return;
            case 27:
                h8a h8aVar = (h8a) this.b;
                h8aVar.f = null;
                u8a u8aVar = h8aVar.h;
                u8aVar.R = false;
                u8aVar.P.c = ((String) this.c).toLowerCase();
                u8aVar.e();
                return;
            case 28:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((nca) this.b).getMessagesController().W3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            default:
                nca ncaVar = (nca) this.b;
                a87 a87Var = (a87) this.c;
                if (a87Var != null && (message = a87Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        ncaVar.getNotificationCenter().k(50, Long.valueOf(a87.B0(a87Var.k)), of4.u(a87Var));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
