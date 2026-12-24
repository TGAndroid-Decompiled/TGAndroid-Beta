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
import org.telegram.tlgen.TLMethod_feed_dislikePost;
import org.telegram.tlgen.TLMethod_feed_likePost;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_messages_reportFeedEvents;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
public final class nz3 implements Runnable {
    public final byte a;
    public final Object b;

    public nz3(j94 j94Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 9;
        this.b = j94Var;
    }

    @Override
    public final void run() {
        boolean z;
        Object obj;
        int min;
        int i;
        ArrayList arrayList;
        wd4 wd4Var;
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
                pz3 pz3Var = (pz3) this.b;
                ArrayList arrayList3 = pz3Var.w;
                ArrayList arrayList4 = pz3Var.s;
                qz3 qz3Var = pz3Var.O;
                b04 b04Var = qz3Var.s;
                int i8 = b04.y1;
                uz6 e0 = uz6.e0(b04Var.a);
                String str2 = pz3Var.I;
                if ("premium".equalsIgnoreCase(str2)) {
                    ArrayList k0 = e0.k0(7, false);
                    pz3Var.y = 0;
                    arrayList4.clear();
                    arrayList3.clear();
                    pz3Var.E.clear();
                    pz3Var.n.clear();
                    pz3Var.y++;
                    arrayList4.add(null);
                    arrayList3.add(0L);
                    arrayList4.addAll(k0);
                    pz3Var.y = k0.size() + pz3Var.y;
                    pz3Var.J = pz3Var.I;
                    pz3Var.f();
                    fz3 fz3Var = qz3Var.b;
                    int i9 = fz3.o3;
                    fz3Var.H1(0, 0);
                    qz3Var.f.c(false);
                    qz3Var.e.n(false);
                    return;
                } else if (qz3Var.a == 1 && sy3.d(pz3Var.I)) {
                    TLMethod_messages_getStickers tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
                    tLMethod_messages_getStickers.emoticon = pz3Var.I;
                    tLMethod_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(b04Var.a).sendRequest(tLMethod_messages_getStickers, new oz3(pz3Var, str2, (byte) 0));
                    return;
                } else {
                    String[] H0 = bm.H0();
                    String[] strArr = pz3Var.K;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        uz6.e0(b04Var.a).P(H0, false);
                    }
                    pz3Var.K = H0;
                    e0.Y(H0, pz3Var.I, false, new tw2(pz3Var, str2, e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 1:
                uz3 uz3Var = (uz3) ((d7) this.b).b;
                if (!uz3Var.n) {
                    uz3Var.r.setVisibility(8);
                    return;
                }
                return;
            case 2:
                yz3 yz3Var = (yz3) ((xz3) this.b).b;
                ArrayList arrayList5 = yz3Var.o;
                if (!arrayList5.isEmpty()) {
                    yz3Var.l.f(true, 0.0f);
                    int i10 = yz3Var.k + 1;
                    yz3Var.k = i10;
                    if (i10 > arrayList5.size() - 1) {
                        yz3Var.k = 0;
                    }
                    qe9 qe9Var = yz3Var.j;
                    qe9Var.e((vf9) arrayList5.get(yz3Var.k));
                    yz3Var.j = yz3Var.i;
                    yz3Var.i = qe9Var;
                    yz3Var.p.invalidate();
                    return;
                }
                return;
            case 3:
                ((h14) this.b).a(true, true);
                return;
            case 4:
                n34 n34Var = (n34) this.b;
                if (n34Var.b0.getEmojiView() != null) {
                    n54 emojiView = n34Var.b0.getEmojiView();
                    if (!emojiView.g0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.S.s;
                            char[] cArr = l04.a;
                            int i11 = sparseIntArray.get(8);
                            if (i11 > 0) {
                                emojiView.Q.I0();
                                emojiView.U(i11);
                                emojiView.E(i11, bm.M(-9.0f));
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
                m44 m44Var = (m44) this.b;
                n44 n44Var = m44Var.a;
                if (!n44Var.G.W.G) {
                    ArrayList arrayList6 = new ArrayList();
                    n44Var.G.W.d(true);
                    n44Var.F(new z24(m44Var, arrayList6, (byte) 2), arrayList6, true);
                    return;
                }
                return;
            case 6:
                f44 f44Var = (f44) this.b;
                f44Var.x.f = true;
                f44Var.a(true);
                return;
            case 7:
                bm.T3(((b54) this.b).h, true, true);
                return;
            case 8:
                o94 o94Var = (o94) this.b;
                xy4 xy4Var = o94Var.C;
                Context context = o94Var.e;
                String str3 = spc.a;
                int generateAudioSessionId = q10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                xy4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((ktb) xy4Var.c).a.getLooper()) {
                    obj = xy4Var.e;
                } else {
                    if (myLooper == ((ktb) xy4Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uaf.p(z);
                    obj = xy4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    xy4Var.f = valueOf;
                    if0 if0Var = new if0(xy4Var, valueOf, (byte) 0);
                    ktb ktbVar = (ktb) xy4Var.c;
                    if (ktbVar.a.getLooper().getThread().isAlive()) {
                        ktbVar.e(if0Var);
                    }
                    ktb ktbVar2 = o94Var.l.h;
                    jtb b = ktbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = ktbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 9:
                o94 o94Var2 = ((j94) this.b).a;
                o94Var2.q1(null);
                o94Var2.f1(0, 0);
                return;
            case 10:
                zq8 zq8Var = (zq8) this.b;
                try {
                    synchronized (zq8Var) {
                    }
                    zq8Var.a.d(zq8Var.c, zq8Var.d);
                    zq8Var.a(true);
                    return;
                } catch (a94 e) {
                    rtd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    cub.c(e);
                    return;
                }
            case 11:
                new k2b(((uk5) this.b).getContext()).show();
                return;
            case 12:
                lb4 lb4Var = (lb4) this.b;
                LongSparseArray longSparseArray = lb4Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList7 = new ArrayList(hashMap.keySet());
                    lb4Var.d.addAll(arrayList7);
                    qhc qhcVar = new qhc(lb4Var, keyAt, arrayList7, hashMap, (byte) 4);
                    if (arrayList7.isEmpty()) {
                        qhcVar.a(new ArrayList());
                    } else {
                        en7 a0 = en7.a0(lb4Var.a);
                        a0.a.b(new n13(a0, arrayList7, qhcVar, (byte) 22));
                    }
                }
                longSparseArray.clear();
                return;
            case 13:
                sd4 sd4Var = (sd4) this.b;
                sd4Var.a(sd4Var.L);
                return;
            case 14:
                ((td4) this.b).b();
                return;
            case 15:
                ((ae4) this.b).a();
                return;
            case 16:
                String str4 = "feed.dislikePost";
                ge4 ge4Var = (ge4) this.b;
                HashMap hashMap2 = ge4Var.c;
                zd4 zd4Var = ge4Var.a;
                String str5 = zd4Var.a;
                ArrayList arrayList8 = ge4Var.b;
                ge4Var.h = false;
                ge4Var.g = false;
                if (!ge4Var.f) {
                    ge4Var.c();
                    int i12 = znc.t0;
                    for (int i13 = 0; i13 < 4; i13++) {
                        if (str5.equals(be4.i(i13))) {
                            i12 = i13;
                        }
                    }
                    int g = be4.g(i12);
                    int size = arrayList8.size();
                    Iterator it = arrayList8.iterator();
                    while (it.hasNext()) {
                        ee4 ee4Var = (ee4) it.next();
                        int i14 = g - ee4Var.j;
                        Integer num = ee4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i14 - i5 >= 3600) {
                            ee4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(ee4Var.c));
                        }
                    }
                    if (arrayList8.size() < size) {
                        ge4Var.d();
                    }
                    if (!arrayList8.isEmpty()) {
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        int size2 = arrayList8.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            Object obj2 = arrayList8.get(i15);
                            i15++;
                            ee4 ee4Var2 = (ee4) obj2;
                            if (hashMap2.containsKey(Long.valueOf(ee4Var2.c))) {
                                arrayList2 = arrayList10;
                            } else {
                                arrayList2 = arrayList9;
                            }
                            arrayList2.add(ee4Var2);
                        }
                        arrayList8.clear();
                        arrayList8.addAll(arrayList9);
                        arrayList8.addAll(arrayList10);
                        if (arrayList9.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(ge4Var.j, arrayList9.size());
                        }
                        for (int i16 = 0; i16 < min; i16++) {
                            ee4 ee4Var3 = (ee4) arrayList8.get(i16);
                            if (ee4Var3.g.equals("feed.likePost") || ee4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i16);
                            }
                        }
                        ArrayList arrayList11 = new ArrayList(arrayList8.subList(0, min));
                        ge4Var.f = true;
                        int i17 = ge4Var.k + 1;
                        ge4Var.k = i17;
                        wf wfVar = new wf(ge4Var, i17, arrayList11, (byte) 5);
                        int i18 = -1;
                        for (int i19 = 0; i19 < 4; i19++) {
                            if (str5.equals(be4.i(i19))) {
                                i18 = i19;
                            }
                        }
                        if (i18 < 0) {
                            be4.e.postRunnable(new yd4(wfVar, (byte) 0), 0L);
                        } else {
                            TLMethod_messages_reportFeedEvents tLMethod_messages_reportFeedEvents = new TLMethod_messages_reportFeedEvents();
                            int size3 = arrayList11.size();
                            int i20 = 0;
                            while (i20 < size3) {
                                Object obj3 = arrayList11.get(i20);
                                i20++;
                                ee4 ee4Var4 = (ee4) obj3;
                                long j2 = ee4Var4.a;
                                ce4 ce4Var = ee4Var4.f;
                                int i21 = ee4Var4.d;
                                TLRPC.InputPeer j3 = be4.j(i18, j2, ee4Var4.b, ee4Var4.k, ee4Var4.l);
                                if (j3 == null) {
                                    be4.e.postRunnable(new yd4(wfVar, (byte) 1), 0L);
                                } else if (!ee4Var4.g.equals("feed.likePost") && !ee4Var4.g.equals(str4)) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j3;
                                    tL_inputFeedEvent.msg_id = i21;
                                    tL_inputFeedEvent.action = ee4Var4.g;
                                    tL_inputFeedEvent.surface = ee4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (ce4Var != null) {
                                        String str6 = ce4Var.c;
                                        if (str6 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = 0;
                                        }
                                        Long l = ce4Var.a;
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
                                        tL_inputFeedEvent.recommendation_rank = ce4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str6;
                                    } else {
                                        i2 = i17;
                                        str = str4;
                                    }
                                    String str7 = ee4Var4.h;
                                    if (str7 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str7;
                                    }
                                    Integer num2 = ee4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = ee4Var4.j;
                                    tL_inputFeedEvent.random_id = ee4Var4.c;
                                    tLMethod_messages_reportFeedEvents.events.add(tL_inputFeedEvent);
                                    str4 = str;
                                    i17 = i2;
                                } else {
                                    i = i17;
                                    TLMethod_feed_likePost tLMethod_feed_likePost = new TLMethod_feed_likePost();
                                    TLMethod_feed_dislikePost tLMethod_feed_dislikePost = new TLMethod_feed_dislikePost();
                                    tLMethod_feed_dislikePost.peer = j3;
                                    tLMethod_feed_likePost.peer = j3;
                                    tLMethod_feed_dislikePost.msg_id = i21;
                                    tLMethod_feed_likePost.msg_id = i21;
                                    if (ee4Var4.g.equals("feed.likePost")) {
                                        tLMethod_messages_reportFeedEvents = tLMethod_feed_likePost;
                                    } else {
                                        tLMethod_messages_reportFeedEvents = tLMethod_feed_dislikePost;
                                    }
                                    int[] iArr = {0};
                                    int i22 = i18;
                                    of ofVar = new of(zd4Var, iArr, i22, tLMethod_messages_reportFeedEvents, wfVar, arrayList11, (byte) 6);
                                    arrayList = arrayList11;
                                    bm.g3(ofVar);
                                    wd4Var = new wd4((byte) 1, i22, iArr);
                                    be4.e.postRunnable(new rw6(ge4Var, i, wd4Var, arrayList, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i17;
                            int[] iArr2 = {0};
                            int i222 = i18;
                            of ofVar2 = new of(zd4Var, iArr2, i222, tLMethod_messages_reportFeedEvents, wfVar, arrayList11, (byte) 6);
                            arrayList = arrayList11;
                            bm.g3(ofVar2);
                            wd4Var = new wd4((byte) 1, i222, iArr2);
                            be4.e.postRunnable(new rw6(ge4Var, i, wd4Var, arrayList, (byte) 23), 60000L);
                            return;
                        }
                        i = i17;
                        arrayList = arrayList11;
                        wd4Var = null;
                        be4.e.postRunnable(new rw6(ge4Var, i, wd4Var, arrayList, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 18:
                gg4 gg4Var = (gg4) this.b;
                gg4Var.c();
                try {
                    gg4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    gg4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 19:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList12 = p0c.F;
                int size4 = arrayList12.size();
                for (int i23 = 0; i23 < size4; i23++) {
                    TLRPC.TL_theme tL_theme2 = ((o0c) arrayList12.get(i23)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            p0c.w1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((oh4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 21:
                ((hi4) this.b).j0(true);
                return;
            case 22:
                ((fi4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 23:
                ck4 ck4Var = (ck4) ((bk4) this.b).g;
                ArrayList arrayList13 = ck4Var.h;
                if (!znc.h(znc.t0).p()) {
                    for (int i24 = 0; i24 < arrayList13.size(); i24++) {
                        if (((yj4) arrayList13.get(i24)).e && i24 != 0) {
                            o82 o82Var = ck4Var.J;
                            ck4 ck4Var2 = (ck4) o82Var.e;
                            ArrayList arrayList14 = ck4Var2.h;
                            SparseIntArray sparseIntArray2 = ck4Var2.m0;
                            int size5 = arrayList14.size();
                            if (i24 >= 0 && i24 < size5) {
                                ArrayList T0 = pk7.u1(znc.t0).T0();
                                int i25 = sparseIntArray2.get(i24);
                                int i26 = ((yj4) arrayList14.get(i24)).a;
                                for (int i27 = i24 - 1; i27 >= 0; i27--) {
                                    sparseIntArray2.put(i27 + 1, sparseIntArray2.get(i27));
                                }
                                vj7 vj7Var = (vj7) T0.remove(i24);
                                vj7Var.f = 0;
                                T0.add(0, vj7Var);
                                sparseIntArray2.put(0, i25);
                                arrayList14.add(0, (yj4) arrayList14.remove(i24));
                                ((yj4) arrayList14.get(0)).a = i26;
                                for (int i28 = 0; i28 <= i24; i28++) {
                                    ((yj4) arrayList14.get(i28)).a = i28;
                                    ((vj7) T0.get(i28)).f = i28;
                                }
                                for (int i29 = 0; i29 <= i24; i29++) {
                                    if (ck4Var2.L == i29) {
                                        if (i29 == i24) {
                                            i7 = 0;
                                        } else {
                                            i7 = i29 + 1;
                                        }
                                        ck4Var2.M = i7;
                                        ck4Var2.L = i7;
                                    }
                                    if (ck4Var2.s0 == i29) {
                                        if (i29 == i24) {
                                            i6 = 0;
                                        } else {
                                            i6 = i29 + 1;
                                        }
                                        ck4Var2.t0 = i6;
                                        ck4Var2.s0 = i6;
                                    }
                                }
                                o82Var.j(i24, 0);
                                ck4Var2.K.Z(((yj4) arrayList14.get(i24)).a, i26);
                                ck4Var2.o();
                                ck4Var2.E = true;
                                ck4Var2.G.setItemAnimator(ck4Var2.u0);
                            }
                            ck4Var.G.B0(0);
                            ck4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 24:
                vk4 vk4Var = (vk4) this.b;
                bm.r(vk4Var.o0);
                vk4Var.a.a(false, true);
                return;
            case 25:
                vk4 vk4Var2 = ((jk4) this.b).a;
                vk4Var2.h(vk4Var2.F, vk4Var2.G, vk4Var2.I, vk4Var2.H, vk4Var2.E, vk4Var2.K, vk4Var2.x, false);
                return;
            case 26:
                ((FiltersSetupActivity) ((cv) this.b).g3).getMessagesController().s3();
                return;
            case 27:
                bl4 bl4Var = (bl4) this.b;
                bl4Var.s.a();
                bl4Var.n.invalidate();
                bl4Var.I.g0(true);
                return;
            case 28:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((bk4) this.b).g;
                if (!znc.h(znc.t0).p()) {
                    ArrayList T02 = filtersSetupActivity.getMessagesController().T0();
                    int i30 = 0;
                    while (true) {
                        if (i30 < T02.size()) {
                            if (((vj7) T02.get(i30)).d() && i30 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList15 = filtersSetupActivity2.getMessagesController().I0;
                                if (i30 >= 0 && i30 < arrayList15.size()) {
                                    arrayList15.add(0, (vj7) arrayList15.remove(i30));
                                    for (int i31 = 0; i31 <= i30; i31++) {
                                        ((vj7) arrayList15.get(i31)).f = i31;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.g0(true);
                                }
                                filtersSetupActivity.a.B0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused2) {
                                }
                                j41.b0(filtersSetupActivity).J(2131624018, bm.W2(wi6.a0("LimitReachedReorderFolder", null, 2131748613, wi6.M0(2131750763, null))), wi6.M0(2131746627, null), 5000, false, new zk4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i30++;
                            }
                        }
                    }
                }
                filtersSetupActivity.f0(null);
                return;
            default:
                ((CancellationSignal) this.b).cancel();
                return;
        }
    }

    public nz3(y94 y94Var, zq8 zq8Var) {
        this.a = (byte) 10;
        this.b = zq8Var;
    }

    public nz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
