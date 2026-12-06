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
public final class dy3 implements Runnable {
    public final byte a;
    public final Object b;

    public dy3(s84 s84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = s84Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        ArrayList arrayList;
        fd4 fd4Var;
        int i2;
        String str;
        int i3;
        int i4;
        long j;
        ArrayList arrayList2;
        int i5;
        TLRPC.Document document;
        int i6;
        int i7;
        switch (this.a) {
            case 0:
                z31.e();
                tr8 tr8Var = new tr8((e) new uv0((f38) this.b), 14, false);
                tr8Var.setOnDismissListener(new h5((byte) 6));
                tr8Var.show();
                return;
            case 1:
                ((py3) this.b).F();
                return;
            case 2:
                wy3 wy3Var = (wy3) this.b;
                ArrayList arrayList3 = wy3Var.w;
                ArrayList arrayList4 = wy3Var.s;
                xy3 xy3Var = wy3Var.O;
                iz3 iz3Var = xy3Var.s;
                int i8 = iz3.y1;
                yw6 d0 = yw6.d0(iz3Var.a);
                String str2 = wy3Var.I;
                if ("premium".equalsIgnoreCase(str2)) {
                    ArrayList j0 = d0.j0(7, false);
                    wy3Var.y = 0;
                    arrayList4.clear();
                    arrayList3.clear();
                    wy3Var.E.clear();
                    wy3Var.n.clear();
                    wy3Var.y++;
                    arrayList4.add(null);
                    arrayList3.add(0L);
                    arrayList4.addAll(j0);
                    wy3Var.y = j0.size() + wy3Var.y;
                    wy3Var.J = wy3Var.I;
                    wy3Var.f();
                    ny3 ny3Var = xy3Var.b;
                    int i9 = ny3.r3;
                    ny3Var.G1(0, 0);
                    xy3Var.f.c(false);
                    xy3Var.e.n(false);
                    return;
                } else if (xy3Var.a == 1 && yx3.d(wy3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = wy3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(iz3Var.a).sendRequest(tL_messages_getStickers, new vy3(wy3Var, str2, (byte) 0));
                    return;
                } else {
                    String[] G0 = ul.G0();
                    String[] strArr = wy3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        yw6.d0(iz3Var.a).O(G0, false);
                    }
                    wy3Var.K = G0;
                    d0.X(G0, wy3Var.I, false, new gw2(wy3Var, str2, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 3:
                bz3 bz3Var = (bz3) ((d7) this.b).b;
                if (!bz3Var.n) {
                    bz3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 4:
                fz3 fz3Var = (fz3) ((ez3) this.b).b;
                ArrayList arrayList5 = fz3Var.o;
                if (!arrayList5.isEmpty()) {
                    fz3Var.l.e(true, 0.0f);
                    int i10 = fz3Var.k + 1;
                    fz3Var.k = i10;
                    if (i10 > arrayList5.size() - 1) {
                        fz3Var.k = 0;
                    }
                    qa9 qa9Var = fz3Var.j;
                    qa9Var.e((wb9) arrayList5.get(fz3Var.k));
                    fz3Var.j = fz3Var.i;
                    fz3Var.i = qa9Var;
                    fz3Var.p.invalidate();
                    return;
                }
                return;
            case 5:
                ((p04) this.b).a(true, true);
                return;
            case 6:
                v24 v24Var = (v24) this.b;
                if (v24Var.a0.getEmojiView() != null) {
                    w44 emojiView = v24Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = sz3.a;
                            int i11 = sparseIntArray.get(8);
                            if (i11 > 0) {
                                emojiView.Q.G0();
                                emojiView.V(i11);
                                emojiView.E(i11, ul.M(-9.0f));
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
                v34 v34Var = (v34) this.b;
                w34 w34Var = v34Var.a;
                if (!w34Var.G.W.G) {
                    ArrayList arrayList6 = new ArrayList();
                    w34Var.G.W.d(true);
                    w34Var.F(new h24(v34Var, arrayList6, (byte) 3), arrayList6, true);
                    return;
                }
                return;
            case 8:
                o34 o34Var = (o34) this.b;
                o34Var.x.f = true;
                o34Var.a(true);
                return;
            case 9:
                ul.R3(((k44) this.b).h, true, true);
                return;
            case 10:
                x84 x84Var = (x84) this.b;
                yx4 yx4Var = x84Var.C;
                Context context = x84Var.e;
                String str3 = dkc.a;
                int generateAudioSessionId = m10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                yx4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((oob) yx4Var.c).a.getLooper()) {
                    obj = yx4Var.e;
                } else {
                    if (myLooper == ((oob) yx4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    u4f.p(z);
                    obj = yx4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    yx4Var.f = valueOf;
                    cf0 cf0Var = new cf0(yx4Var, valueOf, (byte) 0);
                    oob oobVar = (oob) yx4Var.c;
                    if (oobVar.a.getLooper().getThread().isAlive()) {
                        oobVar.e(cf0Var);
                    }
                    oob oobVar2 = x84Var.l.h;
                    nob b = oobVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = oobVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                x84 x84Var2 = ((s84) this.b).a;
                x84Var2.q1(null);
                x84Var2.f1(0, 0);
                return;
            case 12:
                gn8 gn8Var = (gn8) this.b;
                try {
                    synchronized (gn8Var) {
                    }
                    gn8Var.a.d(gn8Var.c, gn8Var.d);
                    gn8Var.a(true);
                    return;
                } catch (j84 e) {
                    vnd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    fpb.d(e);
                    return;
                }
            case 13:
                new kya(((gi5) this.b).getContext()).show();
                return;
            case 14:
                ua4 ua4Var = (ua4) this.b;
                LongSparseArray longSparseArray = ua4Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList7 = new ArrayList(hashMap.keySet());
                    ua4Var.d.addAll(arrayList7);
                    jcc jccVar = new jcc(ua4Var, keyAt, arrayList7, hashMap, (byte) 4);
                    if (arrayList7.isEmpty()) {
                        jccVar.a(new ArrayList());
                    } else {
                        gk7 a0 = gk7.a0(ua4Var.a);
                        a0.a.b(new ix2(a0, arrayList7, jccVar, (byte) 23));
                    }
                }
                longSparseArray.clear();
                return;
            case 15:
                bd4 bd4Var = (bd4) this.b;
                bd4Var.a(bd4Var.L);
                return;
            case 16:
                ((cd4) this.b).b();
                return;
            case 17:
                ((jd4) this.b).a();
                return;
            case 18:
                String str4 = "feed.dislikePost";
                String str5 = "feed.likePost";
                pd4 pd4Var = (pd4) this.b;
                HashMap hashMap2 = pd4Var.c;
                id4 id4Var = pd4Var.a;
                String str6 = id4Var.a;
                ArrayList arrayList8 = pd4Var.b;
                pd4Var.h = false;
                pd4Var.g = false;
                if (!pd4Var.f) {
                    pd4Var.b();
                    int i12 = uic.t0;
                    for (int i13 = 0; i13 < 4; i13++) {
                        if (str6.equals(kd4.i(i13))) {
                            i12 = i13;
                        }
                    }
                    int g = kd4.g(i12);
                    int size = arrayList8.size();
                    Iterator it = arrayList8.iterator();
                    while (it.hasNext()) {
                        nd4 nd4Var = (nd4) it.next();
                        int i14 = g - nd4Var.j;
                        Integer num = nd4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i14 - i5 >= 3600) {
                            nd4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(nd4Var.c));
                        }
                    }
                    if (arrayList8.size() < size) {
                        pd4Var.c();
                    }
                    if (!arrayList8.isEmpty()) {
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        int size2 = arrayList8.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            Object obj2 = arrayList8.get(i15);
                            i15++;
                            nd4 nd4Var2 = (nd4) obj2;
                            if (hashMap2.containsKey(Long.valueOf(nd4Var2.c))) {
                                arrayList2 = arrayList10;
                            } else {
                                arrayList2 = arrayList9;
                            }
                            arrayList2.add(nd4Var2);
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList9);
                        arrayList8.addAll(arrayList10);
                        if (arrayList9.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(pd4Var.j, arrayList9.size());
                        }
                        for (int i16 = 0; i16 < min; i16++) {
                            nd4 nd4Var3 = (nd4) arrayList8.get(i16);
                            if (nd4Var3.g.equals("feed.likePost") || nd4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i16);
                            }
                        }
                        ArrayList arrayList11 = new ArrayList(arrayList8.subList(0, min));
                        pd4Var.f = true;
                        int i17 = pd4Var.k + 1;
                        pd4Var.k = i17;
                        qf qfVar = new qf(pd4Var, i17, arrayList11, (byte) 5);
                        int i18 = -1;
                        for (int i19 = 0; i19 < 4; i19++) {
                            if (str6.equals(kd4.i(i19))) {
                                i18 = i19;
                            }
                        }
                        if (i18 < 0) {
                            kd4.e.postRunnable(new hd4(qfVar, (byte) 0), 0L);
                            i = i17;
                            arrayList = arrayList11;
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList11.size();
                            int i20 = 0;
                            while (i20 < size3) {
                                Object obj3 = arrayList11.get(i20);
                                i20++;
                                nd4 nd4Var4 = (nd4) obj3;
                                arrayList = arrayList11;
                                long j2 = nd4Var4.a;
                                ld4 ld4Var = nd4Var4.f;
                                int i21 = nd4Var4.d;
                                String str7 = str5;
                                TLRPC.InputPeer j3 = kd4.j(i18, j2, nd4Var4.b, nd4Var4.k, nd4Var4.l);
                                if (j3 == null) {
                                    kd4.e.postRunnable(new hd4(qfVar, (byte) 1), 0L);
                                    i = i17;
                                } else if (!nd4Var4.g.equals(str7) && !nd4Var4.g.equals(str4)) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i21;
                                    tL_inputFeedEvent.action = nd4Var4.g;
                                    tL_inputFeedEvent.surface = nd4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (ld4Var != null) {
                                        String str8 = ld4Var.c;
                                        if (str8 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = 0;
                                        }
                                        Long l = ld4Var.a;
                                        if (l != null) {
                                            i4 = 3;
                                        } else {
                                            i4 = 0;
                                        }
                                        tL_inputFeedEvent.flags = 96 | i3 | i4;
                                        if (l != null) {
                                            str = str4;
                                            i2 = i17;
                                            j = l.longValue();
                                        } else {
                                            i2 = i17;
                                            str = str4;
                                            j = 0;
                                        }
                                        tL_inputFeedEvent.recommendation_id = j;
                                        tL_inputFeedEvent.recommendation_rank = ld4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str8;
                                    } else {
                                        i2 = i17;
                                        str = str4;
                                    }
                                    String str9 = nd4Var4.h;
                                    if (str9 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str9;
                                    }
                                    Integer num2 = nd4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = nd4Var4.j;
                                    tL_inputFeedEvent.random_id = nd4Var4.c;
                                    tL_messages_reportFeedEvents.events.add(tL_inputFeedEvent);
                                    arrayList11 = arrayList;
                                    str5 = str7;
                                    str4 = str;
                                    i17 = i2;
                                } else {
                                    i = i17;
                                    TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                    TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                    tL_feed_dislikePost.peer = j3;
                                    tL_feed_likePost.peer = j3;
                                    tL_feed_dislikePost.msg_id = i21;
                                    tL_feed_likePost.msg_id = i21;
                                    if (nd4Var4.g.equals(str7)) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    } else {
                                        tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                    }
                                    int[] iArr = {0};
                                    int i22 = i18;
                                    ul.e3(new hc7(id4Var, iArr, i22, tL_messages_reportFeedEvents, qfVar, (byte) 14));
                                    fd4Var = new fd4((byte) 1, i22, iArr);
                                    kd4.e.postRunnable(new vt6(pd4Var, i, fd4Var, arrayList, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i17;
                            arrayList = arrayList11;
                            int[] iArr2 = {0};
                            int i222 = i18;
                            ul.e3(new hc7(id4Var, iArr2, i222, tL_messages_reportFeedEvents, qfVar, (byte) 14));
                            fd4Var = new fd4((byte) 1, i222, iArr2);
                            kd4.e.postRunnable(new vt6(pd4Var, i, fd4Var, arrayList, (byte) 23), 60000L);
                            return;
                        }
                        fd4Var = null;
                        kd4.e.postRunnable(new vt6(pd4Var, i, fd4Var, arrayList, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 20:
                pf4 pf4Var = (pf4) this.b;
                pf4Var.c();
                try {
                    pf4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    pf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList12 = svb.F;
                int size4 = arrayList12.size();
                for (int i23 = 0; i23 < size4; i23++) {
                    TLRPC.TL_theme tL_theme2 = ((rvb) arrayList12.get(i23)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            svb.y1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 22:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((yg4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((rh4) this.b).j0(true);
                return;
            case 24:
                ((ph4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                nj4 nj4Var = (nj4) ((mj4) this.b).g;
                ArrayList arrayList13 = nj4Var.h;
                if (!uic.h(uic.t0).p()) {
                    for (int i24 = 0; i24 < arrayList13.size(); i24++) {
                        if (((jj4) arrayList13.get(i24)).e && i24 != 0) {
                            v30 v30Var = nj4Var.J;
                            nj4 nj4Var2 = (nj4) v30Var.e;
                            ArrayList arrayList14 = nj4Var2.h;
                            SparseIntArray sparseIntArray2 = nj4Var2.m0;
                            int size5 = arrayList14.size();
                            if (i24 >= 0 && i24 < size5) {
                                ArrayList T0 = qh7.s1(uic.t0).T0();
                                int i25 = sparseIntArray2.get(i24);
                                int i26 = ((jj4) arrayList14.get(i24)).a;
                                for (int i27 = i24 - 1; i27 >= 0; i27--) {
                                    sparseIntArray2.put(i27 + 1, sparseIntArray2.get(i27));
                                }
                                wg7 wg7Var = (wg7) T0.remove(i24);
                                wg7Var.f = 0;
                                T0.add(0, wg7Var);
                                sparseIntArray2.put(0, i25);
                                arrayList14.add(0, (jj4) arrayList14.remove(i24));
                                ((jj4) arrayList14.get(0)).a = i26;
                                for (int i28 = 0; i28 <= i24; i28++) {
                                    ((jj4) arrayList14.get(i28)).a = i28;
                                    ((wg7) T0.get(i28)).f = i28;
                                }
                                for (int i29 = 0; i29 <= i24; i29++) {
                                    if (nj4Var2.L == i29) {
                                        if (i29 == i24) {
                                            i7 = 0;
                                        } else {
                                            i7 = i29 + 1;
                                        }
                                        nj4Var2.M = i7;
                                        nj4Var2.L = i7;
                                    }
                                    if (nj4Var2.s0 == i29) {
                                        if (i29 == i24) {
                                            i6 = 0;
                                        } else {
                                            i6 = i29 + 1;
                                        }
                                        nj4Var2.t0 = i6;
                                        nj4Var2.s0 = i6;
                                    }
                                }
                                v30Var.j(i24, 0);
                                nj4Var2.K.w(((jj4) arrayList14.get(i24)).a, i26);
                                nj4Var2.o();
                                nj4Var2.E = true;
                                nj4Var2.G.setItemAnimator(nj4Var2.u0);
                            }
                            nj4Var.G.z0(0);
                            nj4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 26:
                gk4 gk4Var = (gk4) this.b;
                ul.r(gk4Var.o0);
                gk4Var.a.a(false, true);
                return;
            case 27:
                gk4 gk4Var2 = ((uj4) this.b).a;
                gk4Var2.h(gk4Var2.F, gk4Var2.G, gk4Var2.I, gk4Var2.H, gk4Var2.E, gk4Var2.K, gk4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((xu) this.b).h3).getMessagesController().q3();
                return;
            default:
                lk4 lk4Var = (lk4) this.b;
                lk4Var.s.a();
                lk4Var.n.invalidate();
                lk4Var.I.g0(true);
                return;
        }
    }

    public dy3(h94 h94Var, gn8 gn8Var) {
        this.a = (byte) 12;
        this.b = gn8Var;
    }

    public dy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
