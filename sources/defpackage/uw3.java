package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.CancellationSignal;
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
public final class uw3 implements Runnable {
    public final byte a;
    public final Object b;

    public uw3(w64 w64Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 9;
        this.b = w64Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        va4 va4Var;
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
                ww3 ww3Var = (ww3) this.b;
                ArrayList arrayList2 = ww3Var.w;
                ArrayList arrayList3 = ww3Var.s;
                xw3 xw3Var = ww3Var.O;
                ix3 ix3Var = xw3Var.s;
                int i9 = ix3.C1;
                ot6 d0 = ot6.d0(ix3Var.a);
                String str = ww3Var.I;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList j0 = d0.j0(7, false);
                    ww3Var.y = 0;
                    arrayList3.clear();
                    arrayList2.clear();
                    ww3Var.E.clear();
                    ww3Var.n.clear();
                    ww3Var.y++;
                    arrayList3.add(null);
                    arrayList2.add(0L);
                    arrayList3.addAll(j0);
                    ww3Var.y = j0.size() + ww3Var.y;
                    ww3Var.J = ww3Var.I;
                    ww3Var.f();
                    mw3 mw3Var = xw3Var.b;
                    int i10 = mw3.q3;
                    mw3Var.C1(0, 0);
                    xw3Var.f.c(false);
                    xw3Var.e.n(false);
                    return;
                } else if (xw3Var.a == 1 && yv3.d(ww3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = ww3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(ix3Var.a).sendRequest(tL_messages_getStickers, new vw3(ww3Var, str, (byte) 0));
                    return;
                } else {
                    String[] G0 = gl.G0();
                    String[] strArr = ww3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        ot6.d0(ix3Var.a).O(G0, false);
                    }
                    ww3Var.K = G0;
                    d0.X(G0, ww3Var.I, false, new ou2(ww3Var, str, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 1:
                bx3 bx3Var = (bx3) ((b7) this.b).b;
                if (!bx3Var.n) {
                    bx3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 2:
                fx3 fx3Var = (fx3) ((ex3) this.b).b;
                ArrayList arrayList4 = fx3Var.o;
                if (!arrayList4.isEmpty()) {
                    fx3Var.l.e(true, 0.0f);
                    int i11 = fx3Var.k + 1;
                    fx3Var.k = i11;
                    if (i11 > arrayList4.size() - 1) {
                        fx3Var.k = 0;
                    }
                    x59 x59Var = fx3Var.j;
                    x59Var.e((e79) arrayList4.get(fx3Var.k));
                    fx3Var.j = fx3Var.i;
                    fx3Var.i = x59Var;
                    fx3Var.p.invalidate();
                    return;
                }
                return;
            case 3:
                ((qy3) this.b).a(true, true);
                return;
            case 4:
                w04 w04Var = (w04) this.b;
                if (w04Var.a0.getEmojiView() != null) {
                    x24 emojiView = w04Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = sx3.a;
                            int i12 = sparseIntArray.get(8);
                            if (i12 > 0) {
                                emojiView.Q.F0();
                                emojiView.U(i12);
                                emojiView.E(i12, gl.M(-9.0f));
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
            case 5:
                w14 w14Var = (w14) this.b;
                x14 x14Var = w14Var.a;
                if (!x14Var.G.W.G) {
                    ArrayList arrayList5 = new ArrayList();
                    x14Var.G.W.d(true);
                    x14Var.F(new ey3(w14Var, arrayList5, (byte) 4), arrayList5, true);
                    return;
                }
                return;
            case 6:
                p14 p14Var = (p14) this.b;
                p14Var.x.f = true;
                p14Var.a(true);
                return;
            case 7:
                gl.Q3(((l24) this.b).h, true, true);
                return;
            case 8:
                b74 b74Var = (b74) this.b;
                ko koVar = b74Var.C;
                Context context = b74Var.e;
                String str2 = xec.a;
                int generateAudioSessionId = i00.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                koVar.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((njb) koVar.c).a.getLooper()) {
                    obj = koVar.e;
                } else {
                    if (myLooper == ((njb) koVar.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yye.p(z);
                    obj = koVar.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    koVar.f = valueOf;
                    zd0 zd0Var = new zd0(koVar, valueOf, (byte) 0);
                    njb njbVar = (njb) koVar.c;
                    if (njbVar.a.getLooper().getThread().isAlive()) {
                        njbVar.e(zd0Var);
                    }
                    njb njbVar2 = b74Var.l.h;
                    mjb b = njbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = njbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 9:
                b74 b74Var2 = ((w64) this.b).a;
                b74Var2.q1(null);
                b74Var2.f1(0, 0);
                return;
            case 10:
                oi8 oi8Var = (oi8) this.b;
                try {
                    synchronized (oi8Var) {
                    }
                    oi8Var.a.d(oi8Var.c, oi8Var.d);
                    oi8Var.a(true);
                    return;
                } catch (n64 e) {
                    bid.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    wtb.m(e);
                    return;
                }
            case 11:
                new ita(((ve5) this.b).getContext()).show();
                return;
            case 12:
                int i13 = 0;
                z84 z84Var = (z84) this.b;
                LongSparseArray longSparseArray = z84Var.c;
                while (longSparseArray.size() > 0) {
                    int i14 = i13;
                    long keyAt = longSparseArray.keyAt(i14);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i14);
                    longSparseArray.removeAt(i14);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    z84Var.d.addAll(arrayList6);
                    i7c i7cVar = new i7c(z84Var, keyAt, arrayList6, hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        i7cVar.a(new ArrayList());
                    } else {
                        rg7 a0 = rg7.a0(z84Var.a);
                        a0.a.c(new lv2(a0, arrayList6, i7cVar, (byte) 24));
                    }
                    i13 = 0;
                }
                longSparseArray.clear();
                return;
            case 13:
                ((sa4) this.b).b();
                return;
            case 14:
                ((za4) this.b).a();
                return;
            case 15:
                String str3 = "feed.likePost";
                fb4 fb4Var = (fb4) this.b;
                HashMap hashMap2 = fb4Var.c;
                ya4 ya4Var = fb4Var.a;
                String str4 = ya4Var.a;
                ArrayList arrayList7 = fb4Var.b;
                fb4Var.h = false;
                fb4Var.g = false;
                if (!fb4Var.f) {
                    fb4Var.b();
                    int i15 = pdc.t0;
                    for (int i16 = 0; i16 < 4; i16++) {
                        if (str4.equals(ab4.i(i16))) {
                            i15 = i16;
                        }
                    }
                    int g = ab4.g(i15);
                    int size = arrayList7.size();
                    Iterator it = arrayList7.iterator();
                    while (it.hasNext()) {
                        db4 db4Var = (db4) it.next();
                        int i17 = g - db4Var.j;
                        Integer num = db4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i17 - i5 >= 3600) {
                            db4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(db4Var.c));
                        }
                    }
                    if (arrayList7.size() < size) {
                        fb4Var.c();
                    }
                    if (!arrayList7.isEmpty()) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            Object obj2 = arrayList7.get(i18);
                            i18++;
                            db4 db4Var2 = (db4) obj2;
                            int i19 = size2;
                            if (hashMap2.containsKey(Long.valueOf(db4Var2.c))) {
                                arrayList = arrayList9;
                            } else {
                                arrayList = arrayList8;
                            }
                            arrayList.add(db4Var2);
                            size2 = i19;
                        }
                        arrayList7.clear();
                        arrayList7.addAll(arrayList8);
                        arrayList7.addAll(arrayList9);
                        if (arrayList8.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(fb4Var.j, arrayList8.size());
                        }
                        for (int i20 = 0; i20 < min; i20++) {
                            db4 db4Var3 = (db4) arrayList7.get(i20);
                            if (db4Var3.g.equals("feed.likePost") || db4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i20);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                        fb4Var.f = true;
                        int i21 = fb4Var.k + 1;
                        fb4Var.k = i21;
                        af afVar = new af(fb4Var, i21, arrayList10, (byte) 5);
                        int i22 = -1;
                        for (int i23 = 0; i23 < 4; i23++) {
                            if (str4.equals(ab4.i(i23))) {
                                i22 = i23;
                            }
                        }
                        if (i22 < 0) {
                            ab4.e.postRunnable(new xa4(afVar, (byte) 0), 0L);
                            i = i21;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList10.size();
                            int i24 = 0;
                            while (i24 < size3) {
                                Object obj3 = arrayList10.get(i24);
                                int i25 = i24 + 1;
                                db4 db4Var4 = (db4) obj3;
                                long j2 = db4Var4.a;
                                bb4 bb4Var = db4Var4.f;
                                i2 = i8;
                                int i26 = db4Var4.d;
                                String str5 = str3;
                                int i27 = size3;
                                i = i21;
                                TLRPC.InputPeer j3 = ab4.j(i22, j2, db4Var4.b, db4Var4.k, db4Var4.l);
                                if (j3 == null) {
                                    ab4.e.postRunnable(new xa4(afVar, (byte) 1), 0L);
                                } else if (!db4Var4.g.equals(str5) && !db4Var4.g.equals("feed.dislikePost")) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i26;
                                    tL_inputFeedEvent.action = db4Var4.g;
                                    tL_inputFeedEvent.surface = db4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (bb4Var != null) {
                                        String str6 = bb4Var.c;
                                        if (str6 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = i2;
                                        }
                                        Long l = bb4Var.a;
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
                                        tL_inputFeedEvent.recommendation_rank = bb4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str6;
                                    }
                                    String str7 = db4Var4.h;
                                    if (str7 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str7;
                                    }
                                    Integer num2 = db4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = db4Var4.j;
                                    tL_inputFeedEvent.random_id = db4Var4.c;
                                    tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                                    size3 = i27;
                                    str3 = str5;
                                    i8 = i2;
                                    i24 = i25;
                                    i21 = i;
                                } else {
                                    TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                    TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                    tL_feed_dislikePost.peer = j3;
                                    tL_feed_likePost.peer = j3;
                                    tL_feed_dislikePost.msg_id = i26;
                                    tL_feed_likePost.msg_id = i26;
                                    tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                    if (db4Var4.g.equals(str5)) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    }
                                    int[] iArr = {i2};
                                    int i28 = i22;
                                    gl.d3(new s87(ya4Var, iArr, i28, tL_messages_reportFeedEvents, afVar, (byte) 14));
                                    va4Var = new va4((byte) 1, i28, iArr);
                                    ab4.e.postRunnable(new kq6(fb4Var, i, va4Var, arrayList10, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i21;
                            i2 = i8;
                            tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                            int[] iArr2 = {i2};
                            int i282 = i22;
                            gl.d3(new s87(ya4Var, iArr2, i282, tL_messages_reportFeedEvents, afVar, (byte) 14));
                            va4Var = new va4((byte) 1, i282, iArr2);
                            ab4.e.postRunnable(new kq6(fb4Var, i, va4Var, arrayList10, (byte) 23), 60000L);
                            return;
                        }
                        va4Var = null;
                        ab4.e.postRunnable(new kq6(fb4Var, i, va4Var, arrayList10, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 17:
                ed4 ed4Var = (ed4) this.b;
                ed4Var.c();
                try {
                    ed4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ed4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 18:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList11 = pqb.F;
                int size4 = arrayList11.size();
                for (int i29 = 0; i29 < size4; i29++) {
                    TLRPC.TL_theme tL_theme2 = ((oqb) arrayList11.get(i29)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            pqb.w1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 19:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((ne4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 20:
                ((gf4) this.b).h0(true);
                return;
            case 21:
                ((ef4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 22:
                ch4 ch4Var = (ch4) ((bh4) this.b).g;
                ArrayList arrayList12 = ch4Var.h;
                if (!pdc.h(pdc.t0).p()) {
                    for (int i30 = 0; i30 < arrayList12.size(); i30++) {
                        if (((yg4) arrayList12.get(i30)).e && i30 != 0) {
                            s20 s20Var = ch4Var.J;
                            ch4 ch4Var2 = (ch4) s20Var.e;
                            ArrayList arrayList13 = ch4Var2.h;
                            SparseIntArray sparseIntArray2 = ch4Var2.m0;
                            int size5 = arrayList13.size();
                            if (i30 >= 0 && i30 < size5) {
                                ArrayList T0 = ce7.s1(pdc.t0).T0();
                                int i31 = sparseIntArray2.get(i30);
                                int i32 = ((yg4) arrayList13.get(i30)).a;
                                for (int i33 = i30 - 1; i33 >= 0; i33--) {
                                    sparseIntArray2.put(i33 + 1, sparseIntArray2.get(i33));
                                }
                                id7 id7Var = (id7) T0.remove(i30);
                                id7Var.f = 0;
                                T0.add(0, id7Var);
                                sparseIntArray2.put(0, i31);
                                arrayList13.add(0, (yg4) arrayList13.remove(i30));
                                ((yg4) arrayList13.get(0)).a = i32;
                                for (int i34 = 0; i34 <= i30; i34++) {
                                    ((yg4) arrayList13.get(i34)).a = i34;
                                    ((id7) T0.get(i34)).f = i34;
                                }
                                for (int i35 = 0; i35 <= i30; i35++) {
                                    if (ch4Var2.L == i35) {
                                        if (i35 == i30) {
                                            i7 = 0;
                                        } else {
                                            i7 = i35 + 1;
                                        }
                                        ch4Var2.M = i7;
                                        ch4Var2.L = i7;
                                    }
                                    if (ch4Var2.s0 == i35) {
                                        if (i35 == i30) {
                                            i6 = 0;
                                        } else {
                                            i6 = i35 + 1;
                                        }
                                        ch4Var2.t0 = i6;
                                        ch4Var2.s0 = i6;
                                    }
                                }
                                s20Var.j(i30, 0);
                                ch4Var2.K.p(((yg4) arrayList13.get(i30)).a, i32);
                                ch4Var2.o();
                                ch4Var2.E = true;
                                ch4Var2.G.setItemAnimator(ch4Var2.u0);
                            }
                            ch4Var.G.y0(0);
                            ch4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 23:
                vh4 vh4Var = (vh4) this.b;
                gl.r(vh4Var.o0);
                vh4Var.a.a(false, true);
                return;
            case 24:
                vh4 vh4Var2 = ((jh4) this.b).a;
                vh4Var2.h(vh4Var2.F, vh4Var2.G, vh4Var2.I, vh4Var2.H, vh4Var2.E, vh4Var2.K, vh4Var2.x, false);
                return;
            case 25:
                ((FiltersSetupActivity) ((fu) this.b).g3).getMessagesController().q3();
                return;
            case 26:
                bi4 bi4Var = (bi4) this.b;
                bi4Var.s.a();
                bi4Var.n.invalidate();
                bi4Var.I.e0(true);
                return;
            case 27:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((bh4) this.b).g;
                if (!pdc.h(pdc.t0).p()) {
                    ArrayList T02 = filtersSetupActivity.getMessagesController().T0();
                    int i36 = 0;
                    while (true) {
                        if (i36 < T02.size()) {
                            if (((id7) T02.get(i36)).d() && i36 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList14 = filtersSetupActivity2.getMessagesController().G0;
                                if (i36 >= 0 && i36 < arrayList14.size()) {
                                    arrayList14.add(0, (id7) arrayList14.remove(i36));
                                    for (int i37 = 0; i37 <= i36; i37++) {
                                        ((id7) arrayList14.get(i37)).f = i37;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.e0(true);
                                }
                                filtersSetupActivity.a.y0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused2) {
                                }
                                e31.b0(filtersSetupActivity).J(2131624018, gl.T2(sc6.a0("LimitReachedReorderFolder", null, 2131748690, sc6.M0(2131750764, null))), sc6.M0(2131746754, null), 5000, false, new yh4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i36++;
                            }
                        }
                    }
                }
                filtersSetupActivity.d0(null);
                return;
            case 28:
                ((CancellationSignal) this.b).cancel();
                return;
            default:
                pk4 pk4Var = (pk4) this.b;
                if (!pk4Var.c) {
                    pk4Var.setLayerType(0, null);
                    return;
                }
                return;
        }
    }

    public uw3(l74 l74Var, oi8 oi8Var) {
        this.a = (byte) 10;
        this.b = oi8Var;
    }

    public uw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
