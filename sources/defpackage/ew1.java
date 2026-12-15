package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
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
public final class ew1 implements yxb, yb7 {
    public SparseIntArray e;
    public e24 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public z97 m;
    public z97 n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Bitmap t;
    public int u;
    public boolean v;
    public boolean w;
    public final gw1 z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final vha c = new vha();
    public SparseIntArray d = new SparseIntArray();
    public final Rect x = new Rect();
    public final Rect y = new Rect();
    public boolean j = cyb.I.o();

    public ew1(gw1 gw1Var) {
        jzb jzbVar;
        this.z = gw1Var;
        if (q(false)) {
            hh2 e = hh2.e(((e) gw1Var).currentAccount);
            long j = gw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            jzb jzbVar2 = (jzb) longSparseArray.get(j);
            if (jzbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        jzbVar = new jzb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        jzbVar = new jzb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        jzbVar = new jzb(string, null);
                    }
                    jzbVar2 = jzbVar;
                    longSparseArray.put(j, jzbVar2);
                }
                jzbVar2 = null;
                longSparseArray.put(j, jzbVar2);
            }
            this.f = e.g(jzbVar2);
            TLRPC.WallPaper c = hh2.e(((e) gw1Var).currentAccount).c(gw1Var.l6);
            this.g = c;
            e24 e24Var = this.f;
            if (e24Var != null || c != null) {
                s(e24Var, c, false);
                bm.f3(new vc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            cyb.r1(true, true);
            return;
        }
        bm.f3(new vc((byte) 18));
    }

    @Override
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.j;
        }
        return cyb.I.o();
    }

    @Override
    public final ColorFilter b() {
        return cyb.p3;
    }

    @Override
    public final Paint c(String str) {
        if (this.f == null && this.h == null && !this.l) {
            return null;
        }
        int i = cyb.a;
        int i2 = 0;
        if (str != null) {
            char c = 65535;
            switch (str.hashCode()) {
                case -2115747302:
                    if (str.equals("paintChatMessageBackgroundSelected")) {
                        c = 0;
                        break;
                    }
                    break;
                case 561929466:
                    if (str.equals("paintChatActionBackground")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1897339317:
                    if (str.equals("paintChatActionBackgroundSelected")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    i2 = 3;
                    break;
                case 1:
                    i2 = 1;
                    break;
                case 2:
                    i2 = 2;
                    break;
            }
        }
        if (i2 != 0) {
            return this.c.c(i2);
        }
        return (Paint) this.b.get(str);
    }

    @Override
    public final vha d() {
        if (this.f == null && this.h == null && !this.l) {
            return cyb.X;
        }
        return this.c;
    }

    @Override
    public final boolean e() {
        return this.z.Q7();
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        if (this.h == null && !this.l) {
            return cyb.X.e();
        }
        return this.c.e();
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
    public final int i(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = cyb.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return cyb.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = cyb.am.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return cyb.v0(null, i, false);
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
        return l(i, false);
    }

    public final int l(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return cyb.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return cyb.v0(null, i, false);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable;
        }
        return cyb.q0();
    }

    public final void n() {
        Drawable z97Var;
        for (Map.Entry entry : cyb.Vl.entrySet()) {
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
                    z97Var = new z97(0, false, false, this);
                    break;
                case 1:
                    z97Var = new z97(1, false, false, this);
                    break;
                case 2:
                    z97Var = new z97(1, false, true, this);
                    break;
                case 3:
                    z97Var = new z97(1, true, false, this);
                    break;
                case 4:
                    z97Var = new z97(0, true, true, this);
                    break;
                case 5:
                    z97Var = new z97(1, true, true, this);
                    break;
                case 6:
                    z97Var = new z97(0, false, true, this);
                    break;
                case 7:
                    z97Var = new z97(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        z97Var = constantState.newDrawable().mutate();
                    } else {
                        z97Var = null;
                    }
                    if (z97Var != null) {
                        int intValue = ((Integer) cyb.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            cyb.A1(i(intValue), z97Var);
                            break;
                        }
                    }
                    break;
            }
            if (z97Var != null) {
                this.a.put((String) entry.getKey(), z97Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : cyb.Xl.entrySet()) {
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
            int intValue = ((Integer) cyb.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(i(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(android.graphics.drawable.Drawable r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.p(android.graphics.drawable.Drawable):void");
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        gw1 gw1Var = this.z;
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

    public final void r(defpackage.e24 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.r(e24, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void s(e24 e24Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        xn7 xn7Var;
        int i;
        int indexOfKey;
        int i2;
        ArrayList arrayList;
        ayb aybVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        byb bybVar;
        boolean z2;
        Drawable drawable2;
        char c;
        byb O0;
        byb O02;
        e24 e24Var2 = e24Var;
        gw1 gw1Var = this.z;
        if (gw1Var.Ea != null) {
            return;
        }
        this.f = e24Var2;
        this.g = wallPaper;
        if (gw1Var.fragmentView != null) {
            drawable = gw1Var.m1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof xn7) {
            xn7Var = (xn7) drawable;
        } else {
            xn7Var = null;
        }
        if (xn7Var != null) {
            i = xn7Var.g;
        } else {
            i = 0;
        }
        if ((e24Var2 == null || e24Var2.a) && wallPaper == null && (indexOfKey = cyb.dm.indexOfKey(cyb.Wc)) >= 0) {
            cyb.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (e24Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable q0 = cyb.q0();
            if (q0 instanceof xn7) {
                ((xn7) q0).x(i);
            }
            this.h = null;
            if (cyb.I.o() == this.j) {
                O02 = cyb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (cyb.O0(string) != null && !cyb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (cyb.O0(string2) != null && cyb.O0(string2).o()) {
                    str = string2;
                }
                if (this.j) {
                    O02 = cyb.O0(str);
                } else {
                    O02 = cyb.O0(str2);
                }
            }
            cyb.q(O02, false, this.j);
            p(this.h);
            this.l = false;
            t();
            return;
        }
        this.l = false;
        if (a.b != null) {
            cyb.G(a.b, false);
        }
        if (e24Var2 != null) {
            int i3 = ((e) this.z).currentAccount;
            boolean z3 = this.j;
            ArrayList arrayList2 = e24Var2.f;
            byb i4 = e24Var2.i(z3 ? 1 : 0);
            if (i4 == null) {
                int i5 = ((d24) e24Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                d24 d24Var = (d24) ((qr5) e24Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = d24Var.b(i5);
                TLRPC.TL_theme tL_theme = ((d24) e24Var2.f.get(z3 ? 1 : 0)).b;
                byb bybVar2 = new byb(cyb.O0(cyb.o0(b)));
                arrayList = arrayList2;
                aybVar = bybVar2.c(d24Var.a(), b, tL_theme, i3, true);
                bybVar2.u(aybVar.a);
                i4 = bybVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i4.b0;
                if (sparseArray != null) {
                    aybVar = (ayb) sparseArray.get(((d24) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    aybVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i4.b != null) {
                sparseIntArray = cyb.R0(new File(i4.b), null, strArr);
            } else {
                String str3 = i4.d;
                if (str3 != null) {
                    sparseIntArray = cyb.R0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((d24) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (aybVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                aybVar.d(sparseIntArray, clone);
                jzb jzbVar = e24Var2.c;
                if (jzbVar != null && !TextUtils.isEmpty(jzbVar.b) && (bybVar = aybVar.b) != null && bybVar.b == null && !bybVar.o()) {
                    ayb.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = cyb.am;
            for (int i6 = i2; i6 < sparseIntArray2.size(); i6++) {
                int keyAt = sparseIntArray2.keyAt(i6);
                int valueAt = sparseIntArray2.valueAt(i6);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = cyb.Zl;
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
        if (!TextUtils.isEmpty(hh2.h(this.g))) {
            this.h = jv8.e(this.h, ((e) this.z).currentAccount, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = ba2.d(this.h, wallPaper, this.j);
        } else {
            if (e24Var2.a) {
                cyb.F(e24.d(this.j), e24Var2.g(((e) this.z).currentAccount, this.j ? 1 : 0), ((d24) e24Var2.f.get(this.j ? 1 : 0)).g, i, i2);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int i8 = i(cyb.ye);
                int i9 = i(cyb.ze);
                int i10 = i(cyb.Ae);
                int i11 = i(cyb.Be);
                xn7 xn7Var2 = new xn7();
                xn7Var2.v(e24Var2.j(this.j ? 1 : 0).settings.intensity, xn7Var2.t);
                TLRPC.Document e = e24Var2.e();
                if (xn7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    xn7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    xn7Var2.L.p0(xn7Var2.M);
                    if (xn7Var2.N) {
                        xn7Var2.L.I();
                    }
                }
                xn7Var2.L.d0(st5.b(e), "80_80", null, null, null, 0);
                xn7Var2.L.N(1);
                xn7Var2.L.M(1);
                xn7Var2.i();
                xn7Var2.q(true, i8, i9, i10, i11);
                xn7Var2.x(i);
                int f = xn7Var2.f();
                boolean z4 = this.j;
                q11 q11Var = new q11(this, xn7Var2, (byte) 19);
                d24 d24Var2 = (d24) e24Var2.f.get(z4 ? 1 : 0);
                if (d24Var2 != null && d24Var2.c != null) {
                    long h = e24Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = d24Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i12);
                            int i13 = i12 + 1;
                            int i14 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i14;
                                i12 = i13;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    st5 b2 = st5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new m12(q11Var, h, (byte) 4);
                    rt5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                e24Var2 = e24Var;
                e24Var2.n(this.j ? 1 : 0, new aw1(this, e24Var2, z2, xn7Var2, f));
                drawable2 = xn7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (xn7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new zv1(xn7Var, (byte) 0));
                ofFloat.addListener(new cw1(xn7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof xn7) {
                xn7 xn7Var3 = (xn7) drawable3;
                xn7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new zv1(xn7Var3, (byte) 1));
                ofFloat2.addListener(new dw1(xn7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (e24Var2 == null && this.z.l6 >= 0) {
            if (cyb.I.o() == this.j) {
                O0 = cyb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (cyb.O0(string3) != null && !cyb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (cyb.O0(string4) != null && cyb.O0(string4).o()) {
                    str = string4;
                }
                if (this.j) {
                    O0 = cyb.O0(str);
                } else {
                    O0 = cyb.O0(str2);
                }
            }
            c = 0;
            cyb.q(O0, false, this.j);
        } else {
            c = 0;
        }
        int i15 = bm.q(this.h)[c];
        n();
        o();
        p(this.h);
        u(1.0f);
    }

    public final void t() {
        boolean z;
        gw1 gw1Var = this.z;
        if (gw1Var.Ea == null && this.f == null && this.g == null) {
            if (gw1Var.Q7() && !goa.C0) {
                z = true;
            } else {
                z = false;
            }
            if (z || this.l) {
                this.l = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        cyb.G(a.b, false);
                    }
                    n();
                    o();
                }
                p(cyb.q0());
                u(1.0f);
            }
        }
    }

    public final void u(float f) {
        int i;
        int l;
        int i2;
        int l2;
        int i3;
        int l3;
        Bitmap bitmap;
        int i4;
        if (!this.b.isEmpty()) {
            int i5 = this.u;
            boolean Q7 = this.z.Q7();
            int i6 = -1;
            if (this.v) {
                l = -1;
            } else {
                if (Q7) {
                    i = cyb.za;
                } else {
                    i = cyb.Tc;
                }
                l = l(i, true);
            }
            if (this.v) {
                l2 = -1;
            } else {
                if (Q7) {
                    i2 = cyb.za;
                } else {
                    i2 = cyb.Uc;
                }
                l2 = l(i2, true);
            }
            if (this.v) {
                l3 = -1;
            } else {
                if (Q7) {
                    i3 = cyb.Ba;
                } else {
                    i3 = cyb.Uc;
                }
                l3 = l(i3, true);
            }
            if (!this.v) {
                if (Q7) {
                    i4 = cyb.Aa;
                } else {
                    i4 = cyb.Vc;
                }
                i6 = l(i4, true);
            }
            int i7 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i7 != 0) {
                i5 = hp2.f(f, this.s, i5);
                l = hp2.f(f, this.o, l);
                l2 = hp2.f(f, this.p, l2);
                l3 = hp2.f(f, this.q, l3);
                i6 = hp2.f(f, this.r, i6);
            }
            boolean z = this.v;
            vha vhaVar = this.c;
            if (!z) {
                vhaVar.i(1).c.a(i5);
                vhaVar.i(2).c.a(i5);
            }
            Paint c = c("paintChatActionText");
            if (c != null) {
                ((TextPaint) c).linkColor = l2;
                c("paintChatActionText").setColor(l);
                c("paintChatBotButton").setColor(l3);
            }
            cyb.A1(l, getDrawable("drawableMsgStickerCheck"));
            cyb.A1(l, getDrawable("drawableMsgStickerClock"));
            cyb.A1(l, getDrawable("drawableMsgStickerHalfCheck"));
            cyb.A1(l, getDrawable("drawableMsgStickerPinned"));
            cyb.A1(l, getDrawable("drawableMsgStickerReplies"));
            cyb.A1(l, getDrawable("drawableMsgStickerViews"));
            cyb.A1(i6, getDrawable("drawableBotInline"));
            cyb.A1(i6, getDrawable("drawableBotLink"));
            cyb.A1(i6, getDrawable("drawableBotLock"));
            cyb.A1(i6, getDrawable("drawable_botInvite"));
            cyb.A1(i6, getDrawable("drawableCommentSticker"));
            cyb.A1(i6, getDrawable("drawableGoIcon"));
            cyb.A1(i6, getDrawable("drawableReplyIcon"));
            cyb.A1(i6, getDrawable("drawableShareIcon"));
            Bitmap bitmap2 = null;
            if (i7 != 0) {
                bitmap = this.t;
            } else {
                bitmap = null;
            }
            vhaVar.getClass();
            if (i7 < 0) {
                bitmap2 = bitmap;
            }
            if (vhaVar.h == bitmap2 && (bitmap2 == null || vhaVar.i == f)) {
                return;
            }
            vhaVar.h = bitmap2;
            vhaVar.i = f;
            vhaVar.j++;
        }
    }

    @Override
    public final yxb h() {
        return this;
    }
}
