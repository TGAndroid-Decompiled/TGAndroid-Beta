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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
public final class g24 implements Runnable {
    public final byte a;
    public final Object b;

    public g24(nd4 nd4Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 13;
        this.b = nd4Var;
    }

    @Override
    public final void run() {
        g24 g24Var;
        boolean z;
        Object obj;
        int min;
        int i;
        int i2;
        si4 si4Var;
        Object obj2;
        ArrayList arrayList;
        ii4 ii4Var;
        int i3;
        int i4;
        long j;
        ArrayList arrayList2;
        int i5;
        TLRPC.Document document;
        int i6;
        int i7;
        int i8 = 0;
        switch (this.a) {
            case 0:
                i24 i24Var = ((h24) this.b).a;
                i24Var.q1.setVisibility(4);
                i24Var.p1.setVisibility(4);
                ImageView imageView = i24Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 1:
                t24 t24Var = (t24) this.b;
                ArrayList arrayList3 = t24Var.y;
                ArrayList arrayList4 = t24Var.x;
                if (t24Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = t24Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = t24Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLObject();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList3.get(i9)).intValue() + 1);
                            jSONObject2.put("t", ((float) ((Long) arrayList4.get(i9)).longValue()) / 1000.0f);
                            jSONArray.put(i9, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        ?? tLMethod = new TLMethod();
                        long j2 = t24Var.N;
                        if (j2 != 0) {
                            tLMethod.top_msg_id = (int) j2;
                            tLMethod.flags |= 1;
                        }
                        tLMethod.action = tL_sendMessageEmojiInteraction;
                        tLMethod.peer = kq7.w1(t24Var.b).n1(t24Var.M);
                        ConnectionsManager.getInstance(t24Var.b).sendRequest(tLMethod, null);
                        t24Var.r = 0;
                        t24Var.w = null;
                        t24Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                    } catch (JSONException e) {
                        t24Var.r = 0;
                        g24Var = null;
                        t24Var.w = null;
                        t24Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                        mk4.g(e, true);
                    }
                }
                g24Var = null;
                t24Var.H = g24Var;
                return;
            case 2:
                q51.e();
                w19 w19Var = new w19((e) new hx0((id8) this.b), 14, false);
                w19Var.setOnDismissListener(new h5((byte) 6));
                w19Var.show();
                return;
            case 3:
                ((f34) this.b).F();
                return;
            case 4:
                m34 m34Var = (m34) this.b;
                ArrayList arrayList5 = m34Var.w;
                ArrayList arrayList6 = m34Var.s;
                n34 n34Var = m34Var.R;
                y34 y34Var = n34Var.s;
                int i10 = y34.B1;
                q57 e0 = q57.e0(y34Var.a);
                String str = m34Var.L;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList k0 = e0.k0(7, false);
                    m34Var.y = 0;
                    arrayList6.clear();
                    arrayList5.clear();
                    m34Var.H.clear();
                    m34Var.n.clear();
                    m34Var.y++;
                    arrayList6.add(null);
                    arrayList5.add(0L);
                    arrayList6.addAll(k0);
                    m34Var.y = k0.size() + m34Var.y;
                    m34Var.M = m34Var.L;
                    m34Var.f();
                    c34 c34Var = n34Var.b;
                    int i11 = c34.r3;
                    c34Var.I1(0, 0);
                    n34Var.f.c(false);
                    n34Var.e.n(false);
                    return;
                } else if (n34Var.a == 1 && p24.d(m34Var.L)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.emoticon = m34Var.L;
                    tLMethod2.hash = 0L;
                    ConnectionsManager.getInstance(y34Var.a).sendRequest(tLMethod2, new l34(m34Var, str, (byte) 0));
                    return;
                } else {
                    String[] H0 = an.H0();
                    String[] strArr = m34Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        q57.e0(y34Var.a).P(H0, false);
                    }
                    m34Var.N = H0;
                    e0.Y(H0, m34Var.L, false, new wy2(m34Var, str, e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 5:
                r34 r34Var = (r34) ((d7) this.b).b;
                if (!r34Var.n) {
                    r34Var.r.setVisibility(8);
                    return;
                }
                return;
            case 6:
                v34 v34Var = (v34) ((u34) this.b).b;
                ArrayList arrayList7 = v34Var.o;
                if (!arrayList7.isEmpty()) {
                    v34Var.l.f(true, 0.0f);
                    int i12 = v34Var.k + 1;
                    v34Var.k = i12;
                    if (i12 > arrayList7.size() - 1) {
                        v34Var.k = 0;
                    }
                    el9 el9Var = v34Var.j;
                    el9Var.e((jm9) arrayList7.get(v34Var.k));
                    v34Var.j = v34Var.i;
                    v34Var.i = el9Var;
                    v34Var.p.invalidate();
                    return;
                }
                return;
            case 7:
                ((e54) this.b).a(true, true);
                return;
            case 8:
                j74 j74Var = (j74) this.b;
                if (j74Var.e0.getEmojiView() != null) {
                    j94 emojiView = j74Var.e0.getEmojiView();
                    if (!emojiView.j0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.V.s;
                            char[] cArr = i44.a;
                            int i13 = sparseIntArray.get(8);
                            if (i13 > 0) {
                                emojiView.T.I0();
                                emojiView.U(i13);
                                emojiView.D(i13, an.M(-9.0f));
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
                i84 i84Var = (i84) this.b;
                j84 j84Var = i84Var.a;
                if (!j84Var.J.c0.J) {
                    ArrayList arrayList8 = new ArrayList();
                    j84Var.J.c0.d(true);
                    j84Var.F(new e34(i84Var, arrayList8, (byte) 5), arrayList8, true);
                    return;
                }
                return;
            case 10:
                b84 b84Var = (b84) this.b;
                b84Var.x.f = true;
                b84Var.a(true);
                return;
            case 11:
                an.U3(((x84) this.b).h, true, true);
                return;
            case 12:
                td4 td4Var = (td4) this.b;
                t35 t35Var = td4Var.C;
                Context context = td4Var.e;
                String str2 = ghe.a;
                int generateAudioSessionId = z20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                t35Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((a1c) t35Var.c).a.getLooper()) {
                    obj = t35Var.e;
                } else {
                    if (myLooper == ((a1c) t35Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i4h.q(z);
                    obj = t35Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    t35Var.f = valueOf;
                    qg0 qg0Var = new qg0(t35Var, valueOf, (byte) 0);
                    a1c a1cVar = (a1c) t35Var.c;
                    if (a1cVar.a.getLooper().getThread().isAlive()) {
                        a1cVar.f(qg0Var);
                    }
                    a1c a1cVar2 = td4Var.l.h;
                    z0c b = a1cVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = a1cVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 13:
                td4 td4Var2 = ((nd4) this.b).a;
                td4Var2.t1(null);
                td4Var2.g1(0, 0);
                return;
            case 14:
                ix8 ix8Var = (ix8) this.b;
                try {
                    synchronized (ix8Var) {
                    }
                    ix8Var.a.d(ix8Var.c, ix8Var.d);
                    ix8Var.a(true);
                    return;
                } catch (cd4 e2) {
                    rmf.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    zwd.j(e2);
                    return;
                }
            case 15:
                new y9b(((zp5) this.b).getContext()).show();
                return;
            case 16:
                lf4 lf4Var = (lf4) this.b;
                ((fke) lf4Var.a).f(new jf4(lf4Var, (byte) 5), true);
                return;
            case 17:
                int i14 = 0;
                yf4 yf4Var = (yf4) this.b;
                LongSparseArray longSparseArray = yf4Var.c;
                while (longSparseArray.size() > 0) {
                    int i15 = i14;
                    long keyAt = longSparseArray.keyAt(i15);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i15);
                    longSparseArray.removeAt(i15);
                    ArrayList arrayList9 = new ArrayList(hashMap.keySet());
                    yf4Var.d.addAll(arrayList9);
                    b9e b9eVar = new b9e(yf4Var, keyAt, arrayList9, hashMap, (byte) 4);
                    if (arrayList9.isEmpty()) {
                        b9eVar.a(new ArrayList());
                    } else {
                        at7 b0 = at7.b0(yf4Var.a);
                        b0.a.b(new p33(b0, arrayList9, b9eVar, (byte) 22));
                    }
                    i14 = 0;
                }
                longSparseArray.clear();
                return;
            case 18:
                fi4 fi4Var = (fi4) this.b;
                fi4Var.a(fi4Var.O);
                return;
            case 19:
                ((gi4) this.b).b();
                return;
            case 20:
                ((mi4) this.b).a();
                return;
            case 21:
                si4 si4Var2 = (si4) this.b;
                HashMap hashMap2 = si4Var2.c;
                li4 li4Var = si4Var2.a;
                String str3 = li4Var.a;
                ArrayList arrayList10 = si4Var2.b;
                si4Var2.h = false;
                si4Var2.g = false;
                if (!si4Var2.f) {
                    si4Var2.c();
                    int i16 = mfe.w0;
                    for (int i17 = 0; i17 < 4; i17++) {
                        if (str3.equals(ni4.i(i17))) {
                            i16 = i17;
                        }
                    }
                    int g = ni4.g(i16);
                    int size = arrayList10.size();
                    Iterator it = arrayList10.iterator();
                    while (it.hasNext()) {
                        qi4 qi4Var = (qi4) it.next();
                        int i18 = g - qi4Var.j;
                        Integer num = qi4Var.i;
                        if (num != null) {
                            i5 = num.intValue() / 1000;
                        } else {
                            i5 = 0;
                        }
                        if (i18 - i5 >= 3600) {
                            qi4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(qi4Var.c));
                        }
                    }
                    if (arrayList10.size() < size) {
                        si4Var2.d();
                    }
                    if (!arrayList10.isEmpty()) {
                        ArrayList arrayList11 = new ArrayList();
                        ArrayList arrayList12 = new ArrayList();
                        int size2 = arrayList10.size();
                        int i19 = 0;
                        while (i19 < size2) {
                            Object obj3 = arrayList10.get(i19);
                            int i20 = i19 + 1;
                            qi4 qi4Var2 = (qi4) obj3;
                            if (hashMap2.containsKey(Long.valueOf(qi4Var2.c))) {
                                arrayList2 = arrayList12;
                            } else {
                                arrayList2 = arrayList11;
                            }
                            arrayList2.add(qi4Var2);
                            i19 = i20;
                        }
                        arrayList10.clear();
                        arrayList10.addAll(arrayList11);
                        arrayList10.addAll(arrayList12);
                        if (arrayList11.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(si4Var2.j, arrayList11.size());
                        }
                        for (int i21 = 0; i21 < min; i21++) {
                            qi4 qi4Var3 = (qi4) arrayList10.get(i21);
                            if (qi4Var3.g.equals("feed.likePost") || qi4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i21);
                            }
                        }
                        ArrayList arrayList13 = new ArrayList(arrayList10.subList(0, min));
                        si4Var2.f = true;
                        int i22 = si4Var2.k + 1;
                        si4Var2.k = i22;
                        wg wgVar = new wg(si4Var2, i22, arrayList13, (byte) 5);
                        int i23 = -1;
                        for (int i24 = 0; i24 < 4; i24++) {
                            if (str3.equals(ni4.i(i24))) {
                                i23 = i24;
                            }
                        }
                        if (i23 < 0) {
                            ni4.e.postRunnable(new ki4(wgVar, (byte) 0), 0L);
                            i = i22;
                            arrayList = arrayList13;
                            si4Var = si4Var2;
                        } else {
                            ?? tLMethod3 = new TLMethod();
                            tLMethod3.events = new ArrayList<>();
                            int size3 = arrayList13.size();
                            int i25 = 0;
                            while (i25 < size3) {
                                Object obj4 = arrayList13.get(i25);
                                int i26 = i25 + 1;
                                qi4 qi4Var4 = (qi4) obj4;
                                int i27 = i8;
                                long j3 = qi4Var4.a;
                                oi4 oi4Var = qi4Var4.f;
                                i2 = i27;
                                int i28 = qi4Var4.d;
                                si4Var = si4Var2;
                                int i29 = size3;
                                i = i22;
                                TLRPC.InputPeer j4 = ni4.j(i23, j3, qi4Var4.b, qi4Var4.k, qi4Var4.l);
                                if (j4 == null) {
                                    ni4.e.postRunnable(new ki4(wgVar, (byte) 1), 0L);
                                    arrayList = arrayList13;
                                } else if (!qi4Var4.g.equals("feed.likePost") && !qi4Var4.g.equals("feed.dislikePost")) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j4;
                                    tL_inputFeedEvent.msg_id = i28;
                                    tL_inputFeedEvent.action = qi4Var4.g;
                                    tL_inputFeedEvent.surface = qi4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (oi4Var != null) {
                                        String str4 = oi4Var.c;
                                        if (str4 != null) {
                                            i3 = 4;
                                        } else {
                                            i3 = i2;
                                        }
                                        Long l = oi4Var.a;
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
                                        tL_inputFeedEvent.recommendation_rank = oi4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str4;
                                    }
                                    String str5 = qi4Var4.h;
                                    if (str5 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str5;
                                    }
                                    Integer num2 = qi4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = qi4Var4.j;
                                    tL_inputFeedEvent.random_id = qi4Var4.c;
                                    tLMethod3.events.add(tL_inputFeedEvent);
                                    si4Var2 = si4Var;
                                    i8 = i2;
                                    size3 = i29;
                                    i25 = i26;
                                    i22 = i;
                                } else {
                                    ?? tLMethod4 = new TLMethod();
                                    ?? tLMethod5 = new TLMethod();
                                    tLMethod5.peer = j4;
                                    tLMethod4.peer = j4;
                                    tLMethod5.msg_id = i28;
                                    tLMethod4.msg_id = i28;
                                    obj2 = tLMethod5;
                                    if (qi4Var4.g.equals("feed.likePost")) {
                                        obj2 = tLMethod4;
                                    }
                                    int[] iArr = {i2};
                                    og ogVar = new og(li4Var, iArr, i23, obj2, wgVar, arrayList13, (byte) 6);
                                    arrayList = arrayList13;
                                    an.h3(ogVar);
                                    ii4Var = new ii4((byte) 1, i23, iArr);
                                    ni4.e.postRunnable(new n27(si4Var, i, ii4Var, arrayList, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i22;
                            i2 = i8;
                            si4Var = si4Var2;
                            obj2 = tLMethod3;
                            int[] iArr2 = {i2};
                            og ogVar2 = new og(li4Var, iArr2, i23, obj2, wgVar, arrayList13, (byte) 6);
                            arrayList = arrayList13;
                            an.h3(ogVar2);
                            ii4Var = new ii4((byte) 1, i23, iArr2);
                            ni4.e.postRunnable(new n27(si4Var, i, ii4Var, arrayList, (byte) 23), 60000L);
                            return;
                        }
                        ii4Var = null;
                        ni4.e.postRunnable(new n27(si4Var, i, ii4Var, arrayList, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 23:
                uk4 uk4Var = (uk4) this.b;
                uk4Var.c();
                try {
                    uk4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    uk4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    return;
                }
            case 24:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList14 = ord.F;
                int size4 = arrayList14.size();
                for (int i30 = 0; i30 < size4; i30++) {
                    TLRPC.TL_theme tL_theme2 = ((nrd) arrayList14.get(i30)).J;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            ord.x1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 25:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((dm4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 26:
                ((wm4) this.b).r0(true);
                return;
            case 27:
                ((um4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 28:
                so4 so4Var = (so4) ((ro4) this.b).g;
                ArrayList arrayList15 = so4Var.h;
                if (!mfe.h(mfe.w0).p()) {
                    for (int i31 = 0; i31 < arrayList15.size(); i31++) {
                        if (((oo4) arrayList15.get(i31)).e && i31 != 0) {
                            ma2 ma2Var = so4Var.M;
                            so4 so4Var2 = (so4) ma2Var.e;
                            ArrayList arrayList16 = so4Var2.h;
                            SparseIntArray sparseIntArray2 = so4Var2.p0;
                            int size5 = arrayList16.size();
                            if (i31 >= 0 && i31 < size5) {
                                ArrayList V0 = kq7.w1(mfe.w0).V0();
                                int i32 = sparseIntArray2.get(i31);
                                int i33 = ((oo4) arrayList16.get(i31)).a;
                                for (int i34 = i31 - 1; i34 >= 0; i34--) {
                                    sparseIntArray2.put(i34 + 1, sparseIntArray2.get(i34));
                                }
                                qp7 qp7Var = (qp7) V0.remove(i31);
                                qp7Var.f = 0;
                                V0.add(0, qp7Var);
                                sparseIntArray2.put(0, i32);
                                arrayList16.add(0, (oo4) arrayList16.remove(i31));
                                ((oo4) arrayList16.get(0)).a = i33;
                                for (int i35 = 0; i35 <= i31; i35++) {
                                    ((oo4) arrayList16.get(i35)).a = i35;
                                    ((qp7) V0.get(i35)).f = i35;
                                }
                                for (int i36 = 0; i36 <= i31; i36++) {
                                    if (so4Var2.O == i36) {
                                        if (i36 == i31) {
                                            i7 = 0;
                                        } else {
                                            i7 = i36 + 1;
                                        }
                                        so4Var2.P = i7;
                                        so4Var2.O = i7;
                                    }
                                    if (so4Var2.v0 == i36) {
                                        if (i36 == i31) {
                                            i6 = 0;
                                        } else {
                                            i6 = i36 + 1;
                                        }
                                        so4Var2.w0 = i6;
                                        so4Var2.v0 = i6;
                                    }
                                }
                                ma2Var.j(i31, 0);
                                so4Var2.N.q(((oo4) arrayList16.get(i31)).a, i33);
                                so4Var2.o();
                                so4Var2.H = true;
                                so4Var2.J.setItemAnimator(so4Var2.x0);
                            }
                            so4Var.J.B0(0);
                            so4Var.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                op4 op4Var = (op4) this.b;
                an.r(op4Var.r0);
                op4Var.a.a(false, true);
                return;
        }
    }

    public g24(de4 de4Var, ix8 ix8Var) {
        this.a = (byte) 14;
        this.b = ix8Var;
    }

    public g24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
