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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
public final class fw1 implements ewb, ab7 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final hw1 G;
    public SparseIntArray e;
    public p14 f;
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
    public b97 t;
    public b97 u;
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
    public boolean q = jwb.I.o();

    public fw1(hw1 hw1Var) {
        mxb mxbVar;
        this.G = hw1Var;
        if (q(false)) {
            yg2 e = yg2.e(((e) hw1Var).currentAccount);
            long j = hw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            mxb mxbVar2 = (mxb) longSparseArray.get(j);
            if (mxbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        mxbVar = new mxb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        mxbVar = new mxb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        mxbVar = new mxb(string, null);
                    }
                    mxbVar2 = mxbVar;
                    longSparseArray.put(j, mxbVar2);
                }
                mxbVar2 = null;
                longSparseArray.put(j, mxbVar2);
            }
            this.f = e.g(mxbVar2);
            TLRPC.WallPaper c = yg2.e(((e) hw1Var).currentAccount).c(hw1Var.l6);
            this.g = c;
            p14 p14Var = this.f;
            if (p14Var != null || c != null) {
                s(p14Var, c, false);
                am.f3(new uc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            jwb.t1(true, true);
            return;
        }
        am.f3(new uc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return jwb.x0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return jwb.x0(null, i, false);
    }

    @Override
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.q;
        }
        return jwb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h != null && (bitmap = this.j) != null && (bitmapShader = this.n) != null) {
            boolean z = this.p;
            Matrix matrix = this.c;
            if (z) {
                jwb.r(this.k, this.o, matrix, i, i2, f, f2);
                return;
            } else {
                jwb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
                return;
            }
        }
        jwb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return jwb.v3;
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
        return this.G.U7();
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
            return jwb.d1();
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
        if (this.s && (z0 = jwb.z0(i, this)) != null) {
            return z0.intValue();
        }
        if (this.f == null) {
            return jwb.x0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = jwb.gm.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return jwb.x0(null, i, false);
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
        return jwb.s0();
    }

    public final void n() {
        Drawable b97Var;
        for (Map.Entry entry : jwb.bm.entrySet()) {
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
                    b97Var = new b97(0, false, false, this);
                    break;
                case 1:
                    b97Var = new b97(1, false, false, this);
                    break;
                case 2:
                    b97Var = new b97(1, false, true, this);
                    break;
                case 3:
                    b97Var = new b97(1, true, false, this);
                    break;
                case 4:
                    b97Var = new b97(0, true, true, this);
                    break;
                case 5:
                    b97Var = new b97(1, true, true, this);
                    break;
                case 6:
                    b97Var = new b97(0, false, true, this);
                    break;
                case 7:
                    b97Var = new b97(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        b97Var = constantState.newDrawable().mutate();
                    } else {
                        b97Var = null;
                    }
                    if (b97Var != null) {
                        int intValue = ((Integer) jwb.cm.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            jwb.C1(j(intValue), b97Var);
                            break;
                        }
                    }
                    break;
            }
            if (b97Var != null) {
                this.a.put((String) entry.getKey(), b97Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : jwb.dm.entrySet()) {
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
            int intValue = ((Integer) jwb.em.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !"paintChatActionBackgroundDarken".equals(entry.getKey())) {
                paint.setColor(j(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(android.graphics.drawable.Drawable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw1.p(android.graphics.drawable.Drawable):void");
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        hw1 hw1Var = this.G;
        if (hw1Var.h == null) {
            if (z) {
                if (hw1Var.e == null && (user = hw1Var.f) != null && !user.bot) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void r(defpackage.p14 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw1.r(p14, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void s(p14 p14Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        xm7 xm7Var;
        int i;
        int indexOfKey;
        int i2;
        ArrayList arrayList;
        hwb hwbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        iwb iwbVar;
        boolean z2;
        Drawable drawable2;
        char c;
        iwb P0;
        iwb P02;
        p14 p14Var2 = p14Var;
        hw1 hw1Var = this.G;
        if (hw1Var.Fa != null) {
            return;
        }
        this.f = p14Var2;
        this.g = wallPaper;
        if (hw1Var.fragmentView != null) {
            drawable = hw1Var.m1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof xm7) {
            xm7Var = (xm7) drawable;
        } else {
            xm7Var = null;
        }
        if (xm7Var != null) {
            i = xm7Var.g;
        } else {
            i = 0;
        }
        if ((p14Var2 == null || p14Var2.a) && wallPaper == null && (indexOfKey = jwb.jm.indexOfKey(jwb.cd)) >= 0) {
            jwb.jm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (p14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = jwb.s0();
            if (s0 instanceof xm7) {
                ((xm7) s0).w(i);
            }
            this.h = null;
            if (jwb.I.o() == this.q) {
                P02 = jwb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (jwb.P0(string) != null && !jwb.P0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (jwb.P0(string2) != null && jwb.P0(string2).o()) {
                    str = string2;
                }
                if (this.q) {
                    P02 = jwb.P0(str);
                } else {
                    P02 = jwb.P0(str2);
                }
            }
            jwb.t(P02, false, this.q);
            p(this.h);
            this.s = false;
            t();
            return;
        }
        this.s = false;
        if (a.b != null) {
            jwb.J(a.b, false);
        }
        if (p14Var2 != null) {
            int i3 = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = p14Var2.f;
            iwb i4 = p14Var2.i(z3 ? 1 : 0);
            if (i4 == null) {
                int i5 = ((o14) p14Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                o14 o14Var = (o14) ((tq5) p14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = o14Var.b(i5);
                TLRPC.TL_theme tL_theme = ((o14) p14Var2.f.get(z3 ? 1 : 0)).b;
                iwb iwbVar2 = new iwb(jwb.P0(jwb.q0(b)));
                arrayList = arrayList2;
                hwbVar = iwbVar2.c(o14Var.a(), b, tL_theme, i3, true);
                iwbVar2.u(hwbVar.a);
                i4 = iwbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i4.b0;
                if (sparseArray != null) {
                    hwbVar = (hwb) sparseArray.get(((o14) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    hwbVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i4.b != null) {
                sparseIntArray = jwb.S0(new File(i4.b), null, strArr);
            } else {
                String str3 = i4.d;
                if (str3 != null) {
                    sparseIntArray = jwb.S0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((o14) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (hwbVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                hwbVar.d(sparseIntArray, clone);
                mxb mxbVar = p14Var2.c;
                if (mxbVar != null && !TextUtils.isEmpty(mxbVar.b) && (iwbVar = hwbVar.b) != null && iwbVar.b == null && !iwbVar.o()) {
                    hwb.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = jwb.gm;
            for (int i6 = i2; i6 < sparseIntArray2.size(); i6++) {
                int keyAt = sparseIntArray2.keyAt(i6);
                int valueAt = sparseIntArray2.valueAt(i6);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = jwb.fm;
            for (int i7 = i2; i7 < iArr.length; i7++) {
                if (sparseIntArray.indexOfKey(i7) < 0) {
                    sparseIntArray.put(i7, iArr[i7]);
                }
            }
            this.d = sparseIntArray;
        } else {
            this.d = new SparseIntArray();
            i2 = 0;
        }
        if (!TextUtils.isEmpty(yg2.h(this.g))) {
            this.h = gu8.e(this.h, ((e) this.G).currentAccount, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = ba2.d(this.h, wallPaper, this.q);
        } else {
            if (p14Var2.a) {
                jwb.I(p14.d(this.q), p14Var2.g(((e) this.G).currentAccount, this.q ? 1 : 0), ((o14) p14Var2.f.get(this.q ? 1 : 0)).g, i, i2);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int j = j(jwb.Ee);
                int j2 = j(jwb.Fe);
                int j3 = j(jwb.Ge);
                int j4 = j(jwb.He);
                xm7 xm7Var2 = new xm7();
                xm7Var2.u(p14Var2.j(this.q ? 1 : 0).settings.intensity, xm7Var2.t);
                TLRPC.Document e = p14Var2.e();
                if (xm7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    xm7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    xm7Var2.L.p0(xm7Var2.M);
                    if (xm7Var2.N) {
                        xm7Var2.L.I();
                    }
                }
                xm7Var2.L.d0(vs5.b(e), "80_80", null, null, null, 0);
                xm7Var2.L.N(1);
                xm7Var2.L.M(1);
                xm7Var2.h();
                xm7Var2.p(true, j, j2, j3, j4);
                xm7Var2.w(i);
                int e2 = xm7Var2.e();
                boolean z4 = this.q;
                q11 q11Var = new q11(this, xm7Var2, (byte) 19);
                o14 o14Var2 = (o14) p14Var2.f.get(z4 ? 1 : 0);
                if (o14Var2 != null && o14Var2.c != null) {
                    long h = p14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = o14Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i8);
                            int i9 = i8 + 1;
                            int i10 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i10;
                                i8 = i9;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    vs5 b2 = vs5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new m12(q11Var, h, (byte) 4);
                    us5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                p14Var2 = p14Var;
                p14Var2.n(this.q ? 1 : 0, new bw1(this, p14Var2, z2, xm7Var2, e2));
                drawable2 = xm7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (xm7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new aw1(xm7Var, (byte) 0));
                ofFloat.addListener(new dw1(xm7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof xm7) {
                xm7 xm7Var3 = (xm7) drawable3;
                xm7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new aw1(xm7Var3, (byte) 1));
                ofFloat2.addListener(new ew1(xm7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (p14Var2 == null && this.G.l6 >= 0) {
            if (jwb.I.o() == this.q) {
                P0 = jwb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (jwb.P0(string3) != null && !jwb.P0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (jwb.P0(string4) != null && jwb.P0(string4).o()) {
                    str = string4;
                }
                if (this.q) {
                    P0 = jwb.P0(str);
                } else {
                    P0 = jwb.P0(str2);
                }
            }
            c = 0;
            jwb.t(P0, false, this.q);
        } else {
            c = 0;
        }
        int i11 = am.q(this.h)[c];
        n();
        o();
        p(this.h);
        u(1.0f);
    }

    public final void t() {
        boolean z;
        hw1 hw1Var = this.G;
        if (hw1Var.Fa == null && this.f == null && this.g == null) {
            if (hw1Var.U7() && !uma.C0) {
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
                        jwb.J(a.b, false);
                    }
                    n();
                    o();
                }
                p(jwb.s0());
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
            boolean U7 = this.G.U7();
            int i6 = -1;
            if (this.C) {
                a = -1;
            } else {
                if (U7) {
                    i = jwb.Fa;
                } else {
                    i = jwb.Zc;
                }
                a = a(i, true);
            }
            if (this.C) {
                a2 = -1;
            } else {
                if (U7) {
                    i2 = jwb.Fa;
                } else {
                    i2 = jwb.ad;
                }
                a2 = a(i2, true);
            }
            if (this.C) {
                a3 = -1;
            } else {
                if (U7) {
                    i3 = jwb.Ha;
                } else {
                    i3 = jwb.ad;
                }
                a3 = a(i3, true);
            }
            if (!this.C) {
                if (U7) {
                    i4 = jwb.Ga;
                } else {
                    i4 = jwb.bd;
                }
                i6 = a(i4, true);
            }
            int i7 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i7 != 0) {
                i5 = vo2.f(f, this.z, i5);
                a = vo2.f(f, this.v, a);
                a2 = vo2.f(f, this.w, a2);
                a3 = vo2.f(f, this.x, a3);
                i6 = vo2.f(f, this.y, i6);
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
            jwb.C1(a, getDrawable("drawableMsgStickerCheck"));
            jwb.C1(a, getDrawable("drawableMsgStickerClock"));
            jwb.C1(a, getDrawable("drawableMsgStickerHalfCheck"));
            jwb.C1(a, getDrawable("drawableMsgStickerPinned"));
            jwb.C1(a, getDrawable("drawableMsgStickerReplies"));
            jwb.C1(a, getDrawable("drawableMsgStickerViews"));
            jwb.C1(i6, getDrawable("drawableBotInline"));
            jwb.C1(i6, getDrawable("drawableBotLink"));
            jwb.C1(i6, getDrawable("drawableBotLock"));
            jwb.C1(i6, getDrawable("drawable_botInvite"));
            jwb.C1(i6, getDrawable("drawableCommentSticker"));
            jwb.C1(i6, getDrawable("drawableGoIcon"));
            jwb.C1(i6, getDrawable("drawableReplyIcon"));
            jwb.C1(i6, getDrawable("drawableShareIcon"));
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
    public final ewb i() {
        return this;
    }
}
