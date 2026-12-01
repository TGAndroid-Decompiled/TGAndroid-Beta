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
public final class fq9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public fq9(Object obj, Object obj2, byte b) {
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
                qq9 m = ((nq9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m != null) {
                    tk9 tk9Var = m.a;
                    tk9Var.O();
                    tk9Var.setSelection(tk9Var.length());
                    return;
                }
                return;
            case 1:
                nr9 nr9Var = (nr9) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    if (tLObject instanceof TL_account.TL_savedRingtonesNotModified) {
                        nr9Var.f(true);
                    } else if (tLObject instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject;
                        ArrayList<TLRPC.Document> arrayList = tL_savedRingtones.ringtones;
                        ArrayList arrayList2 = nr9Var.e;
                        if (!nr9Var.f) {
                            nr9Var.f(false);
                            nr9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList2.get(i5);
                            i5++;
                            mr9 mr9Var = (mr9) obj;
                            if (mr9Var.b != null && (document = mr9Var.a) != null) {
                                hashMap.put(Long.valueOf(document.id), mr9Var.b);
                            }
                        }
                        arrayList2.clear();
                        SharedPreferences d = nr9Var.d();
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
                            int i7 = nr9Var.d;
                            nr9Var.d = i7 + 1;
                            obj2.c = i7;
                            arrayList2.add(obj2);
                        }
                        edit.apply();
                        kr7.f(nr9Var.c).k(311, new Object[0]);
                        SharedPreferences.Editor edit2 = nr9Var.d().edit();
                        long j = tL_savedRingtones.hash;
                        nr9.g = j;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j);
                        long currentTimeMillis = System.currentTimeMillis();
                        nr9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    nr9Var.b();
                    return;
                }
                return;
            case 2:
                nr9 nr9Var2 = (nr9) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    mr9 mr9Var2 = (mr9) arrayList3.get(i8);
                    if (mr9Var2 != null && ((TextUtils.isEmpty(mr9Var2.b) || !new File(mr9Var2.b).exists()) && (document2 = mr9Var2.a) != null)) {
                        ud4.H(nr9Var2.c);
                        File J = ud4.J(document2);
                        if (J == null || !J.exists()) {
                            gl.d3(new fq9(nr9Var2, document2, (byte) 3));
                        }
                    }
                }
                return;
            case 3:
                TLRPC.Document document4 = (TLRPC.Document) this.c;
                ud4.H(((nr9) this.b).c).Z(document4, document4, 0, 0);
                return;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = ((or9) this.b).a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    kr7.e().k(296, 4, ue6.a0("TooLongError", null, 2131743687, new Object[0]), ue6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(fg7.s1(i9).l4.b1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    kr7.e().k(296, 4, ue6.a0("TooLargeError", null, 2131743688, new Object[0]), ue6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(fg7.s1(i9).l4.a1.f() / 1024)));
                    return;
                } else {
                    kr7.e().k(296, 4, ue6.a0("InvalidFormatError", null, 2131748927, new Object[0]), ue6.M0(2131751060, null));
                    return;
                }
            case 5:
                ((fs9) this.b).Y((st9) this.c);
                return;
            case 6:
                fs9 fs9Var = (fs9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                fs9Var.f();
                is9 is9Var = fs9Var.w;
                if (is9Var != null) {
                    long p = is9Var.p();
                    ps9 ps9Var = fs9Var.v;
                    if (ps9Var != null && p != Long.MAX_VALUE) {
                        ps9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = ps9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(ps9Var.y0);
                        }
                    }
                }
                fs9Var.j();
                is9 is9Var2 = fs9Var.w;
                if (is9Var2 != null) {
                    is9Var2.u();
                    fs9Var.w = null;
                }
                if (fs9Var.w0 > 0) {
                    fs9Var.j.b("release waits for camera open results: pending=" + fs9Var.w0);
                    fs9Var.x0 = handlerThread;
                    return;
                }
                handlerThread.quitSafely();
                return;
            case 7:
                ps9 ps9Var2 = (ps9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                ps9Var2.getClass();
                try {
                    try {
                        ps9Var2.f();
                        ps9Var2.r0 = true;
                    } catch (RuntimeException e) {
                        ps9Var2.x0 = e;
                        ps9Var2.i();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 8:
                kc1 kc1Var = (kc1) this.b;
                fu9 fu9Var = (fu9) this.c;
                ft9 ft9Var = kc1Var.a;
                if (fu9Var.getWidth() <= 0) {
                    ft9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new r89(kc1Var, (byte) 21)).start();
                    return;
                }
                float width = fu9Var.getWidth() / ft9Var.getWidth();
                ValueAnimator valueAnimator = kc1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                kc1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                kc1Var.x.addUpdateListener(new zl(kc1Var, ft9Var.getScaleX(), width, ((fu9Var.getWidth() / 2.0f) + fu9Var.getX()) - ((ft9Var.getWidth() / 2.0f) + ft9Var.getX()), ((fu9Var.getHeight() / 2.0f) + fu9Var.getY()) - ((ft9Var.getHeight() / 2.0f) + ft9Var.getY()), (byte) 4));
                kc1Var.x.addListener(new gi8((Object) kc1Var, (Object) fu9Var, (byte) 12));
                kc1Var.x.setDuration(320L);
                kc1Var.x.setInterpolator(q53.h);
                kc1Var.w = fu9Var;
                kc1Var.x.start();
                return;
            case 9:
                st9 st9Var = (st9) this.c;
                zt9 zt9Var = (zt9) ((tm8) this.b).b;
                zt9Var.S++;
                zt9Var.z = true;
                zt9Var.m.b("camera switch started: target=" + st9Var);
                r rVar = (r) zt9Var.d.b;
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
                zd4.b("RoundVideo camera flip started: facing=" + st9Var + ", minimumDurationMs=580");
                rVar.z();
                zt9Var.o();
                return;
            case 10:
                tu9 tu9Var = (tu9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!tu9Var.w && tu9Var.P == nativeInstance) {
                    zd4.b("[LivePlayer] broadcast asks to rejoin");
                    tu9Var.Z = true;
                    tu9Var.P.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 11:
                tu9 tu9Var2 = (tu9) this.b;
                tu9Var2.a0 = (String) this.c;
                tu9Var2.N();
                return;
            case 12:
                ArrayList arrayList4 = (ArrayList) this.c;
                tu9 tu9Var3 = ((su9) this.b).a;
                if (!tu9Var3.w) {
                    if (arrayList4.isEmpty()) {
                        tu9Var3.C(true);
                        return;
                    } else if (tu9Var3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        tu9Var3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = fg7.s1(tu9Var3.e).y1(tu9Var3.b);
                        tu9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size2 = arrayList4.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                        }
                        tu9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = tu9Var3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                av9 av9Var = (av9) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!av9Var.w && av9Var.P) {
                    zd4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                    av9Var.K();
                    return;
                }
                return;
            case 14:
                ArrayList arrayList5 = (ArrayList) this.c;
                av9 av9Var2 = ((yu9) this.b).a;
                if (!av9Var2.w) {
                    if (arrayList5.isEmpty()) {
                        av9Var2.C(true);
                        return;
                    }
                    av9Var2.C(false);
                    if (av9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        av9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = fg7.s1(av9Var2.e).y1(av9Var2.b);
                        av9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size3 = arrayList5.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList5.get(i3);
                            i3++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj4).channel));
                        }
                        av9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = av9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 15:
                dy9 dy9Var = (dy9) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((ui7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                gl.d3(new by9(dy9Var, (byte) 0));
                return;
            case 16:
                b0a b0aVar = (b0a) this.b;
                String str2 = (String) this.c;
                b0aVar.J = str2;
                if (b0aVar.r) {
                    b0aVar.f.g(str2, true, false, b0aVar.s, b0aVar.w, b0aVar.y, b0aVar.x, -1, 1);
                }
                int i11 = yfc.t0;
                ArrayList arrayList6 = new ArrayList(pw2.r(i11).f0);
                b0aVar.E = true;
                int i12 = b0aVar.G;
                b0aVar.G = i12 + 1;
                b0aVar.F = i12;
                b0aVar.f();
                Utilities.g.c(new tz0(b0aVar, str2, i12, arrayList6, i11, (byte) 8));
                return;
            case 17:
                ArrayList arrayList7 = (ArrayList) this.c;
                int i13 = ((i0a) this.b).m;
                try {
                    ui7.a0(i13).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = ui7.a0(i13).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList7.size() && i2 != 100) {
                            g0a g0aVar = (g0a) arrayList7.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, g0aVar.a);
                            executeFast2.bindInteger(2, g0aVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList7.size() > 100) {
                        SQLitePreparedStatement executeFast3 = ui7.a0(i13).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList7.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((g0a) arrayList7.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    ui7.a0(i13).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            case 18:
                y1a y1aVar = (y1a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList8 = y1aVar.L;
                if (!arrayList8.isEmpty() && (indexOf = arrayList8.indexOf(tL_sponsoredPeer)) >= 0 && (K = y1aVar.K()) < y1aVar.b()) {
                    arrayList8.remove(indexOf);
                    y1aVar.s(K + 1 + indexOf);
                    int size4 = y1aVar.k0.e.size();
                    int size5 = arrayList8.size();
                    if (y1aVar.H0) {
                        size4 = Math.min(3, size4);
                    }
                    if (size5 + size4 <= 0) {
                        y1aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((y1a) this.b).S();
                p31.b0((yk3) this.c).c(ue6.M0(2131754481, null)).j();
                return;
            case 20:
                n2a n2aVar = (n2a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                n2aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                n2aVar.getSendMessagesHelper().c0(message2.id);
                n2aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 21:
                ((SecretMediaViewer) this.b).L = false;
                ((oh8) this.c).a.v0(false, true);
                return;
            case 22:
                ((SecretMediaViewer) ((zo4) this.b).c).i((File) this.c);
                return;
            case 23:
                ((j3a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 24:
                e6a e6aVar = (e6a) this.b;
                e6aVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, e6aVar.M0));
                t5a t5aVar = e6aVar.V1;
                if (t5aVar != null) {
                    t5aVar.run();
                    return;
                }
                return;
            case 25:
                i6a i6aVar = (i6a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = i6aVar.T1;
                i6aVar.l2 = false;
                i6aVar.k2 = false;
                if (tLObject2 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    fg7.s1(i6aVar.a).j4(messages_messages.users, false);
                    fg7.s1(i6aVar.a).c4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList10 = messages_messages.messages;
                    int size6 = arrayList10.size();
                    int i14 = 0;
                    while (i14 < size6) {
                        TLRPC.Message message3 = arrayList10.get(i14);
                        i14++;
                        arrayList9.add(new z77(i6aVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList9.size() < messages_messages.count) {
                        z = true;
                    }
                    i6aVar.j2 = z;
                    i6aVar.i2 = messages_messages.next_rate;
                } else {
                    i6aVar.j2 = false;
                    i6aVar.i2 = 0;
                }
                i6aVar.f2.O(true);
                return;
            case 26:
                i6a i6aVar2 = (i6a) this.b;
                i6aVar2.A2 = false;
                i6aVar2.S1.addAll((ArrayList) this.c);
                i6aVar2.f2.O(true);
                return;
            case 27:
                e8a e8aVar = (e8a) this.b;
                e8aVar.f = null;
                r8a r8aVar = e8aVar.h;
                r8aVar.R = false;
                r8aVar.P.c = ((String) this.c).toLowerCase();
                r8aVar.e();
                return;
            case 28:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((kca) this.b).getMessagesController().W3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            default:
                kca kcaVar = (kca) this.b;
                z77 z77Var = (z77) this.c;
                if (z77Var != null && (message = z77Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        kcaVar.getNotificationCenter().k(50, Long.valueOf(z77.B0(z77Var.k)), nf4.u(z77Var));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
