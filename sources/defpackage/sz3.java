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
public class sz3 implements ax7 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public xy3 H;
    public ay4 I;
    public final FrameLayout K;
    public final es1 L;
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

    public sz3(yv1 yv1Var, FrameLayout frameLayout, es1 es1Var, int i, long j, long j2) {
        this.a = yv1Var;
        this.K = frameLayout;
        this.L = es1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(pd2 pd2Var, float f, int i) {
        float r = pd2Var.getPhotoImage().r() + pd2Var.getY();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz3.p(java.lang.String):java.lang.String");
    }

    public final void b() {
        if (!this.d) {
            TLRPC.TL_messages_stickerSet r0 = zz6.e0(this.b).r0("EmojiAnimations");
            this.c = r0;
            if (r0 == null) {
                r0 = zz6.e0(this.b).p0("EmojiAnimations");
                this.c = r0;
            }
            if (r0 == null) {
                zz6.e0(this.b).f1("EmojiAnimations", false, true);
            }
            if (this.c != null) {
                HashMap hashMap = new HashMap();
                for (int i = 0; i < this.c.documents.size(); i++) {
                    hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
                }
                for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                    iuc iucVar = this.c.packs.get(i2);
                    if (!Q.contains(iucVar.emoticon) && iucVar.documents.size() > 0) {
                        String str = iucVar.emoticon;
                        HashSet hashSet = P;
                        hashSet.add(str);
                        ArrayList arrayList = new ArrayList();
                        String str2 = iucVar.emoticon;
                        HashMap hashMap2 = this.e;
                        hashMap2.put(str2, arrayList);
                        for (int i3 = 0; i3 < iucVar.documents.size(); i3++) {
                            arrayList.add((TLRPC.Document) hashMap.get(iucVar.documents.get(i3)));
                        }
                        if (iucVar.emoticon.equals("❤")) {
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
                ((rz3) arrayList.get(i)).r.J();
                if (((rz3) arrayList.get(i)).j != null) {
                    ((rz3) arrayList.get(i)).j.d(this.K);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, dc7 dc7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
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
        xy3 xy3Var;
        int intValue3;
        String str3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3 = i2;
        if (dc7Var != null && dc7Var.j4()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (dc7Var != null && dc7Var.Q0() != null) {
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
                        if (((rz3) arrayList2.get(i4)).p == i) {
                            i5++;
                            if (!z5 && (((rz3) arrayList2.get(i4)).r.x() == null || ((rz3) arrayList2.get(i4)).r.x().u())) {
                                return false;
                            }
                        }
                        if (((rz3) arrayList2.get(i4)).q != null && document != null && ((rz3) arrayList2.get(i4)).q.id == document.id) {
                            i6++;
                        }
                        i4++;
                    } else if (z && z4 && i5 > 0) {
                        o41 o41Var = o41.x;
                        if (o41Var != null && o41Var.b == dc7Var.j1()) {
                            return false;
                        }
                        oac o1 = dc7.o1(dc7Var.k);
                        if (o1.short_name != null) {
                            tL_messages_stickerSet = zz6.e0(this.b).r0(o1.short_name);
                        } else {
                            tL_messages_stickerSet = null;
                        }
                        if (tL_messages_stickerSet == null) {
                            tL_messages_stickerSet = zz6.e0(this.b).q0(o1.id);
                        }
                        if (tL_messages_stickerSet == null) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.stickerset = o1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tLMethod, new wm(this, dc7Var, (byte) 29));
                            return false;
                        }
                        o(tL_messages_stickerSet, dc7Var);
                        return false;
                    } else if (i5 >= 4) {
                        return false;
                    } else {
                        Random random2 = this.h;
                        if (z5) {
                            ksb Q0 = dc7Var.Q0();
                            wcd G0 = mk7.w1(this.b).G0();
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
                                K1 = dc7.K1(document2);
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
                                document2 = dc7Var.I0();
                                K1 = dc7.K1(dc7Var.I0());
                            } else {
                                if (dc7Var != null && dc7Var.R2()) {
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
                        rz3 rz3Var = new rz3();
                        rz3Var.h = z4;
                        rz3Var.i = z5;
                        if (!z5) {
                            rz3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            rz3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        rz3Var.p = i;
                        rz3Var.q = document2;
                        rz3Var.m = z3;
                        ImageReceiver imageReceiver = rz3Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (apa.o() > 1) {
                            boolean z7 = z21.a;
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
                            au5 b = au5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(i10);
                            sb.append("_");
                            imageReceiver.y1 = mob.k(sb, rz3Var.p, "_");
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
                            rz3Var.r.b0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new qz3(this, rz3Var, z, dc7Var);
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
                                imageReceiver.y1 = mob.k(sb3, rz3Var.p, "_");
                            }
                            rz3Var.q = document2;
                            au5 d = au5.d(K1, document2);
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
                            rz3Var.r.b0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.k0(Integer.MAX_VALUE);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (rz3Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(rz3Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.n0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && t9f.h(this.b).n != this.M) {
                            int i11 = this.r;
                            if (i11 != 0 && i11 != i && (xy3Var = this.H) != null) {
                                nm.r(xy3Var);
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
                            xy3 xy3Var2 = this.H;
                            if (xy3Var2 != null) {
                                nm.r(xy3Var2);
                                this.H = null;
                            }
                            xy3 xy3Var3 = new xy3(this, (byte) 3);
                            this.H = xy3Var3;
                            nm.i3(xy3Var3, 500L);
                        }
                        if (z2) {
                            mk7.w1(this.b).U4(11, 0, this.M, this.N, str);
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
        if (i == ex7.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = ex7.c5;
        long j = this.M;
        if (i == i3) {
            if (this.a != null) {
                long longValue = ((Long) objArr[0]).longValue();
                pqc pqcVar = (pqc) objArr[1];
                if (longValue == j && P.contains(pqcVar.emoticon)) {
                    int i4 = pqcVar.msg_id;
                    String str = pqcVar.interaction.data;
                    if (str != null) {
                        try {
                            JSONArray jSONArray = j0i.c(str).getJSONArray("a");
                            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                                nm.i3(new pz3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } else if (i == 2 && (H1 = mk7.w1(this.b).H1(j, this.N)) != null && H1.intValue() == 5) {
            ay4 ay4Var = this.I;
            if (ay4Var != null) {
                nm.r(ay4Var);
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
        dc7 dc7Var;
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
                rz3 rz3Var = (rz3) arrayList.get(i);
                if (this.a != null) {
                    rz3Var.c = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 < this.L.getChildCount()) {
                            View childAt = this.L.getChildAt(i2);
                            if (childAt instanceof pd2) {
                                pd2 pd2Var = (pd2) childAt;
                                dc7Var = pd2Var.getMessageObject();
                                imageReceiver = pd2Var.getPhotoImage();
                            } else if (childAt instanceof pm1) {
                                pm1 pm1Var = (pm1) childAt;
                                dc7Var = pm1Var.getMessageObject();
                                imageReceiver = pm1Var.getPhotoImage();
                            } else {
                                dc7Var = null;
                                imageReceiver = null;
                            }
                            if (dc7Var != null && dc7Var.j1() == rz3Var.p) {
                                rz3Var.c = true;
                                float x = childAt.getX() + this.L.getX();
                                float y = childAt.getY() + this.L.getY();
                                f2 = childAt.getY();
                                float f4 = imageReceiver.Q0;
                                rz3Var.d = f4;
                                f = 3.0f;
                                rz3Var.e = imageReceiver.R0;
                                if (rz3Var.i && (childAt instanceof pd2)) {
                                    pd2 pd2Var2 = (pd2) childAt;
                                    float f5 = (f() * nm.p) / 1.3f;
                                    float f6 = f5 / 3.0f;
                                    rz3Var.d = f6;
                                    rz3Var.e = f6;
                                    float timeX = pd2Var2.getTimeX() + x;
                                    float f7 = f5 / 2.0f;
                                    rz3Var.a = Utilities.i(timeX - f7, nm.q.x - f5, 0.0f);
                                    rz3Var.b = (pd2Var2.getTimeY() + y) - f7;
                                } else {
                                    boolean z5 = rz3Var.h;
                                    float f8 = x + imageReceiver.O0;
                                    if (z5) {
                                        rz3Var.a = f8;
                                        rz3Var.b = y + imageReceiver.P0;
                                    } else {
                                        float f9 = y + imageReceiver.P0;
                                        if (rz3Var.m) {
                                            f3 = ((-f4) * 2.0f) + nm.M(24.0f) + f8;
                                        } else {
                                            f3 = (-nm.M(24.0f)) + f8;
                                        }
                                        rz3Var.a = f3;
                                        rz3Var.b = f9 - imageReceiver.Q0;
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
                    if (!rz3Var.c || rz3Var.e + f2 < this.a.Y9 || f2 > this.L.getMeasuredHeight() - this.a.kb) {
                        rz3Var.n = true;
                    }
                    if (rz3Var.h) {
                        float f10 = rz3Var.e / 2.0f;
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
                            rz3Var.n = true;
                        }
                    }
                    if (rz3Var.n) {
                        float f11 = rz3Var.o;
                        if (f11 != 1.0f) {
                            float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                            rz3Var.o = i3;
                            rz3Var.r.setAlpha(1.0f - i3);
                            this.a.q1.invalidate();
                        }
                    }
                } else {
                    f = 3.0f;
                    g(rz3Var);
                }
                if (!rz3Var.l && rz3Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (rz3Var.h && !rz3Var.i) {
                        float f12 = rz3Var.e;
                        float f13 = 1.49926f * f12;
                        float f14 = 0.0546875f * f13;
                        float f15 = (((f12 / 2.0f) + rz3Var.b) - (f13 / 2.0f)) - (0.00279f * f13);
                        boolean z6 = rz3Var.m;
                        ImageReceiver imageReceiver2 = rz3Var.r;
                        float f16 = rz3Var.a;
                        if (!z6) {
                            imageReceiver2.g0(f16 - f14, f15, f13, f13);
                        } else {
                            imageReceiver2.g0(((f16 + rz3Var.d) - f13) + f14, f15, f13, f13);
                        }
                        if (!rz3Var.m) {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, rz3Var.r.q(), rz3Var.r.r());
                            rz3Var.r.g(canvas);
                            canvas.restore();
                        } else {
                            rz3Var.r.g(canvas);
                        }
                    } else {
                        en enVar = rz3Var.j;
                        if (enVar != null) {
                            float f17 = rz3Var.a + rz3Var.f;
                            float f18 = rz3Var.b + rz3Var.g;
                            float f19 = rz3Var.d * f;
                            enVar.e((int) f17, (int) f18, (int) (f17 + f19), (int) (f18 + f19));
                            rz3Var.j.b(canvas);
                        } else {
                            ImageReceiver imageReceiver3 = rz3Var.r;
                            float f20 = rz3Var.a + rz3Var.f;
                            float f21 = rz3Var.b + rz3Var.g;
                            float f22 = rz3Var.d * f;
                            imageReceiver3.g0(f20, f21, f22, f22);
                            if (!rz3Var.m) {
                                canvas.save();
                                canvas.scale(-1.0f, 1.0f, rz3Var.r.q(), rz3Var.r.r());
                                rz3Var.r.g(canvas);
                                canvas.restore();
                            } else {
                                rz3Var.r.g(canvas);
                            }
                        }
                    }
                }
                en enVar2 = rz3Var.j;
                if (enVar2 != null) {
                    z2 = enVar2.c();
                } else if (rz3Var.l && rz3Var.r.x() != null && rz3Var.r.x().e0 >= rz3Var.r.x().e[0] - 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (rz3Var.o != 1.0f && !z2 && !z) {
                    if (rz3Var.r.x() != null && rz3Var.r.x().m0) {
                        rz3Var.l = true;
                    } else if (rz3Var.r.x() != null && !rz3Var.r.x().m0) {
                        rz3Var.r.x().J(0, true, false);
                        rz3Var.r.x().start();
                    }
                } else {
                    rz3 rz3Var2 = (rz3) this.J.remove(i);
                    if (rz3Var.h && rz3Var.r.x() != null) {
                        rz3Var2.r.x().J(0, true, true);
                    }
                    rz3Var2.r.J();
                    en enVar3 = rz3Var2.j;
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
        ex7.f(this.b).b(this, ex7.A0);
        ex7.f(this.b).b(this, ex7.c5);
        ex7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((rz3) arrayList.get(i)).r.H();
                if (((rz3) arrayList.get(i)).j != null) {
                    ((rz3) arrayList.get(i)).j.f(this.K);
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
        ex7.f(this.b).n(this, ex7.A0);
        ex7.f(this.b).n(this, ex7.c5);
        ex7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((rz3) arrayList.get(i)).r.J();
                if (((rz3) arrayList.get(i)).j != null) {
                    ((rz3) arrayList.get(i)).j.d(this.K);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final void k(pd2 pd2Var, yv1 yv1Var, boolean z) {
        TLRPC.Document W;
        if (!yv1Var.C() && pd2Var.getMessageObject() != null && pd2Var.getMessageObject().j1() >= 0) {
            if (pd2Var.getMessageObject().j4() || yv1Var.f != null) {
                boolean n = n(pd2Var, -1, z, false);
                if (z && n) {
                    String d2 = pd2Var.getMessageObject().d2();
                    if (!g14.a(d2) && !"🍑".equals(d2) && !"⚰".equals(d2) && !pd2Var.getMessageObject().j4() && !pd2Var.getMessageObject().R2()) {
                        try {
                            pd2Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (!pd2Var.getMessageObject().j4() && pd2Var.getEffect() == null && (z || pd2Var.getMessageObject().o == null)) {
                    Integer H1 = mk7.w1(this.b).H1(this.M, this.N);
                    if ((H1 == null || H1.intValue() != 5) && this.I == null && n) {
                        o41 o41Var = o41.x;
                        if ((o41Var == null || !o41Var.m) && apa.Z0 > 0 && t9f.h(this.b).e() != yv1Var.f.id) {
                            apa.Z0--;
                            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", apa.Z0).apply();
                            if (pd2Var.getMessageObject().R2()) {
                                W = pd2Var.getMessageObject().I0();
                            } else {
                                W = zz6.e0(this.b).W(pd2Var.getMessageObject().d2());
                            }
                            gdb gdbVar = new gdb(yv1Var.getParentActivity(), null, 1, -1, W, yv1Var.getResourceProvider());
                            gdbVar.c.setVisibility(8);
                            gdbVar.b.setText(oz3.m(nm.X2(fj6.a0("EmojiInteractionTapHint", null, 2131751100, yv1Var.f.first_name)), gdbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                            gdbVar.b.setTypeface(null);
                            gdbVar.b.setMaxLines(3);
                            gdbVar.b.setSingleLine(false);
                            ay4 ay4Var = new ay4((Object) this, (Object) o41.g(yv1Var, gdbVar, 2750), false, (byte) 7);
                            this.I = ay4Var;
                            nm.i3(ay4Var, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                pd2Var.getMessageObject().R = false;
                pd2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                yv1Var.getMessagesStorage().e2(this.M, pd2Var.getMessageObject().k);
            }
        }
    }

    public final void l(pd2 pd2Var) {
        ArrayList arrayList;
        dc7 messageObject = pd2Var.getMessageObject();
        if (!messageObject.j4()) {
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
            zz6.e0(this.b).o1(au5.b(document), 2);
        }
    }

    public final boolean n(pd2 pd2Var, int i, boolean z, boolean z2) {
        if (pd2Var != null && this.J.size() <= 12) {
            dc7 messageObject = pd2Var.getMessageObject();
            if (pd2Var.getEffect() != null || pd2Var.getPhotoImage().D()) {
                String d2 = messageObject.d2();
                if (d2 == null) {
                    d2 = messageObject.k.message;
                }
                if (pd2Var.getEffect() != null || d2 != null) {
                    float f = pd2Var.getPhotoImage().R0;
                    float f2 = pd2Var.getPhotoImage().Q0;
                    if (pd2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
                        return d(p(d2), pd2Var.getMessageObject().j1(), pd2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, pd2Var.getMessageObject().c4());
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, dc7 dc7Var) {
        yv1 yv1Var = this.a;
        if (yv1Var != null && !mk7.w1(this.b).R3() && yv1Var.getParentActivity() != null) {
            gdb gdbVar = new gdb(this.K.getContext(), null, 1, -1, dc7Var.I0(), yv1Var.getResourceProvider());
            gdbVar.b.setText(tL_messages_stickerSet.set.title);
            gdbVar.c.setText(fj6.M0(2131746481, null));
            m41 m41Var = new m41(yv1Var.getResourceProvider(), yv1Var.getParentActivity(), true);
            gdbVar.setButton(m41Var);
            m41Var.b = new ah3(this, dc7Var, (byte) 29);
            m41Var.e(fj6.M0(2131742974, null));
            o41 g = o41.g(yv1Var, gdbVar, 2750);
            g.b = dc7Var.j1();
            g.j();
        }
    }

    public void h() {
    }

    public void g(rz3 rz3Var) {
    }

    public sz3(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
