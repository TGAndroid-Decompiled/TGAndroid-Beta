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
import org.telegram.tgnet.TLRPC;
public class q14 implements r18 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public pi3 H;
    public a15 I;
    public final FrameLayout K;
    public final xs1 L;
    public final long M;
    public final long N;
    public HashMap O;
    public final zw1 a;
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

    public q14(zw1 zw1Var, FrameLayout frameLayout, xs1 xs1Var, int i, long j, long j2) {
        this.a = zw1Var;
        this.K = frameLayout;
        this.L = xs1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(bf2 bf2Var, float f, int i) {
        float r = bf2Var.getPhotoImage().r() + bf2Var.getY();
        if (r > f && r < i) {
            return true;
        }
        return false;
    }

    public static int f() {
        float min;
        float f;
        if (cm.R1()) {
            min = cm.R0();
            f = 0.4f;
        } else {
            Point point = cm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / cm.p);
    }

    public static java.lang.String p(java.lang.String r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q14.p(java.lang.String):java.lang.String");
    }

    public final void b() {
        if (!this.d) {
            TLRPC.TL_messages_stickerSet q0 = l47.d0(this.b).q0("EmojiAnimations");
            this.c = q0;
            if (q0 == null) {
                q0 = l47.d0(this.b).o0("EmojiAnimations");
                this.c = q0;
            }
            if (q0 == null) {
                l47.d0(this.b).e1("EmojiAnimations", false, true);
            }
            if (this.c != null) {
                HashMap hashMap = new HashMap();
                for (int i = 0; i < this.c.documents.size(); i++) {
                    hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
                }
                for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                    TLRPC.TL_stickerPack tL_stickerPack = this.c.packs.get(i2);
                    if (!Q.contains(tL_stickerPack.emoticon) && tL_stickerPack.documents.size() > 0) {
                        String str = tL_stickerPack.emoticon;
                        HashSet hashSet = P;
                        hashSet.add(str);
                        ArrayList arrayList = new ArrayList();
                        String str2 = tL_stickerPack.emoticon;
                        HashMap hashMap2 = this.e;
                        hashMap2.put(str2, arrayList);
                        for (int i3 = 0; i3 < tL_stickerPack.documents.size(); i3++) {
                            arrayList.add((TLRPC.Document) hashMap.get(tL_stickerPack.documents.get(i3)));
                        }
                        if (tL_stickerPack.emoticon.equals("❤")) {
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
                ((p14) arrayList.get(i)).r.J();
                if (((p14) arrayList.get(i)).j != null) {
                    ((p14) arrayList.get(i)).j.d(this.K);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, ug7 ug7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        boolean z4;
        boolean z5;
        Random random;
        long j;
        TLRPC.Document document2;
        int intValue;
        Boolean bool;
        TLRPC.VideoSize G1;
        boolean z6;
        String str2;
        int intValue2;
        pi3 pi3Var;
        int intValue3;
        String str3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3 = i2;
        if (ug7Var != null && ug7Var.a4()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (ug7Var != null && ug7Var.N0() != null) {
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
                        if (((p14) arrayList2.get(i4)).p == i) {
                            i5++;
                            if (!z5 && (((p14) arrayList2.get(i4)).r.x() == null || ((p14) arrayList2.get(i4)).r.x().u())) {
                                return false;
                            }
                        }
                        if (((p14) arrayList2.get(i4)).q != null && document != null && ((p14) arrayList2.get(i4)).q.id == document.id) {
                            i6++;
                        }
                        i4++;
                    } else if (z && z4 && i5 > 0) {
                        w41 w41Var = w41.x;
                        if (w41Var != null && w41Var.b == ug7Var.f1()) {
                            return false;
                        }
                        TLRPC.InputStickerSet k1 = ug7.k1(ug7Var.k);
                        if (k1.short_name != null) {
                            tL_messages_stickerSet = l47.d0(this.b).q0(k1.short_name);
                        } else {
                            tL_messages_stickerSet = null;
                        }
                        if (tL_messages_stickerSet == null) {
                            tL_messages_stickerSet = l47.d0(this.b).p0(k1.id);
                        }
                        if (tL_messages_stickerSet == null) {
                            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                            tL_messages_getStickerSet.stickerset = k1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tL_messages_getStickerSet, new lm(this, ug7Var, (byte) 29));
                            return false;
                        }
                        o(tL_messages_stickerSet, ug7Var);
                        return false;
                    } else if (i5 >= 4) {
                        return false;
                    } else {
                        Random random2 = this.h;
                        if (z5) {
                            TLRPC.TL_availableEffect N0 = ug7Var.N0();
                            TLRPC.messages_AvailableEffects E0 = ep7.s1(this.b).E0();
                            if (E0 == null) {
                                return false;
                            }
                            j = 0;
                            long j2 = N0.effect_animation_id;
                            if (j2 == 0) {
                                j2 = N0.effect_sticker_id;
                            }
                            random = random2;
                            int i7 = 0;
                            while (true) {
                                if (i7 < E0.documents.size()) {
                                    document2 = E0.documents.get(i7);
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
                            if (N0.effect_sticker_id != 0) {
                                G1 = ug7.G1(document2);
                                if (G1 != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            }
                            G1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z4) {
                                document2 = ug7Var.F0();
                                G1 = ug7.G1(ug7Var.F0());
                            } else {
                                if (ug7Var != null && ug7Var.K2()) {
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
                                G1 = null;
                            }
                        }
                        if (document2 == null && G1 == null) {
                            return false;
                        }
                        p14 p14Var = new p14();
                        p14Var.h = z4;
                        p14Var.i = z5;
                        if (!z5) {
                            p14Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            p14Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        p14Var.p = i;
                        p14Var.q = document2;
                        p14Var.m = z3;
                        ImageReceiver imageReceiver = p14Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (hwa.o() > 1) {
                            boolean z7 = g31.a;
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z8 = z4;
                        if (G1 == null) {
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
                            qy5 b = qy5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(i10);
                            sb.append("_");
                            imageReceiver.y1 = cyb.h(sb, p14Var.p, "_");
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
                            p14Var.r.c0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new o14(this, p14Var, z, ug7Var);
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
                                imageReceiver.y1 = cyb.h(sb3, p14Var.p, "_");
                            }
                            p14Var.q = document2;
                            qy5 d = qy5.d(G1, document2);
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
                            p14Var.r.c0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.l0(Integer.MAX_VALUE);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (p14Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(p14Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.o0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && ztc.h(this.b).n != this.M) {
                            int i11 = this.r;
                            if (i11 != 0 && i11 != i && (pi3Var = this.H) != null) {
                                cm.r(pi3Var);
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
                            pi3 pi3Var2 = this.H;
                            if (pi3Var2 != null) {
                                cm.r(pi3Var2);
                                this.H = null;
                            }
                            pi3 pi3Var3 = new pi3(this, (byte) 28);
                            this.H = pi3Var3;
                            cm.g3(pi3Var3, 500L);
                        }
                        if (z2) {
                            ep7.s1(this.b).Q4(11, 0, this.M, this.N, str);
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
        Integer D1;
        if (i == v18.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = v18.Y4;
        long j = this.M;
        if (i == i3) {
            if (this.a != null) {
                long longValue = ((Long) objArr[0]).longValue();
                TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = (TLRPC.TL_sendMessageEmojiInteraction) objArr[1];
                if (longValue == j && P.contains(tL_sendMessageEmojiInteraction.emoticon)) {
                    int i4 = tL_sendMessageEmojiInteraction.msg_id;
                    if (tL_sendMessageEmojiInteraction.interaction.data != null) {
                        try {
                            JSONArray jSONArray = new JSONObject(tL_sendMessageEmojiInteraction.interaction.data).getJSONArray("a");
                            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                                cm.g3(new n14(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } else if (i == 2 && (D1 = ep7.s1(this.b).D1(j, this.N)) != null && D1.intValue() == 5) {
            a15 a15Var = this.I;
            if (a15Var != null) {
                cm.r(a15Var);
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
        ug7 ug7Var;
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
                p14 p14Var = (p14) arrayList.get(i);
                if (this.a != null) {
                    p14Var.c = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 < this.L.getChildCount()) {
                            View childAt = this.L.getChildAt(i2);
                            if (childAt instanceof bf2) {
                                bf2 bf2Var = (bf2) childAt;
                                ug7Var = bf2Var.getMessageObject();
                                imageReceiver = bf2Var.getPhotoImage();
                            } else if (childAt instanceof hn1) {
                                hn1 hn1Var = (hn1) childAt;
                                ug7Var = hn1Var.getMessageObject();
                                imageReceiver = hn1Var.getPhotoImage();
                            } else {
                                ug7Var = null;
                                imageReceiver = null;
                            }
                            if (ug7Var != null && ug7Var.f1() == p14Var.p) {
                                p14Var.c = true;
                                float x = childAt.getX() + this.L.getX();
                                float y = childAt.getY() + this.L.getY();
                                f2 = childAt.getY();
                                float f4 = imageReceiver.Q0;
                                p14Var.d = f4;
                                f = 3.0f;
                                p14Var.e = imageReceiver.R0;
                                if (p14Var.i && (childAt instanceof bf2)) {
                                    bf2 bf2Var2 = (bf2) childAt;
                                    float f5 = (f() * cm.p) / 1.3f;
                                    float f6 = f5 / 3.0f;
                                    p14Var.d = f6;
                                    p14Var.e = f6;
                                    float timeX = bf2Var2.getTimeX() + x;
                                    float f7 = f5 / 2.0f;
                                    p14Var.a = Utilities.i(timeX - f7, cm.q.x - f5, 0.0f);
                                    p14Var.b = (bf2Var2.getTimeY() + y) - f7;
                                } else {
                                    boolean z5 = p14Var.h;
                                    float f8 = x + imageReceiver.O0;
                                    if (z5) {
                                        p14Var.a = f8;
                                        p14Var.b = y + imageReceiver.P0;
                                    } else {
                                        float f9 = y + imageReceiver.P0;
                                        if (p14Var.m) {
                                            f3 = ((-f4) * 2.0f) + cm.M(24.0f) + f8;
                                        } else {
                                            f3 = (-cm.M(24.0f)) + f8;
                                        }
                                        p14Var.a = f3;
                                        p14Var.b = f9 - imageReceiver.Q0;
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
                    if (!p14Var.c || p14Var.e + f2 < this.a.V9 || f2 > this.L.getMeasuredHeight() - this.a.hb) {
                        p14Var.n = true;
                    }
                    if (p14Var.h) {
                        float f10 = p14Var.e / 2.0f;
                        if (this.L.getMeasuredHeight() - f2 <= f10) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((f2 - this.a.V9) + f10 <= 0.0f) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3 || z4) {
                            p14Var.n = true;
                        }
                    }
                    if (p14Var.n) {
                        float f11 = p14Var.o;
                        if (f11 != 1.0f) {
                            float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                            p14Var.o = i3;
                            p14Var.r.setAlpha(1.0f - i3);
                            this.a.p1.invalidate();
                        }
                    }
                } else {
                    f = 3.0f;
                    g(p14Var);
                }
                if (!p14Var.l && p14Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (p14Var.h && !p14Var.i) {
                        float f12 = p14Var.e;
                        float f13 = 1.49926f * f12;
                        float f14 = 0.0546875f * f13;
                        float f15 = (((f12 / 2.0f) + p14Var.b) - (f13 / 2.0f)) - (0.00279f * f13);
                        boolean z6 = p14Var.m;
                        ImageReceiver imageReceiver2 = p14Var.r;
                        float f16 = p14Var.a;
                        if (!z6) {
                            imageReceiver2.h0(f16 - f14, f15, f13, f13);
                        } else {
                            imageReceiver2.h0(((f16 + p14Var.d) - f13) + f14, f15, f13, f13);
                        }
                        if (!p14Var.m) {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, p14Var.r.q(), p14Var.r.r());
                            p14Var.r.g(canvas);
                            canvas.restore();
                        } else {
                            p14Var.r.g(canvas);
                        }
                    } else {
                        tm tmVar = p14Var.j;
                        if (tmVar != null) {
                            float f17 = p14Var.a + p14Var.f;
                            float f18 = p14Var.b + p14Var.g;
                            float f19 = p14Var.d * f;
                            tmVar.e((int) f17, (int) f18, (int) (f17 + f19), (int) (f18 + f19));
                            p14Var.j.b(canvas);
                        } else {
                            ImageReceiver imageReceiver3 = p14Var.r;
                            float f20 = p14Var.a + p14Var.f;
                            float f21 = p14Var.b + p14Var.g;
                            float f22 = p14Var.d * f;
                            imageReceiver3.h0(f20, f21, f22, f22);
                            if (!p14Var.m) {
                                canvas.save();
                                canvas.scale(-1.0f, 1.0f, p14Var.r.q(), p14Var.r.r());
                                p14Var.r.g(canvas);
                                canvas.restore();
                            } else {
                                p14Var.r.g(canvas);
                            }
                        }
                    }
                }
                tm tmVar2 = p14Var.j;
                if (tmVar2 != null) {
                    z2 = tmVar2.c();
                } else if (p14Var.l && p14Var.r.x() != null && p14Var.r.x().e0 >= p14Var.r.x().e[0] - 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (p14Var.o != 1.0f && !z2 && !z) {
                    if (p14Var.r.x() != null && p14Var.r.x().m0) {
                        p14Var.l = true;
                    } else if (p14Var.r.x() != null && !p14Var.r.x().m0) {
                        p14Var.r.x().J(0, true, false);
                        p14Var.r.x().start();
                    }
                } else {
                    p14 p14Var2 = (p14) this.J.remove(i);
                    if (p14Var.h && p14Var.r.x() != null) {
                        p14Var2.r.x().J(0, true, true);
                    }
                    p14Var2.r.J();
                    tm tmVar3 = p14Var2.j;
                    if (tmVar3 != null) {
                        tmVar3.d(this.K);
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
        v18.f(this.b).b(this, v18.A0);
        v18.f(this.b).b(this, v18.Y4);
        v18.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((p14) arrayList.get(i)).r.H();
                if (((p14) arrayList.get(i)).j != null) {
                    ((p14) arrayList.get(i)).j.f(this.K);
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
        v18.f(this.b).n(this, v18.A0);
        v18.f(this.b).n(this, v18.Y4);
        v18.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((p14) arrayList.get(i)).r.J();
                if (((p14) arrayList.get(i)).j != null) {
                    ((p14) arrayList.get(i)).j.d(this.K);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final void k(bf2 bf2Var, zw1 zw1Var, boolean z) {
        TLRPC.Document V;
        if (!zw1Var.B() && bf2Var.getMessageObject() != null && bf2Var.getMessageObject().f1() >= 0) {
            if (bf2Var.getMessageObject().a4() || zw1Var.f != null) {
                boolean n = n(bf2Var, -1, z, false);
                if (z && n) {
                    String Y1 = bf2Var.getMessageObject().Y1();
                    if (!f34.a(Y1) && !"🍑".equals(Y1) && !"⚰".equals(Y1) && !bf2Var.getMessageObject().a4() && !bf2Var.getMessageObject().K2()) {
                        try {
                            bf2Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (!bf2Var.getMessageObject().a4() && bf2Var.getEffect() == null && (z || bf2Var.getMessageObject().o == null)) {
                    Integer D1 = ep7.s1(this.b).D1(this.M, this.N);
                    if ((D1 == null || D1.intValue() != 5) && this.I == null && n) {
                        w41 w41Var = w41.x;
                        if ((w41Var == null || !w41Var.m) && hwa.Z0 > 0 && ztc.h(this.b).e() != zw1Var.f.id) {
                            hwa.Z0--;
                            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", hwa.Z0).apply();
                            if (bf2Var.getMessageObject().K2()) {
                                V = bf2Var.getMessageObject().F0();
                            } else {
                                V = l47.d0(this.b).V(bf2Var.getMessageObject().Y1());
                            }
                            elb elbVar = new elb(zw1Var.getParentActivity(), null, 1, -1, V, zw1Var.getResourceProvider());
                            elbVar.c.setVisibility(8);
                            elbVar.b.setText(m14.m(cm.V2(on6.a0("EmojiInteractionTapHint", null, 2131751136, zw1Var.f.first_name)), elbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                            elbVar.b.setTypeface(null);
                            elbVar.b.setMaxLines(3);
                            elbVar.b.setSingleLine(false);
                            a15 a15Var = new a15((Object) this, (Object) w41.g(zw1Var, elbVar, 2750), false, (byte) 7);
                            this.I = a15Var;
                            cm.g3(a15Var, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                bf2Var.getMessageObject().R = false;
                bf2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                zw1Var.getMessagesStorage().c2(this.M, bf2Var.getMessageObject().k);
            }
        }
    }

    public final void l(bf2 bf2Var) {
        ArrayList arrayList;
        ug7 messageObject = bf2Var.getMessageObject();
        if (!messageObject.a4()) {
            String Y1 = messageObject.Y1();
            if (Y1 == null) {
                Y1 = messageObject.k.message;
            }
            String p = p(Y1);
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
            l47.d0(this.b).n1(qy5.b(document), 2);
        }
    }

    public final boolean n(bf2 bf2Var, int i, boolean z, boolean z2) {
        if (bf2Var != null && this.J.size() <= 12) {
            ug7 messageObject = bf2Var.getMessageObject();
            if (bf2Var.getEffect() != null || bf2Var.getPhotoImage().D()) {
                String Y1 = messageObject.Y1();
                if (Y1 == null) {
                    Y1 = messageObject.k.message;
                }
                if (bf2Var.getEffect() != null || Y1 != null) {
                    float f = bf2Var.getPhotoImage().R0;
                    float f2 = bf2Var.getPhotoImage().Q0;
                    if (bf2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
                        return d(p(Y1), bf2Var.getMessageObject().f1(), bf2Var.getMessageObject().F0(), messageObject, i, z, z2, f2, f, bf2Var.getMessageObject().T3());
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, ug7 ug7Var) {
        zw1 zw1Var = this.a;
        if (zw1Var != null && !ep7.s1(this.b).N3() && zw1Var.getParentActivity() != null) {
            elb elbVar = new elb(this.K.getContext(), null, 1, -1, ug7Var.F0(), zw1Var.getResourceProvider());
            elbVar.b.setText(tL_messages_stickerSet.set.title);
            elbVar.c.setText(on6.M0(2131746556, null));
            u41 u41Var = new u41(zw1Var.getResourceProvider(), zw1Var.getParentActivity(), true);
            elbVar.setButton(u41Var);
            u41Var.b = new gj3(this, ug7Var, (byte) 28);
            u41Var.e(on6.M0(2131743082, null));
            w41 g = w41.g(zw1Var, elbVar, 2750);
            g.b = ug7Var.f1();
            g.j();
        }
    }

    public void h() {
    }

    public void g(p14 p14Var) {
    }

    public q14(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
