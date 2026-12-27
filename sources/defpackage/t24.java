package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class t24 implements a38 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public g24 H;
    public z15 I;
    public final FrameLayout K;
    public final pt1 L;
    public final long M;
    public final long N;
    public HashMap O;
    public final rx1 a;
    public int b;
    public TLRPC.TL_messages_stickerSet c;
    public boolean n;
    public String w;
    public boolean d = false;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final Random h = new Random();
    public int r = -1;
    public long s = 0;
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList J = new ArrayList();

    static {
        HashSet hashSet = new HashSet();
        Q = hashSet;
        hashSet.add("0⃣");
        hashSet.add("1⃣");
        hashSet.add("2⃣");
        hashSet.add("3⃣");
        hashSet.add("4⃣");
        hashSet.add("5⃣");
        hashSet.add("6⃣");
        hashSet.add("7⃣");
        hashSet.add("8⃣");
        hashSet.add("9⃣");
    }

    public t24(rx1 rx1Var, FrameLayout frameLayout, pt1 pt1Var, int i, long j, long j2) {
        this.a = rx1Var;
        this.K = frameLayout;
        this.L = pt1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(wf2 wf2Var, float f, int i) {
        float r = wf2Var.getPhotoImage().r() + wf2Var.getY();
        if (r > f && r < i) {
            return true;
        }
        return false;
    }

    public static int f() {
        float min;
        float f;
        if (an.S1()) {
            min = an.S0();
            f = 0.4f;
        } else {
            Point point = an.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / an.p);
    }

    public static java.lang.String p(java.lang.String r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t24.p(java.lang.String):java.lang.String");
    }

    public final void b() {
        if (!this.d) {
            TLRPC.TL_messages_stickerSet r0 = q57.e0(this.b).r0("EmojiAnimations");
            this.c = r0;
            if (r0 == null) {
                r0 = q57.e0(this.b).p0("EmojiAnimations");
                this.c = r0;
            }
            if (r0 == null) {
                q57.e0(this.b).f1("EmojiAnimations", false, true);
            }
            if (this.c != null) {
                HashMap hashMap = new HashMap();
                for (int i = 0; i < this.c.documents.size(); i++) {
                    hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
                }
                for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                    o9c o9cVar = this.c.packs.get(i2);
                    if (!Q.contains(o9cVar.emoticon) && o9cVar.documents.size() > 0) {
                        String str = o9cVar.emoticon;
                        HashSet hashSet = P;
                        hashSet.add(str);
                        ArrayList arrayList = new ArrayList();
                        String str2 = o9cVar.emoticon;
                        HashMap hashMap2 = this.e;
                        hashMap2.put(str2, arrayList);
                        for (int i3 = 0; i3 < o9cVar.documents.size(); i3++) {
                            arrayList.add((TLRPC.Document) hashMap.get(o9cVar.documents.get(i3)));
                        }
                        if (o9cVar.emoticon.equals("❤")) {
                            String[] strArr = {"🧡", "💛", "💚", "💙", "💜", "🖤", "🤍", "🤎"};
                            for (int i4 = 0; i4 < 8; i4++) {
                                String str3 = strArr[i4];
                                hashSet.add(str3);
                                hashMap2.put(str3, arrayList);
                            }
                        }
                    }
                }
                this.d = true;
            }
        }
    }

    public final void c() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((s24) arrayList.get(i)).r.J();
                if (((s24) arrayList.get(i)).j != null) {
                    ((s24) arrayList.get(i)).j.d(this.K);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, vh7 vh7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        boolean z4;
        boolean z5;
        Random random;
        long j;
        TLRPC.Document document2;
        int intValue;
        Boolean bool;
        TLRPC.VideoSize J1;
        boolean z6;
        String str2;
        int intValue2;
        g24 g24Var;
        int intValue3;
        String str3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3 = i2;
        if (vh7Var != null && vh7Var.h4()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (vh7Var != null && vh7Var.Q0() != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 || z4 || P.contains(str)) {
            ArrayList arrayList = (ArrayList) this.e.get(str);
            if (z5 || ((arrayList != null && !arrayList.isEmpty()) || z4)) {
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    ArrayList arrayList2 = this.J;
                    if (i4 < arrayList2.size()) {
                        if (((s24) arrayList2.get(i4)).p == i) {
                            i5++;
                            if (!z5 && (((s24) arrayList2.get(i4)).r.x() == null || ((s24) arrayList2.get(i4)).r.x().u())) {
                                return false;
                            }
                        }
                        if (((s24) arrayList2.get(i4)).q != null && document != null && ((s24) arrayList2.get(i4)).q.id == document.id) {
                            i6++;
                        }
                        i4++;
                    } else if (z && z4 && i5 > 0) {
                        q51 q51Var = q51.x;
                        if (q51Var != null && q51Var.b == vh7Var.i1()) {
                            return false;
                        }
                        TLRPC.InputStickerSet n1 = vh7.n1(vh7Var.k);
                        if (n1.short_name != null) {
                            tL_messages_stickerSet = q57.e0(this.b).r0(n1.short_name);
                        } else {
                            tL_messages_stickerSet = null;
                        }
                        if (tL_messages_stickerSet == null) {
                            tL_messages_stickerSet = q57.e0(this.b).q0(n1.id);
                        }
                        if (tL_messages_stickerSet == null) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.stickerset = n1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tLMethod, new jn(this, vh7Var, (byte) 29));
                            return false;
                        }
                        o(tL_messages_stickerSet, vh7Var);
                        return false;
                    } else if (i5 >= 4) {
                        return false;
                    } else {
                        Random random2 = this.h;
                        if (z5) {
                            TLRPC.TL_availableEffect Q0 = vh7Var.Q0();
                            TLRPC.messages_AvailableEffects G0 = kq7.w1(this.b).G0();
                            if (G0 == null) {
                                return false;
                            }
                            j = 0;
                            long j2 = Q0.effect_animation_id;
                            if (j2 == 0) {
                                j2 = Q0.effect_sticker_id;
                            }
                            random = random2;
                            int i7 = 0;
                            while (true) {
                                if (i7 < G0.documents.size()) {
                                    document2 = G0.documents.get(i7);
                                    long j3 = j2;
                                    if (document2 != null && document2.id == j3) {
                                        break;
                                    }
                                    i7++;
                                    j2 = j3;
                                } else {
                                    document2 = null;
                                    break;
                                }
                            }
                            if (document2 == null) {
                                return false;
                            }
                            if (Q0.effect_sticker_id != 0) {
                                J1 = vh7.J1(document2);
                                if (J1 != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            }
                            J1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z4) {
                                document2 = vh7Var.I0();
                                J1 = vh7.J1(vh7Var.I0());
                            } else {
                                if (vh7Var != null && vh7Var.P2()) {
                                    if (i3 >= 0 && i3 <= arrayList.size() - 1) {
                                        intValue = i3;
                                    } else {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                            TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i8);
                                            if (document3 != null) {
                                                HashMap hashMap = this.O;
                                                if (hashMap != null) {
                                                    bool = (Boolean) hashMap.get(Long.valueOf(document3.id));
                                                } else {
                                                    bool = null;
                                                }
                                                if (bool != null && bool.booleanValue()) {
                                                    arrayList3.add(Integer.valueOf(i8));
                                                }
                                            }
                                        }
                                        if (arrayList3.isEmpty()) {
                                            intValue = Math.abs(random.nextInt()) % arrayList.size();
                                        } else {
                                            intValue = ((Integer) arrayList3.get(Math.abs(random.nextInt()) % arrayList3.size())).intValue();
                                        }
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(intValue);
                                    i3 = intValue;
                                } else {
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        i3 = Math.abs(random.nextInt()) % arrayList.size();
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(i3);
                                }
                                J1 = null;
                            }
                        }
                        if (document2 == null && J1 == null) {
                            return false;
                        }
                        s24 s24Var = new s24();
                        s24Var.h = z4;
                        s24Var.i = z5;
                        if (!z5) {
                            s24Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            s24Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        s24Var.p = i;
                        s24Var.q = document2;
                        s24Var.m = z3;
                        ImageReceiver imageReceiver = s24Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (pxa.o() > 1) {
                            boolean z7 = a41.a;
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z8 = z4;
                        if (J1 == null) {
                            int f3 = f();
                            boolean z9 = z6;
                            Integer num = (Integer) hashMap2.get(Long.valueOf(document2.id));
                            if (num == null) {
                                intValue3 = 0;
                            } else {
                                intValue3 = num.intValue();
                            }
                            int i10 = intValue3 + 1;
                            hashMap2.put(Long.valueOf(document2.id), Integer.valueOf(i10));
                            oz5 b = oz5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(i10);
                            sb.append("_");
                            imageReceiver.y1 = ayb.j(sb, s24Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            if (!z9) {
                                str3 = "";
                            } else {
                                str3 = "_pcache";
                            }
                            sb2.append(str3);
                            s24Var.r.c0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new r24(this, s24Var, z, vh7Var);
                            if (imageReceiver.x() != null) {
                                imageReceiver.x().J(0, false, true);
                            }
                        } else {
                            boolean z10 = z6;
                            int f4 = f();
                            if (i6 > 0) {
                                Integer num2 = (Integer) hashMap2.get(Long.valueOf(document2.id));
                                if (num2 == null) {
                                    intValue2 = 0;
                                } else {
                                    intValue2 = num2.intValue();
                                }
                                hashMap2.put(Long.valueOf(document2.id), Integer.valueOf((intValue2 + 1) % 4));
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(intValue2);
                                sb3.append("_");
                                imageReceiver.y1 = ayb.j(sb3, s24Var.p, "_");
                            }
                            s24Var.q = document2;
                            oz5 d = oz5.d(J1, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            if (!z10) {
                                str2 = "";
                            } else {
                                str2 = "_pcache";
                            }
                            sb4.append(str2);
                            s24Var.r.c0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.l0(Integer.MAX_VALUE);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (s24Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(s24Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.o0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && mfe.h(this.b).n != this.M) {
                            int i11 = this.r;
                            if (i11 != 0 && i11 != i && (g24Var = this.H) != null) {
                                an.r(g24Var);
                                this.H.run();
                            }
                            this.r = i;
                            this.w = str;
                            int i12 = (this.s > j ? 1 : (this.s == j ? 0 : -1));
                            ArrayList arrayList4 = this.y;
                            ArrayList arrayList5 = this.x;
                            if (i12 == 0) {
                                this.s = System.currentTimeMillis();
                                arrayList5.clear();
                                arrayList4.clear();
                                arrayList5.add(Long.valueOf(j));
                                arrayList4.add(Integer.valueOf(i9));
                            } else {
                                arrayList5.add(Long.valueOf(System.currentTimeMillis() - this.s));
                                arrayList4.add(Integer.valueOf(i9));
                            }
                            g24 g24Var2 = this.H;
                            if (g24Var2 != null) {
                                an.r(g24Var2);
                                this.H = null;
                            }
                            g24 g24Var3 = new g24(this, (byte) 1);
                            this.H = g24Var3;
                            an.i3(g24Var3, 500L);
                        }
                        if (z2) {
                            kq7.w1(this.b).W4(11, 0, this.M, this.N, str);
                            return true;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer H1;
        if (i == e38.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = e38.c5;
        long j = this.M;
        if (i == i3) {
            if (this.a != null) {
                long longValue = ((Long) objArr[0]).longValue();
                TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = (TLRPC.TL_sendMessageEmojiInteraction) objArr[1];
                if (longValue == j && P.contains(tL_sendMessageEmojiInteraction.emoticon)) {
                    int i4 = tL_sendMessageEmojiInteraction.msg_id;
                    String str = tL_sendMessageEmojiInteraction.interaction.data;
                    if (str != null) {
                        try {
                            JSONArray jSONArray = d6h.c(str).getJSONArray("a");
                            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                                an.i3(new q24(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } else if (i == 2 && (H1 = kq7.w1(this.b).H1(j, this.N)) != null && H1.intValue() == 5) {
            z15 z15Var = this.I;
            if (z15Var != null) {
                an.r(z15Var);
            }
            this.I = null;
        }
    }

    public final void e(Canvas canvas) {
        ArrayList arrayList;
        float f;
        boolean z;
        boolean z2;
        float f2;
        boolean z3;
        boolean z4;
        vh7 vh7Var;
        ImageReceiver imageReceiver;
        float f3;
        if (!this.J.isEmpty()) {
            int i = 0;
            while (true) {
                int size = this.J.size();
                arrayList = this.J;
                if (i >= size) {
                    break;
                }
                s24 s24Var = (s24) arrayList.get(i);
                if (this.a != null) {
                    s24Var.c = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 < this.L.getChildCount()) {
                            View childAt = this.L.getChildAt(i2);
                            if (childAt instanceof wf2) {
                                wf2 wf2Var = (wf2) childAt;
                                vh7Var = wf2Var.getMessageObject();
                                imageReceiver = wf2Var.getPhotoImage();
                            } else if (childAt instanceof zn1) {
                                zn1 zn1Var = (zn1) childAt;
                                vh7Var = zn1Var.getMessageObject();
                                imageReceiver = zn1Var.getPhotoImage();
                            } else {
                                vh7Var = null;
                                imageReceiver = null;
                            }
                            if (vh7Var != null && vh7Var.i1() == s24Var.p) {
                                s24Var.c = true;
                                float x = childAt.getX() + this.L.getX();
                                float y = childAt.getY() + this.L.getY();
                                f2 = childAt.getY();
                                float f4 = imageReceiver.Q0;
                                s24Var.d = f4;
                                f = 3.0f;
                                s24Var.e = imageReceiver.R0;
                                if (s24Var.i && (childAt instanceof wf2)) {
                                    wf2 wf2Var2 = (wf2) childAt;
                                    float f5 = (f() * an.p) / 1.3f;
                                    float f6 = f5 / 3.0f;
                                    s24Var.d = f6;
                                    s24Var.e = f6;
                                    float timeX = wf2Var2.getTimeX() + x;
                                    float f7 = f5 / 2.0f;
                                    s24Var.a = Utilities.i(timeX - f7, an.q.x - f5, 0.0f);
                                    s24Var.b = (wf2Var2.getTimeY() + y) - f7;
                                } else {
                                    boolean z5 = s24Var.h;
                                    float f8 = x + imageReceiver.O0;
                                    if (z5) {
                                        s24Var.a = f8;
                                        s24Var.b = y + imageReceiver.P0;
                                    } else {
                                        float f9 = y + imageReceiver.P0;
                                        if (s24Var.m) {
                                            f3 = ((-f4) * 2.0f) + an.M(24.0f) + f8;
                                        } else {
                                            f3 = (-an.M(24.0f)) + f8;
                                        }
                                        s24Var.a = f3;
                                        s24Var.b = f9 - imageReceiver.Q0;
                                    }
                                }
                            } else {
                                i2++;
                            }
                        } else {
                            f = 3.0f;
                            f2 = 0.0f;
                            break;
                        }
                    }
                    if (!s24Var.c || s24Var.e + f2 < this.a.Y9 || f2 > this.L.getMeasuredHeight() - this.a.kb) {
                        s24Var.n = true;
                    }
                    if (s24Var.h) {
                        float f10 = s24Var.e / 2.0f;
                        if (this.L.getMeasuredHeight() - f2 <= f10) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((f2 - this.a.Y9) + f10 <= 0.0f) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3 || z4) {
                            s24Var.n = true;
                        }
                    }
                    if (s24Var.n) {
                        float f11 = s24Var.o;
                        if (f11 != 1.0f) {
                            float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                            s24Var.o = i3;
                            s24Var.r.setAlpha(1.0f - i3);
                            this.a.q1.invalidate();
                        }
                    }
                } else {
                    f = 3.0f;
                    g(s24Var);
                }
                if (!s24Var.l && s24Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (s24Var.h && !s24Var.i) {
                        float f12 = s24Var.e;
                        float f13 = 1.49926f * f12;
                        float f14 = 0.0546875f * f13;
                        float f15 = (((f12 / 2.0f) + s24Var.b) - (f13 / 2.0f)) - (0.00279f * f13);
                        boolean z6 = s24Var.m;
                        ImageReceiver imageReceiver2 = s24Var.r;
                        float f16 = s24Var.a;
                        if (!z6) {
                            imageReceiver2.h0(f16 - f14, f15, f13, f13);
                        } else {
                            imageReceiver2.h0(((f16 + s24Var.d) - f13) + f14, f15, f13, f13);
                        }
                        if (!s24Var.m) {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, s24Var.r.q(), s24Var.r.r());
                            s24Var.r.g(canvas);
                            canvas.restore();
                        } else {
                            s24Var.r.g(canvas);
                        }
                    } else {
                        rn rnVar = s24Var.j;
                        if (rnVar != null) {
                            float f17 = s24Var.a + s24Var.f;
                            float f18 = s24Var.b + s24Var.g;
                            float f19 = s24Var.d * f;
                            rnVar.e((int) f17, (int) f18, (int) (f17 + f19), (int) (f18 + f19));
                            s24Var.j.b(canvas);
                        } else {
                            ImageReceiver imageReceiver3 = s24Var.r;
                            float f20 = s24Var.a + s24Var.f;
                            float f21 = s24Var.b + s24Var.g;
                            float f22 = s24Var.d * f;
                            imageReceiver3.h0(f20, f21, f22, f22);
                            if (!s24Var.m) {
                                canvas.save();
                                canvas.scale(-1.0f, 1.0f, s24Var.r.q(), s24Var.r.r());
                                s24Var.r.g(canvas);
                                canvas.restore();
                            } else {
                                s24Var.r.g(canvas);
                            }
                        }
                    }
                }
                rn rnVar2 = s24Var.j;
                if (rnVar2 != null) {
                    z2 = rnVar2.c();
                } else if (s24Var.l && s24Var.r.x() != null && s24Var.r.x().e0 >= s24Var.r.x().e[0] - 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (s24Var.o != 1.0f && !z2 && !z) {
                    if (s24Var.r.x() != null && s24Var.r.x().m0) {
                        s24Var.l = true;
                    } else if (s24Var.r.x() != null && !s24Var.r.x().m0) {
                        s24Var.r.x().J(0, true, false);
                        s24Var.r.x().start();
                    }
                } else {
                    s24 s24Var2 = (s24) this.J.remove(i);
                    if (s24Var.h && s24Var.r.x() != null) {
                        s24Var2.r.x().J(0, true, true);
                    }
                    s24Var2.r.J();
                    rn rnVar3 = s24Var2.j;
                    if (rnVar3 != null) {
                        rnVar3.d(this.K);
                    }
                    i--;
                }
                i++;
            }
            if (arrayList.isEmpty()) {
                h();
            }
            this.K.invalidate();
        }
    }

    public final void i() {
        this.n = true;
        b();
        e38.f(this.b).b(this, e38.A0);
        e38.f(this.b).b(this, e38.c5);
        e38.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((s24) arrayList.get(i)).r.H();
                if (((s24) arrayList.get(i)).j != null) {
                    ((s24) arrayList.get(i)).j.f(this.K);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        e38.f(this.b).n(this, e38.A0);
        e38.f(this.b).n(this, e38.c5);
        e38.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((s24) arrayList.get(i)).r.J();
                if (((s24) arrayList.get(i)).j != null) {
                    ((s24) arrayList.get(i)).j.d(this.K);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final void k(wf2 wf2Var, rx1 rx1Var, boolean z) {
        TLRPC.Document W;
        if (!rx1Var.B() && wf2Var.getMessageObject() != null && wf2Var.getMessageObject().i1() >= 0) {
            if (wf2Var.getMessageObject().h4() || rx1Var.f != null) {
                boolean n = n(wf2Var, -1, z, false);
                if (z && n) {
                    String c2 = wf2Var.getMessageObject().c2();
                    if (!i44.a(c2) && !"🍑".equals(c2) && !"⚰".equals(c2) && !wf2Var.getMessageObject().h4() && !wf2Var.getMessageObject().P2()) {
                        try {
                            wf2Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (!wf2Var.getMessageObject().h4() && wf2Var.getEffect() == null && (z || wf2Var.getMessageObject().o == null)) {
                    Integer H1 = kq7.w1(this.b).H1(this.M, this.N);
                    if ((H1 == null || H1.intValue() != 5) && this.I == null && n) {
                        q51 q51Var = q51.x;
                        if ((q51Var == null || !q51Var.m) && pxa.Z0 > 0 && mfe.h(this.b).e() != rx1Var.f.id) {
                            pxa.Z0--;
                            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", pxa.Z0).apply();
                            if (wf2Var.getMessageObject().P2()) {
                                W = wf2Var.getMessageObject().I0();
                            } else {
                                W = q57.e0(this.b).W(wf2Var.getMessageObject().c2());
                            }
                            vmb vmbVar = new vmb(rx1Var.getParentActivity(), null, 1, -1, W, rx1Var.getResourceProvider());
                            vmbVar.c.setVisibility(8);
                            vmbVar.b.setText(p24.m(an.X2(qo6.a0("EmojiInteractionTapHint", null, 2131751100, rx1Var.f.first_name)), vmbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                            vmbVar.b.setTypeface(null);
                            vmbVar.b.setMaxLines(3);
                            vmbVar.b.setSingleLine(false);
                            z15 z15Var = new z15((Object) this, (Object) q51.g(rx1Var, vmbVar, 2750), false, (byte) 7);
                            this.I = z15Var;
                            an.i3(z15Var, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                wf2Var.getMessageObject().R = false;
                wf2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                rx1Var.getMessagesStorage().d2(this.M, wf2Var.getMessageObject().k);
            }
        }
    }

    public final void l(wf2 wf2Var) {
        ArrayList arrayList;
        vh7 messageObject = wf2Var.getMessageObject();
        if (!messageObject.h4()) {
            String c2 = messageObject.c2();
            if (c2 == null) {
                c2 = messageObject.k.message;
            }
            String p = p(c2);
            if (P.contains(p) && (arrayList = (ArrayList) this.e.get(p)) != null && !arrayList.isEmpty()) {
                int min = Math.min(1, arrayList.size());
                for (int i = 0; i < min; i++) {
                    m((TLRPC.Document) arrayList.get(i));
                }
            }
        }
    }

    public final void m(TLRPC.Document document) {
        if (document != null) {
            HashMap hashMap = this.O;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(document.id))) {
                return;
            }
            HashMap hashMap2 = this.O;
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                this.O = hashMap2;
            }
            hashMap2.put(Long.valueOf(document.id), Boolean.TRUE);
            q57.e0(this.b).o1(oz5.b(document), 2);
        }
    }

    public final boolean n(wf2 wf2Var, int i, boolean z, boolean z2) {
        if (wf2Var != null && this.J.size() <= 12) {
            vh7 messageObject = wf2Var.getMessageObject();
            if (wf2Var.getEffect() != null || wf2Var.getPhotoImage().D()) {
                String c2 = messageObject.c2();
                if (c2 == null) {
                    c2 = messageObject.k.message;
                }
                if (wf2Var.getEffect() != null || c2 != null) {
                    float f = wf2Var.getPhotoImage().R0;
                    float f2 = wf2Var.getPhotoImage().Q0;
                    if (wf2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
                        return d(p(c2), wf2Var.getMessageObject().i1(), wf2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, wf2Var.getMessageObject().a4());
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, vh7 vh7Var) {
        rx1 rx1Var = this.a;
        if (rx1Var != null && !kq7.w1(this.b).T3() && rx1Var.getParentActivity() != null) {
            vmb vmbVar = new vmb(this.K.getContext(), null, 1, -1, vh7Var.I0(), rx1Var.getResourceProvider());
            vmbVar.b.setText(tL_messages_stickerSet.set.title);
            vmbVar.c.setText(qo6.M0(2131746514, null));
            o51 o51Var = new o51(rx1Var.getResourceProvider(), rx1Var.getParentActivity(), true);
            vmbVar.setButton(o51Var);
            o51Var.b = new uj3(this, vh7Var, (byte) 29);
            o51Var.e(qo6.M0(2131743009, null));
            q51 g = q51.g(rx1Var, vmbVar, 2750);
            g.b = vh7Var.i1();
            g.j();
        }
    }

    public void h() {
    }

    public void g(s24 s24Var) {
    }

    public t24(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
