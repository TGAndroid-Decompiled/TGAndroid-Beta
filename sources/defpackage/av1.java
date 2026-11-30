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
import org.telegram.ui.Components.ThemeEditorView;
public final class av1 implements trb, x77 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final cv1 G;
    public SparseIntArray e;
    public qz3 f;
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
    public a67 t;
    public a67 u;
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
    public boolean q = xrb.I.o();

    public av1(cv1 cv1Var) {
        atb atbVar;
        this.G = cv1Var;
        if (p(false)) {
            kf2 e = kf2.e(cv1.O2(cv1Var));
            long j = cv1Var.l6;
            LongSparseArray longSparseArray = e.h;
            atb atbVar2 = (atb) longSparseArray.get(j);
            if (atbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        atbVar = new atb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        atbVar = new atb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        atbVar = new atb(string, null);
                    }
                    atbVar2 = atbVar;
                    longSparseArray.put(j, atbVar2);
                }
                atbVar2 = null;
                longSparseArray.put(j, atbVar2);
            }
            this.f = e.g(atbVar2);
            TLRPC.WallPaper c = kf2.e(cv1.P2(cv1Var)).c(cv1Var.l6);
            this.g = c;
            qz3 qz3Var = this.f;
            if (qz3Var != null || c != null) {
                r(qz3Var, c, false);
                hl.d3(new kc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            xrb.r1(true, true);
            return;
        }
        hl.d3(new kc((byte) 18));
    }

    @Override
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.q;
        }
        return xrb.I.o();
    }

    @Override
    public final void b(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h != null && (bitmap = this.j) != null && (bitmapShader = this.n) != null) {
            boolean z = this.p;
            Matrix matrix = this.c;
            if (z) {
                xrb.r(this.k, this.o, matrix, i, i2, f, f2);
                return;
            } else {
                xrb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
                return;
            }
        }
        xrb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter c() {
        return xrb.v3;
    }

    @Override
    public final Paint d(String str) {
        if (this.f == null && this.h == null && !this.s) {
            return null;
        }
        return (Paint) this.b.get(str);
    }

    @Override
    public final boolean e() {
        return this.G.S7();
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        if (this.h == null && !this.s) {
            return xrb.b1();
        }
        if (this.n != null) {
            return true;
        }
        return false;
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
    public final int h(int i) {
        int indexOfKey;
        Integer y0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (y0 = xrb.y0(i, this)) != null) {
            return y0.intValue();
        }
        if (this.f == null) {
            return xrb.w0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = xrb.im.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return xrb.w0(null, i, false);
    }

    @Override
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return xrb.w0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return xrb.w0(null, i, false);
    }

    public final Drawable l() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable;
        }
        return xrb.s0();
    }

    public final void m() {
        Drawable a67Var;
        for (Map.Entry entry : xrb.dm.entrySet()) {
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
                    a67Var = new a67(0, false, false, this);
                    break;
                case 1:
                    a67Var = new a67(1, false, false, this);
                    break;
                case 2:
                    a67Var = new a67(1, false, true, this);
                    break;
                case 3:
                    a67Var = new a67(1, true, false, this);
                    break;
                case 4:
                    a67Var = new a67(0, true, true, this);
                    break;
                case 5:
                    a67Var = new a67(1, true, true, this);
                    break;
                case 6:
                    a67Var = new a67(0, false, true, this);
                    break;
                case 7:
                    a67Var = new a67(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        a67Var = constantState.newDrawable().mutate();
                    } else {
                        a67Var = null;
                    }
                    if (a67Var != null) {
                        int intValue = ((Integer) xrb.em.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            xrb.A1(h(intValue), a67Var);
                            break;
                        }
                    }
                    break;
            }
            if (a67Var != null) {
                this.a.put((String) entry.getKey(), a67Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : xrb.fm.entrySet()) {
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
            int intValue = ((Integer) xrb.gm.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !"paintChatActionBackgroundDarken".equals(entry.getKey())) {
                paint.setColor(h(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void o(android.graphics.drawable.Drawable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av1.o(android.graphics.drawable.Drawable):void");
    }

    public final boolean p(boolean z) {
        TLRPC.User user;
        cv1 cv1Var = this.G;
        if (cv1Var.h == null) {
            if (z) {
                if (cv1Var.e == null && (user = cv1Var.f) != null && !user.bot) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void q(defpackage.qz3 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av1.q(qz3, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void r(qz3 qz3Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        sj7 sj7Var;
        int i;
        int indexOfKey;
        int i2;
        ArrayList arrayList;
        vrb vrbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        wrb wrbVar;
        boolean z2;
        Drawable drawable2;
        char c;
        wrb O0;
        wrb O02;
        qz3 qz3Var2 = qz3Var;
        cv1 cv1Var = this.G;
        if (cv1Var.Ba != null) {
            return;
        }
        this.f = qz3Var2;
        this.g = wallPaper;
        if (cv1Var.fragmentView != null) {
            drawable = cv1Var.m1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof sj7) {
            sj7Var = (sj7) drawable;
        } else {
            sj7Var = null;
        }
        if (sj7Var != null) {
            i = sj7Var.i;
        } else {
            i = 0;
        }
        if ((qz3Var2 == null || qz3Var2.a) && wallPaper == null && (indexOfKey = xrb.lm.indexOfKey(xrb.cd)) >= 0) {
            xrb.lm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (qz3Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = xrb.s0();
            if (s0 instanceof sj7) {
                ((sj7) s0).t(i);
            }
            this.h = null;
            if (xrb.I.o() == this.q) {
                O02 = xrb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (xrb.O0(string) != null && !xrb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (xrb.O0(string2) != null && xrb.O0(string2).o()) {
                    str = string2;
                }
                if (this.q) {
                    O02 = xrb.O0(str);
                } else {
                    O02 = xrb.O0(str2);
                }
            }
            xrb.t(O02, false, this.q);
            o(this.h);
            this.s = false;
            s();
            return;
        }
        this.s = false;
        if (a.b != null) {
            xrb.J(a.b, false);
        }
        if (qz3Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            int S2 = cv1.S2(this.G);
            boolean z3 = this.q;
            ArrayList arrayList2 = qz3Var2.f;
            wrb i3 = qz3Var2.i(z3 ? 1 : 0);
            if (i3 == null) {
                int i4 = ((pz3) qz3Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                pz3 pz3Var = (pz3) ((kn5) qz3Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = pz3Var.b(i4);
                TLRPC.TL_theme tL_theme = ((pz3) qz3Var2.f.get(z3 ? 1 : 0)).b;
                wrb wrbVar2 = new wrb(xrb.O0(xrb.q0(b)));
                arrayList = arrayList2;
                vrbVar = wrbVar2.c(pz3Var.a(), b, tL_theme, S2, true);
                wrbVar2.u(vrbVar.a);
                i3 = wrbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i3.b0;
                if (sparseArray != null) {
                    vrbVar = (vrb) sparseArray.get(((pz3) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    vrbVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i3.b != null) {
                sparseIntArray = xrb.R0(new File(i3.b), null, strArr);
            } else {
                String str3 = i3.d;
                if (str3 != null) {
                    sparseIntArray = xrb.R0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((pz3) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (vrbVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                vrbVar.d(sparseIntArray, clone);
                atb atbVar = qz3Var2.c;
                if (atbVar != null && !TextUtils.isEmpty(atbVar.b) && (wrbVar = vrbVar.b) != null && wrbVar.b == null && !wrbVar.o()) {
                    vrb.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = xrb.im;
            for (int i5 = i2; i5 < sparseIntArray2.size(); i5++) {
                int keyAt = sparseIntArray2.keyAt(i5);
                int valueAt = sparseIntArray2.valueAt(i5);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = xrb.hm;
            for (int i6 = i2; i6 < iArr.length; i6++) {
                if (sparseIntArray.indexOfKey(i6) < 0) {
                    sparseIntArray.put(i6, iArr[i6]);
                }
            }
            this.d = sparseIntArray;
        }
        if (!TextUtils.isEmpty(kf2.h(this.g))) {
            this.h = zp8.e(this.h, cv1.T2(this.G), this.g, this.q);
        } else if (wallPaper != null) {
            this.h = n82.d(this.h, wallPaper, this.q);
        } else {
            if (qz3Var2.a) {
                xrb.I(qz3.d(this.q), qz3Var2.g(cv1.U2(this.G), this.q ? 1 : 0), ((pz3) qz3Var2.f.get(this.q ? 1 : 0)).g, i, i2);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int h = h(xrb.Ee);
                int h2 = h(xrb.Fe);
                int h3 = h(xrb.Ge);
                int h4 = h(xrb.He);
                sj7 sj7Var2 = new sj7();
                sj7Var2.r(qz3Var2.j(this.q ? 1 : 0).settings.intensity, sj7Var2.u);
                TLRPC.Document e = qz3Var2.e();
                if (sj7Var2.y == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    sj7Var2.y = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    WeakReference weakReference = sj7Var2.c;
                    if (weakReference != null) {
                        sj7Var2.y.p0((View) weakReference.get());
                    }
                    if (sj7Var2.T) {
                        sj7Var2.y.I();
                    }
                }
                sj7Var2.y.d0(mp5.b(e), "80_80", null, null, null, 0);
                sj7Var2.y.N(1);
                sj7Var2.y.M(1);
                sj7Var2.n(true, h, h2, h3, h4);
                sj7Var2.t(i);
                int f = sj7Var2.f();
                boolean z4 = this.q;
                i01 i01Var = new i01(this, sj7Var2, (byte) 19);
                pz3 pz3Var2 = (pz3) qz3Var2.f.get(z4 ? 1 : 0);
                if (pz3Var2 != null && pz3Var2.c != null) {
                    long h5 = qz3Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = pz3Var2.c.gift;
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
                    mp5 b2 = mp5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new l02(i01Var, h5, (byte) 4);
                    lp5.z().I(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                qz3Var2 = qz3Var;
                qz3Var2.n(this.q ? 1 : 0, new wu1(this, qz3Var2, z2, sj7Var2, f));
                drawable2 = sj7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (sj7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new vu1(sj7Var, (byte) 0));
                ofFloat.addListener(new yu1(sj7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof sj7) {
                sj7 sj7Var3 = (sj7) drawable3;
                sj7Var3.q(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new vu1(sj7Var3, (byte) 1));
                ofFloat2.addListener(new zu1(sj7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (qz3Var2 == null && this.G.l6 >= 0) {
            if (xrb.I.o() == this.q) {
                O0 = xrb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (xrb.O0(string3) != null && !xrb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (xrb.O0(string4) != null && xrb.O0(string4).o()) {
                    str = string4;
                }
                if (this.q) {
                    O0 = xrb.O0(str);
                } else {
                    O0 = xrb.O0(str2);
                }
            }
            c = 0;
            xrb.t(O0, false, this.q);
        } else {
            c = 0;
        }
        int i10 = hl.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        boolean z;
        cv1 cv1Var = this.G;
        if (cv1Var.Ba == null && this.f == null && this.g == null) {
            if (cv1Var.S7() && !qia.D0) {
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
                        xrb.J(a.b, false);
                    }
                    m();
                    n();
                }
                o(xrb.s0());
                t(1.0f);
            }
        }
    }

    public final void t(float f) {
        int i;
        int k;
        int i2;
        int k2;
        int i3;
        int k3;
        Bitmap bitmap;
        Bitmap bitmap2;
        int i4;
        if (!this.b.isEmpty()) {
            Paint d = d("paintChatActionBackground");
            Paint d2 = d("paintChatActionBackgroundSelected");
            Paint d3 = d("paintChatMessageBackgroundSelected");
            int i5 = this.B;
            boolean S7 = this.G.S7();
            int i6 = -1;
            if (this.C) {
                k = -1;
            } else {
                if (S7) {
                    i = xrb.Fa;
                } else {
                    i = xrb.Zc;
                }
                k = k(i, true);
            }
            if (this.C) {
                k2 = -1;
            } else {
                if (S7) {
                    i2 = xrb.Fa;
                } else {
                    i2 = xrb.ad;
                }
                k2 = k(i2, true);
            }
            if (this.C) {
                k3 = -1;
            } else {
                if (S7) {
                    i3 = xrb.Ha;
                } else {
                    i3 = xrb.ad;
                }
                k3 = k(i3, true);
            }
            if (!this.C) {
                if (S7) {
                    i4 = xrb.Ga;
                } else {
                    i4 = xrb.bd;
                }
                i6 = k(i4, true);
            }
            int i7 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i7 != 0) {
                i5 = fn2.f(f, this.z, i5);
                k = fn2.f(f, this.v, k);
                k2 = fn2.f(f, this.w, k2);
                k3 = fn2.f(f, this.x, k3);
                i6 = fn2.f(f, this.y, i6);
            }
            if (d != null && !this.C) {
                d.setColor(i5);
                d2.setColor(i5);
            }
            Paint d4 = d("paintChatActionText");
            if (d4 != null) {
                ((TextPaint) d4).linkColor = k2;
                d("paintChatActionText").setColor(k);
                d("paintChatBotButton").setColor(k3);
            }
            xrb.A1(k, getDrawable("drawableMsgStickerCheck"));
            xrb.A1(k, getDrawable("drawableMsgStickerClock"));
            xrb.A1(k, getDrawable("drawableMsgStickerHalfCheck"));
            xrb.A1(k, getDrawable("drawableMsgStickerPinned"));
            xrb.A1(k, getDrawable("drawableMsgStickerReplies"));
            xrb.A1(k, getDrawable("drawableMsgStickerViews"));
            xrb.A1(i6, getDrawable("drawableBotInline"));
            xrb.A1(i6, getDrawable("drawableBotLink"));
            xrb.A1(i6, getDrawable("drawableBotLock"));
            xrb.A1(i6, getDrawable("drawable_botInvite"));
            xrb.A1(i6, getDrawable("drawableCommentSticker"));
            xrb.A1(i6, getDrawable("drawableGoIcon"));
            xrb.A1(i6, getDrawable("drawableReplyIcon"));
            xrb.A1(i6, getDrawable("drawableShareIcon"));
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
                    if (d != null) {
                        d.setShader(this.n);
                        d2.setShader(this.n);
                    }
                    if (d3 != null) {
                        d3.setShader(this.n);
                        return;
                    }
                    return;
                }
                this.p = true;
                rect2.set(0, 0, bitmap.getWidth(), this.k.getHeight());
                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
                if (d != null) {
                    d.setShader(this.o);
                    d2.setShader(this.o);
                }
                if (d3 != null) {
                    d3.setShader(this.o);
                }
            }
        }
    }
}
