package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
public final class fy3 implements Runnable {
    public final byte a;
    public final Object b;

    public fy3(v84 v84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = v84Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        id4 id4Var;
        int i2;
        int i3;
        qd4 qd4Var;
        long j;
        ArrayList arrayList;
        int i4;
        TLRPC.Document document;
        int i5;
        int i6;
        int i7 = 0;
        switch (this.a) {
            case 0:
                e41.e();
                os8 os8Var = new os8((e) new zv0((a48) this.b), 14, false);
                os8Var.setOnDismissListener(new h5((byte) 6));
                os8Var.show();
                return;
            case 1:
                ((ry3) this.b).F();
                return;
            case 2:
                yy3 yy3Var = (yy3) this.b;
                ArrayList arrayList2 = yy3Var.w;
                ArrayList arrayList3 = yy3Var.s;
                zy3 zy3Var = yy3Var.O;
                kz3 kz3Var = zy3Var.s;
                int i8 = kz3.y1;
                rx6 d0 = rx6.d0(kz3Var.a);
                String str = yy3Var.I;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList j0 = d0.j0(7, false);
                    yy3Var.y = 0;
                    arrayList3.clear();
                    arrayList2.clear();
                    yy3Var.E.clear();
                    yy3Var.n.clear();
                    yy3Var.y++;
                    arrayList3.add(null);
                    arrayList2.add(0L);
                    arrayList3.addAll(j0);
                    yy3Var.y = j0.size() + yy3Var.y;
                    yy3Var.J = yy3Var.I;
                    yy3Var.f();
                    py3 py3Var = zy3Var.b;
                    int i9 = py3.r3;
                    py3Var.G1(0, 0);
                    zy3Var.f.c(false);
                    zy3Var.e.n(false);
                    return;
                } else if (zy3Var.a == 1 && ay3.d(yy3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = yy3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(kz3Var.a).sendRequest(tL_messages_getStickers, new xy3(yy3Var, str, (byte) 0));
                    return;
                } else {
                    String[] G0 = am.G0();
                    String[] strArr = yy3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        rx6.d0(kz3Var.a).O(G0, false);
                    }
                    yy3Var.K = G0;
                    d0.X(G0, yy3Var.I, false, new jw2(yy3Var, str, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 3:
                dz3 dz3Var = (dz3) ((d7) this.b).b;
                if (!dz3Var.n) {
                    dz3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 4:
                hz3 hz3Var = (hz3) ((gz3) this.b).b;
                ArrayList arrayList4 = hz3Var.o;
                if (!arrayList4.isEmpty()) {
                    hz3Var.l.e(true, 0.0f);
                    int i10 = hz3Var.k + 1;
                    hz3Var.k = i10;
                    if (i10 > arrayList4.size() - 1) {
                        hz3Var.k = 0;
                    }
                    nb9 nb9Var = hz3Var.j;
                    nb9Var.e((sc9) arrayList4.get(hz3Var.k));
                    hz3Var.j = hz3Var.i;
                    hz3Var.i = nb9Var;
                    hz3Var.p.invalidate();
                    return;
                }
                return;
            case 5:
                ((s04) this.b).a(true, true);
                return;
            case 6:
                x24 x24Var = (x24) this.b;
                if (x24Var.a0.getEmojiView() != null) {
                    y44 emojiView = x24Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = uz3.a;
                            int i11 = sparseIntArray.get(8);
                            if (i11 > 0) {
                                emojiView.Q.G0();
                                emojiView.V(i11);
                                emojiView.E(i11, am.M(-9.0f));
                                emojiView.j(0, null);
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 7:
                x34 x34Var = (x34) this.b;
                y34 y34Var = x34Var.a;
                if (!y34Var.G.W.G) {
                    ArrayList arrayList5 = new ArrayList();
                    y34Var.G.W.d(true);
                    y34Var.F(new g04(x34Var, arrayList5, (byte) 4), arrayList5, true);
                    return;
                }
                return;
            case 8:
                q34 q34Var = (q34) this.b;
                q34Var.x.f = true;
                q34Var.a(true);
                return;
            case 9:
                am.S3(((m44) this.b).h, true, true);
                return;
            case 10:
                a94 a94Var = (a94) this.b;
                ay4 ay4Var = a94Var.C;
                Context context = a94Var.e;
                String str2 = nkc.a;
                int generateAudioSessionId = q10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                ay4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((gpb) ay4Var.c).a.getLooper()) {
                    obj = ay4Var.e;
                } else {
                    if (myLooper == ((gpb) ay4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g5f.p(z);
                    obj = ay4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    ay4Var.f = valueOf;
                    hf0 hf0Var = new hf0(ay4Var, valueOf, (byte) 0);
                    gpb gpbVar = (gpb) ay4Var.c;
                    if (gpbVar.a.getLooper().getThread().isAlive()) {
                        gpbVar.e(hf0Var);
                    }
                    gpb gpbVar2 = a94Var.l.h;
                    fpb b = gpbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = gpbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                a94 a94Var2 = ((v84) this.b).a;
                a94Var2.q1(null);
                a94Var2.f1(0, 0);
                return;
            case 12:
                do8 do8Var = (do8) this.b;
                try {
                    synchronized (do8Var) {
                    }
                    do8Var.a.d(do8Var.c, do8Var.d);
                    do8Var.a(true);
                    return;
                } catch (m84 e) {
                    hod.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    xpb.f(e);
                    return;
                }
            case 13:
                new aza(((jj5) this.b).getContext()).show();
                return;
            case 14:
                int i12 = 0;
                xa4 xa4Var = (xa4) this.b;
                LongSparseArray longSparseArray = xa4Var.c;
                while (longSparseArray.size() > 0) {
                    int i13 = i12;
                    long keyAt = longSparseArray.keyAt(i13);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i13);
                    longSparseArray.removeAt(i13);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    xa4Var.d.addAll(arrayList6);
                    xcc xccVar = new xcc(xa4Var, keyAt, arrayList6, hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        xccVar.a(new ArrayList());
                    } else {
                        zk7 a0 = zk7.a0(xa4Var.a);
                        a0.a.b(new d13(a0, arrayList6, xccVar, (byte) 22));
                    }
                    i12 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ed4 ed4Var = (ed4) this.b;
                ed4Var.a(ed4Var.L);
                return;
            case 16:
                ((fd4) this.b).b();
                return;
            case 17:
                ((md4) this.b).a();
                return;
            case 18:
                sd4 sd4Var = (sd4) this.b;
                HashMap hashMap2 = sd4Var.c;
                ld4 ld4Var = sd4Var.a;
                String str3 = ld4Var.a;
                ArrayList arrayList7 = sd4Var.b;
                sd4Var.h = false;
                sd4Var.g = false;
                if (!sd4Var.f) {
                    sd4Var.b();
                    int i14 = djc.t0;
                    for (int i15 = 0; i15 < 4; i15++) {
                        if (str3.equals(nd4.i(i15))) {
                            i14 = i15;
                        }
                    }
                    int g = nd4.g(i14);
                    int size = arrayList7.size();
                    Iterator it = arrayList7.iterator();
                    while (it.hasNext()) {
                        qd4 qd4Var2 = (qd4) it.next();
                        int i16 = g - qd4Var2.j;
                        Integer num = qd4Var2.i;
                        if (num != null) {
                            i4 = num.intValue() / 1000;
                        } else {
                            i4 = 0;
                        }
                        if (i16 - i4 >= 3600) {
                            qd4Var2.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(qd4Var2.c));
                        }
                    }
                    if (arrayList7.size() < size) {
                        sd4Var.c();
                    }
                    if (!arrayList7.isEmpty()) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj2 = arrayList7.get(i17);
                            i17++;
                            qd4 qd4Var3 = (qd4) obj2;
                            int i18 = size2;
                            if (hashMap2.containsKey(Long.valueOf(qd4Var3.c))) {
                                arrayList = arrayList9;
                            } else {
                                arrayList = arrayList8;
                            }
                            arrayList.add(qd4Var3);
                            size2 = i18;
                        }
                        arrayList7.clear();
                        arrayList7.addAll(arrayList8);
                        arrayList7.addAll(arrayList9);
                        if (arrayList8.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(sd4Var.j, arrayList8.size());
                        }
                        for (int i19 = 0; i19 < min; i19++) {
                            qd4 qd4Var4 = (qd4) arrayList7.get(i19);
                            if (qd4Var4.g.equals("feed.likePost") || qd4Var4.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i19);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                        sd4Var.f = true;
                        int i20 = sd4Var.k + 1;
                        sd4Var.k = i20;
                        vf vfVar = new vf(sd4Var, i20, arrayList10, (byte) 5);
                        int i21 = -1;
                        for (int i22 = 0; i22 < 4; i22++) {
                            if (str3.equals(nd4.i(i22))) {
                                i21 = i22;
                            }
                        }
                        if (i21 < 0) {
                            nd4.e.postRunnable(new kd4(vfVar, (byte) 0), 0L);
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList10.size();
                            int i23 = 0;
                            while (i23 < size3) {
                                Object obj3 = arrayList10.get(i23);
                                int i24 = i23 + 1;
                                qd4 qd4Var5 = (qd4) obj3;
                                int i25 = i7;
                                long j2 = qd4Var5.a;
                                od4 od4Var = qd4Var5.f;
                                i = i25;
                                int i26 = qd4Var5.d;
                                int i27 = size3;
                                TLRPC.InputPeer j3 = nd4.j(i21, j2, qd4Var5.b, qd4Var5.k, qd4Var5.l);
                                if (j3 == null) {
                                    nd4.e.postRunnable(new kd4(vfVar, (byte) 1), 0L);
                                } else if (!qd4Var5.g.equals("feed.likePost") && !qd4Var5.g.equals("feed.dislikePost")) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i26;
                                    tL_inputFeedEvent.action = qd4Var5.g;
                                    tL_inputFeedEvent.surface = qd4Var5.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (od4Var != null) {
                                        String str4 = od4Var.c;
                                        if (str4 != null) {
                                            i2 = 4;
                                        } else {
                                            i2 = i;
                                        }
                                        Long l = od4Var.a;
                                        if (l != null) {
                                            i3 = 3;
                                        } else {
                                            i3 = i;
                                        }
                                        tL_inputFeedEvent.flags = 96 | i2 | i3;
                                        if (l != null) {
                                            qd4Var = qd4Var5;
                                            j = l.longValue();
                                        } else {
                                            qd4Var = qd4Var5;
                                            j = 0;
                                        }
                                        tL_inputFeedEvent.recommendation_id = j;
                                        tL_inputFeedEvent.recommendation_rank = od4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str4;
                                        qd4Var5 = qd4Var;
                                    }
                                    String str5 = qd4Var5.h;
                                    if (str5 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str5;
                                    }
                                    Integer num2 = qd4Var5.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = qd4Var5.j;
                                    tL_inputFeedEvent.random_id = qd4Var5.c;
                                    tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                                    i7 = i;
                                    size3 = i27;
                                    i23 = i24;
                                } else {
                                    TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                    TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                    tL_feed_dislikePost.peer = j3;
                                    tL_feed_likePost.peer = j3;
                                    tL_feed_dislikePost.msg_id = i26;
                                    tL_feed_likePost.msg_id = i26;
                                    tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                    if (qd4Var5.g.equals("feed.likePost")) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    }
                                    int[] iArr = {i};
                                    int i28 = i21;
                                    am.f3(new ad7(ld4Var, iArr, i28, tL_messages_reportFeedEvents, vfVar, (byte) 14));
                                    id4Var = new id4((byte) 1, i28, iArr);
                                    nd4.e.postRunnable(new ou6(sd4Var, i20, id4Var, arrayList10, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i7;
                            tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                            int[] iArr2 = {i};
                            int i282 = i21;
                            am.f3(new ad7(ld4Var, iArr2, i282, tL_messages_reportFeedEvents, vfVar, (byte) 14));
                            id4Var = new id4((byte) 1, i282, iArr2);
                            nd4.e.postRunnable(new ou6(sd4Var, i20, id4Var, arrayList10, (byte) 23), 60000L);
                            return;
                        }
                        id4Var = null;
                        nd4.e.postRunnable(new ou6(sd4Var, i20, id4Var, arrayList10, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 20:
                sf4 sf4Var = (sf4) this.b;
                sf4Var.c();
                try {
                    sf4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    sf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList11 = jwb.F;
                int size4 = arrayList11.size();
                for (int i29 = 0; i29 < size4; i29++) {
                    TLRPC.TL_theme tL_theme2 = ((iwb) arrayList11.get(i29)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            jwb.y1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 22:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((bh4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((uh4) this.b).k0(true);
                return;
            case 24:
                ((sh4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                rj4 rj4Var = (rj4) ((qj4) this.b).g;
                ArrayList arrayList12 = rj4Var.h;
                if (!djc.h(djc.t0).p()) {
                    for (int i30 = 0; i30 < arrayList12.size(); i30++) {
                        if (((nj4) arrayList12.get(i30)).e && i30 != 0) {
                            t82 t82Var = rj4Var.J;
                            rj4 rj4Var2 = (rj4) t82Var.e;
                            ArrayList arrayList13 = rj4Var2.h;
                            SparseIntArray sparseIntArray2 = rj4Var2.m0;
                            int size5 = arrayList13.size();
                            if (i30 >= 0 && i30 < size5) {
                                ArrayList T0 = li7.s1(djc.t0).T0();
                                int i31 = sparseIntArray2.get(i30);
                                int i32 = ((nj4) arrayList13.get(i30)).a;
                                for (int i33 = i30 - 1; i33 >= 0; i33--) {
                                    sparseIntArray2.put(i33 + 1, sparseIntArray2.get(i33));
                                }
                                qh7 qh7Var = (qh7) T0.remove(i30);
                                qh7Var.f = 0;
                                T0.add(0, qh7Var);
                                sparseIntArray2.put(0, i31);
                                arrayList13.add(0, (nj4) arrayList13.remove(i30));
                                ((nj4) arrayList13.get(0)).a = i32;
                                for (int i34 = 0; i34 <= i30; i34++) {
                                    ((nj4) arrayList13.get(i34)).a = i34;
                                    ((qh7) T0.get(i34)).f = i34;
                                }
                                for (int i35 = 0; i35 <= i30; i35++) {
                                    if (rj4Var2.L == i35) {
                                        if (i35 == i30) {
                                            i6 = 0;
                                        } else {
                                            i6 = i35 + 1;
                                        }
                                        rj4Var2.M = i6;
                                        rj4Var2.L = i6;
                                    }
                                    if (rj4Var2.s0 == i35) {
                                        if (i35 == i30) {
                                            i5 = 0;
                                        } else {
                                            i5 = i35 + 1;
                                        }
                                        rj4Var2.t0 = i5;
                                        rj4Var2.s0 = i5;
                                    }
                                }
                                t82Var.j(i30, 0);
                                rj4Var2.K.j(((nj4) arrayList13.get(i30)).a, i32);
                                rj4Var2.o();
                                rj4Var2.E = true;
                                rj4Var2.G.setItemAnimator(rj4Var2.u0);
                            }
                            rj4Var.G.z0(0);
                            rj4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 26:
                kk4 kk4Var = (kk4) this.b;
                am.r(kk4Var.o0);
                kk4Var.a.a(false, true);
                return;
            case 27:
                kk4 kk4Var2 = ((yj4) this.b).a;
                kk4Var2.h(kk4Var2.F, kk4Var2.G, kk4Var2.I, kk4Var2.H, kk4Var2.E, kk4Var2.K, kk4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((bv) this.b).h3).getMessagesController().q3();
                return;
            default:
                pk4 pk4Var = (pk4) this.b;
                pk4Var.s.a();
                pk4Var.n.invalidate();
                pk4Var.I.h0(true);
                return;
        }
    }

    public fy3(k94 k94Var, do8 do8Var) {
        this.a = (byte) 12;
        this.b = do8Var;
    }

    public fy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
