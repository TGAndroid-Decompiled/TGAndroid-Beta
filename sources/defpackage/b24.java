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
import org.telegram.tlgen.TLMethod_feed_dislikePost;
import org.telegram.tlgen.TLMethod_feed_likePost;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_messages_reportFeedEvents;
import org.telegram.tlgen.TLMethod_messages_setTyping;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.webrtc.EglBase;
public final class b24 implements Runnable {
    public final byte a;
    public final Object b;

    public b24(sd4 sd4Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 15;
        this.b = sd4Var;
    }

    @Override
    public final void run() {
        b24 b24Var;
        boolean z;
        Object obj;
        int min;
        int i;
        TLMethod_messages_reportFeedEvents tLMethod_messages_reportFeedEvents;
        ArrayList arrayList;
        ni4 ni4Var;
        int i2;
        int i3;
        long j;
        ArrayList arrayList2;
        int i4;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((EglBase.EglConnection) this.b).release();
                return;
            case 1:
                k31.u(((l24) ((rw) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 2:
                l24 l24Var = ((k24) this.b).a;
                l24Var.q1.setVisibility(4);
                l24Var.p1.setVisibility(4);
                ImageView imageView = l24Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 3:
                w24 w24Var = (w24) this.b;
                ArrayList arrayList3 = w24Var.y;
                ArrayList arrayList4 = w24Var.x;
                if (w24Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = w24Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = w24Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList3.get(i5)).intValue() + 1);
                            jSONObject2.put("t", ((float) ((Long) arrayList4.get(i5)).longValue()) / 1000.0f);
                            jSONArray.put(i5, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLMethod_messages_setTyping tLMethod_messages_setTyping = new TLMethod_messages_setTyping();
                        long j2 = w24Var.N;
                        if (j2 != 0) {
                            tLMethod_messages_setTyping.top_msg_id = (int) j2;
                            tLMethod_messages_setTyping.flags |= 1;
                        }
                        tLMethod_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tLMethod_messages_setTyping.peer = cq7.w1(w24Var.b).n1(w24Var.M);
                        ConnectionsManager.getInstance(w24Var.b).sendRequest(tLMethod_messages_setTyping, null);
                        w24Var.r = 0;
                        w24Var.w = null;
                        w24Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                    } catch (JSONException e) {
                        w24Var.r = 0;
                        b24Var = null;
                        w24Var.w = null;
                        w24Var.s = 0L;
                        arrayList4.clear();
                        arrayList3.clear();
                        rk4.g(e, true);
                    }
                }
                b24Var = null;
                w24Var.H = b24Var;
                return;
            case 4:
                u51.e();
                a19 a19Var = new a19((e) new lx0((nc8) this.b), 14, false);
                a19Var.setOnDismissListener(new h5((byte) 6));
                a19Var.show();
                return;
            case 5:
                ((i34) this.b).F();
                return;
            case 6:
                p34 p34Var = (p34) this.b;
                ArrayList arrayList5 = p34Var.w;
                ArrayList arrayList6 = p34Var.s;
                q34 q34Var = p34Var.R;
                b44 b44Var = q34Var.s;
                int i6 = b44.B1;
                i57 e0 = i57.e0(b44Var.a);
                String str = p34Var.L;
                if ("premium".equalsIgnoreCase(str)) {
                    ArrayList k0 = e0.k0(7, false);
                    p34Var.y = 0;
                    arrayList6.clear();
                    arrayList5.clear();
                    p34Var.H.clear();
                    p34Var.n.clear();
                    p34Var.y++;
                    arrayList6.add(null);
                    arrayList5.add(0L);
                    arrayList6.addAll(k0);
                    p34Var.y = k0.size() + p34Var.y;
                    p34Var.M = p34Var.L;
                    p34Var.f();
                    f34 f34Var = q34Var.b;
                    int i7 = f34.r3;
                    f34Var.I1(0, 0);
                    q34Var.f.c(false);
                    q34Var.e.n(false);
                    return;
                } else if (q34Var.a == 1 && s24.d(p34Var.L)) {
                    TLMethod_messages_getStickers tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
                    tLMethod_messages_getStickers.emoticon = p34Var.L;
                    tLMethod_messages_getStickers.hash = 0L;
                    ConnectionsManager.getInstance(b44Var.a).sendRequest(tLMethod_messages_getStickers, new o34(p34Var, str, (byte) 0));
                    return;
                } else {
                    String[] H0 = cn.H0();
                    String[] strArr = p34Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        i57.e0(b44Var.a).P(H0, false);
                    }
                    p34Var.N = H0;
                    e0.Y(H0, p34Var.L, false, new cz2(p34Var, str, e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
            case 7:
                u34 u34Var = (u34) ((d7) this.b).b;
                if (!u34Var.n) {
                    u34Var.r.setVisibility(8);
                    return;
                }
                return;
            case 8:
                y34 y34Var = (y34) ((x34) this.b).b;
                ArrayList arrayList7 = y34Var.o;
                if (!arrayList7.isEmpty()) {
                    y34Var.l.f(true, 0.0f);
                    int i8 = y34Var.k + 1;
                    y34Var.k = i8;
                    if (i8 > arrayList7.size() - 1) {
                        y34Var.k = 0;
                    }
                    kk9 kk9Var = y34Var.j;
                    kk9Var.e((pl9) arrayList7.get(y34Var.k));
                    y34Var.j = y34Var.i;
                    y34Var.i = kk9Var;
                    y34Var.p.invalidate();
                    return;
                }
                return;
            case 9:
                ((i54) this.b).a(true, true);
                return;
            case 10:
                n74 n74Var = (n74) this.b;
                if (n74Var.e0.getEmojiView() != null) {
                    n94 emojiView = n74Var.e0.getEmojiView();
                    if (!emojiView.j0) {
                        try {
                            SparseIntArray sparseIntArray = emojiView.V.s;
                            char[] cArr = l44.a;
                            int i9 = sparseIntArray.get(8);
                            if (i9 > 0) {
                                emojiView.T.I0();
                                emojiView.U(i9);
                                emojiView.E(i9, cn.M(-9.0f));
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
            case 11:
                m84 m84Var = (m84) this.b;
                n84 n84Var = m84Var.a;
                if (!n84Var.J.c0.J) {
                    ArrayList arrayList8 = new ArrayList();
                    n84Var.J.c0.d(true);
                    n84Var.F(new h34(m84Var, arrayList8, (byte) 5), arrayList8, true);
                    return;
                }
                return;
            case 12:
                f84 f84Var = (f84) this.b;
                f84Var.x.f = true;
                f84Var.a(true);
                return;
            case 13:
                cn.T3(((b94) this.b).h, true, true);
                return;
            case 14:
                yd4 yd4Var = (yd4) this.b;
                w35 w35Var = yd4Var.C;
                Context context = yd4Var.e;
                String str2 = swc.a;
                int generateAudioSessionId = b30.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                w35Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((a0c) w35Var.c).a.getLooper()) {
                    obj = w35Var.e;
                } else {
                    if (myLooper == ((a0c) w35Var.b).a.getLooper()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tjf.q(z);
                    obj = w35Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    w35Var.f = valueOf;
                    tg0 tg0Var = new tg0(w35Var, valueOf, (byte) 0);
                    a0c a0cVar = (a0c) w35Var.c;
                    if (a0cVar.a.getLooper().getThread().isAlive()) {
                        a0cVar.f(tg0Var);
                    }
                    a0c a0cVar2 = yd4Var.l.h;
                    zzb b = a0cVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = a0cVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 15:
                yd4 yd4Var2 = ((sd4) this.b).a;
                yd4Var2.t1(null);
                yd4Var2.g1(0, 0);
                return;
            case 16:
                nw8 nw8Var = (nw8) this.b;
                try {
                    synchronized (nw8Var) {
                    }
                    nw8Var.a.d(nw8Var.c, nw8Var.d);
                    nw8Var.a(true);
                    return;
                } catch (hd4 e2) {
                    b2e.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    qac.k(e2);
                    return;
                }
            case 17:
                new g9b(((eq5) this.b).getContext()).show();
                return;
            case 18:
                qf4 qf4Var = (qf4) this.b;
                ((ozc) qf4Var.a).f(new of4(qf4Var, (byte) 5), true);
                return;
            case 19:
                dg4 dg4Var = (dg4) this.b;
                LongSparseArray longSparseArray = dg4Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList9 = new ArrayList(hashMap.keySet());
                    dg4Var.d.addAll(arrayList9);
                    ooc oocVar = new ooc(dg4Var, keyAt, arrayList9, hashMap, (byte) 4);
                    if (arrayList9.isEmpty()) {
                        oocVar.a(new ArrayList());
                    } else {
                        qs7 a0 = qs7.a0(dg4Var.a);
                        a0.a.b(new v33(a0, arrayList9, oocVar, (byte) 22));
                    }
                }
                longSparseArray.clear();
                return;
            case 20:
                ki4 ki4Var = (ki4) this.b;
                ki4Var.a(ki4Var.O);
                return;
            case 21:
                ((li4) this.b).b();
                return;
            case 22:
                ((ri4) this.b).a();
                return;
            case 23:
                xi4 xi4Var = (xi4) this.b;
                HashMap hashMap2 = xi4Var.c;
                qi4 qi4Var = xi4Var.a;
                String str3 = qi4Var.a;
                ArrayList arrayList10 = xi4Var.b;
                xi4Var.h = false;
                xi4Var.g = false;
                if (!xi4Var.f) {
                    xi4Var.c();
                    int i10 = yuc.w0;
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (str3.equals(si4.i(i11))) {
                            i10 = i11;
                        }
                    }
                    int g = si4.g(i10);
                    int size = arrayList10.size();
                    Iterator it = arrayList10.iterator();
                    while (it.hasNext()) {
                        vi4 vi4Var = (vi4) it.next();
                        int i12 = g - vi4Var.j;
                        Integer num = vi4Var.i;
                        if (num != null) {
                            i4 = num.intValue() / 1000;
                        } else {
                            i4 = 0;
                        }
                        if (i12 - i4 >= 3600) {
                            vi4Var.toString();
                            it.remove();
                            hashMap2.remove(Long.valueOf(vi4Var.c));
                        }
                    }
                    if (arrayList10.size() < size) {
                        xi4Var.d();
                    }
                    if (!arrayList10.isEmpty()) {
                        ArrayList arrayList11 = new ArrayList();
                        ArrayList arrayList12 = new ArrayList();
                        int size2 = arrayList10.size();
                        int i13 = 0;
                        while (i13 < size2) {
                            Object obj2 = arrayList10.get(i13);
                            i13++;
                            vi4 vi4Var2 = (vi4) obj2;
                            if (hashMap2.containsKey(Long.valueOf(vi4Var2.c))) {
                                arrayList2 = arrayList12;
                            } else {
                                arrayList2 = arrayList11;
                            }
                            arrayList2.add(vi4Var2);
                        }
                        arrayList10.clear();
                        arrayList10.addAll(arrayList11);
                        arrayList10.addAll(arrayList12);
                        if (arrayList11.isEmpty()) {
                            min = 1;
                        } else {
                            min = Math.min(xi4Var.j, arrayList11.size());
                        }
                        for (int i14 = 0; i14 < min; i14++) {
                            vi4 vi4Var3 = (vi4) arrayList10.get(i14);
                            if (vi4Var3.g.equals("feed.likePost") || vi4Var3.g.equals("feed.dislikePost")) {
                                min = Math.max(1, i14);
                            }
                        }
                        ArrayList arrayList13 = new ArrayList(arrayList10.subList(0, min));
                        xi4Var.f = true;
                        int i15 = xi4Var.k + 1;
                        xi4Var.k = i15;
                        xg xgVar = new xg(xi4Var, i15, arrayList13, (byte) 5);
                        int i16 = -1;
                        for (int i17 = 0; i17 < 4; i17++) {
                            if (str3.equals(si4.i(i17))) {
                                i16 = i17;
                            }
                        }
                        if (i16 < 0) {
                            si4.e.postRunnable(new pi4(xgVar, (byte) 0), 0L);
                            i = i15;
                        } else {
                            TLMethod_messages_reportFeedEvents tLMethod_messages_reportFeedEvents2 = new TLMethod_messages_reportFeedEvents();
                            int size3 = arrayList13.size();
                            int i18 = 0;
                            while (i18 < size3) {
                                Object obj3 = arrayList13.get(i18);
                                int i19 = i18 + 1;
                                vi4 vi4Var4 = (vi4) obj3;
                                long j3 = vi4Var4.a;
                                ti4 ti4Var = vi4Var4.f;
                                int i20 = vi4Var4.d;
                                int i21 = size3;
                                i = i15;
                                TLRPC.InputPeer j4 = si4.j(i16, j3, vi4Var4.b, vi4Var4.k, vi4Var4.l);
                                if (j4 == null) {
                                    si4.e.postRunnable(new pi4(xgVar, (byte) 1), 0L);
                                } else if (!vi4Var4.g.equals("feed.likePost") && !vi4Var4.g.equals("feed.dislikePost")) {
                                    TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                                    tL_inputFeedEvent.peer = j4;
                                    tL_inputFeedEvent.msg_id = i20;
                                    tL_inputFeedEvent.action = vi4Var4.g;
                                    tL_inputFeedEvent.surface = vi4Var4.e;
                                    tL_inputFeedEvent.flags = 96;
                                    if (ti4Var != null) {
                                        String str4 = ti4Var.c;
                                        if (str4 != null) {
                                            i2 = 4;
                                        } else {
                                            i2 = 0;
                                        }
                                        Long l = ti4Var.a;
                                        if (l != null) {
                                            i3 = 3;
                                        } else {
                                            i3 = 0;
                                        }
                                        tL_inputFeedEvent.flags = 96 | i2 | i3;
                                        if (l != null) {
                                            j = l.longValue();
                                        } else {
                                            j = 0;
                                        }
                                        tL_inputFeedEvent.recommendation_id = j;
                                        tL_inputFeedEvent.recommendation_rank = ti4Var.b;
                                        tL_inputFeedEvent.recommendation_role = str4;
                                    }
                                    String str5 = vi4Var4.h;
                                    if (str5 != null) {
                                        tL_inputFeedEvent.flags |= 8;
                                        tL_inputFeedEvent.kind = str5;
                                    }
                                    Integer num2 = vi4Var4.i;
                                    if (num2 != null) {
                                        tL_inputFeedEvent.flags |= 16;
                                        tL_inputFeedEvent.duration_ms = num2.intValue();
                                    }
                                    tL_inputFeedEvent.event_time = vi4Var4.j;
                                    tL_inputFeedEvent.random_id = vi4Var4.c;
                                    tLMethod_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                                    size3 = i21;
                                    i18 = i19;
                                    i15 = i;
                                } else {
                                    TLMethod_feed_likePost tLMethod_feed_likePost = new TLMethod_feed_likePost();
                                    TLMethod_feed_dislikePost tLMethod_feed_dislikePost = new TLMethod_feed_dislikePost();
                                    tLMethod_feed_dislikePost.peer = j4;
                                    tLMethod_feed_likePost.peer = j4;
                                    tLMethod_feed_dislikePost.msg_id = i20;
                                    tLMethod_feed_likePost.msg_id = i20;
                                    tLMethod_messages_reportFeedEvents = tLMethod_feed_dislikePost;
                                    if (vi4Var4.g.equals("feed.likePost")) {
                                        tLMethod_messages_reportFeedEvents = tLMethod_feed_likePost;
                                    }
                                    int[] iArr = {0};
                                    pg pgVar = new pg(qi4Var, iArr, i16, tLMethod_messages_reportFeedEvents, xgVar, arrayList13, (byte) 6);
                                    arrayList = arrayList13;
                                    cn.g3(pgVar);
                                    ni4Var = new ni4((byte) 1, i16, iArr);
                                    si4.e.postRunnable(new g27(xi4Var, i, ni4Var, arrayList, (byte) 23), 60000L);
                                    return;
                                }
                            }
                            i = i15;
                            tLMethod_messages_reportFeedEvents = tLMethod_messages_reportFeedEvents2;
                            int[] iArr2 = {0};
                            pg pgVar2 = new pg(qi4Var, iArr2, i16, tLMethod_messages_reportFeedEvents, xgVar, arrayList13, (byte) 6);
                            arrayList = arrayList13;
                            cn.g3(pgVar2);
                            ni4Var = new ni4((byte) 1, i16, iArr2);
                            si4.e.postRunnable(new g27(xi4Var, i, ni4Var, arrayList, (byte) 23), 60000L);
                            return;
                        }
                        arrayList = arrayList13;
                        ni4Var = null;
                        si4.e.postRunnable(new g27(xi4Var, i, ni4Var, arrayList, (byte) 23), 60000L);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 25:
                zk4 zk4Var = (zk4) this.b;
                zk4Var.c();
                try {
                    zk4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    zk4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
            case 26:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList14 = d7c.F;
                int size4 = arrayList14.size();
                for (int i22 = 0; i22 < size4; i22++) {
                    TLRPC.TL_theme tL_theme2 = ((c7c) arrayList14.get(i22)).J;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 != null && (document = tL_theme.document) != null) {
                            document2.file_reference = document.file_reference;
                            d7c.x1(true, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 27:
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ((im4) this.b).b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 28:
                ((bn4) this.b).q0(true);
                return;
            default:
                ((zm4) this.b).a.getBackground().setState(new int[0]);
                return;
        }
    }

    public b24(ie4 ie4Var, nw8 nw8Var) {
        this.a = (byte) 16;
        this.b = nw8Var;
    }

    public b24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
