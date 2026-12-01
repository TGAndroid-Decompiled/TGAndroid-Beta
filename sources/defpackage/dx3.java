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
public class dx3 implements jr7 {
    public static final HashSet M = new HashSet();
    public static final HashSet N;
    public ie3 E;
    public wu4 F;
    public final FrameLayout H;
    public final jr1 I;
    public final long J;
    public final long K;
    public HashMap L;
    public final ov1 a;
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
    public final ArrayList G = new ArrayList();

    static {
        HashSet hashSet = new HashSet();
        N = hashSet;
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

    public dx3(ov1 ov1Var, FrameLayout frameLayout, jr1 jr1Var, int i, long j, long j2) {
        this.a = ov1Var;
        this.H = frameLayout;
        this.I = jr1Var;
        this.b = i;
        this.J = j;
        this.K = j2;
    }

    public static boolean a(yc2 yc2Var, float f, int i) {
        float s = yc2Var.getPhotoImage().s() + yc2Var.getY();
        if (s > f && s < i) {
            return true;
        }
        return false;
    }

    public static int f() {
        float min;
        float f;
        if (gl.P1()) {
            min = gl.Q0();
            f = 0.4f;
        } else {
            Point point = gl.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / gl.p);
    }

    public static java.lang.String p(java.lang.String r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx3.p(java.lang.String):java.lang.String");
    }

    public final void b() {
        if (!this.d) {
            TLRPC.TL_messages_stickerSet q0 = ov6.d0(this.b).q0("EmojiAnimations");
            this.c = q0;
            if (q0 == null) {
                q0 = ov6.d0(this.b).o0("EmojiAnimations");
                this.c = q0;
            }
            if (q0 == null) {
                ov6.d0(this.b).e1("EmojiAnimations", false, true);
            }
            if (this.c != null) {
                HashMap hashMap = new HashMap();
                for (int i = 0; i < this.c.documents.size(); i++) {
                    hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
                }
                for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                    TLRPC.TL_stickerPack tL_stickerPack = this.c.packs.get(i2);
                    if (!N.contains(tL_stickerPack.emoticon) && tL_stickerPack.documents.size() > 0) {
                        String str = tL_stickerPack.emoticon;
                        HashSet hashSet = M;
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
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((cx3) arrayList.get(i)).r.K();
                if (((cx3) arrayList.get(i)).j != null) {
                    ((cx3) arrayList.get(i)).j.d(this.H);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, a87 a87Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        boolean z4;
        boolean z5;
        Random random;
        long j;
        TLRPC.Document document2;
        int intValue;
        Boolean bool;
        TLRPC.VideoSize F1;
        boolean z6;
        String str2;
        int intValue2;
        ie3 ie3Var;
        int intValue3;
        String str3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3 = i2;
        if (a87Var != null && a87Var.V3()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (a87Var != null && a87Var.M0() != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 || z4 || M.contains(str)) {
            ArrayList arrayList = (ArrayList) this.e.get(str);
            if (z5 || ((arrayList != null && !arrayList.isEmpty()) || z4)) {
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    ArrayList arrayList2 = this.G;
                    if (i4 < arrayList2.size()) {
                        if (((cx3) arrayList2.get(i4)).p == i) {
                            i5++;
                            if (!z5 && (((cx3) arrayList2.get(i4)).r.y() == null || ((cx3) arrayList2.get(i4)).r.y().t())) {
                                return false;
                            }
                        }
                        if (((cx3) arrayList2.get(i4)).q != null && document != null && ((cx3) arrayList2.get(i4)).q.id == document.id) {
                            i6++;
                        }
                        i4++;
                    } else if (z && z4 && i5 > 0) {
                        h31 h31Var = h31.x;
                        if (h31Var != null && h31Var.b == a87Var.e1()) {
                            return false;
                        }
                        TLRPC.InputStickerSet j1 = a87.j1(a87Var.k);
                        if (j1.short_name != null) {
                            tL_messages_stickerSet = ov6.d0(this.b).q0(j1.short_name);
                        } else {
                            tL_messages_stickerSet = null;
                        }
                        if (tL_messages_stickerSet == null) {
                            tL_messages_stickerSet = ov6.d0(this.b).p0(j1.id);
                        }
                        if (tL_messages_stickerSet == null) {
                            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                            tL_messages_getStickerSet.stickerset = j1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tL_messages_getStickerSet, new pl(this, a87Var, (byte) 29));
                            return false;
                        }
                        o(tL_messages_stickerSet, a87Var);
                        return false;
                    } else if (i5 >= 4) {
                        return false;
                    } else {
                        Random random2 = this.h;
                        if (z5) {
                            TLRPC.TL_availableEffect M0 = a87Var.M0();
                            TLRPC.messages_AvailableEffects E0 = fg7.s1(this.b).E0();
                            if (E0 == null) {
                                return false;
                            }
                            j = 0;
                            long j2 = M0.effect_animation_id;
                            if (j2 == 0) {
                                j2 = M0.effect_sticker_id;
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
                            if (M0.effect_sticker_id != 0) {
                                F1 = a87.F1(document2);
                                if (F1 != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            }
                            F1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z4) {
                                document2 = a87Var.F0();
                                F1 = a87.F1(a87Var.F0());
                            } else {
                                if (a87Var != null && a87Var.F2()) {
                                    if (i3 >= 0 && i3 <= arrayList.size() - 1) {
                                        intValue = i3;
                                    } else {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                            TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i8);
                                            if (document3 != null) {
                                                HashMap hashMap = this.L;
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
                                F1 = null;
                            }
                        }
                        if (document2 == null && F1 == null) {
                            return false;
                        }
                        cx3 cx3Var = new cx3();
                        cx3Var.h = z4;
                        cx3Var.i = z5;
                        if (!z5) {
                            cx3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            cx3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        cx3Var.p = i;
                        cx3Var.q = document2;
                        cx3Var.m = z3;
                        ImageReceiver imageReceiver = cx3Var.r;
                        imageReceiver.u0 = true;
                        imageReceiver.t0 = z;
                        if (vja.o() > 1) {
                            boolean z7 = r11.a;
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z8 = z4;
                        if (F1 == null) {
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
                            jq5 b = jq5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(i10);
                            sb.append("_");
                            imageReceiver.w1 = mm9.k(sb, cx3Var.p, "_");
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
                            cx3Var.r.d0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.h1 = new bx3(this, cx3Var, z, a87Var);
                            if (imageReceiver.y() != null) {
                                imageReceiver.y().I(0, false, true);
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
                                imageReceiver.w1 = mm9.k(sb3, cx3Var.p, "_");
                            }
                            cx3Var.q = document2;
                            jq5 d = jq5.d(F1, document2);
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
                            cx3Var.r.d0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.m0(Integer.MAX_VALUE);
                        imageReceiver.M(0);
                        if (imageReceiver.y() != null) {
                            if (cx3Var.h) {
                                imageReceiver.y().I(0, false, true);
                            }
                            imageReceiver.y().start();
                        }
                        arrayList2.add(cx3Var);
                        imageReceiver.I();
                        FrameLayout frameLayout = this.H;
                        imageReceiver.p0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && bgc.h(this.b).n != this.J) {
                            int i11 = this.r;
                            if (i11 != 0 && i11 != i && (ie3Var = this.E) != null) {
                                gl.r(ie3Var);
                                this.E.run();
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
                            ie3 ie3Var2 = this.E;
                            if (ie3Var2 != null) {
                                gl.r(ie3Var2);
                                this.E = null;
                            }
                            ie3 ie3Var3 = new ie3(this, (byte) 28);
                            this.E = ie3Var3;
                            gl.e3(ie3Var3, 500L);
                        }
                        if (z2) {
                            fg7.s1(this.b).P4(11, 0, this.J, this.K, str);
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
        if (i == nr7.y0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = nr7.W4;
        long j = this.J;
        if (i == i3) {
            if (this.a != null) {
                long longValue = ((Long) objArr[0]).longValue();
                TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = (TLRPC.TL_sendMessageEmojiInteraction) objArr[1];
                if (longValue == j && M.contains(tL_sendMessageEmojiInteraction.emoticon)) {
                    int i4 = tL_sendMessageEmojiInteraction.msg_id;
                    if (tL_sendMessageEmojiInteraction.interaction.data != null) {
                        try {
                            JSONArray jSONArray = new JSONObject(tL_sendMessageEmojiInteraction.interaction.data).getJSONArray("a");
                            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                                gl.e3(new ax3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } else if (i == 2 && (D1 = fg7.s1(this.b).D1(j, this.K)) != null && D1.intValue() == 5) {
            wu4 wu4Var = this.F;
            if (wu4Var != null) {
                gl.r(wu4Var);
            }
            this.F = null;
        }
    }

    public final void e(Canvas canvas) {
        ArrayList arrayList;
        float f;
        float f2;
        boolean z;
        boolean z2;
        float f3;
        boolean z3;
        boolean z4;
        ImageReceiver imageReceiver;
        a87 a87Var;
        float f4;
        if (!this.G.isEmpty()) {
            int i = 0;
            while (true) {
                int size = this.G.size();
                arrayList = this.G;
                if (i >= size) {
                    break;
                }
                cx3 cx3Var = (cx3) arrayList.get(i);
                if (this.a != null) {
                    cx3Var.c = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 < this.I.getChildCount()) {
                            View childAt = this.I.getChildAt(i2);
                            if (childAt instanceof yc2) {
                                yc2 yc2Var = (yc2) childAt;
                                a87Var = yc2Var.getMessageObject();
                                imageReceiver = yc2Var.getPhotoImage();
                            } else if (childAt instanceof rl1) {
                                rl1 rl1Var = (rl1) childAt;
                                a87Var = rl1Var.getMessageObject();
                                imageReceiver = rl1Var.getPhotoImage();
                            } else {
                                imageReceiver = null;
                                a87Var = null;
                            }
                            if (a87Var != null && a87Var.e1() == cx3Var.p) {
                                cx3Var.c = true;
                                float x = childAt.getX() + this.I.getX();
                                float y = childAt.getY() + this.I.getY();
                                f3 = childAt.getY();
                                f = 3.0f;
                                float f5 = imageReceiver.N0;
                                cx3Var.d = f5;
                                f2 = 2.0f;
                                cx3Var.e = imageReceiver.O0;
                                if (cx3Var.i && (childAt instanceof yc2)) {
                                    yc2 yc2Var2 = (yc2) childAt;
                                    float f6 = (f() * gl.p) / 1.3f;
                                    float f7 = f6 / 3.0f;
                                    cx3Var.d = f7;
                                    cx3Var.e = f7;
                                    float f8 = f6 / 2.0f;
                                    cx3Var.a = Utilities.i((yc2Var2.getTimeX() + x) - f8, gl.q.x - f6, 0.0f);
                                    cx3Var.b = (yc2Var2.getTimeY() + y) - f8;
                                } else {
                                    boolean z5 = cx3Var.h;
                                    float f9 = x + imageReceiver.L0;
                                    if (z5) {
                                        cx3Var.a = f9;
                                        cx3Var.b = y + imageReceiver.M0;
                                    } else {
                                        float f10 = y + imageReceiver.M0;
                                        if (cx3Var.m) {
                                            f4 = ((-f5) * 2.0f) + gl.M(24.0f) + f9;
                                        } else {
                                            f4 = (-gl.M(24.0f)) + f9;
                                        }
                                        cx3Var.a = f4;
                                        cx3Var.b = f10 - imageReceiver.N0;
                                    }
                                }
                            } else {
                                i2++;
                            }
                        } else {
                            f = 3.0f;
                            f2 = 2.0f;
                            f3 = 0.0f;
                            break;
                        }
                    }
                    if (!cx3Var.c || cx3Var.e + f3 < this.a.R9 || f3 > this.I.getMeasuredHeight() - this.a.ab) {
                        cx3Var.n = true;
                    }
                    if (cx3Var.h) {
                        float f11 = cx3Var.e / f2;
                        if (this.I.getMeasuredHeight() - f3 <= f11) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((f3 - this.a.R9) + f11 <= 0.0f) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3 || z4) {
                            cx3Var.n = true;
                        }
                    }
                    if (cx3Var.n) {
                        float f12 = cx3Var.o;
                        if (f12 != 1.0f) {
                            float i3 = Utilities.i(f12 + 0.10666667f, 1.0f, 0.0f);
                            cx3Var.o = i3;
                            cx3Var.r.setAlpha(1.0f - i3);
                            this.a.m1.invalidate();
                        }
                    }
                } else {
                    f = 3.0f;
                    f2 = 2.0f;
                    g(cx3Var);
                }
                if (!cx3Var.l && cx3Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (cx3Var.h && !cx3Var.i) {
                        float f13 = cx3Var.e;
                        float f14 = 1.49926f * f13;
                        float f15 = 0.0546875f * f14;
                        float f16 = (((f13 / f2) + cx3Var.b) - (f14 / f2)) - (0.00279f * f14);
                        boolean z6 = cx3Var.m;
                        ImageReceiver imageReceiver2 = cx3Var.r;
                        float f17 = cx3Var.a;
                        if (!z6) {
                            imageReceiver2.i0(f17 - f15, f16, f14, f14);
                        } else {
                            imageReceiver2.i0(((f17 + cx3Var.d) - f14) + f15, f16, f14, f14);
                        }
                        if (!cx3Var.m) {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, cx3Var.r.r(), cx3Var.r.s());
                            cx3Var.r.h(canvas, null);
                            canvas.restore();
                        } else {
                            cx3Var.r.h(canvas, null);
                        }
                    } else {
                        xl xlVar = cx3Var.j;
                        if (xlVar != null) {
                            float f18 = cx3Var.a + cx3Var.f;
                            float f19 = cx3Var.b + cx3Var.g;
                            float f20 = cx3Var.d * f;
                            xlVar.e((int) f18, (int) f19, (int) (f18 + f20), (int) (f19 + f20));
                            cx3Var.j.b(canvas);
                        } else {
                            ImageReceiver imageReceiver3 = cx3Var.r;
                            float f21 = cx3Var.a + cx3Var.f;
                            float f22 = cx3Var.b + cx3Var.g;
                            float f23 = cx3Var.d * f;
                            imageReceiver3.i0(f21, f22, f23, f23);
                            if (!cx3Var.m) {
                                canvas.save();
                                canvas.scale(-1.0f, 1.0f, cx3Var.r.r(), cx3Var.r.s());
                                cx3Var.r.h(canvas, null);
                                canvas.restore();
                            } else {
                                cx3Var.r.h(canvas, null);
                            }
                        }
                    }
                }
                xl xlVar2 = cx3Var.j;
                if (xlVar2 != null) {
                    z2 = xlVar2.c();
                } else if (cx3Var.l && cx3Var.r.y() != null && cx3Var.r.y().b0 >= cx3Var.r.y().e[0] - 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (cx3Var.o != 1.0f && !z2 && !z) {
                    if (cx3Var.r.y() != null && cx3Var.r.y().l0) {
                        cx3Var.l = true;
                    } else if (cx3Var.r.y() != null && !cx3Var.r.y().l0) {
                        cx3Var.r.y().I(0, true, false);
                        cx3Var.r.y().start();
                    }
                } else {
                    cx3 cx3Var2 = (cx3) this.G.remove(i);
                    if (cx3Var.h && cx3Var.r.y() != null) {
                        cx3Var2.r.y().I(0, true, true);
                    }
                    cx3Var2.r.K();
                    xl xlVar3 = cx3Var2.j;
                    if (xlVar3 != null) {
                        xlVar3.d(this.H);
                    }
                    i--;
                }
                i++;
            }
            if (arrayList.isEmpty()) {
                h();
            }
            this.H.invalidate();
        }
    }

    public final void i() {
        this.n = true;
        b();
        nr7.f(this.b).b(this, nr7.y0);
        nr7.f(this.b).b(this, nr7.W4);
        nr7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((cx3) arrayList.get(i)).r.I();
                if (((cx3) arrayList.get(i)).j != null) {
                    ((cx3) arrayList.get(i)).j.f(this.H);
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
        nr7.f(this.b).n(this, nr7.y0);
        nr7.f(this.b).n(this, nr7.W4);
        nr7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((cx3) arrayList.get(i)).r.K();
                if (((cx3) arrayList.get(i)).j != null) {
                    ((cx3) arrayList.get(i)).j.d(this.H);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final void k(yc2 yc2Var, ov1 ov1Var, boolean z) {
        TLRPC.Document V;
        if (!ov1Var.y() && yc2Var.getMessageObject() != null && yc2Var.getMessageObject().e1() >= 0) {
            if (yc2Var.getMessageObject().V3() || ov1Var.f != null) {
                boolean n = n(yc2Var, -1, z, false);
                if (z && n) {
                    String V1 = yc2Var.getMessageObject().V1();
                    if (!ty3.a(V1) && !"🍑".equals(V1) && !"⚰".equals(V1) && !yc2Var.getMessageObject().V3() && !yc2Var.getMessageObject().F2()) {
                        try {
                            yc2Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (!yc2Var.getMessageObject().V3() && yc2Var.getEffect() == null && (z || yc2Var.getMessageObject().o == null)) {
                    Integer D1 = fg7.s1(this.b).D1(this.J, this.K);
                    if ((D1 == null || D1.intValue() != 5) && this.F == null && n) {
                        h31 h31Var = h31.x;
                        if ((h31Var == null || !h31Var.m) && vja.Z0 > 0 && bgc.h(this.b).e() != ov1Var.f.id) {
                            vja.Z0--;
                            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", vja.Z0).apply();
                            if (yc2Var.getMessageObject().F2()) {
                                V = yc2Var.getMessageObject().F0();
                            } else {
                                V = ov6.d0(this.b).V(yc2Var.getMessageObject().V1());
                            }
                            m8b m8bVar = new m8b(ov1Var.getParentActivity(), null, 1, -1, V, ov1Var.getResourceProvider());
                            m8bVar.c.setVisibility(8);
                            m8bVar.b.setText(zw3.m(gl.T2(ve6.a0("EmojiInteractionTapHint", null, 2131751134, ov1Var.f.first_name)), m8bVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                            m8bVar.b.setTypeface(null);
                            m8bVar.b.setMaxLines(3);
                            m8bVar.b.setSingleLine(false);
                            wu4 wu4Var = new wu4(this, h31.g(ov1Var, m8bVar, 2750), false, (byte) 7);
                            this.F = wu4Var;
                            gl.e3(wu4Var, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                yc2Var.getMessageObject().R = false;
                yc2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                ov1Var.getMessagesStorage().Z1(this.J, yc2Var.getMessageObject().k);
            }
        }
    }

    public final void l(yc2 yc2Var) {
        ArrayList arrayList;
        a87 messageObject = yc2Var.getMessageObject();
        if (!messageObject.V3()) {
            String V1 = messageObject.V1();
            if (V1 == null) {
                V1 = messageObject.k.message;
            }
            String p = p(V1);
            if (M.contains(p) && (arrayList = (ArrayList) this.e.get(p)) != null && !arrayList.isEmpty()) {
                int min = Math.min(1, arrayList.size());
                for (int i = 0; i < min; i++) {
                    m((TLRPC.Document) arrayList.get(i));
                }
            }
        }
    }

    public final void m(TLRPC.Document document) {
        if (document != null) {
            HashMap hashMap = this.L;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(document.id))) {
                return;
            }
            HashMap hashMap2 = this.L;
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                this.L = hashMap2;
            }
            hashMap2.put(Long.valueOf(document.id), Boolean.TRUE);
            ov6.d0(this.b).n1(jq5.b(document), 2);
        }
    }

    public final boolean n(yc2 yc2Var, int i, boolean z, boolean z2) {
        if (yc2Var != null && this.G.size() <= 12) {
            a87 messageObject = yc2Var.getMessageObject();
            if (yc2Var.getEffect() != null || yc2Var.getPhotoImage().E()) {
                String V1 = messageObject.V1();
                if (V1 == null) {
                    V1 = messageObject.k.message;
                }
                if (yc2Var.getEffect() != null || V1 != null) {
                    float f = yc2Var.getPhotoImage().O0;
                    float f2 = yc2Var.getPhotoImage().N0;
                    if (yc2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
                        return d(p(V1), yc2Var.getMessageObject().e1(), yc2Var.getMessageObject().F0(), messageObject, i, z, z2, f2, f, yc2Var.getMessageObject().O3());
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, a87 a87Var) {
        ov1 ov1Var = this.a;
        if (ov1Var != null && !fg7.s1(this.b).M3() && ov1Var.getParentActivity() != null) {
            m8b m8bVar = new m8b(this.H.getContext(), null, 1, -1, a87Var.F0(), ov1Var.getResourceProvider());
            m8bVar.b.setText(tL_messages_stickerSet.set.title);
            m8bVar.c.setText(ve6.M0(2131746669, null));
            f31 f31Var = new f31(ov1Var.getResourceProvider(), ov1Var.getParentActivity(), true);
            m8bVar.setButton(f31Var);
            f31Var.b = new bi3(this, a87Var, (byte) 27);
            f31Var.e(ve6.M0(2131743207, null));
            h31 g = h31.g(ov1Var, m8bVar, 2750);
            g.b = a87Var.e1();
            g.j();
        }
    }

    public void g(cx3 cx3Var) {
    }

    public void h() {
    }

    public dx3(int i, FrameLayout frameLayout) {
        this.H = frameLayout;
        this.b = i;
    }
}
