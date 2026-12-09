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
public final class iw1 implements iwb, nb7 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final kw1 G;
    public SparseIntArray e;
    public r14 f;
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
    public n97 t;
    public n97 u;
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
    public boolean q = nwb.I.o();

    public iw1(kw1 kw1Var) {
        int i;
        int i2;
        qxb qxbVar;
        this.G = kw1Var;
        if (q(false)) {
            i = ((e) kw1Var).currentAccount;
            zg2 e = zg2.e(i);
            long j = kw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            qxb qxbVar2 = (qxb) longSparseArray.get(j);
            if (qxbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        qxbVar = new qxb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        qxbVar = new qxb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        qxbVar = new qxb(string, null);
                    }
                    qxbVar2 = qxbVar;
                    longSparseArray.put(j, qxbVar2);
                }
                qxbVar2 = null;
                longSparseArray.put(j, qxbVar2);
            }
            this.f = e.g(qxbVar2);
            i2 = ((e) kw1Var).currentAccount;
            TLRPC.WallPaper c = zg2.e(i2).c(kw1Var.l6);
            this.g = c;
            r14 r14Var = this.f;
            if (r14Var != null || c != null) {
                s(r14Var, c, false);
                bm.f3(new vc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            nwb.t1(true, true);
            return;
        }
        bm.f3(new vc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return nwb.x0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return nwb.x0(null, i, false);
    }

    @Override
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.q;
        }
        return nwb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h != null && (bitmap = this.j) != null && (bitmapShader = this.n) != null) {
            boolean z = this.p;
            Matrix matrix = this.c;
            if (z) {
                nwb.r(this.k, this.o, matrix, i, i2, f, f2);
                return;
            } else {
                nwb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
                return;
            }
        }
        nwb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return nwb.v3;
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
            return nwb.d1();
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
        if (this.s && (z0 = nwb.z0(i, this)) != null) {
            return z0.intValue();
        }
        if (this.f == null) {
            return nwb.x0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = nwb.gm.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return nwb.x0(null, i, false);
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
        return nwb.s0();
    }

    public final void n() {
        Drawable n97Var;
        for (Map.Entry entry : nwb.bm.entrySet()) {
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
                    n97Var = new n97(0, false, false, this);
                    break;
                case 1:
                    n97Var = new n97(1, false, false, this);
                    break;
                case 2:
                    n97Var = new n97(1, false, true, this);
                    break;
                case 3:
                    n97Var = new n97(1, true, false, this);
                    break;
                case 4:
                    n97Var = new n97(0, true, true, this);
                    break;
                case 5:
                    n97Var = new n97(1, true, true, this);
                    break;
                case 6:
                    n97Var = new n97(0, false, true, this);
                    break;
                case 7:
                    n97Var = new n97(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        n97Var = constantState.newDrawable().mutate();
                    } else {
                        n97Var = null;
                    }
                    if (n97Var != null) {
                        int intValue = ((Integer) nwb.cm.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            nwb.C1(j(intValue), n97Var);
                            break;
                        }
                    }
                    break;
            }
            if (n97Var != null) {
                this.a.put((String) entry.getKey(), n97Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : nwb.dm.entrySet()) {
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
            int intValue = ((Integer) nwb.em.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !"paintChatActionBackgroundDarken".equals(entry.getKey())) {
                paint.setColor(j(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(android.graphics.drawable.Drawable r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw1.p(android.graphics.drawable.Drawable):void");
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        kw1 kw1Var = this.G;
        if (kw1Var.h == null) {
            if (z) {
                if (kw1Var.e == null && (user = kw1Var.f) != null && !user.bot) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void r(defpackage.r14 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw1.r(r14, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void s(r14 r14Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        kn7 kn7Var;
        int i;
        int indexOfKey;
        int i2;
        int i3;
        ArrayList arrayList;
        lwb lwbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        mwb mwbVar;
        boolean z2;
        Drawable drawable2;
        int i4;
        char c;
        mwb P0;
        int i5;
        mwb P02;
        r14 r14Var2 = r14Var;
        kw1 kw1Var = this.G;
        if (kw1Var.Ba != null) {
            return;
        }
        this.f = r14Var2;
        this.g = wallPaper;
        if (kw1Var.fragmentView != null) {
            drawable = kw1Var.m1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof kn7) {
            kn7Var = (kn7) drawable;
        } else {
            kn7Var = null;
        }
        if (kn7Var != null) {
            i = kn7Var.g;
        } else {
            i = 0;
        }
        if ((r14Var2 == null || r14Var2.a) && wallPaper == null && (indexOfKey = nwb.jm.indexOfKey(nwb.cd)) >= 0) {
            nwb.jm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (r14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = nwb.s0();
            if (s0 instanceof kn7) {
                ((kn7) s0).w(i);
            }
            this.h = null;
            if (nwb.I.o() == this.q) {
                P02 = nwb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (nwb.P0(string) != null && !nwb.P0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (nwb.P0(string2) != null && nwb.P0(string2).o()) {
                    str = string2;
                }
                if (this.q) {
                    P02 = nwb.P0(str);
                } else {
                    P02 = nwb.P0(str2);
                }
            }
            nwb.t(P02, false, this.q);
            p(this.h);
            this.s = false;
            t();
            return;
        }
        this.s = false;
        if (a.b != null) {
            nwb.J(a.b, false);
        }
        if (r14Var2 != null) {
            i2 = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = r14Var2.f;
            mwb i6 = r14Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((q14) r14Var2.f.get(z3 ? 1 : 0)).d;
                i3 = 0;
                q14 q14Var = (q14) ((uq5) r14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = q14Var.b(i7);
                TLRPC.TL_theme tL_theme = ((q14) r14Var2.f.get(z3 ? 1 : 0)).b;
                mwb mwbVar2 = new mwb(nwb.P0(nwb.q0(b)));
                arrayList = arrayList2;
                lwbVar = mwbVar2.c(q14Var.a(), b, tL_theme, i2, true);
                mwbVar2.u(lwbVar.a);
                i6 = mwbVar2;
            } else {
                i3 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                if (sparseArray != null) {
                    lwbVar = (lwb) sparseArray.get(((q14) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    lwbVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                sparseIntArray = nwb.S0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                if (str3 != null) {
                    sparseIntArray = nwb.S0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((q14) arrayList.get(z3 ? 1 : 0)).g = strArr[i3];
            if (lwbVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                lwbVar.d(sparseIntArray, clone);
                qxb qxbVar = r14Var2.c;
                if (qxbVar != null && !TextUtils.isEmpty(qxbVar.b) && (mwbVar = lwbVar.b) != null && mwbVar.b == null && !mwbVar.o()) {
                    lwb.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = nwb.gm;
            for (int i8 = i3; i8 < sparseIntArray2.size(); i8++) {
                int keyAt = sparseIntArray2.keyAt(i8);
                int valueAt = sparseIntArray2.valueAt(i8);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = nwb.fm;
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
        if (!TextUtils.isEmpty(zg2.h(this.g))) {
            Drawable drawable3 = this.h;
            i5 = ((e) this.G).currentAccount;
            this.h = pu8.e(drawable3, i5, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = da2.d(this.h, wallPaper, this.q);
        } else {
            if (r14Var2.a) {
                mwb d = r14.d(this.q);
                i4 = ((e) this.G).currentAccount;
                nwb.I(d, r14Var2.g(i4, this.q ? 1 : 0), ((q14) r14Var2.f.get(this.q ? 1 : 0)).g, i, i3);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int j = j(nwb.Ee);
                int j2 = j(nwb.Fe);
                int j3 = j(nwb.Ge);
                int j4 = j(nwb.He);
                kn7 kn7Var2 = new kn7();
                kn7Var2.u(r14Var2.j(this.q ? 1 : 0).settings.intensity, kn7Var2.t);
                TLRPC.Document e = r14Var2.e();
                if (kn7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    kn7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    kn7Var2.L.p0(kn7Var2.M);
                    if (kn7Var2.N) {
                        kn7Var2.L.I();
                    }
                }
                kn7Var2.L.d0(ws5.b(e), "80_80", null, null, null, 0);
                kn7Var2.L.N(1);
                kn7Var2.L.M(1);
                kn7Var2.h();
                kn7Var2.p(true, j, j2, j3, j4);
                kn7Var2.w(i);
                int e2 = kn7Var2.e();
                boolean z4 = this.q;
                q11 q11Var = new q11(this, kn7Var2, (byte) 19);
                q14 q14Var2 = (q14) r14Var2.f.get(z4 ? 1 : 0);
                if (q14Var2 != null && q14Var2.c != null) {
                    long h = r14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = q14Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i10);
                            int i11 = i10 + 1;
                            int i12 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i12;
                                i10 = i11;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    ws5 b2 = ws5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new q12(q11Var, h, (byte) 4);
                    vs5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                r14Var2 = r14Var;
                r14Var2.n(this.q ? 1 : 0, new ew1(this, r14Var2, z2, kn7Var2, e2));
                drawable2 = kn7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (kn7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new dw1(kn7Var, (byte) 0));
                ofFloat.addListener(new gw1(kn7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable4 = this.h;
            if (drawable4 instanceof kn7) {
                kn7 kn7Var3 = (kn7) drawable4;
                kn7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new dw1(kn7Var3, (byte) 1));
                ofFloat2.addListener(new hw1(kn7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (r14Var2 == null && this.G.l6 >= 0) {
            if (nwb.I.o() == this.q) {
                P0 = nwb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (nwb.P0(string3) != null && !nwb.P0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (nwb.P0(string4) != null && nwb.P0(string4).o()) {
                    str = string4;
                }
                if (this.q) {
                    P0 = nwb.P0(str);
                } else {
                    P0 = nwb.P0(str2);
                }
            }
            c = 0;
            nwb.t(P0, false, this.q);
        } else {
            c = 0;
        }
        int i13 = bm.q(this.h)[c];
        n();
        o();
        p(this.h);
        u(1.0f);
    }

    public final void t() {
        boolean z;
        kw1 kw1Var = this.G;
        if (kw1Var.Ba == null && this.f == null && this.g == null) {
            if (kw1Var.T7() && !bna.C0) {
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
                        nwb.J(a.b, false);
                    }
                    n();
                    o();
                }
                p(nwb.s0());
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
                    i = nwb.Fa;
                } else {
                    i = nwb.Zc;
                }
                a = a(i, true);
            }
            if (this.C) {
                a2 = -1;
            } else {
                if (T7) {
                    i2 = nwb.Fa;
                } else {
                    i2 = nwb.ad;
                }
                a2 = a(i2, true);
            }
            if (this.C) {
                a3 = -1;
            } else {
                if (T7) {
                    i3 = nwb.Ha;
                } else {
                    i3 = nwb.ad;
                }
                a3 = a(i3, true);
            }
            if (!this.C) {
                if (T7) {
                    i4 = nwb.Ga;
                } else {
                    i4 = nwb.bd;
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
            nwb.C1(a, getDrawable("drawableMsgStickerCheck"));
            nwb.C1(a, getDrawable("drawableMsgStickerClock"));
            nwb.C1(a, getDrawable("drawableMsgStickerHalfCheck"));
            nwb.C1(a, getDrawable("drawableMsgStickerPinned"));
            nwb.C1(a, getDrawable("drawableMsgStickerReplies"));
            nwb.C1(a, getDrawable("drawableMsgStickerViews"));
            nwb.C1(i6, getDrawable("drawableBotInline"));
            nwb.C1(i6, getDrawable("drawableBotLink"));
            nwb.C1(i6, getDrawable("drawableBotLock"));
            nwb.C1(i6, getDrawable("drawable_botInvite"));
            nwb.C1(i6, getDrawable("drawableCommentSticker"));
            nwb.C1(i6, getDrawable("drawableGoIcon"));
            nwb.C1(i6, getDrawable("drawableReplyIcon"));
            nwb.C1(i6, getDrawable("drawableShareIcon"));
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
    public final iwb i() {
        return this;
    }
}
