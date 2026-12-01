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
public final class px3 implements Runnable {
    public final byte a;
    public final Object b;

    public px3(u74 u74Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 10;
        this.b = u74Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        xb4 xb4Var;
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
                ((qx3) this.b).F();
                return;
            case 1:
                xx3 xx3Var = (xx3) this.b;
                ArrayList arrayList2 = xx3Var.w;
                ArrayList arrayList3 = xx3Var.s;
                yx3 yx3Var = xx3Var.O;
                jy3 jy3Var = yx3Var.s;
                int i9 = jy3.y1;
                ov6 d0 = ov6.d0(jy3Var.a);
                String str = xx3Var.I;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList j0 = d0.j0(7, false);
                    xx3Var.y = 0;
                    arrayList3.clear();
                    arrayList2.clear();
                    xx3Var.E.clear();
                    xx3Var.n.clear();
                    xx3Var.y++;
                    arrayList3.add(null);
                    arrayList2.add(0L);
                    arrayList3.addAll(j0);
                    xx3Var.y = j0.size() + xx3Var.y;
                    xx3Var.J = xx3Var.I;
                    xx3Var.f();
                    nx3 nx3Var = yx3Var.b;
                    int i10 = nx3.q3;
                    nx3Var.F1(0, 0);
                    yx3Var.f.c(false);
                    yx3Var.e.n(false);
                    return;
                } else if (yx3Var.a == 1 && zw3.d(xx3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = xx3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(jy3Var.a).sendRequest(tL_messages_getStickers, new wx3(xx3Var, str, (byte) 0));
                    return;
                } else {
                    String[] G0 = gl.G0();
                    String[] strArr = xx3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        ov6.d0(jy3Var.a).O(G0, false);
                    }
                    xx3Var.K = G0;
                    d0.X(G0, xx3Var.I, false, new iv2(xx3Var, str, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 2:
                cy3 cy3Var = (cy3) ((b7) this.b).b;
                if (!cy3Var.n) {
                    cy3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 3:
                gy3 gy3Var = (gy3) ((fy3) this.b).b;
                ArrayList arrayList4 = gy3Var.o;
                if (!arrayList4.isEmpty()) {
                    gy3Var.l.e(true, 0.0f);
                    int i11 = gy3Var.k + 1;
                    gy3Var.k = i11;
                    if (i11 > arrayList4.size() - 1) {
                        gy3Var.k = 0;
                    }
                    g89 g89Var = gy3Var.j;
                    g89Var.e((m99) arrayList4.get(gy3Var.k));
                    gy3Var.j = gy3Var.i;
                    gy3Var.i = g89Var;
                    gy3Var.p.invalidate();
                    return;
                }
                return;
            case 4:
                ((qz3) this.b).a(true, true);
                return;
            case 5:
                w14 w14Var = (w14) this.b;
                if (w14Var.a0.getEmojiView() != null) {
                    x34 emojiView = w14Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = ty3.a;
                            int i12 = sparseIntArray.get(8);
                            if (i12 > 0) {
                                emojiView.Q.G0();
                                emojiView.V(i12);
                                emojiView.F(i12, gl.M(-9.0f));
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
                w24 w24Var = (w24) this.b;
                x24 x24Var = w24Var.a;
                if (!x24Var.G.W.G) {
                    ArrayList arrayList5 = new ArrayList();
                    x24Var.G.W.d(true);
                    x24Var.F(new i14(w24Var, arrayList5, (byte) 3), arrayList5, true);
                    return;
                }
                return;
            case 7:
                p24 p24Var = (p24) this.b;
                p24Var.x.f = true;
                p24Var.a(true);
                return;
            case 8:
                gl.Q3(((l34) this.b).h, true, true);
                return;
            case 9:
                z74 z74Var = (z74) this.b;
                pw4 pw4Var = z74Var.C;
                Context context = z74Var.e;
                String str2 = jhc.a;
                int generateAudioSessionId = t00.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                pw4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((zlb) pw4Var.c).a.getLooper()) {
                    obj = pw4Var.e;
                } else {
                    if (myLooper == ((zlb) pw4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    x1f.p(z);
                    obj = pw4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    pw4Var.f = valueOf;
                    je0 je0Var = new je0(pw4Var, valueOf, (byte) 0);
                    zlb zlbVar = (zlb) pw4Var.c;
                    if (zlbVar.a.getLooper().getThread().isAlive()) {
                        zlbVar.e(je0Var);
                    }
                    zlb zlbVar2 = z74Var.l.h;
                    ylb b = zlbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = zlbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 10:
                z74 z74Var2 = ((u74) this.b).a;
                z74Var2.q1(null);
                z74Var2.f1(0, 0);
                return;
            case 11:
                al8 al8Var = (al8) this.b;
                try {
                    synchronized (al8Var) {
                    }
                    al8Var.a.d(al8Var.c, al8Var.d);
                    al8Var.a(true);
                    return;
                } catch (l74 e) {
                    ald.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    qmb.h(e);
                    return;
                }
            case 12:
                new uva(((xg5) this.b).getContext()).show();
                return;
            case 13:
                int i13 = 0;
                x94 x94Var = (x94) this.b;
                LongSparseArray longSparseArray = x94Var.c;
                while (longSparseArray.size() > 0) {
                    int i14 = i13;
                    long keyAt = longSparseArray.keyAt(i14);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i14);
                    longSparseArray.removeAt(i14);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    x94Var.d.addAll(arrayList6);
                    u9c u9cVar = new u9c(x94Var, keyAt, arrayList6, hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        u9cVar.a(new ArrayList());
                    } else {
                        vi7 a0 = vi7.a0(x94Var.a);
                        a0.a.c(new kw2(a0, arrayList6, u9cVar, (byte) 23));
                    }
                    i13 = 0;
                }
                longSparseArray.clear();
                return;
            case 14:
                ((ub4) this.b).b();
                return;
            case 15:
                ((bc4) this.b).a();
                return;
            case 16:
                String str3 = "feed.likePost";
                hc4 hc4Var = (hc4) this.b;
                HashMap hashMap2 = hc4Var.c;
                ac4 ac4Var = hc4Var.a;
                String str4 = ac4Var.a;
                ArrayList arrayList7 = hc4Var.b;
                hc4Var.h = false;
                hc4Var.g = false;
                if (!hc4Var.f) {
                    hc4Var.b();
                    int i15 = bgc.t0;
                    for (int i16 = 0; i16 < 4; i16++) {
                        if (str4.equals(cc4.i(i16))) {
                            i15 = i16;
                        }
                    }
                    int g = cc4.g(i15);
                    int size = arrayList7.size();
                    Iterator it = arrayList7.iterator();
                    while (it.hasNext()) {
                        fc4 fc4Var = (fc4) it.next();
                        int i17 = g - fc4Var.j;
                        Integer num = fc4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i17 - i5 >= 3600) {
                            fc4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(fc4Var.c));
                        }
                    }
                    if (arrayList7.size() < size) {
                        hc4Var.c();
                    }
                    if (!arrayList7.isEmpty()) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            Object obj2 = arrayList7.get(i18);
                            int i19 = i18 + 1;
                            fc4 fc4Var2 = (fc4) obj2;
                            if (hashMap2.containsKey(Long.valueOf(fc4Var2.c))) {
                                arrayList = arrayList9;
                            } else {
                                arrayList = arrayList8;
                            }
                            arrayList.add(fc4Var2);
                            i18 = i19;
                        }
                        arrayList7.clear();
                        arrayList7.addAll(arrayList8);
                        arrayList7.addAll(arrayList9);
                        if (arrayList8.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(hc4Var.j, arrayList8.size());
                        }
                        for (int i20 = 0; i20 < min; i20++) {
                            fc4 fc4Var3 = (fc4) arrayList7.get(i20);
                            if (fc4Var3.g.equals("feed.likePost") || fc4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i20);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                        hc4Var.f = true;
                        int i21 = hc4Var.k + 1;
                        hc4Var.k = i21;
                        af afVar = new af(hc4Var, i21, arrayList10, (byte) 5);
                        int i22 = -1;
                        for (int i23 = 0; i23 < 4; i23++) {
                            if (str4.equals(cc4.i(i23))) {
                                i22 = i23;
                            }
                        }
                        if (i22 < 0) {
                            cc4.e.postRunnable(new zb4(afVar, (byte) 0), 0L);
                            i = i21;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList10.size();
                            int i24 = 0;
                            while (i24 < size3) {
                                Object obj3 = arrayList10.get(i24);
                                i24++;
                                fc4 fc4Var4 = (fc4) obj3;
                                int i25 = size3;
                                long j2 = fc4Var4.a;
                                dc4 dc4Var = fc4Var4.f;
                                i2 = i8;
                                int i26 = fc4Var4.d;
                                String str5 = str3;
                                i = i21;
                                TLRPC.InputPeer j3 = cc4.j(i22, j2, fc4Var4.b, fc4Var4.k, fc4Var4.l);
                                if (j3 == null) {
                                    cc4.e.postRunnable(new zb4(afVar, (byte) 1), 0L);
                                } else if (!fc4Var4.g.equals(str5) && !fc4Var4.g.equals("feed.dislikePost")) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i26;
                                    tL_inputFeedEvent.action = fc4Var4.g;
                                    tL_inputFeedEvent.surface = fc4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (dc4Var != null) {
                                        String str6 = dc4Var.c;
                                        if (str6 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = i2;
                                        }
                                        Long l = dc4Var.a;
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
                                        tL_inputFeedEvent.recommendation_rank = dc4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str6;
                                    }
                                    String str7 = fc4Var4.h;
                                    if (str7 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str7;
                                    }
                                    Integer num2 = fc4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = fc4Var4.j;
                                    tL_inputFeedEvent.random_id = fc4Var4.c;
                                    tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                                    str3 = str5;
                                    size3 = i25;
                                    i8 = i2;
                                    i21 = i;
                                } else {
                                    TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                    TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                    tL_feed_dislikePost.peer = j3;
                                    tL_feed_likePost.peer = j3;
                                    tL_feed_dislikePost.msg_id = i26;
                                    tL_feed_likePost.msg_id = i26;
                                    tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                    if (fc4Var4.g.equals(str5)) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    }
                                    int[] iArr = {i2};
                                    int i27 = i22;
                                    gl.d3(new va7(ac4Var, iArr, i27, tL_messages_reportFeedEvents, afVar, (byte) 14));
                                    xb4Var = new xb4((byte) 1, i27, iArr);
                                    cc4.e.postRunnable(new ls6(hc4Var, i, xb4Var, arrayList10, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i21;
                            i2 = i8;
                            tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                            int[] iArr2 = {i2};
                            int i272 = i22;
                            gl.d3(new va7(ac4Var, iArr2, i272, tL_messages_reportFeedEvents, afVar, (byte) 14));
                            xb4Var = new xb4((byte) 1, i272, iArr2);
                            cc4.e.postRunnable(new ls6(hc4Var, i, xb4Var, arrayList10, (byte) 23), 60000L);
                            return;
                        }
                        xb4Var = null;
                        cc4.e.postRunnable(new ls6(hc4Var, i, xb4Var, arrayList10, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 18:
                ge4 ge4Var = (ge4) this.b;
                ge4Var.c();
                try {
                    ge4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ge4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 19:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList11 = ctb.F;
                int size4 = arrayList11.size();
                for (int i28 = 0; i28 < size4; i28++) {
                    TLRPC.TL_theme tL_theme2 = ((btb) arrayList11.get(i28)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            ctb.w1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((pf4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 21:
                ((ig4) this.b).i0(true);
                return;
            case 22:
                ((gg4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 23:
                gi4 gi4Var = (gi4) ((fi4) this.b).g;
                ArrayList arrayList12 = gi4Var.h;
                if (!bgc.h(bgc.t0).p()) {
                    for (int i29 = 0; i29 < arrayList12.size(); i29++) {
                        if (((ci4) arrayList12.get(i29)).e && i29 != 0) {
                            c30 c30Var = gi4Var.J;
                            gi4 gi4Var2 = (gi4) c30Var.e;
                            ArrayList arrayList13 = gi4Var2.h;
                            SparseIntArray sparseIntArray2 = gi4Var2.m0;
                            int size5 = arrayList13.size();
                            if (i29 >= 0 && i29 < size5) {
                                ArrayList T0 = fg7.s1(bgc.t0).T0();
                                int i30 = sparseIntArray2.get(i29);
                                int i31 = ((ci4) arrayList13.get(i29)).a;
                                for (int i32 = i29 - 1; i32 >= 0; i32--) {
                                    sparseIntArray2.put(i32 + 1, sparseIntArray2.get(i32));
                                }
                                lf7 lf7Var = (lf7) T0.remove(i29);
                                lf7Var.f = 0;
                                T0.add(0, lf7Var);
                                sparseIntArray2.put(0, i30);
                                arrayList13.add(0, (ci4) arrayList13.remove(i29));
                                ((ci4) arrayList13.get(0)).a = i31;
                                for (int i33 = 0; i33 <= i29; i33++) {
                                    ((ci4) arrayList13.get(i33)).a = i33;
                                    ((lf7) T0.get(i33)).f = i33;
                                }
                                for (int i34 = 0; i34 <= i29; i34++) {
                                    if (gi4Var2.L == i34) {
                                        if (i34 == i29) {
                                            i7 = 0;
                                        } else {
                                            i7 = i34 + 1;
                                        }
                                        gi4Var2.M = i7;
                                        gi4Var2.L = i7;
                                    }
                                    if (gi4Var2.s0 == i34) {
                                        if (i34 == i29) {
                                            i6 = 0;
                                        } else {
                                            i6 = i34 + 1;
                                        }
                                        gi4Var2.t0 = i6;
                                        gi4Var2.s0 = i6;
                                    }
                                }
                                c30Var.j(i29, 0);
                                gi4Var2.K.s(((ci4) arrayList13.get(i29)).a, i31);
                                gi4Var2.o();
                                gi4Var2.E = true;
                                gi4Var2.G.setItemAnimator(gi4Var2.u0);
                            }
                            gi4Var.G.z0(0);
                            gi4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 24:
                aj4 aj4Var = (aj4) this.b;
                gl.r(aj4Var.o0);
                aj4Var.a.a(false, true);
                return;
            case 25:
                aj4 aj4Var2 = ((oi4) this.b).a;
                aj4Var2.h(aj4Var2.F, aj4Var2.G, aj4Var2.I, aj4Var2.H, aj4Var2.E, aj4Var2.K, aj4Var2.x, false);
                return;
            case 26:
                ((FiltersSetupActivity) ((eu) this.b).g3).getMessagesController().q3();
                return;
            case 27:
                fj4 fj4Var = (fj4) this.b;
                fj4Var.s.a();
                fj4Var.n.invalidate();
                fj4Var.I.f0(true);
                return;
            case 28:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((fi4) this.b).g;
                if (!bgc.h(bgc.t0).p()) {
                    ArrayList T02 = filtersSetupActivity.getMessagesController().T0();
                    int i35 = 0;
                    while (true) {
                        if (i35 < T02.size()) {
                            if (((lf7) T02.get(i35)).d() && i35 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList14 = filtersSetupActivity2.getMessagesController().G0;
                                if (i35 >= 0 && i35 < arrayList14.size()) {
                                    arrayList14.add(0, (lf7) arrayList14.remove(i35));
                                    for (int i36 = 0; i36 <= i35; i36++) {
                                        ((lf7) arrayList14.get(i36)).f = i36;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.f0(true);
                                }
                                filtersSetupActivity.a.z0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused2) {
                                }
                                p31.b0(filtersSetupActivity).J(2131624018, gl.T2(ve6.a0("LimitReachedReorderFolder", null, 2131748690, ve6.M0(2131750764, null))), ve6.M0(2131746754, null), 5000, false, new dj4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i35++;
                            }
                        }
                    }
                }
                filtersSetupActivity.e0(null);
                return;
            default:
                ((CancellationSignal) this.b).cancel();
                return;
        }
    }

    public px3(j84 j84Var, al8 al8Var) {
        this.a = (byte) 11;
        this.b = al8Var;
    }

    public px3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
