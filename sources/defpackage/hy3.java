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
public class hy3 implements zu7 {
    public static final HashSet M = new HashSet();
    public static final HashSet N;
    public ux3 E;
    public iw4 F;
    public final FrameLayout H;
    public final hs1 I;
    public final long J;
    public final long K;
    public HashMap L;
    public final kw1 a;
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

    public hy3(kw1 kw1Var, FrameLayout frameLayout, hs1 hs1Var, int i, long j, long j2) {
        this.a = kw1Var;
        this.H = frameLayout;
        this.I = hs1Var;
        this.b = i;
        this.J = j;
        this.K = j2;
    }

    public static boolean a(vd2 vd2Var, float f, int i) {
        float s = vd2Var.getPhotoImage().s() + vd2Var.getY();
        if (s > f && s < i) {
            return true;
        }
        return false;
    }

    public static int f() {
        float min;
        float f;
        if (bm.R1()) {
            min = bm.R0();
            f = 0.4f;
        } else {
            Point point = bm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / bm.p);
    }

    public static java.lang.String p(java.lang.String r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy3.p(java.lang.String):java.lang.String");
    }

    public final void b() {
        if (!this.d) {
            TLRPC.TL_messages_stickerSet q0 = dy6.d0(this.b).q0("EmojiAnimations");
            this.c = q0;
            if (q0 == null) {
                q0 = dy6.d0(this.b).o0("EmojiAnimations");
                this.c = q0;
            }
            if (q0 == null) {
                dy6.d0(this.b).e1("EmojiAnimations", false, true);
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
                ((gy3) arrayList.get(i)).r.K();
                if (((gy3) arrayList.get(i)).j != null) {
                    ((gy3) arrayList.get(i)).j.d(this.H);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, pa7 pa7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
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
        ux3 ux3Var;
        int intValue3;
        String str3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3 = i2;
        if (pa7Var != null && pa7Var.W3()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (pa7Var != null && pa7Var.N0() != null) {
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
                        if (((gy3) arrayList2.get(i4)).p == i) {
                            i5++;
                            if (!z5 && (((gy3) arrayList2.get(i4)).r.y() == null || ((gy3) arrayList2.get(i4)).r.y().u())) {
                                return false;
                            }
                        }
                        if (((gy3) arrayList2.get(i4)).q != null && document != null && ((gy3) arrayList2.get(i4)).q.id == document.id) {
                            i6++;
                        }
                        i4++;
                    } else if (z && z4 && i5 > 0) {
                        e41 e41Var = e41.x;
                        if (e41Var != null && e41Var.b == pa7Var.f1()) {
                            return false;
                        }
                        TLRPC.InputStickerSet k1 = pa7.k1(pa7Var.k);
                        if (k1.short_name != null) {
                            tL_messages_stickerSet = dy6.d0(this.b).q0(k1.short_name);
                        } else {
                            tL_messages_stickerSet = null;
                        }
                        if (tL_messages_stickerSet == null) {
                            tL_messages_stickerSet = dy6.d0(this.b).p0(k1.id);
                        }
                        if (tL_messages_stickerSet == null) {
                            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                            tL_messages_getStickerSet.stickerset = k1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tL_messages_getStickerSet, new km(this, pa7Var, (byte) 29));
                            return false;
                        }
                        o(tL_messages_stickerSet, pa7Var);
                        return false;
                    } else if (i5 >= 4) {
                        return false;
                    } else {
                        Random random2 = this.h;
                        if (z5) {
                            TLRPC.TL_availableEffect N0 = pa7Var.N0();
                            TLRPC.messages_AvailableEffects E0 = xi7.s1(this.b).E0();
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
                                G1 = pa7.G1(document2);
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
                                document2 = pa7Var.F0();
                                G1 = pa7.G1(pa7Var.F0());
                            } else {
                                if (pa7Var != null && pa7Var.G2()) {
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
                                G1 = null;
                            }
                        }
                        if (document2 == null && G1 == null) {
                            return false;
                        }
                        gy3 gy3Var = new gy3();
                        gy3Var.h = z4;
                        gy3Var.i = z5;
                        if (!z5) {
                            gy3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            gy3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        gy3Var.p = i;
                        gy3Var.q = document2;
                        gy3Var.m = z3;
                        ImageReceiver imageReceiver = gy3Var.r;
                        imageReceiver.u0 = true;
                        imageReceiver.t0 = z;
                        if (bna.o() > 1) {
                            boolean z7 = o21.a;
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
                            ws5 b = ws5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(i10);
                            sb.append("_");
                            imageReceiver.w1 = op9.l(sb, gy3Var.p, "_");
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
                            gy3Var.r.d0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.h1 = new fy3(this, gy3Var, z, pa7Var);
                            if (imageReceiver.y() != null) {
                                imageReceiver.y().J(0, false, true);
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
                                imageReceiver.w1 = op9.l(sb3, gy3Var.p, "_");
                            }
                            gy3Var.q = document2;
                            ws5 d = ws5.d(G1, document2);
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
                            gy3Var.r.d0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.m0(Integer.MAX_VALUE);
                        imageReceiver.M(0);
                        if (imageReceiver.y() != null) {
                            if (gy3Var.h) {
                                imageReceiver.y().J(0, false, true);
                            }
                            imageReceiver.y().start();
                        }
                        arrayList2.add(gy3Var);
                        imageReceiver.I();
                        FrameLayout frameLayout = this.H;
                        imageReceiver.p0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && njc.h(this.b).n != this.J) {
                            int i11 = this.r;
                            if (i11 != 0 && i11 != i && (ux3Var = this.E) != null) {
                                bm.r(ux3Var);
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
                            ux3 ux3Var2 = this.E;
                            if (ux3Var2 != null) {
                                bm.r(ux3Var2);
                                this.E = null;
                            }
                            ux3 ux3Var3 = new ux3(this, (byte) 1);
                            this.E = ux3Var3;
                            bm.g3(ux3Var3, 500L);
                        }
                        if (z2) {
                            xi7.s1(this.b).Q4(11, 0, this.J, this.K, str);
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
        if (i == dv7.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = dv7.Y4;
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
                                bm.g3(new ey3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } else if (i == 2 && (D1 = xi7.s1(this.b).D1(j, this.K)) != null && D1.intValue() == 5) {
            iw4 iw4Var = this.F;
            if (iw4Var != null) {
                bm.r(iw4Var);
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
        pa7 pa7Var;
        float f4;
        if (!this.G.isEmpty()) {
            int i = 0;
            while (true) {
                int size = this.G.size();
                arrayList = this.G;
                if (i >= size) {
                    break;
                }
                gy3 gy3Var = (gy3) arrayList.get(i);
                if (this.a != null) {
                    gy3Var.c = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 < this.I.getChildCount()) {
                            View childAt = this.I.getChildAt(i2);
                            if (childAt instanceof vd2) {
                                vd2 vd2Var = (vd2) childAt;
                                pa7Var = vd2Var.getMessageObject();
                                imageReceiver = vd2Var.getPhotoImage();
                            } else if (childAt instanceof pm1) {
                                pm1 pm1Var = (pm1) childAt;
                                pa7Var = pm1Var.getMessageObject();
                                imageReceiver = pm1Var.getPhotoImage();
                            } else {
                                imageReceiver = null;
                                pa7Var = null;
                            }
                            if (pa7Var != null && pa7Var.f1() == gy3Var.p) {
                                gy3Var.c = true;
                                float x = childAt.getX() + this.I.getX();
                                float y = childAt.getY() + this.I.getY();
                                f3 = childAt.getY();
                                f = 3.0f;
                                float f5 = imageReceiver.N0;
                                gy3Var.d = f5;
                                f2 = 2.0f;
                                gy3Var.e = imageReceiver.O0;
                                if (gy3Var.i && (childAt instanceof vd2)) {
                                    vd2 vd2Var2 = (vd2) childAt;
                                    float f6 = (f() * bm.p) / 1.3f;
                                    float f7 = f6 / 3.0f;
                                    gy3Var.d = f7;
                                    gy3Var.e = f7;
                                    float f8 = f6 / 2.0f;
                                    gy3Var.a = Utilities.i((vd2Var2.getTimeX() + x) - f8, bm.q.x - f6, 0.0f);
                                    gy3Var.b = (vd2Var2.getTimeY() + y) - f8;
                                } else {
                                    boolean z5 = gy3Var.h;
                                    float f9 = x + imageReceiver.L0;
                                    if (z5) {
                                        gy3Var.a = f9;
                                        gy3Var.b = y + imageReceiver.M0;
                                    } else {
                                        float f10 = y + imageReceiver.M0;
                                        if (gy3Var.m) {
                                            f4 = ((-f5) * 2.0f) + bm.M(24.0f) + f9;
                                        } else {
                                            f4 = (-bm.M(24.0f)) + f9;
                                        }
                                        gy3Var.a = f4;
                                        gy3Var.b = f10 - imageReceiver.N0;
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
                    if (!gy3Var.c || gy3Var.e + f3 < this.a.R9 || f3 > this.I.getMeasuredHeight() - this.a.ab) {
                        gy3Var.n = true;
                    }
                    if (gy3Var.h) {
                        float f11 = gy3Var.e / f2;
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
                            gy3Var.n = true;
                        }
                    }
                    if (gy3Var.n) {
                        float f12 = gy3Var.o;
                        if (f12 != 1.0f) {
                            float i3 = Utilities.i(f12 + 0.10666667f, 1.0f, 0.0f);
                            gy3Var.o = i3;
                            gy3Var.r.setAlpha(1.0f - i3);
                            this.a.m1.invalidate();
                        }
                    }
                } else {
                    f = 3.0f;
                    f2 = 2.0f;
                    g(gy3Var);
                }
                if (!gy3Var.l && gy3Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (gy3Var.h && !gy3Var.i) {
                        float f13 = gy3Var.e;
                        float f14 = 1.49926f * f13;
                        float f15 = 0.0546875f * f14;
                        float f16 = (((f13 / f2) + gy3Var.b) - (f14 / f2)) - (0.00279f * f14);
                        boolean z6 = gy3Var.m;
                        ImageReceiver imageReceiver2 = gy3Var.r;
                        float f17 = gy3Var.a;
                        if (!z6) {
                            imageReceiver2.i0(f17 - f15, f16, f14, f14);
                        } else {
                            imageReceiver2.i0(((f17 + gy3Var.d) - f14) + f15, f16, f14, f14);
                        }
                        if (!gy3Var.m) {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, gy3Var.r.r(), gy3Var.r.s());
                            gy3Var.r.h(canvas, null);
                            canvas.restore();
                        } else {
                            gy3Var.r.h(canvas, null);
                        }
                    } else {
                        sm smVar = gy3Var.j;
                        if (smVar != null) {
                            float f18 = gy3Var.a + gy3Var.f;
                            float f19 = gy3Var.b + gy3Var.g;
                            float f20 = gy3Var.d * f;
                            smVar.e((int) f18, (int) f19, (int) (f18 + f20), (int) (f19 + f20));
                            gy3Var.j.b(canvas);
                        } else {
                            ImageReceiver imageReceiver3 = gy3Var.r;
                            float f21 = gy3Var.a + gy3Var.f;
                            float f22 = gy3Var.b + gy3Var.g;
                            float f23 = gy3Var.d * f;
                            imageReceiver3.i0(f21, f22, f23, f23);
                            if (!gy3Var.m) {
                                canvas.save();
                                canvas.scale(-1.0f, 1.0f, gy3Var.r.r(), gy3Var.r.s());
                                gy3Var.r.h(canvas, null);
                                canvas.restore();
                            } else {
                                gy3Var.r.h(canvas, null);
                            }
                        }
                    }
                }
                sm smVar2 = gy3Var.j;
                if (smVar2 != null) {
                    z2 = smVar2.c();
                } else if (gy3Var.l && gy3Var.r.y() != null && gy3Var.r.y().b0 >= gy3Var.r.y().e[0] - 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (gy3Var.o != 1.0f && !z2 && !z) {
                    if (gy3Var.r.y() != null && gy3Var.r.y().l0) {
                        gy3Var.l = true;
                    } else if (gy3Var.r.y() != null && !gy3Var.r.y().l0) {
                        gy3Var.r.y().J(0, true, false);
                        gy3Var.r.y().start();
                    }
                } else {
                    gy3 gy3Var2 = (gy3) this.G.remove(i);
                    if (gy3Var.h && gy3Var.r.y() != null) {
                        gy3Var2.r.y().J(0, true, true);
                    }
                    gy3Var2.r.K();
                    sm smVar3 = gy3Var2.j;
                    if (smVar3 != null) {
                        smVar3.d(this.H);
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
        dv7.f(this.b).b(this, dv7.A0);
        dv7.f(this.b).b(this, dv7.Y4);
        dv7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((gy3) arrayList.get(i)).r.I();
                if (((gy3) arrayList.get(i)).j != null) {
                    ((gy3) arrayList.get(i)).j.f(this.H);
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
        dv7.f(this.b).n(this, dv7.A0);
        dv7.f(this.b).n(this, dv7.Y4);
        dv7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((gy3) arrayList.get(i)).r.K();
                if (((gy3) arrayList.get(i)).j != null) {
                    ((gy3) arrayList.get(i)).j.d(this.H);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final void k(vd2 vd2Var, kw1 kw1Var, boolean z) {
        TLRPC.Document V;
        if (!kw1Var.z() && vd2Var.getMessageObject() != null && vd2Var.getMessageObject().f1() >= 0) {
            if (vd2Var.getMessageObject().W3() || kw1Var.f != null) {
                boolean n = n(vd2Var, -1, z, false);
                if (z && n) {
                    String W1 = vd2Var.getMessageObject().W1();
                    if (!wz3.a(W1) && !"🍑".equals(W1) && !"⚰".equals(W1) && !vd2Var.getMessageObject().W3() && !vd2Var.getMessageObject().G2()) {
                        try {
                            vd2Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (!vd2Var.getMessageObject().W3() && vd2Var.getEffect() == null && (z || vd2Var.getMessageObject().o == null)) {
                    Integer D1 = xi7.s1(this.b).D1(this.J, this.K);
                    if ((D1 == null || D1.intValue() != 5) && this.F == null && n) {
                        e41 e41Var = e41.x;
                        if ((e41Var == null || !e41Var.m) && bna.Y0 > 0 && njc.h(this.b).e() != kw1Var.f.id) {
                            bna.Y0--;
                            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", bna.Y0).apply();
                            if (vd2Var.getMessageObject().G2()) {
                                V = vd2Var.getMessageObject().F0();
                            } else {
                                V = dy6.d0(this.b).V(vd2Var.getMessageObject().W1());
                            }
                            xbb xbbVar = new xbb(kw1Var.getParentActivity(), null, 1, -1, V, kw1Var.getResourceProvider());
                            xbbVar.c.setVisibility(8);
                            xbbVar.b.setText(dy3.m(bm.V2(kh6.a0("EmojiInteractionTapHint", null, 2131751135, kw1Var.f.first_name)), xbbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                            xbbVar.b.setTypeface(null);
                            xbbVar.b.setMaxLines(3);
                            xbbVar.b.setSingleLine(false);
                            iw4 iw4Var = new iw4(this, e41.g(kw1Var, xbbVar, 2750), false, (byte) 7);
                            this.F = iw4Var;
                            bm.g3(iw4Var, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                vd2Var.getMessageObject().R = false;
                vd2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                kw1Var.getMessagesStorage().a2(this.J, vd2Var.getMessageObject().k);
            }
        }
    }

    public final void l(vd2 vd2Var) {
        ArrayList arrayList;
        pa7 messageObject = vd2Var.getMessageObject();
        if (!messageObject.W3()) {
            String W1 = messageObject.W1();
            if (W1 == null) {
                W1 = messageObject.k.message;
            }
            String p = p(W1);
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
            dy6.d0(this.b).n1(ws5.b(document), 2);
        }
    }

    public final boolean n(vd2 vd2Var, int i, boolean z, boolean z2) {
        if (vd2Var != null && this.G.size() <= 12) {
            pa7 messageObject = vd2Var.getMessageObject();
            if (vd2Var.getEffect() != null || vd2Var.getPhotoImage().E()) {
                String W1 = messageObject.W1();
                if (W1 == null) {
                    W1 = messageObject.k.message;
                }
                if (vd2Var.getEffect() != null || W1 != null) {
                    float f = vd2Var.getPhotoImage().O0;
                    float f2 = vd2Var.getPhotoImage().N0;
                    if (vd2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
                        return d(p(W1), vd2Var.getMessageObject().f1(), vd2Var.getMessageObject().F0(), messageObject, i, z, z2, f2, f, vd2Var.getMessageObject().P3());
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, pa7 pa7Var) {
        kw1 kw1Var = this.a;
        if (kw1Var != null && !xi7.s1(this.b).N3() && kw1Var.getParentActivity() != null) {
            xbb xbbVar = new xbb(this.H.getContext(), null, 1, -1, pa7Var.F0(), kw1Var.getResourceProvider());
            xbbVar.b.setText(tL_messages_stickerSet.set.title);
            xbbVar.c.setText(kh6.M0(2131746616, null));
            c41 c41Var = new c41(kw1Var.getResourceProvider(), kw1Var.getParentActivity(), true);
            xbbVar.setButton(c41Var);
            c41Var.b = new gg3(this, pa7Var, (byte) 28);
            c41Var.e(kh6.M0(2131743148, null));
            e41 g = e41.g(kw1Var, xbbVar, 2750);
            g.b = pa7Var.f1();
            g.j();
        }
    }

    public void g(gy3 gy3Var) {
    }

    public void h() {
    }

    public hy3(int i, FrameLayout frameLayout) {
        this.H = frameLayout;
        this.b = i;
    }
}
