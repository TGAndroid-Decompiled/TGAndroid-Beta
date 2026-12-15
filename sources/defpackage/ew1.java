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
public final class ew1 implements cyb, bc7 {
    public SparseIntArray e;
    public f24 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public ca7 m;
    public ca7 n;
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
    public final yha c = new yha();
    public SparseIntArray d = new SparseIntArray();
    public final Rect x = new Rect();
    public final Rect y = new Rect();
    public boolean j = gyb.I.o();

    public ew1(gw1 gw1Var) {
        int i;
        int i2;
        nzb nzbVar;
        this.z = gw1Var;
        if (q(false)) {
            i = ((e) gw1Var).currentAccount;
            hh2 e = hh2.e(i);
            long j = gw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            nzb nzbVar2 = (nzb) longSparseArray.get(j);
            if (nzbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        nzbVar = new nzb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        nzbVar = new nzb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        nzbVar = new nzb(string, null);
                    }
                    nzbVar2 = nzbVar;
                    longSparseArray.put(j, nzbVar2);
                }
                nzbVar2 = null;
                longSparseArray.put(j, nzbVar2);
            }
            this.f = e.g(nzbVar2);
            i2 = ((e) gw1Var).currentAccount;
            TLRPC.WallPaper c = hh2.e(i2).c(gw1Var.l6);
            this.g = c;
            f24 f24Var = this.f;
            if (f24Var != null || c != null) {
                s(f24Var, c, false);
                bm.f3(new vc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            gyb.r1(true, true);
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
        return gyb.I.o();
    }

    @Override
    public final ColorFilter b() {
        return gyb.p3;
    }

    @Override
    public final Paint c(String str) {
        if (this.f == null && this.h == null && !this.l) {
            return null;
        }
        int i = gyb.a;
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
    public final yha d() {
        if (this.f == null && this.h == null && !this.l) {
            return gyb.X;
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
            return gyb.X.e();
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
        if (this.l && (x0 = gyb.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return gyb.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = gyb.am.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return gyb.v0(null, i, false);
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
            return gyb.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return gyb.v0(null, i, false);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable;
        }
        return gyb.q0();
    }

    public final void n() {
        Drawable ca7Var;
        for (Map.Entry entry : gyb.Vl.entrySet()) {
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
                    ca7Var = new ca7(0, false, false, this);
                    break;
                case 1:
                    ca7Var = new ca7(1, false, false, this);
                    break;
                case 2:
                    ca7Var = new ca7(1, false, true, this);
                    break;
                case 3:
                    ca7Var = new ca7(1, true, false, this);
                    break;
                case 4:
                    ca7Var = new ca7(0, true, true, this);
                    break;
                case 5:
                    ca7Var = new ca7(1, true, true, this);
                    break;
                case 6:
                    ca7Var = new ca7(0, false, true, this);
                    break;
                case 7:
                    ca7Var = new ca7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        ca7Var = constantState.newDrawable().mutate();
                    } else {
                        ca7Var = null;
                    }
                    if (ca7Var != null) {
                        int intValue = ((Integer) gyb.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            gyb.A1(i(intValue), ca7Var);
                            break;
                        }
                    }
                    break;
            }
            if (ca7Var != null) {
                this.a.put((String) entry.getKey(), ca7Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : gyb.Xl.entrySet()) {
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
            int intValue = ((Integer) gyb.Yl.get((String) entry.getKey())).intValue();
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

    public final void r(defpackage.f24 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.r(f24, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void s(f24 f24Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        ao7 ao7Var;
        int i;
        int indexOfKey;
        int i2;
        int i3;
        ArrayList arrayList;
        eyb eybVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        fyb fybVar;
        boolean z2;
        Drawable drawable2;
        int i4;
        char c;
        fyb O0;
        int i5;
        fyb O02;
        f24 f24Var2 = f24Var;
        gw1 gw1Var = this.z;
        if (gw1Var.Ea != null) {
            return;
        }
        this.f = f24Var2;
        this.g = wallPaper;
        if (gw1Var.fragmentView != null) {
            drawable = gw1Var.m1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof ao7) {
            ao7Var = (ao7) drawable;
        } else {
            ao7Var = null;
        }
        if (ao7Var != null) {
            i = ao7Var.g;
        } else {
            i = 0;
        }
        if ((f24Var2 == null || f24Var2.a) && wallPaper == null && (indexOfKey = gyb.dm.indexOfKey(gyb.Wc)) >= 0) {
            gyb.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (f24Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable q0 = gyb.q0();
            if (q0 instanceof ao7) {
                ((ao7) q0).x(i);
            }
            this.h = null;
            if (gyb.I.o() == this.j) {
                O02 = gyb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (gyb.O0(string) != null && !gyb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (gyb.O0(string2) != null && gyb.O0(string2).o()) {
                    str = string2;
                }
                if (this.j) {
                    O02 = gyb.O0(str);
                } else {
                    O02 = gyb.O0(str2);
                }
            }
            gyb.q(O02, false, this.j);
            p(this.h);
            this.l = false;
            t();
            return;
        }
        this.l = false;
        if (a.b != null) {
            gyb.G(a.b, false);
        }
        if (f24Var2 != null) {
            i2 = ((e) this.z).currentAccount;
            boolean z3 = this.j;
            ArrayList arrayList2 = f24Var2.f;
            fyb i6 = f24Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((e24) f24Var2.f.get(z3 ? 1 : 0)).d;
                i3 = 0;
                e24 e24Var = (e24) ((tr5) f24Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = e24Var.b(i7);
                TLRPC.TL_theme tL_theme = ((e24) f24Var2.f.get(z3 ? 1 : 0)).b;
                fyb fybVar2 = new fyb(gyb.O0(gyb.o0(b)));
                arrayList = arrayList2;
                eybVar = fybVar2.c(e24Var.a(), b, tL_theme, i2, true);
                fybVar2.u(eybVar.a);
                i6 = fybVar2;
            } else {
                i3 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                if (sparseArray != null) {
                    eybVar = (eyb) sparseArray.get(((e24) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    eybVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                sparseIntArray = gyb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                if (str3 != null) {
                    sparseIntArray = gyb.R0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((e24) arrayList.get(z3 ? 1 : 0)).g = strArr[i3];
            if (eybVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                eybVar.d(sparseIntArray, clone);
                nzb nzbVar = f24Var2.c;
                if (nzbVar != null && !TextUtils.isEmpty(nzbVar.b) && (fybVar = eybVar.b) != null && fybVar.b == null && !fybVar.o()) {
                    eyb.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = gyb.am;
            for (int i8 = i3; i8 < sparseIntArray2.size(); i8++) {
                int keyAt = sparseIntArray2.keyAt(i8);
                int valueAt = sparseIntArray2.valueAt(i8);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = gyb.Zl;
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
        if (!TextUtils.isEmpty(hh2.h(this.g))) {
            Drawable drawable3 = this.h;
            i5 = ((e) this.z).currentAccount;
            this.h = mv8.e(drawable3, i5, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = ba2.d(this.h, wallPaper, this.j);
        } else {
            if (f24Var2.a) {
                fyb d = f24.d(this.j);
                i4 = ((e) this.z).currentAccount;
                gyb.F(d, f24Var2.g(i4, this.j ? 1 : 0), ((e24) f24Var2.f.get(this.j ? 1 : 0)).g, i, i3);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int i10 = i(gyb.ye);
                int i11 = i(gyb.ze);
                int i12 = i(gyb.Ae);
                int i13 = i(gyb.Be);
                ao7 ao7Var2 = new ao7();
                ao7Var2.v(f24Var2.j(this.j ? 1 : 0).settings.intensity, ao7Var2.t);
                TLRPC.Document e = f24Var2.e();
                if (ao7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    ao7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    ao7Var2.L.p0(ao7Var2.M);
                    if (ao7Var2.N) {
                        ao7Var2.L.I();
                    }
                }
                ao7Var2.L.d0(vt5.b(e), "80_80", null, null, null, 0);
                ao7Var2.L.N(1);
                ao7Var2.L.M(1);
                ao7Var2.i();
                ao7Var2.q(true, i10, i11, i12, i13);
                ao7Var2.x(i);
                int f = ao7Var2.f();
                boolean z4 = this.j;
                q11 q11Var = new q11(this, ao7Var2, (byte) 19);
                e24 e24Var2 = (e24) f24Var2.f.get(z4 ? 1 : 0);
                if (e24Var2 != null && e24Var2.c != null) {
                    long h = f24Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = e24Var2.c.gift;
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
                    vt5 b2 = vt5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new m12(q11Var, h, (byte) 4);
                    ut5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                f24Var2 = f24Var;
                f24Var2.n(this.j ? 1 : 0, new aw1(this, f24Var2, z2, ao7Var2, f));
                drawable2 = ao7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (ao7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new zv1(ao7Var, (byte) 0));
                ofFloat.addListener(new cw1(ao7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable4 = this.h;
            if (drawable4 instanceof ao7) {
                ao7 ao7Var3 = (ao7) drawable4;
                ao7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new zv1(ao7Var3, (byte) 1));
                ofFloat2.addListener(new dw1(ao7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (f24Var2 == null && this.z.l6 >= 0) {
            if (gyb.I.o() == this.j) {
                O0 = gyb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (gyb.O0(string3) != null && !gyb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (gyb.O0(string4) != null && gyb.O0(string4).o()) {
                    str = string4;
                }
                if (this.j) {
                    O0 = gyb.O0(str);
                } else {
                    O0 = gyb.O0(str2);
                }
            }
            c = 0;
            gyb.q(O0, false, this.j);
        } else {
            c = 0;
        }
        int i17 = bm.q(this.h)[c];
        n();
        o();
        p(this.h);
        u(1.0f);
    }

    public final void t() {
        boolean z;
        gw1 gw1Var = this.z;
        if (gw1Var.Ea == null && this.f == null && this.g == null) {
            if (gw1Var.Q7() && !joa.C0) {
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
                        gyb.G(a.b, false);
                    }
                    n();
                    o();
                }
                p(gyb.q0());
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
                    i = gyb.za;
                } else {
                    i = gyb.Tc;
                }
                l = l(i, true);
            }
            if (this.v) {
                l2 = -1;
            } else {
                if (Q7) {
                    i2 = gyb.za;
                } else {
                    i2 = gyb.Uc;
                }
                l2 = l(i2, true);
            }
            if (this.v) {
                l3 = -1;
            } else {
                if (Q7) {
                    i3 = gyb.Ba;
                } else {
                    i3 = gyb.Uc;
                }
                l3 = l(i3, true);
            }
            if (!this.v) {
                if (Q7) {
                    i4 = gyb.Aa;
                } else {
                    i4 = gyb.Vc;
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
            yha yhaVar = this.c;
            if (!z) {
                yhaVar.i(1).c.a(i5);
                yhaVar.i(2).c.a(i5);
            }
            Paint c = c("paintChatActionText");
            if (c != null) {
                ((TextPaint) c).linkColor = l2;
                c("paintChatActionText").setColor(l);
                c("paintChatBotButton").setColor(l3);
            }
            gyb.A1(l, getDrawable("drawableMsgStickerCheck"));
            gyb.A1(l, getDrawable("drawableMsgStickerClock"));
            gyb.A1(l, getDrawable("drawableMsgStickerHalfCheck"));
            gyb.A1(l, getDrawable("drawableMsgStickerPinned"));
            gyb.A1(l, getDrawable("drawableMsgStickerReplies"));
            gyb.A1(l, getDrawable("drawableMsgStickerViews"));
            gyb.A1(i6, getDrawable("drawableBotInline"));
            gyb.A1(i6, getDrawable("drawableBotLink"));
            gyb.A1(i6, getDrawable("drawableBotLock"));
            gyb.A1(i6, getDrawable("drawable_botInvite"));
            gyb.A1(i6, getDrawable("drawableCommentSticker"));
            gyb.A1(i6, getDrawable("drawableGoIcon"));
            gyb.A1(i6, getDrawable("drawableReplyIcon"));
            gyb.A1(i6, getDrawable("drawableShareIcon"));
            Bitmap bitmap2 = null;
            if (i7 != 0) {
                bitmap = this.t;
            } else {
                bitmap = null;
            }
            yhaVar.getClass();
            if (i7 < 0) {
                bitmap2 = bitmap;
            }
            if (yhaVar.h == bitmap2 && (bitmap2 == null || yhaVar.i == f)) {
                return;
            }
            yhaVar.h = bitmap2;
            yhaVar.i = f;
            yhaVar.j++;
        }
    }

    @Override
    public final cyb h() {
        return this;
    }
}
