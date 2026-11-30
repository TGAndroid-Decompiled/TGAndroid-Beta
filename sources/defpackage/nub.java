package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Scroller;
import android.widget.TextView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.p;
public class nub extends e implements wq3, hq7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public eub B1;
    public oi5 C0;
    public eub C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public vb0 E0;
    public Bitmap E1;
    public final int F;
    public mtb F0;
    public boolean F1;
    public final int G;
    public mtb G0;
    public boolean G1;
    public final int H;
    public ImageView H0;
    public boolean H1;
    public final int I;
    public ImageView I0;
    public String I1;
    public final boolean J;
    public AnimatorSet J0;
    public int J1;
    public final long K;
    public AnimatorSet K0;
    public mub K1;
    public final long L;
    public szc[] L0;
    public long L1;
    public final long M;
    public szc[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public p59 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public r7 Q1;
    public long R;
    public nsb R0;
    public ValueAnimator R1;
    public l65 S;
    public lub S0;
    public jo0 S1;
    public final lrb T;
    public e76 T0;
    public ltb T1;
    public final lrb U;
    public oh5 U0;
    public final jw4 U1;
    public final lrb V;
    public cz0 V0;
    public boolean V1;
    public final lrb W;
    public ArrayList W0;
    public boolean W1;
    public p X;
    public final HashMap X0;
    public TL_stories.TL_premium_boostsStatus X1;
    public int Y;
    public TLRPC.TL_wallPaper Y0;
    public float Y1;
    public int Z;
    public TLRPC.TL_wallPaper Z0;
    public float Z1;
    public final otb a;
    public final Runnable a0;
    public TLRPC.TL_wallPaper a1;
    public float a2;
    public final byte b;
    public boolean b0;
    public int b1;
    public float b2;
    public Scroller c;
    public b81 c0;
    public int c1;
    public boolean c2;
    public final boolean d;
    public FrameLayout d0;
    public int d1;
    public int d2;
    public s52 e;
    public TextView e0;
    public int e1;
    public ValueAnimator e2;
    public r7 f;
    public TextView f0;
    public int f1;
    public boolean f2;
    public final wrb g0;
    public int g1;
    public TextView g2;
    public TextView h;
    public final boolean h0;
    public int h1;
    public WeakReference h2;
    public final boolean i0;
    public int i1;
    public BitmapDrawable i2;
    public final boolean j0;
    public int j1;
    public ih1 j2;
    public ArrayList k0;
    public int k1;
    public float k2;
    public emc l0;
    public int l1;
    public ValueAnimator l2;
    public qtb m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public ra9 p0;
    public float p1;
    public s20 q0;
    public float q1;
    public Drawable r;
    public br4 r0;
    public fub r1;
    public int s;
    public a77 s0;
    public gn2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public k7 v0;
    public int v1;
    public final vrb w;
    public jtb w0;
    public ud0 w1;
    public boolean x;
    public jub x0;
    public c0d x1;
    public final int y;
    public final dub[] y0;
    public Bitmap y1;
    public dub z0;
    public Bitmap z1;

    public nub(wrb wrbVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        vrb i2;
        this.a = new otb(this);
        this.d = true;
        this.n = 1;
        lrb lrbVar = new lrb(this, 0, false);
        this.T = lrbVar;
        lrb lrbVar2 = new lrb(this, 0, true);
        this.U = lrbVar2;
        lrb lrbVar3 = new lrb(this, 1, false);
        this.V = lrbVar3;
        lrb lrbVar4 = new lrb(this, 1, true);
        this.W = lrbVar4;
        this.Z = -1;
        this.a0 = new btb(this, (byte) 0);
        this.y0 = new dub[2];
        this.N0 = new FrameLayout[2];
        this.O0 = new TextView[2];
        this.P0 = new TextView[2];
        this.Q0 = new FrameLayout[2];
        this.X0 = new HashMap();
        this.n1 = 0.5f;
        this.p1 = 0.0f;
        this.u1 = PorterDuff.Mode.SRC_IN;
        this.A1 = 1.0f;
        this.I1 = "640_360";
        this.J1 = 1920;
        this.M1 = true;
        this.U1 = new jw4(getParentActivity(), new eb9(this, (byte) 16));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = wrbVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = wrbVar.i(!z2);
            this.w = i2;
            if (i2 != null) {
                this.d = false;
                this.y = i2.c;
                this.E = i2.d;
                this.F = i2.e;
                this.G = i2.f;
                this.H = i2.g;
                this.I = i2.h;
                this.J = i2.i;
                this.K = i2.j;
                this.L = i2.k;
                this.M = i2.l;
                this.N = i2.m;
                this.O = i2.p;
                this.P = i2.o;
                this.Q = i2.n;
            }
        } else {
            if (i == 0) {
                this.d = false;
            }
            i2 = wrbVar.i(false);
            this.w = i2;
            if (i2 != null) {
                this.Y0 = i2.s;
            }
        }
        if (i2 != null) {
            this.G1 = i2.q;
            if (!TextUtils.isEmpty(i2.o)) {
                this.n1 = i2.p;
            }
            xrb.M = xrb.B0();
            xrb.O = true;
            xrb.P = true;
            xrb.t(wrbVar, false, false);
        }
        lq7.e().k(lq7.x4, new Object[0]);
        lrbVar.v = true;
        lrbVar3.v = true;
        lrbVar2.v = true;
        lrbVar4.v = true;
    }

    @Override
    public final void A(boolean z) {
        n1();
    }

    @Override
    public final void M(String str) {
        n1();
    }

    public final void M0() {
        AnimatorSet animatorSet = this.D0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.D0 = animatorSet2;
        boolean z = this.G1;
        dub dubVar = this.z0;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(dubVar, View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(dubVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(v43.g);
        this.D0.addListener(new stb(this, (byte) 1));
        this.D0.start();
    }

    public final void N0(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nub.N0(boolean):void");
    }

    public final void O0(boolean z) {
        byte b = this.b;
        if (b == 2) {
            if (!z) {
                finishFragment();
                return;
            }
            return;
        }
        xrb.o();
        lq7.e().n(this, lq7.C4);
        vrb vrbVar = this.w;
        if (b == 1) {
            if (this.i0) {
                vrbVar.c = this.y;
                vrbVar.d = this.E;
                vrbVar.e = this.F;
                vrbVar.f = this.G;
                vrbVar.g = this.H;
                vrbVar.h = this.I;
                vrbVar.i = this.J;
                vrbVar.j = this.K;
                vrbVar.k = this.L;
                vrbVar.l = this.M;
                vrbVar.m = this.N;
                vrbVar.n = this.Q;
                vrbVar.o = this.P;
                vrbVar.p = this.O;
            }
            xrb.x1(this.g0, false, true, false, false, false);
        } else {
            if (vrbVar != null) {
                xrb.x1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.j0) {
                wrb wrbVar = this.g0;
                if (wrbVar.b != null && xrb.H.get(wrbVar.k()) == null) {
                    new File(wrbVar.b).delete();
                }
            }
        }
        if (!z) {
            finishFragment();
        }
    }

    public final BitmapDrawable P0(Drawable drawable) {
        WeakReference weakReference = this.h2;
        if (weakReference != null && weakReference.get() == drawable) {
            return this.i2;
        }
        WeakReference weakReference2 = this.h2;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.h2 = null;
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
            this.h2 = new WeakReference(drawable);
            int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
            drawable.setBounds(0, 0, intrinsicWidth, 24);
            ColorFilter colorFilter = drawable.getColorFilter();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.3f);
            hl.m2(colorMatrix, 0.94f);
            drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            drawable.draw(new Canvas(createBitmap));
            drawable.setColorFilter(colorFilter);
            Utilities.blurBitmap(createBitmap, 3);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(getParentActivity().getResources(), createBitmap);
            this.i2 = bitmapDrawable;
            bitmapDrawable.setFilterBitmap(true);
            return this.i2;
        }
        this.i2 = null;
        return null;
    }

    public final boolean Q0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nub.Q0(boolean):boolean");
    }

    public final void R0() {
        int themedColor;
        s52 s52Var = this.e;
        int i = 0;
        if (s52Var != null) {
            s52Var.I(getThemedColor(xrb.G8));
            this.e.O(getThemedColor(xrb.E8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(xrb.d6)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        vb0 vb0Var = this.E0;
        if (vb0Var != null) {
            vb0Var.invalidate();
        }
        if (this.r1 != null) {
            zm5 zm5Var = this.parentLayout;
            if (zm5Var != null && zm5Var.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().K(getThemedColor(xrb.h5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().y0(-16777216);
                }
            } else {
                setNavigationBarColor(getThemedColor(xrb.h5));
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                szc[] szcVarArr = this.L0;
                if (i2 >= szcVarArr.length) {
                    break;
                }
                szc szcVar = szcVarArr[i2];
                if (szcVar != null) {
                    szcVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                szc[] szcVarArr2 = this.M0;
                if (i >= szcVarArr2.length) {
                    break;
                }
                szc szcVar2 = szcVarArr2[i];
                if (szcVar2 != null) {
                    szcVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            vsb.X(textView, xrb.G6, this.a);
        }
        p pVar = this.X;
        if (pVar != null) {
            pVar.invalidate();
        }
        br4 br4Var = this.r0;
        if (br4Var != null) {
            br4Var.updateColors();
        }
    }

    public final int S0() {
        if (gd2.U(this.currentAccount, -this.L1)) {
            return getMessagesController().l4.p2.f();
        }
        return getMessagesController().l4.h2.f();
    }

    public final ArrayList T0() {
        t00 t00Var = new t00(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.s8));
        arrayList.add(new xsb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.C8));
        arrayList.add(new xsb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.D8));
        arrayList.add(new xsb(this.u0, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.G8));
        arrayList.add(new xsb(this.u0, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.E8));
        p pVar = this.X;
        if (pVar != null) {
            r7 r7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new xsb(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.L6));
                arrayList.add(new xsb(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.k6));
                arrayList.add(new xsb(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l6));
            }
            arrayList.add(new xsb(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.I5));
            if (r7Var != null) {
                t00 t00Var2 = new t00(pVar, (byte) 5);
                arrayList.add(new xsb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var2, xrb.G6));
                arrayList.add(new xsb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var2, xrb.E8));
                arrayList.add(new xsb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var2, xrb.F8));
                arrayList.add(new xsb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var2, xrb.G8));
            }
        }
        FrameLayout[] frameLayoutArr = this.N0;
        if (frameLayoutArr != null) {
            for (int i2 = 0; i2 < frameLayoutArr.length; i2++) {
            }
            for (int i3 = 0; i3 < this.Q0.length; i3++) {
            }
            for (int i4 = 0; i4 < this.P0.length; i4++) {
            }
            for (int i5 = 0; i5 < this.O0.length; i5++) {
            }
            lrb lrbVar = this.T;
            lrb lrbVar2 = this.V;
            arrayList.add(new xsb(this.w0, 0, new Class[]{fc2.class}, (Paint) null, new Drawable[]{lrbVar, lrbVar2}, (wsb) null, xrb.ub));
            arrayList.add(new xsb(this.w0, 0, new Class[]{fc2.class}, (Paint) null, new Drawable[]{lrbVar, lrbVar2}, (wsb) null, xrb.vb));
            arrayList.add(new xsb(this.w0, 0, new Class[]{fc2.class}, (Paint) null, new Drawable[]{lrbVar, lrbVar2}, (wsb) null, xrb.wb));
            arrayList.add(new xsb(this.w0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Nd));
            arrayList.add(new xsb(this.w0, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Tb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((xsb) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    public final boolean U0(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nub.U0(int):boolean");
    }

    public boolean V0() {
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && zm5Var.getBottomSheet() != null) {
            return true;
        }
        return false;
    }

    public final void W0() {
        float f;
        jo0 jo0Var = this.S1;
        if (jo0Var != null) {
            jo0Var.invalidate();
        }
        FrameLayout frameLayout = this.A0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.A0.getChildAt(i).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.B0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                this.B0.getChildAt(i2).invalidate();
            }
        }
        if (this.L0 != null) {
            int i3 = 0;
            while (true) {
                szc[] szcVarArr = this.L0;
                if (i3 >= szcVarArr.length) {
                    break;
                }
                szc szcVar = szcVarArr[i3];
                if (szcVar != null) {
                    if (this.O1) {
                        f = this.p1 * this.q1;
                    } else {
                        f = 0.0f;
                    }
                    szcVar.setDimAmount(f);
                    this.L0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.p0 != null) {
            for (int i4 = 0; i4 < this.p0.getChildCount(); i4++) {
                View childAt = this.p0.getChildAt(i4);
                if (childAt instanceof fl1) {
                    h1((fl1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.w0 != null) {
            for (int i5 = 0; i5 < this.w0.getChildCount(); i5++) {
                View childAt2 = this.w0.getChildAt(i5);
                if (childAt2 instanceof fl1) {
                    h1((fl1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        eub eubVar = this.B1;
        if (eubVar != null) {
            eubVar.invalidate();
        }
        eub eubVar2 = this.C1;
        if (eubVar2 != null) {
            eubVar2.invalidate();
        }
        vb0 vb0Var = this.E0;
        if (vb0Var != null) {
            vb0Var.invalidate();
        }
    }

    public final void X0(yg1 yg1Var) {
        if (getParentActivity() == null) {
            return;
        }
        s66 s66Var = new s66(23, this.currentAccount, this.a, getParentActivity(), this);
        s66Var.s1(yg1Var);
        s66Var.r1(this.X1, true);
        s66Var.t1(this.L1);
        if (!V0()) {
            s66Var.L2 = new btb(this, (byte) 1);
        }
        showDialog(s66Var);
    }

    public final void Y0() {
        vrb i;
        wrb wrbVar = xrb.M;
        if (wrbVar == null) {
            return;
        }
        int i2 = wrbVar.a0;
        if (i2 >= 0) {
            i = (vrb) wrbVar.b0.get(i2);
        } else {
            i = wrbVar.i(false);
        }
        if (this.w != null) {
            a1();
            xrb.x1(this.g0, true, false, false, false, false);
            if (xrb.M != null) {
                xrb.O = false;
                xrb.P = false;
                xrb.M = null;
            }
            xrb.t(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.g0.b);
            wrb wrbVar2 = this.g0;
            xrb.u(file, wrbVar2.a, wrbVar2.G, false);
            ef7.s1(this.g0.F).I4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            lq7.e().k(lq7.s4, wrbVar, i, Boolean.valueOf(this.j0));
        }
        xrb.K1(eVar);
    }

    public final void Z0(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        vrb vrbVar = this.w;
        if (z) {
            TL_account.TL_wallPapers tL_wallPapers = (TL_account.TL_wallPapers) tLObject;
            this.W0.clear();
            HashMap hashMap = this.X0;
            hashMap.clear();
            int size = tL_wallPapers.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (tL_wallPapers.wallpapers.get(i) instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) tL_wallPapers.wallpapers.get(i);
                    if (tL_wallPaper2.pattern) {
                        TLRPC.Document document = tL_wallPaper2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.W0.add(tL_wallPaper2);
                            hashMap.put(Long.valueOf(tL_wallPaper2.document.id), tL_wallPaper2);
                        }
                        if (vrbVar != null && (str = vrbVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            f1(false);
                            n1();
                        } else if (vrbVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                            if (tL_wallPaper3 != null) {
                                String str2 = tL_wallPaper3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(tL_wallPaper2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (tL_wallPaper = this.Y0) != null) {
                this.W0.add(0, tL_wallPaper);
            }
            lub lubVar = this.S0;
            if (lubVar != null) {
                lubVar.f();
            }
            uh7.a0(this.currentAccount).q1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 == null && vrbVar != null && !TextUtils.isEmpty(vrbVar.o)) {
            TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = vrbVar.o;
            getwallpaper.wallpaper = tL_inputWallPaperSlug;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new htb(this, (byte) 0)), this.classGuid);
        }
    }

    public final void a1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        vrb vrbVar = this.w;
        if (vrbVar != null && !TextUtils.isEmpty(vrbVar.o) && (tL_wallPaper = this.Y0) != null && tL_wallPaper.document != null) {
            try {
                zc4.H(this.currentAccount);
                a0d.e(sk5.c(vrbVar.o), new wbb(zc4.K(this.Y0.document, null, true, true), (byte) 3));
            } catch (Throwable th) {
                ed4.g(th, true);
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.i5));
        hashSet.add(Integer.valueOf(xrb.h5));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.ec));
        hashSet.add(Integer.valueOf(xrb.fe));
        hashSet.add(Integer.valueOf(xrb.jc));
        hashSet.add(Integer.valueOf(xrb.ee));
        hashSet.add(Integer.valueOf(xrb.Wb));
        hashSet.add(Integer.valueOf(xrb.Rd));
        hashSet.add(Integer.valueOf(xrb.Ub));
        hashSet.add(Integer.valueOf(xrb.Pd));
        hashSet.add(Integer.valueOf(xrb.Rb));
        hashSet.add(Integer.valueOf(xrb.Ld));
        hashSet.add(Integer.valueOf(xrb.jd));
        hashSet.add(Integer.valueOf(xrb.Db));
        hashSet.add(Integer.valueOf(xrb.Cb));
        hashSet.add(Integer.valueOf(xrb.Bb));
        hashSet.add(Integer.valueOf(xrb.Ab));
        hashSet.add(Integer.valueOf(xrb.Wc));
        hashSet.add(Integer.valueOf(xrb.Vc));
        hashSet.add(Integer.valueOf(xrb.tb));
        hashSet.add(Integer.valueOf(xrb.sb));
        hashSet.add(Integer.valueOf(xrb.rb));
        hashSet.add(Integer.valueOf(xrb.ta));
        hashSet.add(Integer.valueOf(xrb.Uc));
        hashSet.add(Integer.valueOf(xrb.ra));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.Mj));
        hashSet.add(Integer.valueOf(xrb.Kj));
        hashSet.add(Integer.valueOf(xrb.Je));
        hashSet.add(Integer.valueOf(xrb.Ke));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.B8));
    }

    public final void b1() {
        c1(2, true);
    }

    public final void c1(int i, boolean z) {
        vrb vrbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (getParentActivity() != null && this.n != i && this.t1 == null && (vrbVar = this.w) != null) {
            if (z && i == 2 && (xrb.a1() || vrbVar.j == 4294967296L)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = xd6.M0(2131752523, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                if (xrb.a1() && (!xrb.a1() || xrb.I.j0.d == 0)) {
                    idVar.U = xd6.M0(2131752502, null);
                    alertDialog$Builder.j(xd6.M0(2131752525, null), new dtb(this, (byte) 7));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                } else {
                    idVar.U = xd6.M0(2131752522, null);
                    alertDialog$Builder.j(xd6.M0(2131745837, null), new dtb(this, (byte) 5));
                    alertDialog$Builder.g(xd6.M0(2131751728, null), new dtb(this, (byte) 6));
                }
                showDialog(idVar);
                return;
            }
            int i9 = this.n;
            this.n = i;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.h.setText(xd6.M0(2131751971, null));
                        if (vrbVar.f != 0) {
                            if (vrbVar.h != 0) {
                                i8 = 4;
                            } else if (vrbVar.g != 0) {
                                i8 = 3;
                            } else {
                                i8 = 2;
                            }
                        } else {
                            i8 = 1;
                        }
                        p pVar = this.X;
                        U0(3);
                        pVar.f(2, 4, i8, true);
                        this.X.e(vrbVar.h, 3);
                        this.X.e(vrbVar.g, 2);
                        this.X.e(vrbVar.f, 1);
                        p pVar2 = this.X;
                        int i10 = vrbVar.e;
                        if (i10 == 0) {
                            i10 = vrbVar.c;
                        }
                        pVar2.e(i10, 0);
                        this.M0[1].b(0, vrbVar.e);
                        this.M0[1].b(1, vrbVar.f);
                        this.M0[1].b(2, vrbVar.g);
                        this.M0[1].b(3, vrbVar.h);
                        if (vrbVar.g != 0) {
                            jub jubVar = this.x0;
                            if (i9 == 1) {
                                jubVar.i(0);
                            } else {
                                jubVar.g(0);
                            }
                        } else if (i9 == 2) {
                            this.x0.s(0);
                        }
                        this.w0.z0(0, hl.M(60.0f), null);
                        i1();
                    }
                    i2 = i9;
                } else {
                    this.h.setText(xd6.M0(2131751973, null));
                    int themedColor = getThemedColor(xrb.Ee);
                    int i11 = xrb.Fe;
                    if (xrb.d1(i11)) {
                        i4 = getThemedColor(i11);
                    } else {
                        i4 = 0;
                    }
                    int i12 = xrb.Ge;
                    if (xrb.d1(i12)) {
                        i5 = getThemedColor(i12);
                    } else {
                        i5 = 0;
                    }
                    int i13 = xrb.He;
                    if (xrb.d1(i13)) {
                        i6 = getThemedColor(i13);
                    } else {
                        i6 = 0;
                    }
                    long j = vrbVar.k;
                    int i14 = (int) j;
                    if (i14 == 0 && j != 0) {
                        i4 = 0;
                    }
                    long j2 = vrbVar.l;
                    int i15 = (int) j2;
                    if (i15 == 0 && j2 != 0) {
                        i5 = 0;
                    }
                    long j3 = vrbVar.m;
                    int i16 = (int) j3;
                    if (i16 == 0 && j3 != 0) {
                        i6 = 0;
                    }
                    int i17 = (int) vrbVar.j;
                    if (i14 == 0 && i4 == 0) {
                        i7 = 1;
                    } else if (i16 == 0 && i6 == 0) {
                        if (i15 == 0 && i5 == 0) {
                            i7 = 2;
                        } else {
                            i7 = 3;
                        }
                    } else {
                        i7 = 4;
                    }
                    p pVar3 = this.X;
                    U0(2);
                    pVar3.f(2, 4, i7, false);
                    p pVar4 = this.X;
                    if (i16 == 0) {
                        i16 = i6;
                    }
                    pVar4.e(i16, 3);
                    p pVar5 = this.X;
                    if (i15 == 0) {
                        i15 = i5;
                    }
                    pVar5.e(i15, 2);
                    p pVar6 = this.X;
                    if (i14 == 0) {
                        i14 = i4;
                    }
                    pVar6.e(i14, 1);
                    p pVar7 = this.X;
                    if (i17 != 0) {
                        themedColor = i17;
                    }
                    pVar7.e(themedColor, 0);
                    i2 = i9;
                    if (i2 != 1 && vrbVar.g != 0) {
                        this.x0.g(0);
                    } else {
                        this.x0.i(0);
                    }
                    this.w0.z0(0, hl.M(60.0f), null);
                }
            } else {
                i2 = i9;
                this.h.setText(xd6.M0(2131751972, null));
                if (vrbVar.d != 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                p pVar8 = this.X;
                U0(1);
                pVar8.f(1, 2, i3, false);
                this.X.e(vrbVar.c, 0);
                int i18 = vrbVar.d;
                if (i18 != 0) {
                    this.X.e(i18, 1);
                }
                if (i2 == 2 || (i2 == 3 && vrbVar.g != 0)) {
                    this.x0.s(0);
                }
            }
            if (i != 1 && i != 3) {
                this.X.setMinBrightness(0.0f);
                this.X.setMaxBrightness(1.0f);
                return;
            }
            if (i2 == 2 && this.N0[1].getVisibility() == 0) {
                j1(0, true, true);
            }
            if (i == 1) {
                boolean o = this.g0.o();
                p pVar9 = this.X;
                if (o) {
                    pVar9.setMinBrightness(0.2f);
                    return;
                }
                pVar9.setMinBrightness(0.05f);
                this.X.setMaxBrightness(0.8f);
                return;
            }
            this.X.setMinBrightness(0.0f);
            this.X.setMaxBrightness(1.0f);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nub.createView(android.content.Context):android.view.View");
    }

    public final void d1(int i) {
        TLRPC.TL_wallPaper tL_wallPaper;
        if (i >= 0 && i < this.W0.size()) {
            tL_wallPaper = (TLRPC.TL_wallPaper) this.W0.get(i);
        } else {
            tL_wallPaper = this.a1;
        }
        TLRPC.TL_wallPaper tL_wallPaper2 = tL_wallPaper;
        if (tL_wallPaper2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.e2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.e2.cancel();
        }
        dub[] dubVarArr = this.y0;
        dub dubVar = dubVarArr[0];
        dub dubVar2 = dubVarArr[1];
        dubVarArr[0] = dubVar2;
        dubVarArr[1] = dubVar;
        this.v0.removeView(dubVar2);
        this.v0.addView(dubVarArr[0], this.v0.indexOfChild(dubVarArr[1]) + 1);
        dub dubVar3 = dubVarArr[0];
        this.z0 = dubVar3;
        dubVar3.setBackground(dubVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        q1(false);
        o1();
        dubVarArr[1].setVisibility(0);
        dubVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new ce0(this, (byte) 15));
        this.e2.addListener(new stb(this, (byte) 0));
        this.e2.setInterpolator(v43.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(mp5.b(tL_wallPaper2.document), this.I1, null, null, null, tL_wallPaper2.document.size, "jpg", tL_wallPaper2, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper2;
        this.G1 = this.L0[2].s;
        n1();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        if (i == lq7.q3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                l1(true);
            }
        } else if (i == lq7.l4) {
            ra9 ra9Var = this.p0;
            if (ra9Var != null) {
                int childCount = ra9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof ag3) {
                        ((ag3) childAt).k0(0, true);
                    }
                }
            }
        } else if (i == lq7.m4) {
            jtb jtbVar = this.w0;
            if (jtbVar != null) {
                jtbVar.k1();
            }
        } else if (i == lq7.C4) {
            if (this.v0 != null) {
                f1(true);
            }
        } else if (i == lq7.i4) {
            Object obj = this.D1;
            if (obj instanceof m0d) {
                m0d m0dVar = (m0d) obj;
                if (m0dVar.a == null) {
                    m0dVar.a = (String) objArr[0];
                }
            }
        } else {
            long j = 0;
            if (i == lq7.h4) {
                ArrayList arrayList = (ArrayList) objArr[0];
                this.W0.clear();
                HashMap hashMap = this.X0;
                hashMap.clear();
                int size = arrayList.size();
                boolean z = false;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList.get(i4);
                    if ((wallPaper instanceof TLRPC.TL_wallPaper) && wallPaper.pattern) {
                        TLRPC.Document document = wallPaper.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.W0.add(wallPaper);
                            hashMap.put(Long.valueOf(wallPaper.document.id), wallPaper);
                        }
                        vrb vrbVar = this.w;
                        if (vrbVar != null && (str = vrbVar.o) != null && str.equals(wallPaper.slug)) {
                            this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                            f1(false);
                            n1();
                        } else if (vrbVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                            if (tL_wallPaper2 != null) {
                                String str2 = tL_wallPaper2.slug;
                                if (str2 != null) {
                                    if (!str2.equals(wallPaper.slug)) {
                                    }
                                }
                            }
                        }
                        z = true;
                    }
                }
                if (!z && (tL_wallPaper = this.Y0) != null) {
                    this.W0.add(0, tL_wallPaper);
                }
                lub lubVar = this.S0;
                if (lubVar != null) {
                    lubVar.f();
                }
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
                    if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                        j = qu6.r(j, wallPaper2.id);
                    }
                }
                TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
                getwallpapers.hash = j;
                ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new htb(this, (byte) 1)), this.classGuid);
            } else if (i == lq7.x5 && this.L1 != 0) {
                finishFragment();
            }
        }
    }

    public final void e1(int i, int i2, boolean z) {
        sj7 sj7Var;
        if (i2 == 0) {
            this.b1 = i;
        } else if (i2 == 1) {
            this.d1 = i;
        } else if (i2 == 2) {
            this.e1 = i;
        } else if (i2 == 3) {
            this.f1 = i;
        }
        q1(z);
        if (this.L0 != null) {
            int i3 = 0;
            while (true) {
                szc[] szcVarArr = this.L0;
                if (i3 >= szcVarArr.length) {
                    break;
                }
                szc szcVar = szcVarArr[i3];
                if (szcVar != null) {
                    szcVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && xrb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof sj7) {
                sj7Var = (sj7) background;
            } else {
                sj7Var = new sj7();
                sj7Var.p(this.z0);
                if (this.F1) {
                    sj7Var.m(false);
                }
            }
            sj7 sj7Var2 = sj7Var;
            sj7Var2.n(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(sj7Var2);
            this.l1 = sj7Var2.f();
            this.m1 = 754974720;
        } else if (this.d1 != 0) {
            this.z0.setBackground(new GradientDrawable(yd0.c(this.j1), new int[]{this.b1, this.d1}));
            int V0 = hl.V0(hl.x0(this.b1, this.d1), false);
            this.m1 = V0;
            this.l1 = V0;
        } else {
            this.z0.setBackgroundColor(this.b1);
            int V02 = hl.V0(this.b1, false);
            this.m1 = V02;
            this.l1 = V02;
        }
        int i4 = xrb.cd;
        boolean d1 = xrb.d1(i4);
        otb otbVar = this.a;
        if (d1 && !(this.z0.getBackground() instanceof sj7)) {
            if (xrb.s0() instanceof sj7) {
                getThemedColor(i4);
                otbVar.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
            }
        } else {
            otbVar.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            vsb.s(imageView, xrb.Zc, otbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            vsb.s(imageView2, xrb.Zc, otbVar, PorterDuff.Mode.MULTIPLY);
        }
        dub dubVar = this.z0;
        if (dubVar != null) {
            dubVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (xrb.I.o() && (this.z0.getBackground() instanceof sj7)) {
                cz0 cz0Var = this.V0;
                if (cz0Var != null) {
                    cz0Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((sj7) this.z0.getBackground()).k);
                }
            } else {
                this.z0.getImageReceiver().W(null);
                cz0 cz0Var2 = this.V0;
                if (cz0Var2 != null) {
                    cz0Var2.setTwoSided(false);
                }
            }
            cz0 cz0Var3 = this.V0;
            if (cz0Var3 != null) {
                cz0Var3.setProgress(this.n1);
            }
        }
        jtb jtbVar = this.w0;
        if (jtbVar != null) {
            jtbVar.k1();
        }
        FrameLayout frameLayout = this.A0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                this.A0.getChildAt(i5).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.B0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                this.B0.getChildAt(i6).invalidate();
            }
        }
    }

    public final void f1(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nub.f1(boolean):void");
    }

    public final void g1(long j) {
        boolean z;
        this.L1 = j;
        if (j != 0 && j != getUserConfig().e()) {
            z = false;
        } else {
            z = true;
        }
        this.M1 = z;
    }

    @Override
    public final int getObserverTag() {
        return this.v1;
    }

    @Override
    public final trb getResourceProvider() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.N1) {
            return T0();
        }
        return super.getThemeDescriptions();
    }

    public final void h1(fl1 fl1Var) {
        otb otbVar;
        float f;
        if (this.z0 == null) {
            return;
        }
        Bitmap bitmap = this.a.i;
        float f2 = 0.0f;
        if (bitmap != null) {
            float width = bitmap.getWidth();
            f = ((this.z0.getMeasuredWidth() - (Math.max(this.z0.getMeasuredWidth() / width, this.z0.getMeasuredHeight() / otbVar.i.getHeight()) * width)) / 2.0f) + this.Z1 + 0.0f;
        } else {
            f = this.Z1 + 0.0f;
        }
        float y = fl1Var.getY() - ((-this.z0.K) + 0.0f);
        int measuredHeight = this.z0.getMeasuredHeight();
        if (this.O1) {
            f2 = this.p1 * this.q1;
        }
        fl1Var.x0 = true;
        fl1Var.w0 = measuredHeight;
        fl1Var.u0 = y;
        fl1Var.v0 = f;
        fl1Var.h2 = f2;
        fl1Var.i2.setColor(fn2.o(-16777216, (int) (f2 * 255.0f)));
        fl1Var.invalidate();
    }

    public final void i1() {
        if (this.v0 != null && this.M0 != null && this.w.g != 0) {
            SharedPreferences e1 = ef7.e1();
            if (!e1.getBoolean("bganimationhint", false)) {
                if (this.C0 == null) {
                    oi5 oi5Var = new oi5(getParentActivity(), 8);
                    this.C0 = oi5Var;
                    oi5Var.setShowingDuration(5000L);
                    this.C0.setAlpha(0.0f);
                    this.C0.setVisibility(4);
                    this.C0.setText(xd6.M0(2131753736, null));
                    this.C0.setExtraTranslationY(hl.M(6.0f));
                    this.m0.addView(this.C0, rwe.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                }
                hl.e3(new pcb(this, e1, (byte) 12), 500L);
            }
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b == 2) {
            if (this.c2 && motionEvent != null) {
                if (motionEvent.getY() > a.getCurrentActionBarHeight() + hl.m) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void j1(int i, boolean z, boolean z2) {
        boolean z3;
        char c;
        char c2;
        FrameLayout frameLayout;
        float f;
        int i2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        FrameLayout frameLayout2;
        int i4;
        float f7;
        FrameLayout frameLayout3;
        float f8;
        float f9;
        float f10;
        int i5;
        int i6;
        int i7;
        char c3 = 0;
        if (z && i == 1 && this.Y0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        byte b = this.b;
        if (z) {
            if (i == 0) {
                if (b == 2) {
                    this.c1 = this.b1;
                    int i8 = this.d1;
                    this.g1 = i8;
                    int i9 = this.e1;
                    this.h1 = i9;
                    int i10 = this.f1;
                    this.i1 = i10;
                    this.k1 = this.Q;
                    if (i10 != 0) {
                        i7 = 4;
                    } else if (i9 != 0) {
                        i7 = 3;
                    } else if (i8 != 0) {
                        i7 = 2;
                    } else {
                        i7 = 1;
                    }
                    this.X.f(0, 4, i7, false);
                    this.X.e(this.f1, 3);
                    this.X.e(this.e1, 2);
                    this.X.e(this.d1, 1);
                    this.X.e(this.b1, 0);
                }
            } else {
                this.Z0 = this.Y0;
                this.o1 = this.n1;
                this.S0.f();
                ArrayList arrayList = this.W0;
                if (arrayList != null) {
                    TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                    if (tL_wallPaper == null) {
                        i6 = 0;
                    } else {
                        int indexOf = arrayList.indexOf(tL_wallPaper);
                        if (b == 2) {
                            i5 = 1;
                        } else {
                            i5 = 0;
                        }
                        i6 = indexOf + i5;
                    }
                    this.T0.g1(i6, (this.R0.getMeasuredWidth() - hl.M(124.0f)) / 2);
                }
            }
        }
        if (b == 1 || b == 2) {
            szc[] szcVarArr = this.L0;
            if (z3) {
                c = 2;
            } else {
                c = 0;
            }
            szcVarArr[c].setVisibility(0);
        }
        if (i == 1) {
            cz0 cz0Var = this.V0;
            if (!cz0Var.N) {
                float f11 = this.n1;
                if (f11 < 0.0f) {
                    float f12 = -f11;
                    this.n1 = f12;
                    cz0Var.setProgress(f12);
                }
            }
        }
        int i11 = 58;
        float f13 = 1.0f;
        FrameLayout[] frameLayoutArr = this.N0;
        if (z2) {
            this.t1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            if (i == 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    jtb jtbVar = this.w0;
                    Property property = View.TRANSLATION_Y;
                    if (i == 1) {
                        f8 = -hl.M(21.0f);
                    } else {
                        f8 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(jtbVar, property, f8));
                    szc szcVar = this.L0[2];
                    Property property2 = View.ALPHA;
                    if (z3) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(szcVar, property2, f9));
                    szc szcVar2 = this.L0[0];
                    if (z3) {
                        f10 = 0.0f;
                    } else {
                        f10 = 1.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(szcVar2, property2, f10));
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property2, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property2, 0.0f));
                    }
                    hl.u1(this.X.F[1]);
                } else if (b == 2) {
                    jtb jtbVar2 = this.w0;
                    Property property3 = View.TRANSLATION_Y;
                    int i12 = -frameLayoutArr[i].getMeasuredHeight();
                    if (this.C1 == null) {
                        i11 = 0;
                    }
                    int M = hl.M(i11 + 72) + i12;
                    if (V0()) {
                        i4 = hl.n;
                    } else {
                        i4 = 0;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(jtbVar2, property3, M + i4));
                    szc szcVar3 = this.L0[2];
                    Property property4 = View.ALPHA;
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(szcVar3, property4, f7));
                    szc szcVar4 = this.L0[0];
                    if (z3) {
                        f13 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(szcVar4, property4, f13));
                    if (frameLayoutArr[i3].getVisibility() == 0) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property4, 0.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property4, 0.0f, 1.0f));
                        frameLayoutArr[i].setTranslationY(0.0f);
                    } else {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property3, frameLayout3.getMeasuredHeight(), 0.0f));
                    }
                } else {
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], View.ALPHA, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], View.ALPHA, 0.0f));
                    }
                    hl.u1(this.X.F[1]);
                }
            } else {
                jtb jtbVar3 = this.w0;
                Property property5 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(jtbVar3, property5, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property5, frameLayout2.getMeasuredHeight()));
                szc szcVar5 = this.L0[0];
                Property property6 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(szcVar5, property6, 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], property6, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, property6, 1.0f));
            }
            this.t1.playTogether(arrayList2);
            this.t1.addListener(new vtb(this, z, i3, i, z3));
            this.t1.setInterpolator(v43.g);
            this.t1.setDuration(200L);
            this.t1.start();
            return;
        }
        if (i == 0) {
            c2 = 1;
        } else {
            c2 = 0;
        }
        if (z) {
            frameLayoutArr[i].setVisibility(0);
            if (b == 1) {
                jtb jtbVar4 = this.w0;
                if (i == 1) {
                    f4 = -hl.M(21.0f);
                } else {
                    f4 = 0.0f;
                }
                jtbVar4.setTranslationY(f4);
                szc szcVar6 = this.L0[2];
                if (z3) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                szcVar6.setAlpha(f5);
                szc szcVar7 = this.L0[0];
                if (z3) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                szcVar7.setAlpha(f6);
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                hl.u1(this.X.F[1]);
            } else if (b == 2) {
                jtb jtbVar5 = this.w0;
                if (i == 0) {
                    f = 343.0f;
                } else {
                    f = 316.0f;
                }
                int i13 = -hl.M(f);
                if (this.C1 == null) {
                    i11 = 0;
                }
                int M2 = hl.M(i11 + 72) + i13;
                if (V0()) {
                    i2 = hl.n;
                } else {
                    i2 = 0;
                }
                jtbVar5.setTranslationY(M2 + i2);
                szc szcVar8 = this.L0[2];
                if (z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                szcVar8.setAlpha(f2);
                szc szcVar9 = this.L0[0];
                if (z3) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                szcVar9.setAlpha(f3);
                if (frameLayoutArr[c2].getVisibility() == 0) {
                    frameLayoutArr[c2].setAlpha(0.0f);
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[i].setTranslationY(0.0f);
                } else {
                    frameLayoutArr[i].setTranslationY(0.0f);
                }
            } else {
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                hl.u1(this.X.F[1]);
            }
        } else {
            this.w0.setTranslationY(0.0f);
            frameLayoutArr[i].setTranslationY(frameLayout.getMeasuredHeight());
            this.L0[0].setAlpha(1.0f);
            this.L0[2].setAlpha(1.0f);
            this.z0.setAlpha(1.0f);
        }
        if (z) {
            if (frameLayoutArr[c2].getVisibility() == 0) {
                frameLayoutArr[c2].setAlpha(1.0f);
                frameLayoutArr[c2].setVisibility(4);
            }
        } else {
            frameLayoutArr[i].setVisibility(4);
        }
        if (b != 1 && b != 2) {
            if (i == 1) {
                frameLayoutArr[c2].setAlpha(0.0f);
                return;
            }
            return;
        }
        szc[] szcVarArr2 = this.L0;
        if (!z3) {
            c3 = 2;
        }
        szcVarArr2[c3].setVisibility(4);
    }

    public final void k1() {
        Window window;
        if (this.j2 != null) {
            return;
        }
        if (V0()) {
            window = this.parentLayout.getBottomSheet().getWindow();
        } else {
            window = getParentActivity().getWindow();
        }
        FrameLayout frameLayout = (FrameLayout) window.getDecorView();
        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        this.Q1.setAlpha(0.0f);
        frameLayout.draw(canvas);
        this.Q1.setAlpha(1.0f);
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        int[] iArr = new int[2];
        this.Q1.getLocationInWindow(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hl.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ih1 ih1Var = new ih1(this, getParentActivity(), canvas, (this.Q1.getMeasuredWidth() / 2.0f) + f, (this.Q1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.j2 = ih1Var;
        ih1Var.setOnTouchListener(new e02((byte) 28));
        this.k2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l2 = ofFloat;
        ofFloat.addUpdateListener(new jh1(this, (byte) 3));
        this.l2.addListener(new stb(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(rt3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        hl.d3(new btb(this, (byte) 2));
    }

    public final void l1(boolean z) {
        int i = (this.L1 > 0L ? 1 : (this.L1 == 0L ? 0 : -1));
        if (i > 0) {
            this.B1.c(xd6.M0(2131754197, null));
        } else if (i < 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
            eub eubVar = this.B1;
            if (M0 != null) {
                eubVar.c(xd6.a0(null, null, 2131754198, M0.title));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < S0()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                    gn2 gn2Var = this.s1;
                    if (gn2Var == null) {
                        gn2Var = new gn2(2131231983, 0);
                        this.s1 = gn2Var;
                        gn2Var.n = 1;
                    }
                    spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.G(S0(), "ReactionLevelRequiredBtn", new Object[0]));
                    this.B1.b(spannableStringBuilder, z);
                    return;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.X1;
                if (tL_premium_boostsStatus2 == null) {
                    if (this.L1 < 0 && !this.V1 && !this.W1 && tL_premium_boostsStatus2 == null) {
                        this.V1 = true;
                        getMessagesController().G0().a(this.L1, new etb(this, (byte) 1));
                        return;
                    }
                    return;
                }
                this.B1.b(null, z);
                return;
            }
            eubVar.c(xd6.a0(null, null, 2131754198, xd6.M0(2131754900, null).toLowerCase()));
        } else {
            this.B1.c(xd6.M0(2131754199, null));
        }
    }

    public final void m1() {
        if (this.H1 && this.y1 == null) {
            Bitmap bitmap = this.E1;
            if (bitmap != null) {
                this.z1 = bitmap;
                this.y1 = Utilities.e(bitmap);
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.E() || imageReceiver.n0 != null) {
                    this.z1 = imageReceiver.n();
                    this.y1 = Utilities.e(imageReceiver.n());
                }
            }
        }
        if (this.H1) {
            Bitmap bitmap2 = this.y1;
            if (bitmap2 != null) {
                this.z0.setImageBitmap(bitmap2);
                return;
            }
            return;
        }
        f1(false);
    }

    public final void n1() {
        long j;
        String str;
        File file;
        float f;
        FrameLayout frameLayout;
        float f2;
        int i;
        Object obj = this.Y0;
        if (obj == null) {
            obj = this.D1;
        }
        if (!(obj instanceof TLRPC.TL_wallPaper)) {
            if (obj instanceof yq6) {
                yq6 yq6Var = (yq6) obj;
                TLRPC.Photo photo = yq6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize x = zc4.x(photo.sizes, this.J1, true, null, false);
                    zc4.H(this.currentAccount);
                    file = zc4.K(x, null, true, true);
                    str = zc4.s(null, x);
                    i = x.size;
                } else {
                    file = lp5.w(yq6Var.C);
                    str = file.getName();
                    i = yq6Var.G;
                }
                j = i;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
            } else {
                return;
            }
        } else {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = zc4.s(null, tL_wallPaper.document);
            if (!TextUtils.isEmpty(s)) {
                zc4.H(this.currentAccount);
                File K = zc4.K(tL_wallPaper.document, null, true, true);
                j = tL_wallPaper.document.size;
                str = s;
                file = K;
            } else {
                return;
            }
        }
        boolean exists = file.exists();
        int i2 = this.currentAccount;
        byte b = this.b;
        if (exists) {
            yq3.q(i2).v(this);
            this.z0.invalidate();
            if (b == 2) {
                if (j != 0 && this.L1 == 0) {
                    this.u0.setSubtitle(hl.j0(j, false, false));
                } else {
                    this.u0.setSubtitle(null);
                }
            }
        } else {
            yq3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(xd6.M0(2131748524, null));
            }
            this.z0.invalidate();
        }
        float f3 = 0.5f;
        if (this.Y0 == null && (frameLayout = this.A0) != null) {
            if (exists) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            frameLayout.setAlpha(f2);
        }
        if (b == 0) {
            this.e0.setEnabled(exists);
            TextView textView = this.e0;
            if (exists) {
                f3 = 1.0f;
            }
            textView.setAlpha(f3);
        } else if (b == 2) {
            this.E0.setEnabled(exists);
            eub eubVar = this.B1;
            if (eubVar != null) {
                if (exists) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                eubVar.setAlpha(f);
            }
            eub eubVar2 = this.C1;
            if (eubVar2 != null) {
                if (exists) {
                    f3 = 1.0f;
                }
                eubVar2.setAlpha(f3);
            }
        } else {
            this.f.setEnabled(exists);
            r7 r7Var = this.f;
            if (exists) {
                f3 = 1.0f;
            }
            r7Var.setAlpha(f3);
        }
    }

    public final void o1() {
        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
        this.z0.invalidate();
        this.R0.k1();
        if (this.n1 >= 0.0f) {
            this.z0.getImageReceiver().W(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.z0.getImageReceiver().P(null);
            }
            if (this.z0.getBackground() instanceof sj7) {
                this.z0.getImageReceiver().W(((sj7) this.z0.getBackground()).k);
            }
        }
        this.a.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        W0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!Q0(z)) {
            return false;
        }
        O0(true);
        return super.onBackPressed(z);
    }

    @Override
    public final void onBottomSheetCreated() {
        super.onBottomSheetCreated();
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && zm5Var.getBottomSheet() != null) {
            this.parentLayout.getBottomSheet().K(getThemedColor(xrb.h5));
            if (this.b == 2 && this.L1 != 0) {
                this.parentLayout.getBottomSheet().y0(-16777216);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.q3);
        lq7.e().b(this, lq7.l4);
        lq7.e().b(this, lq7.m4);
        getNotificationCenter().b(this, lq7.x5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            lq7.e().b(this, lq7.C4);
        }
        if (b == 2 || b == 1) {
            xrb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = xrb.h0;
        } else {
            Point point = hl.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / hl.p));
            sb.append("_");
            this.I1 = jl9.k(sb, (int) (max / hl.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            lq7.e().b(this, lq7.i4);
            lq7.e().b(this, lq7.h4);
            this.v1 = yq3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                uh7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        lq7.f(this.currentAccount).n(this, lq7.q3);
        lq7.e().n(this, lq7.l4);
        lq7.e().n(this, lq7.m4);
        getNotificationCenter().n(this, lq7.x5);
        qtb qtbVar = this.m0;
        if (qtbVar != null && this.S != null) {
            qtbVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            hl.d3(new jwa((byte) 8));
        }
        int i = lq7.C4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.k(null, null, null);
            lq7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            lq7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            lq7.e().n(this, lq7.i4);
            lq7.e().n(this, lq7.h4);
        }
        super.onFragmentDestroy();
        P0(null);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.G1) {
            this.x1.b(false);
        }
        xrb.b = false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.q0;
        if (s20Var != null) {
            s20Var.f();
        }
        jub jubVar = this.x0;
        if (jubVar != null) {
            jubVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        xrb.b = true;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            R0();
            try {
                emc emcVar = this.l0;
                if (emcVar != null) {
                    hl.x3(emcVar, getThemedColor(xrb.s8));
                }
                cz0 cz0Var = this.V0;
                if (cz0Var != null) {
                    cz0Var.setOuterColor(getThemedColor(xrb.Mj));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (!z && this.b == 2) {
            this.a.k(null, null, null);
            lq7.e().k(lq7.C4, new Object[0]);
        }
    }

    public final void p1() {
        char c;
        float f;
        boolean z;
        boolean z2;
        float f2;
        float f3 = 1.0f;
        float f4 = 0.0f;
        byte b = this.b;
        if (b != 1 && b != 2) {
            boolean isEnabled = this.L0[0].isEnabled();
            TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
            if (tL_wallPaper != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEnabled == z) {
                return;
            }
            if (tL_wallPaper == null) {
                this.L0[0].a(false, true);
            }
            szc szcVar = this.L0[0];
            if (this.Y0 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            szcVar.setEnabled(z2);
            if (this.Y0 != null) {
                this.L0[0].setVisibility(0);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            int M = (hl.M(9.0f) + ((FrameLayout.LayoutParams) this.L0[1].getLayoutParams()).width) / 2;
            szc szcVar2 = this.L0[0];
            Property property = View.ALPHA;
            if (this.Y0 == null) {
                f3 = 0.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(szcVar2, property, f3));
            szc szcVar3 = this.L0[0];
            Property property2 = View.TRANSLATION_X;
            if (this.Y0 != null) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(szcVar3, property2, f2));
            szc szcVar4 = this.L0[1];
            if (this.Y0 == null) {
                f4 = -M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(szcVar4, property2, f4));
            animatorSet.setInterpolator(v43.g);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new utb(this));
            animatorSet.start();
            return;
        }
        if (this.Y0 == null && (this.D1 instanceof l0d)) {
            this.L0[2].a(false, true);
        }
        szc[] szcVarArr = this.L0;
        if (this.Y0 != null) {
            c = 2;
        } else {
            c = 0;
        }
        szcVarArr[c].setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        szc szcVar5 = this.L0[2];
        Property property3 = View.ALPHA;
        if (this.Y0 != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(szcVar5, property3, f);
        szc szcVar6 = this.L0[0];
        if (this.Y0 != null) {
            f3 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(szcVar6, property3, f3));
        animatorSet2.addListener(new ttb(this));
        animatorSet2.setInterpolator(v43.g);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }

    public final void q1(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nub.q1(boolean):void");
    }

    public final void r1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof w48) {
                ((w48) childAt).w(true);
            }
        }
    }

    @Override
    public final void setResourceProvider(trb trbVar) {
        this.a.a = trbVar;
    }

    @Override
    public final void h(long j, long j2) {
    }

    @Override
    public final void l(long j, long j2) {
    }

    public nub(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new otb(this);
        this.d = true;
        this.n = 1;
        lrb lrbVar = new lrb(this, 0, false);
        this.T = lrbVar;
        lrb lrbVar2 = new lrb(this, 0, true);
        this.U = lrbVar2;
        lrb lrbVar3 = new lrb(this, 1, false);
        this.V = lrbVar3;
        lrb lrbVar4 = new lrb(this, 1, true);
        this.W = lrbVar4;
        this.Z = -1;
        this.a0 = new btb(this, (byte) 0);
        this.y0 = new dub[2];
        this.N0 = new FrameLayout[2];
        this.O0 = new TextView[2];
        this.P0 = new TextView[2];
        this.Q0 = new FrameLayout[2];
        this.X0 = new HashMap();
        this.n1 = 0.5f;
        this.p1 = 0.0f;
        this.u1 = PorterDuff.Mode.SRC_IN;
        this.A1 = 1.0f;
        this.I1 = "640_360";
        this.J1 = 1920;
        this.M1 = true;
        this.U1 = new jw4(getParentActivity(), new eb9(this, (byte) 16));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof l0d) {
            l0d l0dVar = (l0d) obj;
            this.G1 = l0dVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = l0dVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = l0dVar.h;
                this.n1 = f;
                if (f < 0.0f && !xrb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        lrbVar.v = true;
        lrbVar3.v = true;
        lrbVar2.v = true;
        lrbVar4.v = true;
    }

    public nub(wrb wrbVar) {
        this(wrbVar, false, 0, false, false);
    }
}
