package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
public final class ux3 implements Runnable {
    public final byte a;
    public final Object b;

    public ux3(w84 w84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 13;
        this.b = w84Var;
    }

    @Override
    public final void run() {
        ux3 ux3Var;
        boolean z;
        Object obj;
        int min;
        int i;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        jd4 jd4Var;
        int i2;
        int i3;
        rd4 rd4Var;
        long j;
        ArrayList arrayList;
        int i4;
        TLRPC.Document document;
        int i5;
        int i6;
        int i7 = 0;
        switch (this.a) {
            case 0:
                wx3 wx3Var = ((vx3) this.b).a;
                wx3Var.n1.setVisibility(4);
                wx3Var.m1.setVisibility(4);
                ImageView imageView = wx3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 1:
                hy3 hy3Var = (hy3) this.b;
                ArrayList arrayList2 = hy3Var.y;
                ArrayList arrayList3 = hy3Var.x;
                if (hy3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = hy3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = hy3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList2.get(i8)).intValue() + 1);
                            jSONObject2.put("t", ((float) ((Long) arrayList3.get(i8)).longValue()) / 1000.0f);
                            jSONArray.put(i8, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                        long j2 = hy3Var.K;
                        if (j2 != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j2;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = xi7.s1(hy3Var.b).j1(hy3Var.J);
                        ConnectionsManager.getInstance(hy3Var.b).sendRequest(tL_messages_setTyping, null);
                        hy3Var.r = 0;
                        hy3Var.w = null;
                        hy3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                    } catch (JSONException e) {
                        hy3Var.r = 0;
                        ux3Var = null;
                        hy3Var.w = null;
                        hy3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                        mf4.g(e, true);
                    }
                }
                ux3Var = null;
                hy3Var.E = ux3Var;
                return;
            case 2:
                e41.e();
                ys8 ys8Var = new ys8((e) new zv0((m48) this.b), 14, false);
                ys8Var.setOnDismissListener(new h5((byte) 6));
                ys8Var.show();
                return;
            case 3:
                ((ty3) this.b).F();
                return;
            case 4:
                az3 az3Var = (az3) this.b;
                ArrayList arrayList4 = az3Var.w;
                ArrayList arrayList5 = az3Var.s;
                bz3 bz3Var = az3Var.O;
                mz3 mz3Var = bz3Var.s;
                int i9 = mz3.y1;
                dy6 d0 = dy6.d0(mz3Var.a);
                String str = az3Var.I;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList j0 = d0.j0(7, false);
                    az3Var.y = 0;
                    arrayList5.clear();
                    arrayList4.clear();
                    az3Var.E.clear();
                    az3Var.n.clear();
                    az3Var.y++;
                    arrayList5.add(null);
                    arrayList4.add(0L);
                    arrayList5.addAll(j0);
                    az3Var.y = j0.size() + az3Var.y;
                    az3Var.J = az3Var.I;
                    az3Var.f();
                    ry3 ry3Var = bz3Var.b;
                    int i10 = ry3.r3;
                    ry3Var.G1(0, 0);
                    bz3Var.f.c(false);
                    bz3Var.e.n(false);
                    return;
                } else if (bz3Var.a == 1 && dy3.d(az3Var.I)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = az3Var.I;
                    tL_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(mz3Var.a).sendRequest(tL_messages_getStickers, new zy3(az3Var, str, (byte) 0));
                    return;
                } else {
                    String[] G0 = bm.G0();
                    String[] strArr = az3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        dy6.d0(mz3Var.a).O(G0, false);
                    }
                    az3Var.K = G0;
                    d0.X(G0, az3Var.I, false, new lw2(az3Var, str, d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 5:
                fz3 fz3Var = (fz3) ((d7) this.b).b;
                if (!fz3Var.n) {
                    fz3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 6:
                jz3 jz3Var = (jz3) ((iz3) this.b).b;
                ArrayList arrayList6 = jz3Var.o;
                if (!arrayList6.isEmpty()) {
                    jz3Var.l.e(true, 0.0f);
                    int i11 = jz3Var.k + 1;
                    jz3Var.k = i11;
                    if (i11 > arrayList6.size() - 1) {
                        jz3Var.k = 0;
                    }
                    wb9 wb9Var = jz3Var.j;
                    wb9Var.e((bd9) arrayList6.get(jz3Var.k));
                    jz3Var.j = jz3Var.i;
                    jz3Var.i = wb9Var;
                    jz3Var.p.invalidate();
                    return;
                }
                return;
            case 7:
                ((u04) this.b).a(true, true);
                return;
            case 8:
                z24 z24Var = (z24) this.b;
                if (z24Var.a0.getEmojiView() != null) {
                    a54 emojiView = z24Var.a0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = wz3.a;
                            int i12 = sparseIntArray.get(8);
                            if (i12 > 0) {
                                emojiView.Q.G0();
                                emojiView.V(i12);
                                emojiView.F(i12, bm.M(-9.0f));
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
            case 9:
                z34 z34Var = (z34) this.b;
                a44 a44Var = z34Var.a;
                if (!a44Var.G.W.G) {
                    ArrayList arrayList7 = new ArrayList();
                    a44Var.G.W.d(true);
                    a44Var.F(new i04(z34Var, arrayList7, (byte) 4), arrayList7, true);
                    return;
                }
                return;
            case 10:
                s34 s34Var = (s34) this.b;
                s34Var.x.f = true;
                s34Var.a(true);
                return;
            case 11:
                bm.S3(((o44) this.b).h, true, true);
                return;
            case 12:
                b94 b94Var = (b94) this.b;
                cy4 cy4Var = b94Var.C;
                Context context = b94Var.e;
                String str2 = wkc.a;
                int generateAudioSessionId = r10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                cy4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((kpb) cy4Var.c).a.getLooper()) {
                    obj = cy4Var.e;
                } else {
                    if (myLooper == ((kpb) cy4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    p5f.p(z);
                    obj = cy4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    cy4Var.f = valueOf;
                    hf0 hf0Var = new hf0(cy4Var, valueOf, (byte) 0);
                    kpb kpbVar = (kpb) cy4Var.c;
                    if (kpbVar.a.getLooper().getThread().isAlive()) {
                        kpbVar.e(hf0Var);
                    }
                    kpb kpbVar2 = b94Var.l.h;
                    jpb b = kpbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = kpbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 13:
                b94 b94Var2 = ((w84) this.b).a;
                b94Var2.q1(null);
                b94Var2.f1(0, 0);
                return;
            case 14:
                no8 no8Var = (no8) this.b;
                try {
                    synchronized (no8Var) {
                    }
                    no8Var.a.d(no8Var.c, no8Var.d);
                    no8Var.a(true);
                    return;
                } catch (n84 e2) {
                    ood.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    bqb.f(e2);
                    return;
                }
            case 15:
                new gza(((kj5) this.b).getContext()).show();
                return;
            case 16:
                int i13 = 0;
                ya4 ya4Var = (ya4) this.b;
                LongSparseArray longSparseArray = ya4Var.c;
                while (longSparseArray.size() > 0) {
                    int i14 = i13;
                    long keyAt = longSparseArray.keyAt(i14);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i14);
                    longSparseArray.removeAt(i14);
                    ArrayList arrayList8 = new ArrayList(hashMap.keySet());
                    ya4Var.d.addAll(arrayList8);
                    ddc ddcVar = new ddc(ya4Var, keyAt, arrayList8, hashMap, (byte) 4);
                    if (arrayList8.isEmpty()) {
                        ddcVar.a(new ArrayList());
                    } else {
                        ml7 a0 = ml7.a0(ya4Var.a);
                        a0.a.b(new nx2(a0, arrayList8, ddcVar, (byte) 23));
                    }
                    i13 = 0;
                }
                longSparseArray.clear();
                return;
            case 17:
                fd4 fd4Var = (fd4) this.b;
                fd4Var.a(fd4Var.L);
                return;
            case 18:
                ((gd4) this.b).b();
                return;
            case 19:
                ((nd4) this.b).a();
                return;
            case 20:
                td4 td4Var = (td4) this.b;
                HashMap hashMap2 = td4Var.c;
                md4 md4Var = td4Var.a;
                String str3 = md4Var.a;
                ArrayList arrayList9 = td4Var.b;
                td4Var.h = false;
                td4Var.g = false;
                if (!td4Var.f) {
                    td4Var.b();
                    int i15 = njc.t0;
                    for (int i16 = 0; i16 < 4; i16++) {
                        if (str3.equals(od4.i(i16))) {
                            i15 = i16;
                        }
                    }
                    int g = od4.g(i15);
                    int size = arrayList9.size();
                    Iterator it = arrayList9.iterator();
                    while (it.hasNext()) {
                        rd4 rd4Var2 = (rd4) it.next();
                        int i17 = g - rd4Var2.j;
                        Integer num = rd4Var2.i;
                        if (num != null) {
                            i4 = num.intValue() / 1000;
                        } else {
                            i4 = 0;
                        }
                        if (i17 - i4 >= 3600) {
                            rd4Var2.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(rd4Var2.c));
                        }
                    }
                    if (arrayList9.size() < size) {
                        td4Var.c();
                    }
                    if (!arrayList9.isEmpty()) {
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = new ArrayList();
                        int size2 = arrayList9.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            Object obj2 = arrayList9.get(i18);
                            i18++;
                            rd4 rd4Var3 = (rd4) obj2;
                            int i19 = size2;
                            if (hashMap2.containsKey(Long.valueOf(rd4Var3.c))) {
                                arrayList = arrayList11;
                            } else {
                                arrayList = arrayList10;
                            }
                            arrayList.add(rd4Var3);
                            size2 = i19;
                        }
                        arrayList9.clear();
                        arrayList9.addAll(arrayList10);
                        arrayList9.addAll(arrayList11);
                        if (arrayList10.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(td4Var.j, arrayList10.size());
                        }
                        for (int i20 = 0; i20 < min; i20++) {
                            rd4 rd4Var4 = (rd4) arrayList9.get(i20);
                            if (rd4Var4.g.equals("feed.likePost") || rd4Var4.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i20);
                            }
                        }
                        ArrayList arrayList12 = new ArrayList(arrayList9.subList(0, min));
                        td4Var.f = true;
                        int i21 = td4Var.k + 1;
                        td4Var.k = i21;
                        wf wfVar = new wf(td4Var, i21, arrayList12, (byte) 5);
                        int i22 = -1;
                        for (int i23 = 0; i23 < 4; i23++) {
                            if (str3.equals(od4.i(i23))) {
                                i22 = i23;
                            }
                        }
                        if (i22 < 0) {
                            od4.e.postRunnable(new ld4(wfVar, (byte) 0), 0L);
                        } else {
                            TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                            int size3 = arrayList12.size();
                            int i24 = 0;
                            while (i24 < size3) {
                                Object obj3 = arrayList12.get(i24);
                                int i25 = i24 + 1;
                                rd4 rd4Var5 = (rd4) obj3;
                                int i26 = i7;
                                long j3 = rd4Var5.a;
                                pd4 pd4Var = rd4Var5.f;
                                i = i26;
                                int i27 = rd4Var5.d;
                                int i28 = size3;
                                TLRPC.InputPeer j4 = od4.j(i22, j3, rd4Var5.b, rd4Var5.k, rd4Var5.l);
                                if (j4 == null) {
                                    od4.e.postRunnable(new ld4(wfVar, (byte) 1), 0L);
                                } else if (!rd4Var5.g.equals("feed.likePost") && !rd4Var5.g.equals("feed.dislikePost")) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j4;
                                    tL_inputFeedEvent.msg_id = i27;
                                    tL_inputFeedEvent.action = rd4Var5.g;
                                    tL_inputFeedEvent.surface = rd4Var5.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (pd4Var != null) {
                                        String str4 = pd4Var.c;
                                        if (str4 != null) {
                                            i2 = 4;
                                        } else {
                                            i2 = i;
                                        }
                                        Long l = pd4Var.a;
                                        if (l != null) {
                                            i3 = 3;
                                        } else {
                                            i3 = i;
                                        }
                                        tL_inputFeedEvent.flags = 96 | i2 | i3;
                                        if (l != null) {
                                            rd4Var = rd4Var5;
                                            j = l.longValue();
                                        } else {
                                            rd4Var = rd4Var5;
                                            j = 0;
                                        }
                                        tL_inputFeedEvent.recommendation_id = j;
                                        tL_inputFeedEvent.recommendation_rank = pd4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str4;
                                        rd4Var5 = rd4Var;
                                    }
                                    String str5 = rd4Var5.h;
                                    if (str5 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str5;
                                    }
                                    Integer num2 = rd4Var5.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = rd4Var5.j;
                                    tL_inputFeedEvent.random_id = rd4Var5.c;
                                    tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                                    i7 = i;
                                    size3 = i28;
                                    i24 = i25;
                                } else {
                                    TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                    TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                    tL_feed_dislikePost.peer = j4;
                                    tL_feed_likePost.peer = j4;
                                    tL_feed_dislikePost.msg_id = i27;
                                    tL_feed_likePost.msg_id = i27;
                                    tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                    if (rd4Var5.g.equals("feed.likePost")) {
                                        tL_messages_reportFeedEvents = tL_feed_likePost;
                                    }
                                    int[] iArr = {i};
                                    int i29 = i22;
                                    bm.f3(new md7(md4Var, iArr, i29, tL_messages_reportFeedEvents, wfVar, (byte) 14));
                                    jd4Var = new jd4((byte) 1, i29, iArr);
                                    od4.e.postRunnable(new av6(td4Var, i21, jd4Var, arrayList12, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i7;
                            tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                            int[] iArr2 = {i};
                            int i292 = i22;
                            bm.f3(new md7(md4Var, iArr2, i292, tL_messages_reportFeedEvents, wfVar, (byte) 14));
                            jd4Var = new jd4((byte) 1, i292, iArr2);
                            od4.e.postRunnable(new av6(td4Var, i21, jd4Var, arrayList12, (byte) 23), 60000L);
                            return;
                        }
                        jd4Var = null;
                        od4.e.postRunnable(new av6(td4Var, i21, jd4Var, arrayList12, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 22:
                tf4 tf4Var = (tf4) this.b;
                tf4Var.c();
                try {
                    tf4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    tf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
            case 23:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList13 = nwb.F;
                int size4 = arrayList13.size();
                for (int i30 = 0; i30 < size4; i30++) {
                    TLRPC.TL_theme tL_theme2 = ((mwb) arrayList13.get(i30)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            nwb.y1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 24:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((ch4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 25:
                ((vh4) this.b).j0(true);
                return;
            case 26:
                ((th4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 27:
                rj4 rj4Var = (rj4) ((qj4) this.b).g;
                ArrayList arrayList14 = rj4Var.h;
                if (!njc.h(njc.t0).p()) {
                    for (int i31 = 0; i31 < arrayList14.size(); i31++) {
                        if (((nj4) arrayList14.get(i31)).e && i31 != 0) {
                            a40 a40Var = rj4Var.J;
                            rj4 rj4Var2 = (rj4) a40Var.e;
                            ArrayList arrayList15 = rj4Var2.h;
                            SparseIntArray sparseIntArray2 = rj4Var2.m0;
                            int size5 = arrayList15.size();
                            if (i31 >= 0 && i31 < size5) {
                                ArrayList T0 = xi7.s1(njc.t0).T0();
                                int i32 = sparseIntArray2.get(i31);
                                int i33 = ((nj4) arrayList15.get(i31)).a;
                                for (int i34 = i31 - 1; i34 >= 0; i34--) {
                                    sparseIntArray2.put(i34 + 1, sparseIntArray2.get(i34));
                                }
                                di7 di7Var = (di7) T0.remove(i31);
                                di7Var.f = 0;
                                T0.add(0, di7Var);
                                sparseIntArray2.put(0, i32);
                                arrayList15.add(0, (nj4) arrayList15.remove(i31));
                                ((nj4) arrayList15.get(0)).a = i33;
                                for (int i35 = 0; i35 <= i31; i35++) {
                                    ((nj4) arrayList15.get(i35)).a = i35;
                                    ((di7) T0.get(i35)).f = i35;
                                }
                                for (int i36 = 0; i36 <= i31; i36++) {
                                    if (rj4Var2.L == i36) {
                                        if (i36 == i31) {
                                            i6 = 0;
                                        } else {
                                            i6 = i36 + 1;
                                        }
                                        rj4Var2.M = i6;
                                        rj4Var2.L = i6;
                                    }
                                    if (rj4Var2.s0 == i36) {
                                        if (i36 == i31) {
                                            i5 = 0;
                                        } else {
                                            i5 = i36 + 1;
                                        }
                                        rj4Var2.t0 = i5;
                                        rj4Var2.s0 = i5;
                                    }
                                }
                                a40Var.j(i31, 0);
                                rj4Var2.K.z(((nj4) arrayList15.get(i31)).a, i33);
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
            case 28:
                kk4 kk4Var = (kk4) this.b;
                bm.r(kk4Var.o0);
                kk4Var.a.a(false, true);
                return;
            default:
                kk4 kk4Var2 = ((yj4) this.b).a;
                kk4Var2.h(kk4Var2.F, kk4Var2.G, kk4Var2.I, kk4Var2.H, kk4Var2.E, kk4Var2.K, kk4Var2.x, false);
                return;
        }
    }

    public ux3(l94 l94Var, no8 no8Var) {
        this.a = (byte) 14;
        this.b = no8Var;
    }

    public ux3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
