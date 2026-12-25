package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
public final class ux1 implements z6c, oi7 {
    public final wx1 B;
    public SparseIntArray e;
    public f64 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public boolean m;
    public boolean n;
    public qg7 o;
    public qg7 p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public Bitmap v;
    public int w;
    public boolean x;
    public boolean y;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final mqa c = new mqa();
    public SparseIntArray d = new SparseIntArray();
    public final Rect z = new Rect();
    public final Rect A = new Rect();
    public boolean j = d7c.I.o();

    public ux1(wx1 wx1Var) {
        int i;
        int i2;
        k8c k8cVar;
        this.B = wx1Var;
        if (q(false)) {
            i = ((e) wx1Var).currentAccount;
            mj2 e = mj2.e(i);
            long j = wx1Var.p6;
            LongSparseArray longSparseArray = e.h;
            k8c k8cVar2 = (k8c) longSparseArray.get(j);
            if (k8cVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        k8cVar = new k8c(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        k8cVar = new k8c(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        k8cVar = new k8c(string, null);
                    }
                    k8cVar2 = k8cVar;
                    longSparseArray.put(j, k8cVar2);
                }
                k8cVar2 = null;
                longSparseArray.put(j, k8cVar2);
            }
            this.f = e.g(k8cVar2);
            i2 = ((e) wx1Var).currentAccount;
            TLRPC.WallPaper c = mj2.e(i2).c(wx1Var.p6);
            this.g = c;
            f64 f64Var = this.f;
            if (f64Var != null || c != null) {
                t(f64Var, c, false);
                cn.g3(new wd((byte) 18));
            }
        }
        u();
        if (ThemeEditorView.p == null) {
            d7c.s1(true, true);
            return;
        }
        cn.g3(new wd((byte) 18));
    }

    @Override
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        if (sparseIntArray != null && sparseIntArray.size() > 0) {
            return this.j;
        }
        return d7c.I.o();
    }

    @Override
    public final ColorFilter b() {
        return d7c.p3;
    }

    @Override
    public final Paint c(String str) {
        f64 f64Var = this.f;
        HashMap hashMap = this.b;
        if (f64Var == null && this.h == null && !this.l) {
            if (this.n && d7c.N0(str) == 0) {
                return (Paint) hashMap.get(str);
            }
            return null;
        }
        int N0 = d7c.N0(str);
        if (N0 != 0) {
            return this.c.c(N0);
        }
        return (Paint) hashMap.get(str);
    }

    @Override
    public final mqa d() {
        if (this.f == null && this.h == null && !this.l) {
            return d7c.X;
        }
        return this.c;
    }

    @Override
    public final boolean e() {
        return xwa.B0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        if (this.h == null && !this.l) {
            return d7c.X.e();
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
    public final int h(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = d7c.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return d7c.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = d7c.am.get(i);
        if (i2 >= 0 && (indexOfKey = this.d.indexOfKey(i2)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return d7c.v0(null, i, false);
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
            return d7c.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        if (sparseIntArray2 != null && (indexOfKey = sparseIntArray2.indexOfKey(i)) >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        return d7c.v0(null, i, false);
    }

    public final int l(int i, int i2) {
        if (this.x) {
            return -1;
        }
        if (!xwa.B0) {
            i = i2;
        }
        return k(i, true);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable;
        }
        return d7c.r0();
    }

    public final void n() {
        Drawable qg7Var;
        this.m = xwa.B0;
        for (Map.Entry entry : d7c.Vl.entrySet()) {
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
                    qg7Var = new qg7(0, false, false, this);
                    break;
                case 1:
                    qg7Var = new qg7(1, false, false, this);
                    break;
                case 2:
                    qg7Var = new qg7(1, false, true, this);
                    break;
                case 3:
                    qg7Var = new qg7(1, true, false, this);
                    break;
                case 4:
                    qg7Var = new qg7(0, true, true, this);
                    break;
                case 5:
                    qg7Var = new qg7(1, true, true, this);
                    break;
                case 6:
                    qg7Var = new qg7(0, false, true, this);
                    break;
                case 7:
                    qg7Var = new qg7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    if (constantState != null) {
                        qg7Var = constantState.newDrawable().mutate();
                    } else {
                        qg7Var = null;
                    }
                    if (qg7Var != null) {
                        int intValue = ((Integer) d7c.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            d7c.B1(d7c.u0(intValue, this), qg7Var);
                            break;
                        }
                    }
                    break;
            }
            if (qg7Var != null) {
                this.a.put((String) entry.getKey(), qg7Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : d7c.Xl.entrySet()) {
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
            int intValue = ((Integer) d7c.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(d7c.u0(intValue, this));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(Drawable drawable) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        ef9 ef9Var;
        Bitmap bitmap;
        int i;
        float f3;
        float f4;
        float f5;
        float f6;
        int i2;
        Drawable drawable2 = drawable;
        if (this.B.Ka != null) {
            return;
        }
        int i3 = cn.q(drawable2)[0];
        int k = k(d7c.Wc, false);
        int i4 = d7c.sd;
        int k2 = k(i4, false);
        if (k != 0 && this.g == null) {
            i3 = k;
        }
        boolean z3 = xwa.B0;
        if (z3) {
            i3 = mr2.l(k(d7c.ya, false), k(d7c.oa, false));
        }
        this.w = i3;
        if (drawable2 instanceof dc2) {
            dc2 dc2Var = (dc2) drawable2;
            if (dc2Var.f == null) {
                f = dc2Var.d;
            } else {
                f = 0.0f;
            }
            drawable2 = dc2Var.c(false);
        } else {
            f = 0.0f;
        }
        if (!z3 && ((drawable2 instanceof pu7) || (drawable2 instanceof BitmapDrawable))) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        f64 f64Var = this.f;
        if (f64Var != null && f64Var.h() != null && this.j) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = this.x;
        this.y = z4;
        if (z4) {
            if (drawable2 instanceof BitmapDrawable) {
                Bitmap bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                int i5 = 40;
                if (bitmap2.getWidth() > bitmap2.getHeight()) {
                    i2 = (int) ((40.0f / bitmap2.getWidth()) * bitmap2.getHeight());
                } else {
                    i5 = (int) ((40.0f / bitmap2.getHeight()) * bitmap2.getWidth());
                    i2 = 40;
                }
                bitmap = Bitmap.createBitmap(i5, i2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmap);
                f2 = 0.0f;
                int width = bitmap2.getWidth();
                int height = bitmap2.getHeight();
                Rect rect = this.z;
                rect.set(0, 0, width, height);
                Rect rect2 = this.A;
                rect2.set(0, 0, i5, i2);
                canvas.drawBitmap(bitmap2, rect, rect2, (Paint) null);
                Utilities.blurBitmap(bitmap, 3);
                canvas.drawColor(mr2.p(-16777216, (int) (f * 255.0f)));
                ef9Var = null;
            } else {
                f2 = 0.0f;
                pu7 pu7Var = (pu7) drawable2;
                bitmap = pu7Var.h;
                int i6 = j5b.W;
                ef9Var = new ef9(pu7Var, (byte) 15);
                if (z2) {
                    bitmap = Bitmap.createBitmap(bitmap);
                    new Canvas(bitmap).drawColor(-870178270);
                }
            }
        } else {
            f2 = 0.0f;
            ef9Var = null;
            bitmap = null;
        }
        mqa mqaVar = this.c;
        mqaVar.h(bitmap, ef9Var);
        mqaVar.i(1).c.a(i3);
        mqaVar.i(2).c.a(i3);
        if (this.x) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (drawable2 instanceof pu7) {
                float f7 = -0.06f;
                if (((pu7) drawable2).s >= f2) {
                    colorMatrix.setSaturation(1.6f);
                    if (this.j) {
                        f6 = 0.97f;
                    } else {
                        f6 = 0.92f;
                    }
                    cn.p2(colorMatrix, f6);
                    if (this.j) {
                        f7 = 0.12f;
                    }
                    cn.h(colorMatrix, f7);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (this.j) {
                        f5 = 0.4f;
                    } else {
                        f5 = 0.8f;
                    }
                    cn.p2(colorMatrix, f5);
                    if (this.j) {
                        f7 = 0.08f;
                    }
                    cn.h(colorMatrix, f7);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (this.j) {
                    f3 = 0.9f;
                } else {
                    f3 = 0.84f;
                }
                cn.p2(colorMatrix, f3);
                if (this.j) {
                    f4 = 0.04f;
                } else {
                    f4 = 0.06f;
                }
                cn.h(colorMatrix, f4);
            }
            mqaVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            cn.i(colorMatrix2, 0.26f);
            cn.p2(colorMatrix2, 0.92f);
            mqaVar.f(2, colorMatrix2, 255);
        } else {
            mqaVar.f(1, null, 255);
            mqaVar.f(2, null, 255);
        }
        if (this.y) {
            ColorMatrix colorMatrix3 = new ColorMatrix();
            cn.i(colorMatrix3, 2.5f);
            cn.p2(colorMatrix3, 0.75f);
            i = 3;
            mqaVar.f(3, colorMatrix3, 64);
        } else {
            i = 3;
            mqaVar.f(3, null, 255);
        }
        if (k2 == 0) {
            k2 = h(i4);
        }
        mqaVar.i(i).c.a(k2);
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        wx1 wx1Var = this.B;
        if (wx1Var.h == null) {
            if (z) {
                if (wx1Var.e == null && (user = wx1Var.f) != null && !user.bot) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void r() {
        for (Map.Entry entry : this.a.entrySet()) {
            int intValue = ((Integer) d7c.Wl.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !(entry.getValue() instanceof qg7)) {
                String str = (String) entry.getKey();
                str.getClass();
                char c = 65535;
                switch (str.hashCode()) {
                    case -2139541533:
                        if (str.equals("drawableBotLink")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -2139536108:
                        if (str.equals("drawableBotLock")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1942023314:
                        if (str.equals("drawableMsgStickerCheck")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -1941894540:
                        if (str.equals("drawableMsgStickerClock")) {
                            c = 3;
                            break;
                        }
                        break;
                    case -1924445996:
                        if (str.equals("drawableMsgStickerViews")) {
                            c = 4;
                            break;
                        }
                        break;
                    case -1916404242:
                        if (str.equals("drawableMsgStickerReplies")) {
                            c = 5;
                            break;
                        }
                        break;
                    case -1681364486:
                        if (str.equals("drawableShareIcon")) {
                            c = 6;
                            break;
                        }
                        break;
                    case -1048398513:
                        if (str.equals("drawable_botInvite")) {
                            c = 7;
                            break;
                        }
                        break;
                    case -820086244:
                        if (str.equals("drawableCommentSticker")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case -533024891:
                        if (str.equals("drawableReplyIcon")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case -366942213:
                        if (str.equals("drawableMsgStickerHalfCheck")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 300200498:
                        if (str.equals("drawableMsgStickerPinned")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 349964223:
                        if (str.equals("drawableGoIcon")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 1108593730:
                        if (str.equals("drawableBotInline")) {
                            c = '\r';
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case '\b':
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        break;
                    default:
                        d7c.B1(d7c.u0(intValue, this), (Drawable) entry.getValue());
                        continue;
                }
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int intValue2 = ((Integer) d7c.Yl.get((String) entry2.getKey())).intValue();
            if (intValue2 >= 0) {
                String str2 = (String) entry2.getKey();
                if (!"paintChatActionText".equals(str2) && !"paintChatBotButton".equals(str2)) {
                    ((Paint) entry2.getValue()).setColor(d7c.u0(intValue2, this));
                }
            }
        }
    }

    public final void s(defpackage.f64 r14, org.telegram.tgnet.TLRPC.WallPaper r15, boolean r16, java.lang.Boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ux1.s(f64, org.telegram.tgnet.TLRPC$WallPaper, boolean, java.lang.Boolean, boolean):void");
    }

    public final void t(f64 f64Var, TLRPC.WallPaper wallPaper, boolean z) {
        Drawable drawable;
        pu7 pu7Var;
        int i;
        int indexOfKey;
        int i2;
        int i3;
        int i4;
        int i5;
        b7c b7cVar;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        c7c c7cVar;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        boolean z2;
        Drawable drawable2;
        int i6;
        char c;
        c7c Q0;
        int i7;
        c7c Q02;
        f64 f64Var2 = f64Var;
        wx1 wx1Var = this.B;
        if (wx1Var.Ka != null) {
            return;
        }
        this.f = f64Var2;
        this.g = wallPaper;
        if (wx1Var.fragmentView != null) {
            drawable = wx1Var.q1.getBackgroundImage();
        } else {
            drawable = null;
        }
        if (drawable instanceof pu7) {
            pu7Var = (pu7) drawable;
        } else {
            pu7Var = null;
        }
        if (pu7Var != null) {
            i = pu7Var.g;
        } else {
            i = 0;
        }
        if ((f64Var2 == null || f64Var2.a) && wallPaper == null && (indexOfKey = d7c.dm.indexOfKey(d7c.Wc)) >= 0) {
            d7c.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (f64Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = d7c.r0();
            if (r0 instanceof pu7) {
                ((pu7) r0).x(i);
            }
            this.h = null;
            if (d7c.I.o() == this.j) {
                Q02 = d7c.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (d7c.Q0(string) != null && !d7c.Q0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (d7c.Q0(string2) != null && d7c.Q0(string2).o()) {
                    str = string2;
                }
                if (this.j) {
                    Q02 = d7c.Q0(str);
                } else {
                    Q02 = d7c.Q0(str2);
                }
            }
            d7c.q(Q02, false, this.j);
            p(this.h);
            this.l = false;
            u();
            return;
        }
        this.l = false;
        if (a.b != null) {
            d7c.H(a.b, false);
        }
        if (f64Var2 != null) {
            i2 = ((e) this.B).currentAccount;
            boolean z3 = this.j;
            i3 = 2;
            ArrayList arrayList = f64Var2.f;
            i4 = -16777216;
            c7c j = f64Var2.j(z3 ? 1 : 0);
            if (j == null) {
                int i8 = ((e64) f64Var2.f.get(z3 ? 1 : 0)).d;
                i5 = 0;
                e64 e64Var = (e64) ((ox5) f64Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = e64Var.b(i8);
                TLRPC.TL_theme tL_theme = ((e64) f64Var2.f.get(z3 ? 1 : 0)).b;
                c7c c7cVar2 = new c7c(d7c.Q0(d7c.p0(b)));
                b7c c2 = c7cVar2.c(e64Var.a(), b, tL_theme, i2, true);
                c7cVar2.u(c2.a);
                b7cVar = c2;
                j = c7cVar2;
            } else {
                i5 = 0;
                SparseArray sparseArray = j.e0;
                if (sparseArray != null) {
                    b7cVar = (b7c) sparseArray.get(((e64) arrayList.get(z3 ? 1 : 0)).e);
                } else {
                    b7cVar = null;
                }
            }
            String[] strArr = new String[1];
            if (j.b != null) {
                sparseIntArray = d7c.T0(new File(j.b), null, strArr);
            } else {
                String str3 = j.d;
                if (str3 != null) {
                    sparseIntArray = d7c.T0(null, str3, strArr);
                } else {
                    sparseIntArray = new SparseIntArray();
                }
            }
            ((e64) arrayList.get(z3 ? 1 : 0)).g = strArr[i5];
            if (b7cVar != null) {
                SparseIntArray clone = sparseIntArray.clone();
                b7cVar.d(sparseIntArray, clone);
                k8c k8cVar = f64Var2.c;
                if (k8cVar != null && !TextUtils.isEmpty(k8cVar.b) && (c7cVar = b7cVar.b) != null && c7cVar.b == null && !c7cVar.o()) {
                    b7c.g(clone);
                    int i9 = d7c.Fa;
                    int i10 = b7cVar.c;
                    TL_stars.TL_starGiftUnique h = f64Var2.h();
                    if (h == null) {
                        stargiftattributebackdrop = null;
                    } else {
                        stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) zfb.i(h.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    }
                    float[] fArr = new float[3];
                    if (stargiftattributebackdrop != null) {
                        i10 = stargiftattributebackdrop.center_color;
                    }
                    mr2.j(i10 | (-16777216), fArr);
                    float f = fArr[1];
                    if (f > 0.06f) {
                        fArr[1] = Utilities.i(f * 1.6f, 0.7f, 0.4f);
                    }
                    fArr[2] = 0.945f;
                    clone.put(i9, mr2.a(fArr));
                }
                sparseIntArray = clone;
            }
            SparseIntArray sparseIntArray2 = d7c.am;
            for (int i11 = i5; i11 < sparseIntArray2.size(); i11++) {
                int keyAt = sparseIntArray2.keyAt(i11);
                int valueAt = sparseIntArray2.valueAt(i11);
                if (sparseIntArray.indexOfKey(keyAt) < 0 && (indexOfKey2 = sparseIntArray.indexOfKey(valueAt)) >= 0) {
                    sparseIntArray.put(keyAt, sparseIntArray.valueAt(indexOfKey2));
                }
            }
            int[] iArr = d7c.Zl;
            for (int i12 = i5; i12 < iArr.length; i12++) {
                if (sparseIntArray.indexOfKey(i12) < 0) {
                    sparseIntArray.put(i12, iArr[i12]);
                }
            }
            this.d = sparseIntArray;
        } else {
            this.d = new SparseIntArray();
            i5 = 0;
            i3 = 2;
            i4 = -16777216;
        }
        if (!TextUtils.isEmpty(mj2.h(this.g))) {
            Drawable drawable3 = this.h;
            i7 = ((e) this.B).currentAccount;
            this.h = s29.e(drawable3, i7, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = dc2.d(this.h, wallPaper, this.j);
        } else {
            if (f64Var2.a) {
                c7c d = f64.d(this.j);
                i6 = ((e) this.B).currentAccount;
                d7c.G(d, f64Var2.g(i6, this.j ? 1 : 0), ((e64) f64Var2.f.get(this.j ? 1 : 0)).g, i, i5);
                drawable2 = new ColorDrawable(i4);
            } else {
                int h2 = h(d7c.ye);
                int h3 = h(d7c.ze);
                int h4 = h(d7c.Ae);
                int h5 = h(d7c.Be);
                pu7 pu7Var2 = new pu7();
                pu7Var2.v(f64Var2.k(this.j ? 1 : 0).settings.intensity, pu7Var2.t);
                TLRPC.Document e = f64Var2.e();
                if (pu7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    pu7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    pu7Var2.L.o0(pu7Var2.M);
                    if (pu7Var2.N) {
                        pu7Var2.L.H();
                    }
                }
                pu7Var2.L.c0(tz5.b(e), "80_80", null, null, null, 0);
                pu7Var2.L.M(1);
                pu7Var2.L.L(1);
                pu7Var2.i();
                pu7Var2.q(true, h2, h3, h4, h5);
                pu7Var2.x(i);
                int f2 = pu7Var2.f();
                boolean z4 = this.j;
                e31 e31Var = new e31(this, pu7Var2, (byte) 19);
                e64 e64Var2 = (e64) f64Var2.f.get(z4 ? 1 : 0);
                if (e64Var2 != null && e64Var2.c != null) {
                    long i13 = f64Var2.i(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = e64Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList2 = starGift.attributes;
                    if (arrayList2 != null && document == null) {
                        int size = arrayList2.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList2.get(i14);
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
                    tz5 b2 = tz5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.c0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.k1 = new j32(e31Var, i13, (byte) 4);
                    sz5.z().J(imageReceiver2, null);
                } else {
                    z2 = z4 ? 1 : 0;
                }
                f64Var2 = f64Var;
                f64Var2.o(this.j ? 1 : 0, new qx1(this, f64Var2, z2, pu7Var2, f2));
                drawable2 = pu7Var2;
            }
            this.h = drawable2;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (pu7Var != null) {
                float[] fArr2 = new float[i3];
                
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr2);
                ofFloat.addUpdateListener(new px1(pu7Var, (byte) 0));
                ofFloat.addListener(new sx1(pu7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable4 = this.h;
            if (drawable4 instanceof pu7) {
                pu7 pu7Var3 = (pu7) drawable4;
                pu7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new px1(pu7Var3, (byte) 1));
                ofFloat2.addListener(new tx1(pu7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (f64Var2 == null && this.B.p6 >= 0) {
            if (d7c.I.o() == this.j) {
                Q0 = d7c.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (d7c.Q0(string3) != null && !d7c.Q0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (d7c.Q0(string4) != null && d7c.Q0(string4).o()) {
                    str = string4;
                }
                if (this.j) {
                    Q0 = d7c.Q0(str);
                } else {
                    Q0 = d7c.Q0(str2);
                }
            }
            c = 0;
            d7c.q(Q0, false, this.j);
        } else {
            c = 0;
        }
        int i17 = cn.q(this.h)[c];
        n();
        o();
        p(this.h);
        v(1.0f);
    }

    public final void u() {
        boolean z;
        if (this.B.Ka == null) {
            if (this.f == null && this.g == null) {
                boolean z2 = xwa.B0;
                if (z2 && !z2) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z3 = this.l;
                if (!z) {
                    if (!z3) {
                        if (this.n) {
                            r();
                            return;
                        }
                        return;
                    }
                } else if (z3 && !this.a.isEmpty()) {
                    r();
                    if (this.e == null) {
                        p(d7c.r0());
                        v(1.0f);
                        return;
                    }
                    return;
                }
                this.l = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        d7c.H(a.b, false);
                    }
                    n();
                    o();
                }
                p(d7c.r0());
                v(1.0f);
            } else if (this.a.isEmpty()) {
            } else {
                if (this.m == xwa.B0) {
                    r();
                    return;
                }
                n();
                o();
                p(this.h);
                v(1.0f);
            }
        }
    }

    public final void v(float f) {
        Bitmap bitmap;
        if (!this.b.isEmpty()) {
            int i = this.w;
            int i2 = d7c.za;
            int l = l(i2, d7c.Tc);
            int i3 = d7c.Uc;
            int l2 = l(i2, i3);
            int l3 = l(d7c.Ba, i3);
            int l4 = l(d7c.Aa, d7c.Vc);
            int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i4 != 0) {
                i = mr2.f(f, this.u, i);
                l = mr2.f(f, this.q, l);
                l2 = mr2.f(f, this.r, l2);
                l3 = mr2.f(f, this.s, l3);
                l4 = mr2.f(f, this.t, l4);
            }
            boolean z = this.x;
            mqa mqaVar = this.c;
            if (!z) {
                mqaVar.i(1).c.a(i);
                mqaVar.i(2).c.a(i);
            }
            Paint c = c("paintChatActionText");
            if (c != null) {
                ((TextPaint) c).linkColor = l2;
                c("paintChatActionText").setColor(l);
                c("paintChatBotButton").setColor(l3);
            }
            d7c.B1(l, getDrawable("drawableMsgStickerCheck"));
            d7c.B1(l, getDrawable("drawableMsgStickerClock"));
            d7c.B1(l, getDrawable("drawableMsgStickerHalfCheck"));
            d7c.B1(l, getDrawable("drawableMsgStickerPinned"));
            d7c.B1(l, getDrawable("drawableMsgStickerReplies"));
            d7c.B1(l, getDrawable("drawableMsgStickerViews"));
            d7c.B1(l4, getDrawable("drawableBotInline"));
            d7c.B1(l4, getDrawable("drawableBotLink"));
            d7c.B1(l4, getDrawable("drawableBotLock"));
            d7c.B1(l4, getDrawable("drawable_botInvite"));
            d7c.B1(l4, getDrawable("drawableCommentSticker"));
            d7c.B1(l4, getDrawable("drawableGoIcon"));
            d7c.B1(l4, getDrawable("drawableReplyIcon"));
            d7c.B1(l4, getDrawable("drawableShareIcon"));
            Bitmap bitmap2 = null;
            if (i4 != 0) {
                bitmap = this.v;
            } else {
                bitmap = null;
            }
            mqaVar.getClass();
            if (i4 < 0) {
                bitmap2 = bitmap;
            }
            if (mqaVar.h == bitmap2 && (bitmap2 == null || mqaVar.i == f)) {
                return;
            }
            mqaVar.h = bitmap2;
            mqaVar.i = f;
            mqaVar.j++;
        }
    }
}
