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
public class rz3 implements uv7 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public wy3 H;
    public zx4 I;
    public final FrameLayout K;
    public final cs1 L;
    public final long M;
    public final long N;
    public HashMap O;
    public final yv1 a;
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

    public rz3(yv1 yv1Var, FrameLayout frameLayout, cs1 cs1Var, int i, long j, long j2) {
        this.a = yv1Var;
        this.K = frameLayout;
        this.L = cs1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(od2 od2Var, float f, int i) {
        float r = od2Var.getPhotoImage().r() + od2Var.getY();
        if (r > f && r < i) {
            return true;
        }
        return false;
    }

    public static int f() {
        float min;
        float f;
        if (nm.S1()) {
            min = nm.S0();
            f = 0.4f;
        } else {
            Point point = nm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / nm.p);
    }

    public static java.lang.String p(java.lang.String r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz3.p(java.lang.String):java.lang.String");
    }

    public final void b() {
        if (!this.d) {
            TLRPC.TL_messages_stickerSet r0 = sy6.e0(this.b).r0("EmojiAnimations");
            this.c = r0;
            if (r0 == null) {
                r0 = sy6.e0(this.b).p0("EmojiAnimations");
                this.c = r0;
            }
            if (r0 == null) {
                sy6.e0(this.b).f1("EmojiAnimations", false, true);
            }
            if (this.c != null) {
                HashMap hashMap = new HashMap();
                for (int i = 0; i < this.c.documents.size(); i++) {
                    hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
                }
                for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                    qrc qrcVar = this.c.packs.get(i2);
                    if (!Q.contains(qrcVar.emoticon) && qrcVar.documents.size() > 0) {
                        String str = qrcVar.emoticon;
                        HashSet hashSet = P;
                        hashSet.add(str);
                        ArrayList arrayList = new ArrayList();
                        String str2 = qrcVar.emoticon;
                        HashMap hashMap2 = this.e;
                        hashMap2.put(str2, arrayList);
                        for (int i3 = 0; i3 < qrcVar.documents.size(); i3++) {
                            arrayList.add((TLRPC.Document) hashMap.get(qrcVar.documents.get(i3)));
                        }
                        if (qrcVar.emoticon.equals("❤")) {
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
                ((qz3) arrayList.get(i)).r.J();
                if (((qz3) arrayList.get(i)).j != null) {
                    ((qz3) arrayList.get(i)).j.d(this.K);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, xa7 xa7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        boolean z4;
        boolean z5;
        Random random;
        long j;
        TLRPC.Document document2;
        int intValue;
        Boolean bool;
        TLRPC.VideoSize K1;
        boolean z6;
        String str2;
        int intValue2;
        wy3 wy3Var;
        int intValue3;
        String str3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3 = i2;
        if (xa7Var != null && xa7Var.i4()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (xa7Var != null && xa7Var.Q0() != null) {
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
                        if (((qz3) arrayList2.get(i4)).p == i) {
                            i5++;
                            if (!z5 && (((qz3) arrayList2.get(i4)).r.x() == null || ((qz3) arrayList2.get(i4)).r.x().u())) {
                                return false;
                            }
                        }
                        if (((qz3) arrayList2.get(i4)).q != null && document != null && ((qz3) arrayList2.get(i4)).q.id == document.id) {
                            i6++;
                        }
                        i4++;
                    } else if (z && z4 && i5 > 0) {
                        n41 n41Var = n41.x;
                        if (n41Var != null && n41Var.b == xa7Var.j1()) {
                            return false;
                        }
                        x7c o1 = xa7.o1(xa7Var.k);
                        if (o1.short_name != null) {
                            tL_messages_stickerSet = sy6.e0(this.b).r0(o1.short_name);
                        } else {
                            tL_messages_stickerSet = null;
                        }
                        if (tL_messages_stickerSet == null) {
                            tL_messages_stickerSet = sy6.e0(this.b).q0(o1.id);
                        }
                        if (tL_messages_stickerSet == null) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.stickerset = o1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tLMethod, new wm(this, xa7Var, (byte) 29));
                            return false;
                        }
                        o(tL_messages_stickerSet, xa7Var);
                        return false;
                    } else if (i5 >= 4) {
                        return false;
                    } else {
                        Random random2 = this.h;
                        if (z5) {
                            cqb Q0 = xa7Var.Q0();
                            cad G0 = gj7.w1(this.b).G0();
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
                                K1 = xa7.K1(document2);
                                if (K1 != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            }
                            K1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z4) {
                                document2 = xa7Var.I0();
                                K1 = xa7.K1(xa7Var.I0());
                            } else {
                                if (xa7Var != null && xa7Var.Q2()) {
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
                                K1 = null;
                            }
                        }
                        if (document2 == null && K1 == null) {
                            return false;
                        }
                        qz3 qz3Var = new qz3();
                        qz3Var.h = z4;
                        qz3Var.i = z5;
                        if (!z5) {
                            qz3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            qz3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        qz3Var.p = i;
                        qz3Var.q = document2;
                        qz3Var.m = z3;
                        ImageReceiver imageReceiver = qz3Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (fna.o() > 1) {
                            boolean z7 = y21.a;
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z8 = z4;
                        if (K1 == null) {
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
                            yt5 b = yt5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(i10);
                            sb.append("_");
                            imageReceiver.y1 = emb.k(sb, qz3Var.p, "_");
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
                            qz3Var.r.b0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new pz3(this, qz3Var, z, xa7Var);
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
                                imageReceiver.y1 = emb.k(sb3, qz3Var.p, "_");
                            }
                            qz3Var.q = document2;
                            yt5 d = yt5.d(K1, document2);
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
                            qz3Var.r.b0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.k0(Integer.MAX_VALUE);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (qz3Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(qz3Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.n0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && b6f.h(this.b).n != this.M) {
                            int i11 = this.r;
                            if (i11 != 0 && i11 != i && (wy3Var = this.H) != null) {
                                nm.r(wy3Var);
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
                            wy3 wy3Var2 = this.H;
                            if (wy3Var2 != null) {
                                nm.r(wy3Var2);
                                this.H = null;
                            }
                            wy3 wy3Var3 = new wy3(this, (byte) 3);
                            this.H = wy3Var3;
                            nm.i3(wy3Var3, 500L);
                        }
                        if (z2) {
                            gj7.w1(this.b).W4(11, 0, this.M, this.N, str);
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
        if (i == yv7.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = yv7.c5;
        long j = this.M;
        if (i == i3) {
            if (this.a != null) {
                long longValue = ((Long) objArr[0]).longValue();
                xnc xncVar = (xnc) objArr[1];
                if (longValue == j && P.contains(xncVar.emoticon)) {
                    int i4 = xncVar.msg_id;
                    String str = xncVar.interaction.data;
                    if (str != null) {
                        try {
                            JSONArray jSONArray = twh.c(str).getJSONArray("a");
                            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                                nm.i3(new oz3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } else if (i == 2 && (H1 = gj7.w1(this.b).H1(j, this.N)) != null && H1.intValue() == 5) {
            zx4 zx4Var = this.I;
            if (zx4Var != null) {
                nm.r(zx4Var);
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
        xa7 xa7Var;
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
                qz3 qz3Var = (qz3) arrayList.get(i);
                if (this.a != null) {
                    qz3Var.c = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 < this.L.getChildCount()) {
                            View childAt = this.L.getChildAt(i2);
                            if (childAt instanceof od2) {
                                od2 od2Var = (od2) childAt;
                                xa7Var = od2Var.getMessageObject();
                                imageReceiver = od2Var.getPhotoImage();
                            } else if (childAt instanceof om1) {
                                om1 om1Var = (om1) childAt;
                                xa7Var = om1Var.getMessageObject();
                                imageReceiver = om1Var.getPhotoImage();
                            } else {
                                xa7Var = null;
                                imageReceiver = null;
                            }
                            if (xa7Var != null && xa7Var.j1() == qz3Var.p) {
                                qz3Var.c = true;
                                float x = childAt.getX() + this.L.getX();
                                float y = childAt.getY() + this.L.getY();
                                f2 = childAt.getY();
                                float f4 = imageReceiver.Q0;
                                qz3Var.d = f4;
                                f = 3.0f;
                                qz3Var.e = imageReceiver.R0;
                                if (qz3Var.i && (childAt instanceof od2)) {
                                    od2 od2Var2 = (od2) childAt;
                                    float f5 = (f() * nm.p) / 1.3f;
                                    float f6 = f5 / 3.0f;
                                    qz3Var.d = f6;
                                    qz3Var.e = f6;
                                    float timeX = od2Var2.getTimeX() + x;
                                    float f7 = f5 / 2.0f;
                                    qz3Var.a = Utilities.i(timeX - f7, nm.q.x - f5, 0.0f);
                                    qz3Var.b = (od2Var2.getTimeY() + y) - f7;
                                } else {
                                    boolean z5 = qz3Var.h;
                                    float f8 = x + imageReceiver.O0;
                                    if (z5) {
                                        qz3Var.a = f8;
                                        qz3Var.b = y + imageReceiver.P0;
                                    } else {
                                        float f9 = y + imageReceiver.P0;
                                        if (qz3Var.m) {
                                            f3 = ((-f4) * 2.0f) + nm.M(24.0f) + f8;
                                        } else {
                                            f3 = (-nm.M(24.0f)) + f8;
                                        }
                                        qz3Var.a = f3;
                                        qz3Var.b = f9 - imageReceiver.Q0;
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
                    if (!qz3Var.c || qz3Var.e + f2 < this.a.Y9 || f2 > this.L.getMeasuredHeight() - this.a.kb) {
                        qz3Var.n = true;
                    }
                    if (qz3Var.h) {
                        float f10 = qz3Var.e / 2.0f;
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
                            qz3Var.n = true;
                        }
                    }
                    if (qz3Var.n) {
                        float f11 = qz3Var.o;
                        if (f11 != 1.0f) {
                            float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                            qz3Var.o = i3;
                            qz3Var.r.setAlpha(1.0f - i3);
                            this.a.q1.invalidate();
                        }
                    }
                } else {
                    f = 3.0f;
                    g(qz3Var);
                }
                if (!qz3Var.l && qz3Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (qz3Var.h && !qz3Var.i) {
                        float f12 = qz3Var.e;
                        float f13 = 1.49926f * f12;
                        float f14 = 0.0546875f * f13;
                        float f15 = (((f12 / 2.0f) + qz3Var.b) - (f13 / 2.0f)) - (0.00279f * f13);
                        boolean z6 = qz3Var.m;
                        ImageReceiver imageReceiver2 = qz3Var.r;
                        float f16 = qz3Var.a;
                        if (!z6) {
                            imageReceiver2.g0(f16 - f14, f15, f13, f13);
                        } else {
                            imageReceiver2.g0(((f16 + qz3Var.d) - f13) + f14, f15, f13, f13);
                        }
                        if (!qz3Var.m) {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, qz3Var.r.q(), qz3Var.r.r());
                            qz3Var.r.g(canvas);
                            canvas.restore();
                        } else {
                            qz3Var.r.g(canvas);
                        }
                    } else {
                        en enVar = qz3Var.j;
                        if (enVar != null) {
                            float f17 = qz3Var.a + qz3Var.f;
                            float f18 = qz3Var.b + qz3Var.g;
                            float f19 = qz3Var.d * f;
                            enVar.e((int) f17, (int) f18, (int) (f17 + f19), (int) (f18 + f19));
                            qz3Var.j.b(canvas);
                        } else {
                            ImageReceiver imageReceiver3 = qz3Var.r;
                            float f20 = qz3Var.a + qz3Var.f;
                            float f21 = qz3Var.b + qz3Var.g;
                            float f22 = qz3Var.d * f;
                            imageReceiver3.g0(f20, f21, f22, f22);
                            if (!qz3Var.m) {
                                canvas.save();
                                canvas.scale(-1.0f, 1.0f, qz3Var.r.q(), qz3Var.r.r());
                                qz3Var.r.g(canvas);
                                canvas.restore();
                            } else {
                                qz3Var.r.g(canvas);
                            }
                        }
                    }
                }
                en enVar2 = qz3Var.j;
                if (enVar2 != null) {
                    z2 = enVar2.c();
                } else if (qz3Var.l && qz3Var.r.x() != null && qz3Var.r.x().e0 >= qz3Var.r.x().e[0] - 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (qz3Var.o != 1.0f && !z2 && !z) {
                    if (qz3Var.r.x() != null && qz3Var.r.x().m0) {
                        qz3Var.l = true;
                    } else if (qz3Var.r.x() != null && !qz3Var.r.x().m0) {
                        qz3Var.r.x().J(0, true, false);
                        qz3Var.r.x().start();
                    }
                } else {
                    qz3 qz3Var2 = (qz3) this.J.remove(i);
                    if (qz3Var.h && qz3Var.r.x() != null) {
                        qz3Var2.r.x().J(0, true, true);
                    }
                    qz3Var2.r.J();
                    en enVar3 = qz3Var2.j;
                    if (enVar3 != null) {
                        enVar3.d(this.K);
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
        yv7.f(this.b).b(this, yv7.A0);
        yv7.f(this.b).b(this, yv7.c5);
        yv7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((qz3) arrayList.get(i)).r.H();
                if (((qz3) arrayList.get(i)).j != null) {
                    ((qz3) arrayList.get(i)).j.f(this.K);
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
        yv7.f(this.b).n(this, yv7.A0);
        yv7.f(this.b).n(this, yv7.c5);
        yv7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((qz3) arrayList.get(i)).r.J();
                if (((qz3) arrayList.get(i)).j != null) {
                    ((qz3) arrayList.get(i)).j.d(this.K);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final void k(od2 od2Var, yv1 yv1Var, boolean z) {
        TLRPC.Document W;
        if (!yv1Var.C() && od2Var.getMessageObject() != null && od2Var.getMessageObject().j1() >= 0) {
            if (od2Var.getMessageObject().i4() || yv1Var.f != null) {
                boolean n = n(od2Var, -1, z, false);
                if (z && n) {
                    String d2 = od2Var.getMessageObject().d2();
                    if (!f14.a(d2) && !"🍑".equals(d2) && !"⚰".equals(d2) && !od2Var.getMessageObject().i4() && !od2Var.getMessageObject().Q2()) {
                        try {
                            od2Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (!od2Var.getMessageObject().i4() && od2Var.getEffect() == null && (z || od2Var.getMessageObject().o == null)) {
                    Integer H1 = gj7.w1(this.b).H1(this.M, this.N);
                    if ((H1 == null || H1.intValue() != 5) && this.I == null && n) {
                        n41 n41Var = n41.x;
                        if ((n41Var == null || !n41Var.m) && fna.Z0 > 0 && b6f.h(this.b).e() != yv1Var.f.id) {
                            fna.Z0--;
                            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", fna.Z0).apply();
                            if (od2Var.getMessageObject().Q2()) {
                                W = od2Var.getMessageObject().I0();
                            } else {
                                W = sy6.e0(this.b).W(od2Var.getMessageObject().d2());
                            }
                            nbb nbbVar = new nbb(yv1Var.getParentActivity(), null, 1, -1, W, yv1Var.getResourceProvider());
                            nbbVar.c.setVisibility(8);
                            nbbVar.b.setText(nz3.m(nm.X2(ki6.a0("EmojiInteractionTapHint", null, 2131751100, yv1Var.f.first_name)), nbbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                            nbbVar.b.setTypeface(null);
                            nbbVar.b.setMaxLines(3);
                            nbbVar.b.setSingleLine(false);
                            zx4 zx4Var = new zx4((Object) this, (Object) n41.g(yv1Var, nbbVar, 2750), false, (byte) 7);
                            this.I = zx4Var;
                            nm.i3(zx4Var, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                od2Var.getMessageObject().R = false;
                od2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                yv1Var.getMessagesStorage().d2(this.M, od2Var.getMessageObject().k);
            }
        }
    }

    public final void l(od2 od2Var) {
        ArrayList arrayList;
        xa7 messageObject = od2Var.getMessageObject();
        if (!messageObject.i4()) {
            String d2 = messageObject.d2();
            if (d2 == null) {
                d2 = messageObject.k.message;
            }
            String p = p(d2);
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
            sy6.e0(this.b).o1(yt5.b(document), 2);
        }
    }

    public final boolean n(od2 od2Var, int i, boolean z, boolean z2) {
        if (od2Var != null && this.J.size() <= 12) {
            xa7 messageObject = od2Var.getMessageObject();
            if (od2Var.getEffect() != null || od2Var.getPhotoImage().D()) {
                String d2 = messageObject.d2();
                if (d2 == null) {
                    d2 = messageObject.k.message;
                }
                if (od2Var.getEffect() != null || d2 != null) {
                    float f = od2Var.getPhotoImage().R0;
                    float f2 = od2Var.getPhotoImage().Q0;
                    if (od2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
                        return d(p(d2), od2Var.getMessageObject().j1(), od2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, od2Var.getMessageObject().b4());
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, xa7 xa7Var) {
        yv1 yv1Var = this.a;
        if (yv1Var != null && !gj7.w1(this.b).T3() && yv1Var.getParentActivity() != null) {
            nbb nbbVar = new nbb(this.K.getContext(), null, 1, -1, xa7Var.I0(), yv1Var.getResourceProvider());
            nbbVar.b.setText(tL_messages_stickerSet.set.title);
            nbbVar.c.setText(ki6.M0(2131746514, null));
            l41 l41Var = new l41(yv1Var.getResourceProvider(), yv1Var.getParentActivity(), true);
            nbbVar.setButton(l41Var);
            l41Var.b = new zg3(this, xa7Var, (byte) 29);
            l41Var.e(ki6.M0(2131743009, null));
            n41 g = n41.g(yv1Var, nbbVar, 2750);
            g.b = xa7Var.j1();
            g.j();
        }
    }

    public void h() {
    }

    public void g(qz3 qz3Var) {
    }

    public rz3(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
