package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.ThemeEditorView;
public final class ew1 implements nvb, ia7 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final gw1 G;
    public SparseIntArray e;
    public m14 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public Bitmap j;
    public Bitmap k;
    public Canvas m;
    public BitmapShader n;
    public BitmapShader o;
    public boolean p;
    public AnimatorSet r;
    public boolean s;
    public j87 t;
    public j87 u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final Matrix c = new Matrix();
    public SparseIntArray d = new SparseIntArray();
    public final Paint l = new Paint();
    public final Rect E = new Rect();
    public final Rect F = new Rect();
    public boolean q = svb.I.o();

    public ew1(gw1 gw1Var) {
        vwb vwbVar;
        this.G = gw1Var;
        if (q(false)) {
            vg2 e = vg2.e(gw1.P2(gw1Var));
            long j = gw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            vwb vwbVar2 = (vwb) longSparseArray.get(j);
            if (vwbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        vwbVar = new vwb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        vwbVar = new vwb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        vwbVar = new vwb(string, null);
                    }
                    vwbVar2 = vwbVar;
                    longSparseArray.put(j, vwbVar2);
                }
                vwbVar2 = null;
                longSparseArray.put(j, vwbVar2);
            }
            this.f = e.g(vwbVar2);
            TLRPC.WallPaper c = vg2.e(gw1.Q2(gw1Var)).c(gw1Var.l6);
            this.g = c;
            m14 m14Var = this.f;
            if (m14Var != null || c != null) {
                s(m14Var, c, false);
                ul.e3(new uc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            svb.t1(true, true);
            return;
        }
        ul.e3(new uc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return svb.x0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return svb.x0(null, i, false);
    }

    @Override
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.q;
        }
        return svb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h != null && (bitmap = this.j) != null && (bitmapShader = this.n) != null) {
            boolean z = this.p;
            Matrix matrix = this.c;
            if (z) {
                svb.r(this.k, this.o, matrix, i, i2, f, f2);
                return;
            } else {
                svb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
                return;
            }
        }
        svb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return svb.v3;
    }

    @Override
    public final Paint e(String str) {
        if (this.f == null && this.h == null && !this.s) {
            return null;
        }
        return (Paint) this.b.get(str);
    }

    @Override
    public final boolean f() {
        return this.G.T7();
    }

    @Override
    public final int g(int i) {
        return j(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (!hashMap.isEmpty()) {
            return (Drawable) hashMap.get(str);
        }
        return null;
    }

    @Override
    public final boolean h() {
        if (this.h == null && !this.s) {
            return svb.d1();
        }
        if (this.n != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int j(int i) {
        int indexOfKey;
        Integer z0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (z0 = svb.z0(i, this)) != null) {
            return z0.intValue();
        }
        if (this.f == null) {
            return svb.x0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = svb.gm.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return svb.x0(null, i, false);
    }

    @Override
    public final void k(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override
    public final int l(int i) {
        return a(i, false);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable;
        }
        return svb.s0();
    }

    public final void n() {
        Drawable j87Var;
        for (Map.Entry entry : svb.bm.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -2061232504:
                    if (str.equals("drawableMsgIn")) {
                        c = 0;
                        break;
                    }
                    break;
                case -2005320132:
                    if (str.equals("drawableMsgInMedia")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1656383241:
                    if (str.equals("drawableMsgInMediaSelected")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1451465639:
                    if (str.equals("drawableMsgOutMedia")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1084641786:
                    if (str.equals("drawableMsgOutSelected")) {
                        c = 4;
                        break;
                    }
                    break;
                case -8170988:
                    if (str.equals("drawableMsgOutMediaSelected")) {
                        c = 5;
                        break;
                    }
                    break;
                case 300508483:
                    if (str.equals("drawableMsgInSelected")) {
                        c = 6;
                        break;
                    }
                    break;
                case 526307915:
                    if (str.equals("drawableMsgOut")) {
                        c = 7;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    j87Var = new j87(0, false, false, this);
                    break;
                case 1:
                    j87Var = new j87(1, false, false, this);
                    break;
                case 2:
                    j87Var = new j87(1, false, true, this);
                    break;
                case 3:
                    j87Var = new j87(1, true, false, this);
                    break;
                case 4:
                    j87Var = new j87(0, true, true, this);
                    break;
                case 5:
                    j87Var = new j87(1, true, true, this);
                    break;
                case 6:
                    j87Var = new j87(0, false, true, this);
                    break;
                case 7:
                    j87Var = new j87(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        j87Var = constantState.newDrawable().mutate();
                    } else {
                        j87Var = null;
                    }
                    if (j87Var != null) {
                        int intValue = ((Integer) svb.cm.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            svb.C1(j(intValue), j87Var);
                            break;
                        }
                    }
                    break;
            }
            if (j87Var != null) {
                this.a.put((String) entry.getKey(), j87Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : svb.dm.entrySet()) {
            Paint paint2 = (Paint) entry.getValue();
            if (paint2 instanceof TextPaint) {
                paint = new TextPaint();
                paint.setTextSize(paint2.getTextSize());
                paint.setTypeface(paint2.getTypeface());
            } else {
                paint = new Paint();
            }
            if ((paint2.getFlags() & 1) != 0) {
                paint.setFlags(1);
            }
            int intValue = ((Integer) svb.em.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !"paintChatActionBackgroundDarken".equals(entry.getKey())) {
                paint.setColor(j(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(android.graphics.drawable.Drawable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.p(android.graphics.drawable.Drawable):void");
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        gw1 gw1Var = this.G;
        if (gw1Var.h == null) {
            if (z) {
                if (gw1Var.e == null && (user = gw1Var.f) != null && !user.bot) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void r(defpackage.m14 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.r(m14, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void s(m14 m14Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        em7 em7Var;
        int i;
        int indexOfKey;
        int i2;
        ArrayList arrayList;
        qvb qvbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        rvb rvbVar;
        boolean z2;
        Drawable drawable2;
        char c;
        rvb P0;
        rvb P02;
        m14 m14Var2 = m14Var;
        gw1 gw1Var = this.G;
        if (gw1Var.Ba != null) {
            return;
        }
        this.f = m14Var2;
        this.g = wallPaper;
        if (gw1Var.fragmentView != null) {
            drawable = gw1Var.m1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof em7) {
            em7Var = (em7) drawable;
        } else {
            em7Var = null;
        }
        if (em7Var != null) {
            i = em7Var.g;
        } else {
            i = 0;
        }
        if ((m14Var2 == null || m14Var2.a) && wallPaper == null && (indexOfKey = svb.jm.indexOfKey(svb.cd)) >= 0) {
            svb.jm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (m14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = svb.s0();
            if (s0 instanceof em7) {
                ((em7) s0).w(i);
            }
            this.h = null;
            if (svb.I.o() == this.q) {
                P02 = svb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (svb.P0(string) != null && !svb.P0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (svb.P0(string2) != null && svb.P0(string2).o()) {
                    str = string2;
                }
                if (this.q) {
                    P02 = svb.P0(str);
                } else {
                    P02 = svb.P0(str2);
                }
            }
            svb.t(P02, false, this.q);
            p(this.h);
            this.s = false;
            t();
            return;
        }
        this.s = false;
        if (a.b != null) {
            svb.J(a.b, false);
        }
        if (m14Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            int T2 = gw1.T2(this.G);
            boolean z3 = this.q;
            ArrayList arrayList2 = m14Var2.f;
            rvb i3 = m14Var2.i(z3 ? 1 : 0);
            if (i3 == null) {
                int i4 = ((l14) m14Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                l14 l14Var = (l14) ((qp5) m14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = l14Var.b(i4);
                TLRPC.TL_theme tL_theme = ((l14) m14Var2.f.get(z3 ? 1 : 0)).b;
                rvb rvbVar2 = new rvb(svb.P0(svb.q0(b)));
                arrayList = arrayList2;
                qvbVar = rvbVar2.c(l14Var.a(), b, tL_theme, T2, true);
                rvbVar2.u(qvbVar.a);
                i3 = rvbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i3.b0;
                if (sparseArray != null) {
                    qvbVar = (qvb) sparseArray.get(((l14) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    qvbVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i3.b != null) {
                sparseIntArray = svb.S0(new File(i3.b), null, strArr);
            } else {
                String str3 = i3.d;
                if (str3 != null) {
                    sparseIntArray = svb.S0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((l14) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (qvbVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                qvbVar.d(sparseIntArray, clone);
                vwb vwbVar = m14Var2.c;
                if (vwbVar != null && !TextUtils.isEmpty(vwbVar.b) && (rvbVar = qvbVar.b) != null && rvbVar.b == null && !rvbVar.o()) {
                    qvb.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = svb.gm;
            for (int i5 = i2; i5 < sparseIntArray2.size(); i5++) {
                int keyAt = sparseIntArray2.keyAt(i5);
                int valueAt = sparseIntArray2.valueAt(i5);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = svb.fm;
            for (int i6 = i2; i6 < iArr.length; i6++) {
                if (sparseIntArray.indexOfKey(i6) < 0) {
                    sparseIntArray.put(i6, iArr[i6]);
                }
            }
            this.d = sparseIntArray;
        }
        if (!TextUtils.isEmpty(vg2.h(this.g))) {
            this.h = jt8.e(this.h, gw1.U2(this.G), this.g, this.q);
        } else if (wallPaper != null) {
            this.h = z92.d(this.h, wallPaper, this.q);
        } else {
            if (m14Var2.a) {
                svb.I(m14.d(this.q), m14Var2.g(gw1.V2(this.G), this.q ? 1 : 0), ((l14) m14Var2.f.get(this.q ? 1 : 0)).g, i, i2);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int j = j(svb.Ee);
                int j2 = j(svb.Fe);
                int j3 = j(svb.Ge);
                int j4 = j(svb.He);
                em7 em7Var2 = new em7();
                em7Var2.u(m14Var2.j(this.q ? 1 : 0).settings.intensity, em7Var2.t);
                TLRPC.Document e = m14Var2.e();
                if (em7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    em7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    em7Var2.L.p0(em7Var2.M);
                    if (em7Var2.N) {
                        em7Var2.L.I();
                    }
                }
                em7Var2.L.d0(sr5.b(e), "80_80", null, null, null, 0);
                em7Var2.L.N(1);
                em7Var2.L.M(1);
                em7Var2.h();
                em7Var2.p(true, j, j2, j3, j4);
                em7Var2.w(i);
                int e2 = em7Var2.e();
                boolean z4 = this.q;
                l11 l11Var = new l11(this, em7Var2, (byte) 19);
                l14 l14Var2 = (l14) m14Var2.f.get(z4 ? 1 : 0);
                if (l14Var2 != null && l14Var2.c != null) {
                    long h = m14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = l14Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i7);
                            int i8 = i7 + 1;
                            int i9 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i9;
                                i7 = i8;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    sr5 b2 = sr5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new m12(l11Var, h, (byte) 4);
                    rr5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                m14Var2 = m14Var;
                m14Var2.n(this.q ? 1 : 0, new aw1(this, m14Var2, z2, em7Var2, e2));
                drawable2 = em7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (em7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new zv1(em7Var, (byte) 0));
                ofFloat.addListener(new cw1(em7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof em7) {
                em7 em7Var3 = (em7) drawable3;
                em7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new zv1(em7Var3, (byte) 1));
                ofFloat2.addListener(new dw1(em7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (m14Var2 == null && this.G.l6 >= 0) {
            if (svb.I.o() == this.q) {
                P0 = svb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (svb.P0(string3) != null && !svb.P0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (svb.P0(string4) != null && svb.P0(string4).o()) {
                    str = string4;
                }
                if (this.q) {
                    P0 = svb.P0(str);
                } else {
                    P0 = svb.P0(str2);
                }
            }
            c = 0;
            svb.t(P0, false, this.q);
        } else {
            c = 0;
        }
        int i10 = ul.q(this.h)[c];
        n();
        o();
        p(this.h);
        u(1.0f);
    }

    public final void t() {
        boolean z;
        gw1 gw1Var = this.G;
        if (gw1Var.Ba == null && this.f == null && this.g == null) {
            if (gw1Var.T7() && !fma.C0) {
                z = true;
            } else {
                z = false;
            }
            if (z || this.s) {
                this.s = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        svb.J(a.b, false);
                    }
                    n();
                    o();
                }
                p(svb.s0());
                u(1.0f);
            }
        }
    }

    public final void u(float f) {
        int i;
        int a;
        int i2;
        int a2;
        int i3;
        int a3;
        Bitmap bitmap;
        Bitmap bitmap2;
        int i4;
        if (!this.b.isEmpty()) {
            Paint e = e("paintChatActionBackground");
            Paint e2 = e("paintChatActionBackgroundSelected");
            Paint e3 = e("paintChatMessageBackgroundSelected");
            int i5 = this.B;
            boolean T7 = this.G.T7();
            int i6 = -1;
            if (this.C) {
                a = -1;
            } else {
                if (T7) {
                    i = svb.Fa;
                } else {
                    i = svb.Zc;
                }
                a = a(i, true);
            }
            if (this.C) {
                a2 = -1;
            } else {
                if (T7) {
                    i2 = svb.Fa;
                } else {
                    i2 = svb.ad;
                }
                a2 = a(i2, true);
            }
            if (this.C) {
                a3 = -1;
            } else {
                if (T7) {
                    i3 = svb.Ha;
                } else {
                    i3 = svb.ad;
                }
                a3 = a(i3, true);
            }
            if (!this.C) {
                if (T7) {
                    i4 = svb.Ga;
                } else {
                    i4 = svb.bd;
                }
                i6 = a(i4, true);
            }
            int i7 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i7 != 0) {
                i5 = qo2.f(f, this.z, i5);
                a = qo2.f(f, this.v, a);
                a2 = qo2.f(f, this.w, a2);
                a3 = qo2.f(f, this.x, a3);
                i6 = qo2.f(f, this.y, i6);
            }
            if (e != null && !this.C) {
                e.setColor(i5);
                e2.setColor(i5);
            }
            Paint e4 = e("paintChatActionText");
            if (e4 != null) {
                ((TextPaint) e4).linkColor = a2;
                e("paintChatActionText").setColor(a);
                e("paintChatBotButton").setColor(a3);
            }
            svb.C1(a, getDrawable("drawableMsgStickerCheck"));
            svb.C1(a, getDrawable("drawableMsgStickerClock"));
            svb.C1(a, getDrawable("drawableMsgStickerHalfCheck"));
            svb.C1(a, getDrawable("drawableMsgStickerPinned"));
            svb.C1(a, getDrawable("drawableMsgStickerReplies"));
            svb.C1(a, getDrawable("drawableMsgStickerViews"));
            svb.C1(i6, getDrawable("drawableBotInline"));
            svb.C1(i6, getDrawable("drawableBotLink"));
            svb.C1(i6, getDrawable("drawableBotLock"));
            svb.C1(i6, getDrawable("drawable_botInvite"));
            svb.C1(i6, getDrawable("drawableCommentSticker"));
            svb.C1(i6, getDrawable("drawableGoIcon"));
            svb.C1(i6, getDrawable("drawableReplyIcon"));
            svb.C1(i6, getDrawable("drawableShareIcon"));
            if (this.m != null && (bitmap = this.k) != null) {
                Rect rect = this.F;
                Rect rect2 = this.E;
                if (i7 != 0 && (bitmap2 = this.A) != null) {
                    this.p = false;
                    rect2.set(0, 0, bitmap2.getWidth(), this.A.getHeight());
                    rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                    this.m.drawBitmap(this.A, rect2, rect, (Paint) null);
                    Paint paint = this.l;
                    paint.setAlpha((int) (f * 255.0f));
                    rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
                    rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                    this.m.drawBitmap(this.k, rect2, rect, paint);
                    if (e != null) {
                        e.setShader(this.n);
                        e2.setShader(this.n);
                    }
                    if (e3 != null) {
                        e3.setShader(this.n);
                        return;
                    }
                    return;
                }
                this.p = true;
                rect2.set(0, 0, bitmap.getWidth(), this.k.getHeight());
                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
                if (e != null) {
                    e.setShader(this.o);
                    e2.setShader(this.o);
                }
                if (e3 != null) {
                    e3.setShader(this.o);
                }
            }
        }
    }

    @Override
    public final nvb i() {
        return this;
    }
}
