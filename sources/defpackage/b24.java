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
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
public final class b24 implements Runnable {
    public final byte a;
    public final Object b;

    public b24(pc4 pc4Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 10;
        this.b = pc4Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        int i2;
        vh4 vh4Var;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        lh4 lh4Var;
        int i3;
        int i4;
        long j;
        ArrayList arrayList;
        int i5;
        TLRPC.Document document;
        int i6;
        int i7;
        int i8 = 0;
        switch (this.a) {
            case 0:
                ((c24) this.b).F();
                return;
            case 1:
                j24 j24Var = (j24) this.b;
                ArrayList arrayList2 = j24Var.w;
                ArrayList arrayList3 = j24Var.s;
                k24 k24Var = j24Var.R;
                v24 v24Var = k24Var.s;
                int i9 = v24.B1;
                l47 d0 = l47.d0(v24Var.a);
                String str = j24Var.L;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList j0 = d0.j0(7, false);
                    j24Var.y = 0;
                    arrayList3.clear();
                    arrayList2.clear();
                    j24Var.H.clear();
                    j24Var.n.clear();
                    j24Var.y++;
                    arrayList3.add(null);
                    arrayList2.add(0L);
                    arrayList3.addAll(j0);
                    j24Var.y = j0.size() + j24Var.y;
                    j24Var.M = j24Var.L;
                    j24Var.f();
                    z14 z14Var = k24Var.b;
                    int i10 = z14.s3;
                    z14Var.G1(0, 0);
                    k24Var.f.c(false);
                    k24Var.e.n(false);
                    return;
                } else if (k24Var.a == 1 && m14.d(j24Var.L)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = j24Var.L;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(v24Var.a).sendRequest(tL_messages_getStickers, new i24(j24Var, str, (byte) 0));
                    return;
                } else {
                    String[] G0 = cm.G0();
                    String[] strArr = j24Var.N;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        l47.d0(v24Var.a).O(G0, false);
                    }
                    j24Var.N = G0;
                    d0.X(G0, j24Var.L, false, new by2(j24Var, str, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 2:
                o24 o24Var = (o24) ((d7) this.b).b;
                if (!o24Var.n) {
                    o24Var.r.setVisibility(8);
                    return;
                }
                return;
            case 3:
                s24 s24Var = (s24) ((r24) this.b).b;
                ArrayList arrayList4 = s24Var.o;
                if (!arrayList4.isEmpty()) {
                    s24Var.l.e(true, 0.0f);
                    int i11 = s24Var.k + 1;
                    s24Var.k = i11;
                    if (i11 > arrayList4.size() - 1) {
                        s24Var.k = 0;
                    }
                    qj9 qj9Var = s24Var.j;
                    qj9Var.e((vk9) arrayList4.get(s24Var.k));
                    s24Var.j = s24Var.i;
                    s24Var.i = qj9Var;
                    s24Var.p.invalidate();
                    return;
                }
                return;
            case 4:
                ((d44) this.b).a(true, true);
                return;
            case 5:
                i64 i64Var = (i64) this.b;
                if (i64Var.d0.getEmojiView() != null) {
                    i84 emojiView = i64Var.d0.getEmojiView();
                    if (!emojiView.j0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.V.s;
                            char[] cArr = f34.a;
                            int i12 = sparseIntArray.get(8);
                            if (i12 > 0) {
                                emojiView.T.I0();
                                emojiView.U(i12);
                                emojiView.D(i12, cm.M(-9.0f));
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
            case 6:
                h74 h74Var = (h74) this.b;
                i74 i74Var = h74Var.a;
                if (!h74Var.a()) {
                    ArrayList arrayList5 = new ArrayList();
                    i74Var.J.c0.d(true);
                    i74Var.F(new s34(h74Var, arrayList5, (byte) 4), arrayList5, true);
                    return;
                }
                return;
            case 7:
                a74 a74Var = (a74) this.b;
                a74Var.x.f = true;
                a74Var.a(true);
                return;
            case 8:
                cm.S3(((w74) this.b).h, true, true);
                return;
            case 9:
                vc4 vc4Var = (vc4) this.b;
                u25 u25Var = vc4Var.C;
                Context context = vc4Var.e;
                String str2 = ovc.a;
                int generateAudioSessionId = a20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                u25Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((fzb) u25Var.c).a.getLooper()) {
                    obj = u25Var.e;
                } else {
                    if (myLooper == ((fzb) u25Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nif.q(z);
                    obj = u25Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    u25Var.f = valueOf;
                    tf0 tf0Var = new tf0(u25Var, valueOf, (byte) 0);
                    fzb fzbVar = (fzb) u25Var.c;
                    if (fzbVar.a.getLooper().getThread().isAlive()) {
                        fzbVar.f(tf0Var);
                    }
                    fzb fzbVar2 = vc4Var.l.h;
                    ezb b = fzbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = fzbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 10:
                vc4 vc4Var2 = ((pc4) this.b).a;
                vc4Var2.t1(null);
                vc4Var2.g1(0, 0);
                return;
            case 11:
                aw8 aw8Var = (aw8) this.b;
                try {
                    synchronized (aw8Var) {
                    }
                    aw8Var.a.d(aw8Var.c, aw8Var.d);
                    aw8Var.a(true);
                    return;
                } catch (dc4 e) {
                    v0e.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    nhc.n(e);
                    return;
                }
            case 12:
                new j8b(((pd4) this.b).getContext()).show();
                return;
            case 13:
                oe4 oe4Var = (oe4) this.b;
                ((pyc) oe4Var.a).f(new me4(oe4Var, (byte) 5), true);
                return;
            case 14:
                int i13 = 0;
                bf4 bf4Var = (bf4) this.b;
                LongSparseArray longSparseArray = bf4Var.c;
                while (longSparseArray.size() > 0) {
                    int i14 = i13;
                    long keyAt = longSparseArray.keyAt(i14);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i14);
                    longSparseArray.removeAt(i14);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    bf4Var.d.addAll(arrayList6);
                    rnc rncVar = new rnc(bf4Var, keyAt, arrayList6, hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        rncVar.a(new ArrayList());
                    } else {
                        sr7 a0 = sr7.a0(bf4Var.a);
                        a0.a.b(new l43(a0, arrayList6, rncVar, (byte) 21));
                    }
                    i13 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ih4 ih4Var = (ih4) this.b;
                ih4Var.a(ih4Var.O);
                return;
            case 16:
                ((jh4) this.b).b();
                return;
            case 17:
                ((ph4) this.b).a();
                return;
            case 18:
                vh4 vh4Var2 = (vh4) this.b;
                HashMap hashMap2 = vh4Var2.c;
                oh4 oh4Var = vh4Var2.a;
                String str3 = oh4Var.a;
                ArrayList arrayList7 = vh4Var2.b;
                vh4Var2.h = false;
                vh4Var2.g = false;
                if (!vh4Var2.f) {
                    vh4Var2.b();
                    int i15 = ztc.w0;
                    for (int i16 = 0; i16 < 4; i16++) {
                        if (str3.equals(qh4.i(i16))) {
                            i15 = i16;
                        }
                    }
                    int g = qh4.g(i15);
                    int size = arrayList7.size();
                    Iterator it = arrayList7.iterator();
                    while (it.hasNext()) {
                        th4 th4Var = (th4) it.next();
                        int i17 = g - th4Var.j;
                        Integer num = th4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i17 - i5 >= 3600) {
                            th4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(th4Var.c));
                        }
                    }
                    if (arrayList7.size() < size) {
                        vh4Var2.c();
                    }
                    if (!arrayList7.isEmpty()) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            Object obj2 = arrayList7.get(i18);
                            i18++;
                            th4 th4Var2 = (th4) obj2;
                            int i19 = size2;
                            if (hashMap2.containsKey(Long.valueOf(th4Var2.c))) {
                                arrayList = arrayList9;
                            } else {
                                arrayList = arrayList8;
                            }
                            arrayList.add(th4Var2);
                            size2 = i19;
                        }
                        arrayList7.clear();
                        arrayList7.addAll(arrayList8);
                        arrayList7.addAll(arrayList9);
                        if (arrayList8.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(vh4Var2.j, arrayList8.size());
                        }
                        for (int i20 = 0; i20 < min; i20++) {
                            th4 th4Var3 = (th4) arrayList7.get(i20);
                            if (th4Var3.g.equals("feed.likePost") || th4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i20);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                        vh4Var2.f = true;
                        int i21 = vh4Var2.k + 1;
                        vh4Var2.k = i21;
                        xf xfVar = new xf(vh4Var2, i21, arrayList10, (byte) 5);
                        int i22 = -1;
                        for (int i23 = 0; i23 < 4; i23++) {
                            if (str3.equals(qh4.i(i23))) {
                                i22 = i23;
                            }
                        }
                        if (i22 < 0) {
                            qh4.e.postRunnable(new nh4(xfVar, (byte) 0), 0L);
                            i = i21;
                            vh4Var = vh4Var2;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList10.size();
                            int i24 = 0;
                            while (i24 < size3) {
                                Object obj3 = arrayList10.get(i24);
                                int i25 = i24 + 1;
                                th4 th4Var4 = (th4) obj3;
                                int i26 = i8;
                                long j2 = th4Var4.a;
                                rh4 rh4Var = th4Var4.f;
                                i2 = i26;
                                int i27 = th4Var4.d;
                                vh4Var = vh4Var2;
                                int i28 = size3;
                                i = i21;
                                TLRPC.InputPeer j3 = qh4.j(i22, j2, th4Var4.b, th4Var4.k, th4Var4.l);
                                if (j3 == null) {
                                    qh4.e.postRunnable(new nh4(xfVar, (byte) 1), 0L);
                                } else if (!th4Var4.g.equals("feed.likePost") && !th4Var4.g.equals("feed.dislikePost")) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i27;
                                    tL_inputFeedEvent.action = th4Var4.g;
                                    tL_inputFeedEvent.surface = th4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (rh4Var != null) {
                                        String str4 = rh4Var.c;
                                        if (str4 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = i2;
                                        }
                                        Long l = rh4Var.a;
                                        if (l != null) {
                                            i4 = 3;
                                        } else {
                                            i4 = i2;
                                        }
                                        tL_inputFeedEvent.flags = 96 | i3 | i4;
                                        if (l != null) {
                                            j = l.longValue();
                                        } else {
                                            j = 0;
                                        }
                                        tL_inputFeedEvent.recommendation_id = j;
                                        tL_inputFeedEvent.recommendation_rank = rh4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str4;
                                    }
                                    String str5 = th4Var4.h;
                                    if (str5 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str5;
                                    }
                                    Integer num2 = th4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = th4Var4.j;
                                    tL_inputFeedEvent.random_id = th4Var4.c;
                                    tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                                    vh4Var2 = vh4Var;
                                    i8 = i2;
                                    size3 = i28;
                                    i24 = i25;
                                    i21 = i;
                                } else {
                                    TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                    TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                    tL_feed_dislikePost.peer = j3;
                                    tL_feed_likePost.peer = j3;
                                    tL_feed_dislikePost.msg_id = i27;
                                    tL_feed_likePost.msg_id = i27;
                                    tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                    if (th4Var4.g.equals("feed.likePost")) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    }
                                    int[] iArr = {i2};
                                    cm.f3(new tj7(oh4Var, iArr, i22, tL_messages_reportFeedEvents, xfVar, (byte) 14));
                                    lh4Var = new lh4((byte) 1, i22, iArr);
                                    qh4.e.postRunnable(new i17(vh4Var, i, lh4Var, arrayList10, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i21;
                            i2 = i8;
                            vh4Var = vh4Var2;
                            tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                            int[] iArr2 = {i2};
                            cm.f3(new tj7(oh4Var, iArr2, i22, tL_messages_reportFeedEvents, xfVar, (byte) 14));
                            lh4Var = new lh4((byte) 1, i22, iArr2);
                            qh4.e.postRunnable(new i17(vh4Var, i, lh4Var, arrayList10, (byte) 23), 60000L);
                            return;
                        }
                        lh4Var = null;
                        qh4.e.postRunnable(new i17(vh4Var, i, lh4Var, arrayList10, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 20:
                xj4 xj4Var = (xj4) this.b;
                xj4Var.c();
                try {
                    xj4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    xj4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList11 = j6c.F;
                int size4 = arrayList11.size();
                for (int i29 = 0; i29 < size4; i29++) {
                    TLRPC.TL_theme tL_theme2 = ((i6c) arrayList11.get(i29)).J;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            j6c.w1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 22:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((gl4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((zl4) this.b).q0(true);
                return;
            case 24:
                ((xl4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                wn4 wn4Var = (wn4) ((vn4) this.b).g;
                ArrayList arrayList12 = wn4Var.h;
                if (!ztc.h(ztc.w0).p()) {
                    for (int i30 = 0; i30 < arrayList12.size(); i30++) {
                        if (((sn4) arrayList12.get(i30)).e && i30 != 0) {
                            w92 w92Var = wn4Var.M;
                            wn4 wn4Var2 = (wn4) w92Var.e;
                            ArrayList arrayList13 = wn4Var2.h;
                            SparseIntArray sparseIntArray2 = wn4Var2.p0;
                            int size5 = arrayList13.size();
                            if (i30 >= 0 && i30 < size5) {
                                ArrayList T0 = ep7.s1(ztc.w0).T0();
                                int i31 = sparseIntArray2.get(i30);
                                int i32 = ((sn4) arrayList13.get(i30)).a;
                                for (int i33 = i30 - 1; i33 >= 0; i33--) {
                                    sparseIntArray2.put(i33 + 1, sparseIntArray2.get(i33));
                                }
                                ko7 ko7Var = (ko7) T0.remove(i30);
                                ko7Var.f = 0;
                                T0.add(0, ko7Var);
                                sparseIntArray2.put(0, i31);
                                arrayList13.add(0, (sn4) arrayList13.remove(i30));
                                ((sn4) arrayList13.get(0)).a = i32;
                                for (int i34 = 0; i34 <= i30; i34++) {
                                    ((sn4) arrayList13.get(i34)).a = i34;
                                    ((ko7) T0.get(i34)).f = i34;
                                }
                                for (int i35 = 0; i35 <= i30; i35++) {
                                    if (wn4Var2.O == i35) {
                                        if (i35 == i30) {
                                            i7 = 0;
                                        } else {
                                            i7 = i35 + 1;
                                        }
                                        wn4Var2.P = i7;
                                        wn4Var2.O = i7;
                                    }
                                    if (wn4Var2.v0 == i35) {
                                        if (i35 == i30) {
                                            i6 = 0;
                                        } else {
                                            i6 = i35 + 1;
                                        }
                                        wn4Var2.w0 = i6;
                                        wn4Var2.v0 = i6;
                                    }
                                }
                                w92Var.j(i30, 0);
                                wn4Var2.N.l(((sn4) arrayList13.get(i30)).a, i32);
                                wn4Var2.o();
                                wn4Var2.H = true;
                                wn4Var2.J.setItemAnimator(wn4Var2.x0);
                            }
                            wn4Var.J.B0(0);
                            wn4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 26:
                po4 po4Var = (po4) this.b;
                cm.r(po4Var.r0);
                po4Var.a.a(false, true);
                return;
            case 27:
                po4 po4Var2 = ((do4) this.b).a;
                po4Var2.h(po4Var2.I, po4Var2.J, po4Var2.L, po4Var2.K, po4Var2.H, po4Var2.N, po4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((ev) this.b).k3).getMessagesController().q3();
                return;
            default:
                vo4 vo4Var = (vo4) this.b;
                vo4Var.s.a();
                vo4Var.n.invalidate();
                vo4Var.L.n0(true);
                return;
        }
    }

    public b24(fd4 fd4Var, aw8 aw8Var) {
        this.a = (byte) 11;
        this.b = aw8Var;
    }

    public b24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
