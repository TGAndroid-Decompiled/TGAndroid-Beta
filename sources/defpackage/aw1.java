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
public final class aw1 implements stb, s97 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final cw1 G;
    public SparseIntArray e;
    public i14 f;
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
    public t77 t;
    public t77 u;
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
    public boolean q = wtb.I.o();

    public aw1(cw1 cw1Var) {
        zub zubVar;
        this.G = cw1Var;
        if (p(false)) {
            rg2 e = rg2.e(cw1.P2(cw1Var));
            long j = cw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            zub zubVar2 = (zub) longSparseArray.get(j);
            if (zubVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        zubVar = new zub(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        zubVar = new zub(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        zubVar = new zub(string, null);
                    }
                    zubVar2 = zubVar;
                    longSparseArray.put(j, zubVar2);
                }
                zubVar2 = null;
                longSparseArray.put(j, zubVar2);
            }
            this.f = e.g(zubVar2);
            TLRPC.WallPaper c = rg2.e(cw1.Q2(cw1Var)).c(cw1Var.l6);
            this.g = c;
            i14 i14Var = this.f;
            if (i14Var != null || c != null) {
                r(i14Var, c, false);
                pl.e3(new sc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            wtb.r1(true, true);
            return;
        }
        pl.e3(new sc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return wtb.w0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return wtb.w0(null, i, false);
    }

    @Override
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.q;
        }
        return wtb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h != null && (bitmap = this.j) != null && (bitmapShader = this.n) != null) {
            boolean z = this.p;
            Matrix matrix = this.c;
            if (z) {
                wtb.r(this.k, this.o, matrix, i, i2, f, f2);
                return;
            } else {
                wtb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
                return;
            }
        }
        wtb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return wtb.v3;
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
        return i(i);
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
            return wtb.b1();
        }
        if (this.n != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int i(int i) {
        int indexOfKey;
        Integer y0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (y0 = wtb.y0(i, this)) != null) {
            return y0.intValue();
        }
        if (this.f == null) {
            return wtb.w0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = wtb.im.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return wtb.w0(null, i, false);
    }

    @Override
    public final void j(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override
    public final int k(int i) {
        return a(i, false);
    }

    public final Drawable l() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable;
        }
        return wtb.s0();
    }

    public final void m() {
        Drawable t77Var;
        for (Map.Entry entry : wtb.dm.entrySet()) {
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
                    t77Var = new t77(0, false, false, this);
                    break;
                case 1:
                    t77Var = new t77(1, false, false, this);
                    break;
                case 2:
                    t77Var = new t77(1, false, true, this);
                    break;
                case 3:
                    t77Var = new t77(1, true, false, this);
                    break;
                case 4:
                    t77Var = new t77(0, true, true, this);
                    break;
                case 5:
                    t77Var = new t77(1, true, true, this);
                    break;
                case 6:
                    t77Var = new t77(0, false, true, this);
                    break;
                case 7:
                    t77Var = new t77(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        t77Var = constantState.newDrawable().mutate();
                    } else {
                        t77Var = null;
                    }
                    if (t77Var != null) {
                        int intValue = ((Integer) wtb.em.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            wtb.A1(i(intValue), t77Var);
                            break;
                        }
                    }
                    break;
            }
            if (t77Var != null) {
                this.a.put((String) entry.getKey(), t77Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : wtb.fm.entrySet()) {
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
            int intValue = ((Integer) wtb.gm.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !"paintChatActionBackgroundDarken".equals(entry.getKey())) {
                paint.setColor(i(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void o(android.graphics.drawable.Drawable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw1.o(android.graphics.drawable.Drawable):void");
    }

    public final boolean p(boolean z) {
        TLRPC.User user;
        cw1 cw1Var = this.G;
        if (cw1Var.h == null) {
            if (z) {
                if (cw1Var.e == null && (user = cw1Var.f) != null && !user.bot) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void q(defpackage.i14 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw1.q(i14, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void r(i14 i14Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        nl7 nl7Var;
        int i;
        int indexOfKey;
        int i2;
        ArrayList arrayList;
        utb utbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        vtb vtbVar;
        boolean z2;
        Drawable drawable2;
        char c;
        vtb O0;
        vtb O02;
        i14 i14Var2 = i14Var;
        cw1 cw1Var = this.G;
        if (cw1Var.Ba != null) {
            return;
        }
        this.f = i14Var2;
        this.g = wallPaper;
        if (cw1Var.fragmentView != null) {
            drawable = cw1Var.m1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof nl7) {
            nl7Var = (nl7) drawable;
        } else {
            nl7Var = null;
        }
        if (nl7Var != null) {
            i = nl7Var.g;
        } else {
            i = 0;
        }
        if ((i14Var2 == null || i14Var2.a) && wallPaper == null && (indexOfKey = wtb.lm.indexOfKey(wtb.cd)) >= 0) {
            wtb.lm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (i14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = wtb.s0();
            if (s0 instanceof nl7) {
                ((nl7) s0).w(i);
            }
            this.h = null;
            if (wtb.I.o() == this.q) {
                O02 = wtb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (wtb.O0(string) != null && !wtb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (wtb.O0(string2) != null && wtb.O0(string2).o()) {
                    str = string2;
                }
                if (this.q) {
                    O02 = wtb.O0(str);
                } else {
                    O02 = wtb.O0(str2);
                }
            }
            wtb.t(O02, false, this.q);
            o(this.h);
            this.s = false;
            s();
            return;
        }
        this.s = false;
        if (a.b != null) {
            wtb.J(a.b, false);
        }
        if (i14Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            int T2 = cw1.T2(this.G);
            boolean z3 = this.q;
            ArrayList arrayList2 = i14Var2.f;
            vtb i3 = i14Var2.i(z3 ? 1 : 0);
            if (i3 == null) {
                int i4 = ((h14) i14Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                h14 h14Var = (h14) ((dp5) i14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = h14Var.b(i4);
                TLRPC.TL_theme tL_theme = ((h14) i14Var2.f.get(z3 ? 1 : 0)).b;
                vtb vtbVar2 = new vtb(wtb.O0(wtb.q0(b)));
                arrayList = arrayList2;
                utbVar = vtbVar2.c(h14Var.a(), b, tL_theme, T2, true);
                vtbVar2.u(utbVar.a);
                i3 = vtbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i3.b0;
                if (sparseArray != null) {
                    utbVar = (utb) sparseArray.get(((h14) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    utbVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i3.b != null) {
                sparseIntArray = wtb.R0(new File(i3.b), null, strArr);
            } else {
                String str3 = i3.d;
                if (str3 != null) {
                    sparseIntArray = wtb.R0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((h14) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (utbVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                utbVar.d(sparseIntArray, clone);
                zub zubVar = i14Var2.c;
                if (zubVar != null && !TextUtils.isEmpty(zubVar.b) && (vtbVar = utbVar.b) != null && vtbVar.b == null && !vtbVar.o()) {
                    utb.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = wtb.im;
            for (int i5 = i2; i5 < sparseIntArray2.size(); i5++) {
                int keyAt = sparseIntArray2.keyAt(i5);
                int valueAt = sparseIntArray2.valueAt(i5);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = wtb.hm;
            for (int i6 = i2; i6 < iArr.length; i6++) {
                if (sparseIntArray.indexOfKey(i6) < 0) {
                    sparseIntArray.put(i6, iArr[i6]);
                }
            }
            this.d = sparseIntArray;
        }
        if (!TextUtils.isEmpty(rg2.h(this.g))) {
            this.h = tr8.e(this.h, cw1.U2(this.G), this.g, this.q);
        } else if (wallPaper != null) {
            this.h = v92.d(this.h, wallPaper, this.q);
        } else {
            if (i14Var2.a) {
                wtb.I(i14.d(this.q), i14Var2.g(cw1.V2(this.G), this.q ? 1 : 0), ((h14) i14Var2.f.get(this.q ? 1 : 0)).g, i, i2);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int i7 = i(wtb.Ee);
                int i8 = i(wtb.Fe);
                int i9 = i(wtb.Ge);
                int i10 = i(wtb.He);
                nl7 nl7Var2 = new nl7();
                nl7Var2.u(i14Var2.j(this.q ? 1 : 0).settings.intensity, nl7Var2.t);
                TLRPC.Document e = i14Var2.e();
                if (nl7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    nl7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    nl7Var2.L.p0(nl7Var2.M);
                    if (nl7Var2.N) {
                        nl7Var2.L.I();
                    }
                }
                nl7Var2.L.d0(er5.b(e), "80_80", null, null, null, 0);
                nl7Var2.L.N(1);
                nl7Var2.L.M(1);
                nl7Var2.h();
                nl7Var2.p(true, i7, i8, i9, i10);
                nl7Var2.w(i);
                int e2 = nl7Var2.e();
                boolean z4 = this.q;
                g11 g11Var = new g11(this, nl7Var2, (byte) 19);
                h14 h14Var2 = (h14) i14Var2.f.get(z4 ? 1 : 0);
                if (h14Var2 != null && h14Var2.c != null) {
                    long h = i14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = h14Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i11);
                            int i12 = i11 + 1;
                            int i13 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i13;
                                i11 = i12;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    er5 b2 = er5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new i12(g11Var, h, (byte) 4);
                    dr5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                i14Var2 = i14Var;
                i14Var2.n(this.q ? 1 : 0, new wv1(this, i14Var2, z2, nl7Var2, e2));
                drawable2 = nl7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (nl7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new vv1(nl7Var, (byte) 0));
                ofFloat.addListener(new yv1(nl7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof nl7) {
                nl7 nl7Var3 = (nl7) drawable3;
                nl7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new vv1(nl7Var3, (byte) 1));
                ofFloat2.addListener(new zv1(nl7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (i14Var2 == null && this.G.l6 >= 0) {
            if (wtb.I.o() == this.q) {
                O0 = wtb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (wtb.O0(string3) != null && !wtb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (wtb.O0(string4) != null && wtb.O0(string4).o()) {
                    str = string4;
                }
                if (this.q) {
                    O0 = wtb.O0(str);
                } else {
                    O0 = wtb.O0(str2);
                }
            }
            c = 0;
            wtb.t(O0, false, this.q);
        } else {
            c = 0;
        }
        int i14 = pl.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        boolean z;
        cw1 cw1Var = this.G;
        if (cw1Var.Ba == null && this.f == null && this.g == null) {
            if (cw1Var.T7() && !mka.C0) {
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
                        wtb.J(a.b, false);
                    }
                    m();
                    n();
                }
                o(wtb.s0());
                t(1.0f);
            }
        }
    }

    public final void t(float f) {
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
                    i = wtb.Fa;
                } else {
                    i = wtb.Zc;
                }
                a = a(i, true);
            }
            if (this.C) {
                a2 = -1;
            } else {
                if (T7) {
                    i2 = wtb.Fa;
                } else {
                    i2 = wtb.ad;
                }
                a2 = a(i2, true);
            }
            if (this.C) {
                a3 = -1;
            } else {
                if (T7) {
                    i3 = wtb.Ha;
                } else {
                    i3 = wtb.ad;
                }
                a3 = a(i3, true);
            }
            if (!this.C) {
                if (T7) {
                    i4 = wtb.Ga;
                } else {
                    i4 = wtb.bd;
                }
                i6 = a(i4, true);
            }
            int i7 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i7 != 0) {
                i5 = mo2.f(f, this.z, i5);
                a = mo2.f(f, this.v, a);
                a2 = mo2.f(f, this.w, a2);
                a3 = mo2.f(f, this.x, a3);
                i6 = mo2.f(f, this.y, i6);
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
            wtb.A1(a, getDrawable("drawableMsgStickerCheck"));
            wtb.A1(a, getDrawable("drawableMsgStickerClock"));
            wtb.A1(a, getDrawable("drawableMsgStickerHalfCheck"));
            wtb.A1(a, getDrawable("drawableMsgStickerPinned"));
            wtb.A1(a, getDrawable("drawableMsgStickerReplies"));
            wtb.A1(a, getDrawable("drawableMsgStickerViews"));
            wtb.A1(i6, getDrawable("drawableBotInline"));
            wtb.A1(i6, getDrawable("drawableBotLink"));
            wtb.A1(i6, getDrawable("drawableBotLock"));
            wtb.A1(i6, getDrawable("drawable_botInvite"));
            wtb.A1(i6, getDrawable("drawableCommentSticker"));
            wtb.A1(i6, getDrawable("drawableGoIcon"));
            wtb.A1(i6, getDrawable("drawableReplyIcon"));
            wtb.A1(i6, getDrawable("drawableShareIcon"));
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
}
