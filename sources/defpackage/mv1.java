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
import android.view.View;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
public final class mv1 implements vsb, x87 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final ov1 G;
    public SparseIntArray e;
    public m04 f;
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
    public y67 t;
    public y67 u;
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
    public boolean q = zsb.I.o();

    public mv1(ov1 ov1Var) {
        int i;
        int i2;
        cub cubVar;
        this.G = ov1Var;
        if (p(false)) {
            i = ((e) ov1Var).currentAccount;
            dg2 e = dg2.e(i);
            long j = ov1Var.l6;
            LongSparseArray longSparseArray = e.h;
            cub cubVar2 = (cub) longSparseArray.get(j);
            if (cubVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        cubVar = new cub(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        cubVar = new cub(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        cubVar = new cub(string, null);
                    }
                    cubVar2 = cubVar;
                    longSparseArray.put(j, cubVar2);
                }
                cubVar2 = null;
                longSparseArray.put(j, cubVar2);
            }
            this.f = e.g(cubVar2);
            i2 = ((e) ov1Var).currentAccount;
            TLRPC.WallPaper c = dg2.e(i2).c(ov1Var.l6);
            this.g = c;
            m04 m04Var = this.f;
            if (m04Var != null || c != null) {
                r(m04Var, c, false);
                gl.d3(new jc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            zsb.r1(true, true);
            return;
        }
        gl.d3(new jc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return zsb.w0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return zsb.w0(null, i, false);
    }

    @Override
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.q;
        }
        return zsb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h != null && (bitmap = this.j) != null && (bitmapShader = this.n) != null) {
            boolean z = this.p;
            Matrix matrix = this.c;
            if (z) {
                zsb.r(this.k, this.o, matrix, i, i2, f, f2);
                return;
            } else {
                zsb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
                return;
            }
        }
        zsb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return zsb.v3;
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
        return this.G.S7();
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
            return zsb.b1();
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
        if (this.s && (y0 = zsb.y0(i, this)) != null) {
            return y0.intValue();
        }
        if (this.f == null) {
            return zsb.w0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = zsb.im.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return zsb.w0(null, i, false);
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
        return zsb.s0();
    }

    public final void m() {
        Drawable y67Var;
        for (Map.Entry entry : zsb.dm.entrySet()) {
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
                    y67Var = new y67(0, false, false, this);
                    break;
                case 1:
                    y67Var = new y67(1, false, false, this);
                    break;
                case 2:
                    y67Var = new y67(1, false, true, this);
                    break;
                case 3:
                    y67Var = new y67(1, true, false, this);
                    break;
                case 4:
                    y67Var = new y67(0, true, true, this);
                    break;
                case 5:
                    y67Var = new y67(1, true, true, this);
                    break;
                case 6:
                    y67Var = new y67(0, false, true, this);
                    break;
                case 7:
                    y67Var = new y67(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        y67Var = constantState.newDrawable().mutate();
                    } else {
                        y67Var = null;
                    }
                    if (y67Var != null) {
                        int intValue = ((Integer) zsb.em.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            zsb.A1(i(intValue), y67Var);
                            break;
                        }
                    }
                    break;
            }
            if (y67Var != null) {
                this.a.put((String) entry.getKey(), y67Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : zsb.fm.entrySet()) {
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
            int intValue = ((Integer) zsb.gm.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !"paintChatActionBackgroundDarken".equals(entry.getKey())) {
                paint.setColor(i(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void o(android.graphics.drawable.Drawable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.o(android.graphics.drawable.Drawable):void");
    }

    public final boolean p(boolean z) {
        TLRPC.User user;
        ov1 ov1Var = this.G;
        if (ov1Var.h == null) {
            if (z) {
                if (ov1Var.e == null && (user = ov1Var.f) != null && !user.bot) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void q(defpackage.m04 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.q(m04, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void r(m04 m04Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        sk7 sk7Var;
        int i;
        int indexOfKey;
        int i2;
        int i3;
        ArrayList arrayList;
        xsb xsbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        ysb ysbVar;
        boolean z2;
        Drawable drawable2;
        int i4;
        char c;
        ysb O0;
        int i5;
        ysb O02;
        m04 m04Var2 = m04Var;
        ov1 ov1Var = this.G;
        if (ov1Var.Ba != null) {
            return;
        }
        this.f = m04Var2;
        this.g = wallPaper;
        if (ov1Var.fragmentView != null) {
            drawable = ov1Var.m1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof sk7) {
            sk7Var = (sk7) drawable;
        } else {
            sk7Var = null;
        }
        if (sk7Var != null) {
            i = sk7Var.i;
        } else {
            i = 0;
        }
        if ((m04Var2 == null || m04Var2.a) && wallPaper == null && (indexOfKey = zsb.lm.indexOfKey(zsb.cd)) >= 0) {
            zsb.lm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (m04Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = zsb.s0();
            if (s0 instanceof sk7) {
                ((sk7) s0).t(i);
            }
            this.h = null;
            if (zsb.I.o() == this.q) {
                O02 = zsb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (zsb.O0(string) != null && !zsb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (zsb.O0(string2) != null && zsb.O0(string2).o()) {
                    str = string2;
                }
                if (this.q) {
                    O02 = zsb.O0(str);
                } else {
                    O02 = zsb.O0(str2);
                }
            }
            zsb.t(O02, false, this.q);
            o(this.h);
            this.s = false;
            s();
            return;
        }
        this.s = false;
        if (a.b != null) {
            zsb.J(a.b, false);
        }
        if (m04Var2 != null) {
            i2 = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = m04Var2.f;
            ysb i6 = m04Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((l04) m04Var2.f.get(z3 ? 1 : 0)).d;
                i3 = 0;
                l04 l04Var = (l04) ((ho5) m04Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = l04Var.b(i7);
                TLRPC.TL_theme tL_theme = ((l04) m04Var2.f.get(z3 ? 1 : 0)).b;
                ysb ysbVar2 = new ysb(zsb.O0(zsb.q0(b)));
                arrayList = arrayList2;
                xsbVar = ysbVar2.c(l04Var.a(), b, tL_theme, i2, true);
                ysbVar2.u(xsbVar.a);
                i6 = ysbVar2;
            } else {
                i3 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                if (sparseArray != null) {
                    xsbVar = (xsb) sparseArray.get(((l04) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    xsbVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                sparseIntArray = zsb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                if (str3 != null) {
                    sparseIntArray = zsb.R0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((l04) arrayList.get(z3 ? 1 : 0)).g = strArr[i3];
            if (xsbVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                xsbVar.d(sparseIntArray, clone);
                cub cubVar = m04Var2.c;
                if (cubVar != null && !TextUtils.isEmpty(cubVar.b) && (ysbVar = xsbVar.b) != null && ysbVar.b == null && !ysbVar.o()) {
                    xsb.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = zsb.im;
            for (int i8 = i3; i8 < sparseIntArray2.size(); i8++) {
                int keyAt = sparseIntArray2.keyAt(i8);
                int valueAt = sparseIntArray2.valueAt(i8);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = zsb.hm;
            for (int i9 = i3; i9 < iArr.length; i9++) {
                if (sparseIntArray.indexOfKey(i9) < 0) {
                    sparseIntArray.put(i9, iArr[i9]);
                }
            }
            this.d = sparseIntArray;
        } else {
            this.d = new SparseIntArray();
            i3 = 0;
        }
        if (!TextUtils.isEmpty(dg2.h(this.g))) {
            Drawable drawable3 = this.h;
            i5 = ((e) this.G).currentAccount;
            this.h = ar8.e(drawable3, i5, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = h92.d(this.h, wallPaper, this.q);
        } else {
            if (m04Var2.a) {
                ysb d = m04.d(this.q);
                i4 = ((e) this.G).currentAccount;
                zsb.I(d, m04Var2.g(i4, this.q ? 1 : 0), ((l04) m04Var2.f.get(this.q ? 1 : 0)).g, i, i3);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int i10 = i(zsb.Ee);
                int i11 = i(zsb.Fe);
                int i12 = i(zsb.Ge);
                int i13 = i(zsb.He);
                sk7 sk7Var2 = new sk7();
                sk7Var2.r(m04Var2.j(this.q ? 1 : 0).settings.intensity, sk7Var2.u);
                TLRPC.Document e = m04Var2.e();
                if (sk7Var2.y == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    sk7Var2.y = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    WeakReference weakReference = sk7Var2.c;
                    if (weakReference != null) {
                        sk7Var2.y.p0((View) weakReference.get());
                    }
                    if (sk7Var2.T) {
                        sk7Var2.y.I();
                    }
                }
                sk7Var2.y.d0(iq5.b(e), "80_80", null, null, null, 0);
                sk7Var2.y.N(1);
                sk7Var2.y.M(1);
                sk7Var2.n(true, i10, i11, i12, i13);
                sk7Var2.t(i);
                int f = sk7Var2.f();
                boolean z4 = this.q;
                t01 t01Var = new t01(this, sk7Var2, (byte) 19);
                l04 l04Var2 = (l04) m04Var2.f.get(z4 ? 1 : 0);
                if (l04Var2 != null && l04Var2.c != null) {
                    long h = m04Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = l04Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i14);
                            int i15 = i14 + 1;
                            int i16 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i16;
                                i14 = i15;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    iq5 b2 = iq5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new u02(t01Var, h, (byte) 4);
                    hq5.z().I(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                m04Var2 = m04Var;
                m04Var2.n(this.q ? 1 : 0, new iv1(this, m04Var2, z2, sk7Var2, f));
                drawable2 = sk7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (sk7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new hv1(sk7Var, (byte) 0));
                ofFloat.addListener(new kv1(sk7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable4 = this.h;
            if (drawable4 instanceof sk7) {
                sk7 sk7Var3 = (sk7) drawable4;
                sk7Var3.q(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new hv1(sk7Var3, (byte) 1));
                ofFloat2.addListener(new lv1(sk7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (m04Var2 == null && this.G.l6 >= 0) {
            if (zsb.I.o() == this.q) {
                O0 = zsb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (zsb.O0(string3) != null && !zsb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (zsb.O0(string4) != null && zsb.O0(string4).o()) {
                    str = string4;
                }
                if (this.q) {
                    O0 = zsb.O0(str);
                } else {
                    O0 = zsb.O0(str2);
                }
            }
            c = 0;
            zsb.t(O0, false, this.q);
        } else {
            c = 0;
        }
        int i17 = gl.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        boolean z;
        ov1 ov1Var = this.G;
        if (ov1Var.Ba == null && this.f == null && this.g == null) {
            if (ov1Var.S7() && !sja.D0) {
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
                        zsb.J(a.b, false);
                    }
                    m();
                    n();
                }
                o(zsb.s0());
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
            boolean S7 = this.G.S7();
            int i6 = -1;
            if (this.C) {
                a = -1;
            } else {
                if (S7) {
                    i = zsb.Fa;
                } else {
                    i = zsb.Zc;
                }
                a = a(i, true);
            }
            if (this.C) {
                a2 = -1;
            } else {
                if (S7) {
                    i2 = zsb.Fa;
                } else {
                    i2 = zsb.ad;
                }
                a2 = a(i2, true);
            }
            if (this.C) {
                a3 = -1;
            } else {
                if (S7) {
                    i3 = zsb.Ha;
                } else {
                    i3 = zsb.ad;
                }
                a3 = a(i3, true);
            }
            if (!this.C) {
                if (S7) {
                    i4 = zsb.Ga;
                } else {
                    i4 = zsb.bd;
                }
                i6 = a(i4, true);
            }
            int i7 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i7 != 0) {
                i5 = yn2.f(f, this.z, i5);
                a = yn2.f(f, this.v, a);
                a2 = yn2.f(f, this.w, a2);
                a3 = yn2.f(f, this.x, a3);
                i6 = yn2.f(f, this.y, i6);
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
            zsb.A1(a, getDrawable("drawableMsgStickerCheck"));
            zsb.A1(a, getDrawable("drawableMsgStickerClock"));
            zsb.A1(a, getDrawable("drawableMsgStickerHalfCheck"));
            zsb.A1(a, getDrawable("drawableMsgStickerPinned"));
            zsb.A1(a, getDrawable("drawableMsgStickerReplies"));
            zsb.A1(a, getDrawable("drawableMsgStickerViews"));
            zsb.A1(i6, getDrawable("drawableBotInline"));
            zsb.A1(i6, getDrawable("drawableBotLink"));
            zsb.A1(i6, getDrawable("drawableBotLock"));
            zsb.A1(i6, getDrawable("drawable_botInvite"));
            zsb.A1(i6, getDrawable("drawableCommentSticker"));
            zsb.A1(i6, getDrawable("drawableGoIcon"));
            zsb.A1(i6, getDrawable("drawableReplyIcon"));
            zsb.A1(i6, getDrawable("drawableShareIcon"));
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
