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
public final class mv1 implements ysb, y87 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final ov1 G;
    public SparseIntArray e;
    public n04 f;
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
    public z67 t;
    public z67 u;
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
    public boolean q = ctb.I.o();

    public mv1(ov1 ov1Var) {
        int i;
        int i2;
        fub fubVar;
        this.G = ov1Var;
        if (p(false)) {
            i = ((e) ov1Var).currentAccount;
            dg2 e = dg2.e(i);
            long j = ov1Var.l6;
            LongSparseArray longSparseArray = e.h;
            fub fubVar2 = (fub) longSparseArray.get(j);
            if (fubVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        fubVar = new fub(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        fubVar = new fub(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        fubVar = new fub(string, null);
                    }
                    fubVar2 = fubVar;
                    longSparseArray.put(j, fubVar2);
                }
                fubVar2 = null;
                longSparseArray.put(j, fubVar2);
            }
            this.f = e.g(fubVar2);
            i2 = ((e) ov1Var).currentAccount;
            TLRPC.WallPaper c = dg2.e(i2).c(ov1Var.l6);
            this.g = c;
            n04 n04Var = this.f;
            if (n04Var != null || c != null) {
                r(n04Var, c, false);
                gl.d3(new jc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            ctb.r1(true, true);
            return;
        }
        gl.d3(new jc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return ctb.w0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return ctb.w0(null, i, false);
    }

    @Override
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.q;
        }
        return ctb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h != null && (bitmap = this.j) != null && (bitmapShader = this.n) != null) {
            boolean z = this.p;
            Matrix matrix = this.c;
            if (z) {
                ctb.r(this.k, this.o, matrix, i, i2, f, f2);
                return;
            } else {
                ctb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
                return;
            }
        }
        ctb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return ctb.v3;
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
            return ctb.b1();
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
        if (this.s && (y0 = ctb.y0(i, this)) != null) {
            return y0.intValue();
        }
        if (this.f == null) {
            return ctb.w0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = ctb.im.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return ctb.w0(null, i, false);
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
        return ctb.s0();
    }

    public final void m() {
        Drawable z67Var;
        for (Map.Entry entry : ctb.dm.entrySet()) {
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
                    z67Var = new z67(0, false, false, this);
                    break;
                case 1:
                    z67Var = new z67(1, false, false, this);
                    break;
                case 2:
                    z67Var = new z67(1, false, true, this);
                    break;
                case 3:
                    z67Var = new z67(1, true, false, this);
                    break;
                case 4:
                    z67Var = new z67(0, true, true, this);
                    break;
                case 5:
                    z67Var = new z67(1, true, true, this);
                    break;
                case 6:
                    z67Var = new z67(0, false, true, this);
                    break;
                case 7:
                    z67Var = new z67(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        z67Var = constantState.newDrawable().mutate();
                    } else {
                        z67Var = null;
                    }
                    if (z67Var != null) {
                        int intValue = ((Integer) ctb.em.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            ctb.A1(i(intValue), z67Var);
                            break;
                        }
                    }
                    break;
            }
            if (z67Var != null) {
                this.a.put((String) entry.getKey(), z67Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : ctb.fm.entrySet()) {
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
            int intValue = ((Integer) ctb.gm.get((String) entry.getKey())).intValue();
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

    public final void q(defpackage.n04 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.q(n04, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void r(n04 n04Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        tk7 tk7Var;
        int i;
        int indexOfKey;
        int i2;
        int i3;
        ArrayList arrayList;
        atb atbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        btb btbVar;
        boolean z2;
        Drawable drawable2;
        int i4;
        char c;
        btb O0;
        int i5;
        btb O02;
        n04 n04Var2 = n04Var;
        ov1 ov1Var = this.G;
        if (ov1Var.Ba != null) {
            return;
        }
        this.f = n04Var2;
        this.g = wallPaper;
        if (ov1Var.fragmentView != null) {
            drawable = ov1Var.m1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof tk7) {
            tk7Var = (tk7) drawable;
        } else {
            tk7Var = null;
        }
        if (tk7Var != null) {
            i = tk7Var.i;
        } else {
            i = 0;
        }
        if ((n04Var2 == null || n04Var2.a) && wallPaper == null && (indexOfKey = ctb.lm.indexOfKey(ctb.cd)) >= 0) {
            ctb.lm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (n04Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = ctb.s0();
            if (s0 instanceof tk7) {
                ((tk7) s0).t(i);
            }
            this.h = null;
            if (ctb.I.o() == this.q) {
                O02 = ctb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (ctb.O0(string) != null && !ctb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (ctb.O0(string2) != null && ctb.O0(string2).o()) {
                    str = string2;
                }
                if (this.q) {
                    O02 = ctb.O0(str);
                } else {
                    O02 = ctb.O0(str2);
                }
            }
            ctb.t(O02, false, this.q);
            o(this.h);
            this.s = false;
            s();
            return;
        }
        this.s = false;
        if (a.b != null) {
            ctb.J(a.b, false);
        }
        if (n04Var2 != null) {
            i2 = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = n04Var2.f;
            btb i6 = n04Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((m04) n04Var2.f.get(z3 ? 1 : 0)).d;
                i3 = 0;
                m04 m04Var = (m04) ((io5) n04Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = m04Var.b(i7);
                TLRPC.TL_theme tL_theme = ((m04) n04Var2.f.get(z3 ? 1 : 0)).b;
                btb btbVar2 = new btb(ctb.O0(ctb.q0(b)));
                arrayList = arrayList2;
                atbVar = btbVar2.c(m04Var.a(), b, tL_theme, i2, true);
                btbVar2.u(atbVar.a);
                i6 = btbVar2;
            } else {
                i3 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                if (sparseArray != null) {
                    atbVar = (atb) sparseArray.get(((m04) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    atbVar = null;
                }
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                sparseIntArray = ctb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                if (str3 != null) {
                    sparseIntArray = ctb.R0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((m04) arrayList.get(z3 ? 1 : 0)).g = strArr[i3];
            if (atbVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                atbVar.d(sparseIntArray, clone);
                fub fubVar = n04Var2.c;
                if (fubVar != null && !TextUtils.isEmpty(fubVar.b) && (btbVar = atbVar.b) != null && btbVar.b == null && !btbVar.o()) {
                    atb.g(clone);
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = ctb.im;
            for (int i8 = i3; i8 < sparseIntArray2.size(); i8++) {
                int keyAt = sparseIntArray2.keyAt(i8);
                int valueAt = sparseIntArray2.valueAt(i8);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = ctb.hm;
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
            this.h = dr8.e(drawable3, i5, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = h92.d(this.h, wallPaper, this.q);
        } else {
            if (n04Var2.a) {
                btb d = n04.d(this.q);
                i4 = ((e) this.G).currentAccount;
                ctb.I(d, n04Var2.g(i4, this.q ? 1 : 0), ((m04) n04Var2.f.get(this.q ? 1 : 0)).g, i, i3);
                drawable2 = new ColorDrawable(-16777216);
            } else {
                int i10 = i(ctb.Ee);
                int i11 = i(ctb.Fe);
                int i12 = i(ctb.Ge);
                int i13 = i(ctb.He);
                tk7 tk7Var2 = new tk7();
                tk7Var2.r(n04Var2.j(this.q ? 1 : 0).settings.intensity, tk7Var2.u);
                TLRPC.Document e = n04Var2.e();
                if (tk7Var2.y == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    tk7Var2.y = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    WeakReference weakReference = tk7Var2.c;
                    if (weakReference != null) {
                        tk7Var2.y.p0((View) weakReference.get());
                    }
                    if (tk7Var2.T) {
                        tk7Var2.y.I();
                    }
                }
                tk7Var2.y.d0(jq5.b(e), "80_80", null, null, null, 0);
                tk7Var2.y.N(1);
                tk7Var2.y.M(1);
                tk7Var2.n(true, i10, i11, i12, i13);
                tk7Var2.t(i);
                int f = tk7Var2.f();
                boolean z4 = this.q;
                t01 t01Var = new t01(this, tk7Var2, (byte) 19);
                m04 m04Var2 = (m04) n04Var2.f.get(z4 ? 1 : 0);
                if (m04Var2 != null && m04Var2.c != null) {
                    long h = n04Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = m04Var2.c.gift;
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
                    jq5 b2 = jq5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new u02(t01Var, h, (byte) 4);
                    iq5.z().I(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                n04Var2 = n04Var;
                n04Var2.n(this.q ? 1 : 0, new iv1(this, n04Var2, z2, tk7Var2, f));
                drawable2 = tk7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (tk7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new hv1(tk7Var, (byte) 0));
                ofFloat.addListener(new kv1(tk7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable4 = this.h;
            if (drawable4 instanceof tk7) {
                tk7 tk7Var3 = (tk7) drawable4;
                tk7Var3.q(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new hv1(tk7Var3, (byte) 1));
                ofFloat2.addListener(new lv1(tk7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (n04Var2 == null && this.G.l6 >= 0) {
            if (ctb.I.o() == this.q) {
                O0 = ctb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (ctb.O0(string3) != null && !ctb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (ctb.O0(string4) != null && ctb.O0(string4).o()) {
                    str = string4;
                }
                if (this.q) {
                    O0 = ctb.O0(str);
                } else {
                    O0 = ctb.O0(str2);
                }
            }
            c = 0;
            ctb.t(O0, false, this.q);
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
            if (ov1Var.S7() && !vja.D0) {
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
                        ctb.J(a.b, false);
                    }
                    m();
                    n();
                }
                o(ctb.s0());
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
                    i = ctb.Fa;
                } else {
                    i = ctb.Zc;
                }
                a = a(i, true);
            }
            if (this.C) {
                a2 = -1;
            } else {
                if (S7) {
                    i2 = ctb.Fa;
                } else {
                    i2 = ctb.ad;
                }
                a2 = a(i2, true);
            }
            if (this.C) {
                a3 = -1;
            } else {
                if (S7) {
                    i3 = ctb.Ha;
                } else {
                    i3 = ctb.ad;
                }
                a3 = a(i3, true);
            }
            if (!this.C) {
                if (S7) {
                    i4 = ctb.Ga;
                } else {
                    i4 = ctb.bd;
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
            ctb.A1(a, getDrawable("drawableMsgStickerCheck"));
            ctb.A1(a, getDrawable("drawableMsgStickerClock"));
            ctb.A1(a, getDrawable("drawableMsgStickerHalfCheck"));
            ctb.A1(a, getDrawable("drawableMsgStickerPinned"));
            ctb.A1(a, getDrawable("drawableMsgStickerReplies"));
            ctb.A1(a, getDrawable("drawableMsgStickerViews"));
            ctb.A1(i6, getDrawable("drawableBotInline"));
            ctb.A1(i6, getDrawable("drawableBotLink"));
            ctb.A1(i6, getDrawable("drawableBotLock"));
            ctb.A1(i6, getDrawable("drawable_botInvite"));
            ctb.A1(i6, getDrawable("drawableCommentSticker"));
            ctb.A1(i6, getDrawable("drawableGoIcon"));
            ctb.A1(i6, getDrawable("drawableReplyIcon"));
            ctb.A1(i6, getDrawable("drawableShareIcon"));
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
