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
public class stb extends e implements qr3, kp7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public jtb B1;
    public fi5 C0;
    public jtb C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public vc0 E0;
    public Bitmap E1;
    public final int F;
    public rsb F0;
    public boolean F1;
    public final int G;
    public rsb G0;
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
    public rtb K1;
    public final long L;
    public kyc[] L0;
    public long L1;
    public final long M;
    public kyc[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public q49 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public r7 Q1;
    public long R;
    public srb R0;
    public ValueAnimator R1;
    public d65 S;
    public qtb S0;
    public jp0 S1;
    public final nqb T;
    public v66 T0;
    public qsb T1;
    public final nqb U;
    public fh5 U0;
    public final jw4 U1;
    public final nqb V;
    public b01 V0;
    public boolean V1;
    public final nqb W;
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
    public final tsb a;
    public final Runnable a0;
    public TLRPC.TL_wallPaper a1;
    public float a2;
    public final byte b;
    public boolean b0;
    public int b1;
    public float b2;
    public Scroller c;
    public b91 c0;
    public int c1;
    public boolean c2;
    public final boolean d;
    public FrameLayout d0;
    public int d1;
    public int d2;
    public o62 e;
    public TextView e0;
    public int e1;
    public ValueAnimator e2;
    public r7 f;
    public TextView f0;
    public int f1;
    public boolean f2;
    public final arb g0;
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
    public gi1 j2;
    public ArrayList k0;
    public int k1;
    public float k2;
    public hlc l0;
    public int l1;
    public ValueAnimator l2;
    public vsb m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public u99 p0;
    public float p1;
    public s30 q0;
    public float q1;
    public Drawable r;
    public br4 r0;
    public ktb r1;
    public int s;
    public s67 s0;
    public do2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public k7 v0;
    public int v1;
    public final zqb w;
    public osb w0;
    public ue0 w1;
    public boolean x;
    public otb x0;
    public uyc x1;
    public final int y;
    public final itb[] y0;
    public Bitmap y1;
    public itb z0;
    public Bitmap z1;

    public stb(arb arbVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        zqb i2;
        this.a = new tsb(this);
        this.d = true;
        this.n = 1;
        nqb nqbVar = new nqb(this, 0, false);
        this.T = nqbVar;
        nqb nqbVar2 = new nqb(this, 0, true);
        this.U = nqbVar2;
        nqb nqbVar3 = new nqb(this, 1, false);
        this.V = nqbVar3;
        nqb nqbVar4 = new nqb(this, 1, true);
        this.W = nqbVar4;
        this.Z = -1;
        this.a0 = new gsb(this, (byte) 0);
        this.y0 = new itb[2];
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
        this.U1 = new jw4(getParentActivity(), new ha9(this, (byte) 16));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = arbVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = arbVar.i(!z2);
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
            i2 = arbVar.i(false);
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
            brb.M = brb.B0();
            brb.O = true;
            brb.P = true;
            brb.t(arbVar, false, false);
        }
        op7.e().k(op7.x4, new Object[0]);
        nqbVar.v = true;
        nqbVar3.v = true;
        nqbVar2.v = true;
        nqbVar4.v = true;
    }

    @Override
    public final void A(boolean z) {
        o1();
    }

    @Override
    public final void N(String str) {
        o1();
    }

    public final void N0() {
        AnimatorSet animatorSet = this.D0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.D0 = animatorSet2;
        boolean z = this.G1;
        itb itbVar = this.z0;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(itbVar, View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(itbVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(r53.g);
        this.D0.addListener(new xsb(this, (byte) 1));
        this.D0.start();
    }

    public final void O0(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.stb.O0(boolean):void");
    }

    public final void P0(boolean z) {
        byte b = this.b;
        if (b == 2) {
            if (!z) {
                finishFragment();
                return;
            }
            return;
        }
        brb.o();
        op7.e().n(this, op7.C4);
        zqb zqbVar = this.w;
        if (b == 1) {
            if (this.i0) {
                zqbVar.c = this.y;
                zqbVar.d = this.E;
                zqbVar.e = this.F;
                zqbVar.f = this.G;
                zqbVar.g = this.H;
                zqbVar.h = this.I;
                zqbVar.i = this.J;
                zqbVar.j = this.K;
                zqbVar.k = this.L;
                zqbVar.l = this.M;
                zqbVar.m = this.N;
                zqbVar.n = this.Q;
                zqbVar.o = this.P;
                zqbVar.p = this.O;
            }
            brb.x1(this.g0, false, true, false, false, false);
        } else {
            if (zqbVar != null) {
                brb.x1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.j0) {
                arb arbVar = this.g0;
                if (arbVar.b != null && brb.H.get(arbVar.k()) == null) {
                    new File(arbVar.b).delete();
                }
            }
        }
        if (!z) {
            finishFragment();
        }
    }

    public final BitmapDrawable Q0(Drawable drawable) {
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
            hm.l2(colorMatrix, 0.94f);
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

    public final boolean R0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.stb.R0(boolean):boolean");
    }

    public final void S0() {
        int themedColor;
        o62 o62Var = this.e;
        int i = 0;
        if (o62Var != null) {
            o62Var.I(getThemedColor(brb.G8));
            this.e.O(getThemedColor(brb.E8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(brb.d6)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        vc0 vc0Var = this.E0;
        if (vc0Var != null) {
            vc0Var.invalidate();
        }
        if (this.r1 != null) {
            qm5 qm5Var = this.parentLayout;
            if (qm5Var != null && qm5Var.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().K(getThemedColor(brb.h5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().y0(-16777216);
                }
            } else {
                setNavigationBarColor(getThemedColor(brb.h5));
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                kyc[] kycVarArr = this.L0;
                if (i2 >= kycVarArr.length) {
                    break;
                }
                kyc kycVar = kycVarArr[i2];
                if (kycVar != null) {
                    kycVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                kyc[] kycVarArr2 = this.M0;
                if (i >= kycVarArr2.length) {
                    break;
                }
                kyc kycVar2 = kycVarArr2[i];
                if (kycVar2 != null) {
                    kycVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            asb.X(textView, brb.G6, this.a);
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

    public final int T0() {
        if (de2.U(this.currentAccount, -this.L1)) {
            return getMessagesController().m4.o2.f();
        }
        return getMessagesController().m4.g2.f();
    }

    public final ArrayList U0() {
        t10 t10Var = new t10(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s8));
        arrayList.add(new csb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.C8));
        arrayList.add(new csb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.D8));
        arrayList.add(new csb(this.u0, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.G8));
        arrayList.add(new csb(this.u0, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.E8));
        p pVar = this.X;
        if (pVar != null) {
            r7 r7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new csb(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.L6));
                arrayList.add(new csb(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.k6));
                arrayList.add(new csb(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l6));
            }
            arrayList.add(new csb(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.I5));
            if (r7Var != null) {
                t10 t10Var2 = new t10(pVar, (byte) 5);
                arrayList.add(new csb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var2, brb.G6));
                arrayList.add(new csb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var2, brb.E8));
                arrayList.add(new csb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var2, brb.F8));
                arrayList.add(new csb(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var2, brb.G8));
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
            nqb nqbVar = this.T;
            nqb nqbVar2 = this.V;
            arrayList.add(new csb(this.w0, 0, new Class[]{bd2.class}, (Paint) null, new Drawable[]{nqbVar, nqbVar2}, (bsb) null, brb.ub));
            arrayList.add(new csb(this.w0, 0, new Class[]{bd2.class}, (Paint) null, new Drawable[]{nqbVar, nqbVar2}, (bsb) null, brb.vb));
            arrayList.add(new csb(this.w0, 0, new Class[]{bd2.class}, (Paint) null, new Drawable[]{nqbVar, nqbVar2}, (bsb) null, brb.wb));
            arrayList.add(new csb(this.w0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nd));
            arrayList.add(new csb(this.w0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Tb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((csb) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    public final boolean V0(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.stb.V0(int):boolean");
    }

    public boolean W0() {
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && qm5Var.getBottomSheet() != null) {
            return true;
        }
        return false;
    }

    public final void X0() {
        float f;
        jp0 jp0Var = this.S1;
        if (jp0Var != null) {
            jp0Var.invalidate();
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
                kyc[] kycVarArr = this.L0;
                if (i3 >= kycVarArr.length) {
                    break;
                }
                kyc kycVar = kycVarArr[i3];
                if (kycVar != null) {
                    if (this.O1) {
                        f = this.p1 * this.q1;
                    } else {
                        f = 0.0f;
                    }
                    kycVar.setDimAmount(f);
                    this.L0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.p0 != null) {
            for (int i4 = 0; i4 < this.p0.getChildCount(); i4++) {
                View childAt = this.p0.getChildAt(i4);
                if (childAt instanceof dm1) {
                    i1((dm1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.w0 != null) {
            for (int i5 = 0; i5 < this.w0.getChildCount(); i5++) {
                View childAt2 = this.w0.getChildAt(i5);
                if (childAt2 instanceof dm1) {
                    i1((dm1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        jtb jtbVar = this.B1;
        if (jtbVar != null) {
            jtbVar.invalidate();
        }
        jtb jtbVar2 = this.C1;
        if (jtbVar2 != null) {
            jtbVar2.invalidate();
        }
        vc0 vc0Var = this.E0;
        if (vc0Var != null) {
            vc0Var.invalidate();
        }
    }

    public final void Y0(wh1 wh1Var) {
        if (getParentActivity() == null) {
            return;
        }
        j66 j66Var = new j66(23, this.currentAccount, this.a, getParentActivity(), this);
        j66Var.s1(wh1Var);
        j66Var.r1(this.X1, true);
        j66Var.t1(this.L1);
        if (!W0()) {
            j66Var.L2 = new gsb(this, (byte) 1);
        }
        showDialog(j66Var);
    }

    public final void Z0() {
        zqb i;
        arb arbVar = brb.M;
        if (arbVar == null) {
            return;
        }
        int i2 = arbVar.a0;
        if (i2 >= 0) {
            i = (zqb) arbVar.b0.get(i2);
        } else {
            i = arbVar.i(false);
        }
        if (this.w != null) {
            b1();
            brb.x1(this.g0, true, false, false, false, false);
            if (brb.M != null) {
                brb.O = false;
                brb.P = false;
                brb.M = null;
            }
            brb.t(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.g0.b);
            arb arbVar2 = this.g0;
            brb.u(file, arbVar2.a, arbVar2.G, false);
            ye7.t1(this.g0.F).J4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            op7.e().k(op7.s4, arbVar, i, Boolean.valueOf(this.j0));
        }
        brb.K1(eVar);
    }

    public final void a1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        zqb zqbVar = this.w;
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
                        if (zqbVar != null && (str = zqbVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            g1(false);
                            o1();
                        } else if (zqbVar == null) {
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
            qtb qtbVar = this.S0;
            if (qtbVar != null) {
                qtbVar.f();
            }
            nh7.a0(this.currentAccount).q1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 == null && zqbVar != null && !TextUtils.isEmpty(zqbVar.o)) {
            TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = zqbVar.o;
            getwallpaper.wallpaper = tL_inputWallPaperSlug;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new msb(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.i5));
        hashSet.add(Integer.valueOf(brb.h5));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.ec));
        hashSet.add(Integer.valueOf(brb.fe));
        hashSet.add(Integer.valueOf(brb.jc));
        hashSet.add(Integer.valueOf(brb.ee));
        hashSet.add(Integer.valueOf(brb.Wb));
        hashSet.add(Integer.valueOf(brb.Rd));
        hashSet.add(Integer.valueOf(brb.Ub));
        hashSet.add(Integer.valueOf(brb.Pd));
        hashSet.add(Integer.valueOf(brb.Rb));
        hashSet.add(Integer.valueOf(brb.Ld));
        hashSet.add(Integer.valueOf(brb.jd));
        hashSet.add(Integer.valueOf(brb.Db));
        hashSet.add(Integer.valueOf(brb.Cb));
        hashSet.add(Integer.valueOf(brb.Bb));
        hashSet.add(Integer.valueOf(brb.Ab));
        hashSet.add(Integer.valueOf(brb.Wc));
        hashSet.add(Integer.valueOf(brb.Vc));
        hashSet.add(Integer.valueOf(brb.tb));
        hashSet.add(Integer.valueOf(brb.sb));
        hashSet.add(Integer.valueOf(brb.rb));
        hashSet.add(Integer.valueOf(brb.ta));
        hashSet.add(Integer.valueOf(brb.Uc));
        hashSet.add(Integer.valueOf(brb.ra));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.Mj));
        hashSet.add(Integer.valueOf(brb.Kj));
        hashSet.add(Integer.valueOf(brb.Je));
        hashSet.add(Integer.valueOf(brb.Ke));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.B8));
    }

    public final void b1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        zqb zqbVar = this.w;
        if (zqbVar != null && !TextUtils.isEmpty(zqbVar.o) && (tL_wallPaper = this.Y0) != null && tL_wallPaper.document != null) {
            try {
                ad4.G(this.currentAccount);
                syc.e(jk5.c(zqbVar.o), new wab(ad4.J(this.Y0.document, null, true, true), (byte) 3));
            } catch (Throwable th) {
                fd4.g(th, true);
            }
        }
    }

    public final void c1() {
        d1(2, true);
    }

    @Override
    public final android.view.View createView(android.content.Context r52) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.stb.createView(android.content.Context):android.view.View");
    }

    public final void d1(int i, boolean z) {
        zqb zqbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (getParentActivity() != null && this.n != i && this.t1 == null && (zqbVar = this.w) != null) {
            if (z && i == 2 && (brb.a1() || zqbVar.j == 4294967296L)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = nd6.M0(2131752499, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                if (brb.a1() && (!brb.a1() || brb.I.j0.d == 0)) {
                    ieVar.U = nd6.M0(2131752478, null);
                    alertDialog$Builder.j(nd6.M0(2131752501, null), new isb(this, (byte) 7));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                } else {
                    ieVar.U = nd6.M0(2131752498, null);
                    alertDialog$Builder.j(nd6.M0(2131745813, null), new isb(this, (byte) 5));
                    alertDialog$Builder.g(nd6.M0(2131751704, null), new isb(this, (byte) 6));
                }
                showDialog(ieVar);
                return;
            }
            int i9 = this.n;
            this.n = i;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.h.setText(nd6.M0(2131751947, null));
                        if (zqbVar.f != 0) {
                            if (zqbVar.h != 0) {
                                i8 = 4;
                            } else if (zqbVar.g != 0) {
                                i8 = 3;
                            } else {
                                i8 = 2;
                            }
                        } else {
                            i8 = 1;
                        }
                        p pVar = this.X;
                        V0(3);
                        pVar.f(2, 4, i8, true);
                        this.X.e(zqbVar.h, 3);
                        this.X.e(zqbVar.g, 2);
                        this.X.e(zqbVar.f, 1);
                        p pVar2 = this.X;
                        int i10 = zqbVar.e;
                        if (i10 == 0) {
                            i10 = zqbVar.c;
                        }
                        pVar2.e(i10, 0);
                        this.M0[1].b(0, zqbVar.e);
                        this.M0[1].b(1, zqbVar.f);
                        this.M0[1].b(2, zqbVar.g);
                        this.M0[1].b(3, zqbVar.h);
                        if (zqbVar.g != 0) {
                            otb otbVar = this.x0;
                            if (i9 == 1) {
                                otbVar.i(0);
                            } else {
                                otbVar.g(0);
                            }
                        } else if (i9 == 2) {
                            this.x0.s(0);
                        }
                        this.w0.y0(0, hm.L(60.0f), null);
                        j1();
                    }
                    i2 = i9;
                } else {
                    this.h.setText(nd6.M0(2131751949, null));
                    int themedColor = getThemedColor(brb.Ee);
                    int i11 = brb.Fe;
                    if (brb.d1(i11)) {
                        i4 = getThemedColor(i11);
                    } else {
                        i4 = 0;
                    }
                    int i12 = brb.Ge;
                    if (brb.d1(i12)) {
                        i5 = getThemedColor(i12);
                    } else {
                        i5 = 0;
                    }
                    int i13 = brb.He;
                    if (brb.d1(i13)) {
                        i6 = getThemedColor(i13);
                    } else {
                        i6 = 0;
                    }
                    long j = zqbVar.k;
                    int i14 = (int) j;
                    if (i14 == 0 && j != 0) {
                        i4 = 0;
                    }
                    long j2 = zqbVar.l;
                    int i15 = (int) j2;
                    if (i15 == 0 && j2 != 0) {
                        i5 = 0;
                    }
                    long j3 = zqbVar.m;
                    int i16 = (int) j3;
                    if (i16 == 0 && j3 != 0) {
                        i6 = 0;
                    }
                    int i17 = (int) zqbVar.j;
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
                    V0(2);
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
                    if (i2 != 1 && zqbVar.g != 0) {
                        this.x0.g(0);
                    } else {
                        this.x0.i(0);
                    }
                    this.w0.y0(0, hm.L(60.0f), null);
                }
            } else {
                i2 = i9;
                this.h.setText(nd6.M0(2131751948, null));
                if (zqbVar.d != 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                p pVar8 = this.X;
                V0(1);
                pVar8.f(1, 2, i3, false);
                this.X.e(zqbVar.c, 0);
                int i18 = zqbVar.d;
                if (i18 != 0) {
                    this.X.e(i18, 1);
                }
                if (i2 == 2 || (i2 == 3 && zqbVar.g != 0)) {
                    this.x0.s(0);
                }
            }
            if (i != 1 && i != 3) {
                this.X.setMinBrightness(0.0f);
                this.X.setMaxBrightness(1.0f);
                return;
            }
            if (i2 == 2 && this.N0[1].getVisibility() == 0) {
                k1(0, true, true);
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
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        if (i == op7.q3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                m1(true);
            }
        } else if (i == op7.l4) {
            u99 u99Var = this.p0;
            if (u99Var != null) {
                int childCount = u99Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof xg3) {
                        ((xg3) childAt).k0(0, true);
                    }
                }
            }
        } else if (i == op7.m4) {
            osb osbVar = this.w0;
            if (osbVar != null) {
                osbVar.j1();
            }
        } else if (i == op7.C4) {
            if (this.v0 != null) {
                g1(true);
            }
        } else if (i == op7.i4) {
            Object obj = this.D1;
            if (obj instanceof fzc) {
                fzc fzcVar = (fzc) obj;
                if (fzcVar.a == null) {
                    fzcVar.a = (String) objArr[0];
                }
            }
        } else {
            long j = 0;
            if (i == op7.h4) {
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
                        zqb zqbVar = this.w;
                        if (zqbVar != null && (str = zqbVar.o) != null && str.equals(wallPaper.slug)) {
                            this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                            g1(false);
                            o1();
                        } else if (zqbVar == null) {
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
                qtb qtbVar = this.S0;
                if (qtbVar != null) {
                    qtbVar.f();
                }
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
                    if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                        j = iu6.r(j, wallPaper2.id);
                    }
                }
                TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
                getwallpapers.hash = j;
                ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new msb(this, (byte) 1)), this.classGuid);
            } else if (i == op7.x5 && this.L1 != 0) {
                finishFragment();
            }
        }
    }

    public final void e1(int i) {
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
        itb[] itbVarArr = this.y0;
        itb itbVar = itbVarArr[0];
        itb itbVar2 = itbVarArr[1];
        itbVarArr[0] = itbVar2;
        itbVarArr[1] = itbVar;
        this.v0.removeView(itbVar2);
        this.v0.addView(itbVarArr[0], this.v0.indexOfChild(itbVarArr[1]) + 1);
        itb itbVar3 = itbVarArr[0];
        this.z0 = itbVar3;
        itbVar3.setBackground(itbVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        r1(false);
        p1();
        itbVarArr[1].setVisibility(0);
        itbVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new cf0(this, (byte) 15));
        this.e2.addListener(new xsb(this, (byte) 0));
        this.e2.setInterpolator(r53.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(ep5.b(tL_wallPaper2.document), this.I1, null, null, null, tL_wallPaper2.document.size, "jpg", tL_wallPaper2, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper2;
        this.G1 = this.L0[2].s;
        o1();
    }

    public final void f1(int i, int i2, boolean z) {
        lj7 lj7Var;
        if (i2 == 0) {
            this.b1 = i;
        } else if (i2 == 1) {
            this.d1 = i;
        } else if (i2 == 2) {
            this.e1 = i;
        } else if (i2 == 3) {
            this.f1 = i;
        }
        r1(z);
        if (this.L0 != null) {
            int i3 = 0;
            while (true) {
                kyc[] kycVarArr = this.L0;
                if (i3 >= kycVarArr.length) {
                    break;
                }
                kyc kycVar = kycVarArr[i3];
                if (kycVar != null) {
                    kycVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && brb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof lj7) {
                lj7Var = (lj7) background;
            } else {
                lj7Var = new lj7();
                lj7Var.p(this.z0);
                if (this.F1) {
                    lj7Var.m(false);
                }
            }
            lj7 lj7Var2 = lj7Var;
            lj7Var2.n(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(lj7Var2);
            this.l1 = lj7Var2.f();
            this.m1 = 754974720;
        } else if (this.d1 != 0) {
            this.z0.setBackground(new GradientDrawable(ye0.c(this.j1), new int[]{this.b1, this.d1}));
            int U0 = hm.U0(hm.w0(this.b1, this.d1), false);
            this.m1 = U0;
            this.l1 = U0;
        } else {
            this.z0.setBackgroundColor(this.b1);
            int U02 = hm.U0(this.b1, false);
            this.m1 = U02;
            this.l1 = U02;
        }
        int i4 = brb.cd;
        boolean d1 = brb.d1(i4);
        tsb tsbVar = this.a;
        if (d1 && !(this.z0.getBackground() instanceof lj7)) {
            if (brb.s0() instanceof lj7) {
                getThemedColor(i4);
                tsbVar.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
            }
        } else {
            tsbVar.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            asb.s(imageView, brb.Zc, tsbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            asb.s(imageView2, brb.Zc, tsbVar, PorterDuff.Mode.MULTIPLY);
        }
        itb itbVar = this.z0;
        if (itbVar != null) {
            itbVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (brb.I.o() && (this.z0.getBackground() instanceof lj7)) {
                b01 b01Var = this.V0;
                if (b01Var != null) {
                    b01Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((lj7) this.z0.getBackground()).k);
                }
            } else {
                this.z0.getImageReceiver().W(null);
                b01 b01Var2 = this.V0;
                if (b01Var2 != null) {
                    b01Var2.setTwoSided(false);
                }
            }
            b01 b01Var3 = this.V0;
            if (b01Var3 != null) {
                b01Var3.setProgress(this.n1);
            }
        }
        osb osbVar = this.w0;
        if (osbVar != null) {
            osbVar.j1();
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

    public final void g1(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.stb.g1(boolean):void");
    }

    @Override
    public final int getObserverTag() {
        return this.v1;
    }

    @Override
    public final wqb getResourceProvider() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.N1) {
            return U0();
        }
        return super.getThemeDescriptions();
    }

    public final void h1(long j) {
        boolean z;
        this.L1 = j;
        if (j != 0 && j != getUserConfig().e()) {
            z = false;
        } else {
            z = true;
        }
        this.M1 = z;
    }

    public final void i1(dm1 dm1Var) {
        tsb tsbVar;
        float f;
        if (this.z0 == null) {
            return;
        }
        Bitmap bitmap = this.a.i;
        float f2 = 0.0f;
        if (bitmap != null) {
            float width = bitmap.getWidth();
            f = ((this.z0.getMeasuredWidth() - (Math.max(this.z0.getMeasuredWidth() / width, this.z0.getMeasuredHeight() / tsbVar.i.getHeight()) * width)) / 2.0f) + this.Z1 + 0.0f;
        } else {
            f = this.Z1 + 0.0f;
        }
        float y = dm1Var.getY() - ((-this.z0.K) + 0.0f);
        int measuredHeight = this.z0.getMeasuredHeight();
        if (this.O1) {
            f2 = this.p1 * this.q1;
        }
        dm1Var.x0 = true;
        dm1Var.w0 = measuredHeight;
        dm1Var.u0 = y;
        dm1Var.v0 = f;
        dm1Var.h2 = f2;
        dm1Var.i2.setColor(co2.p(-16777216, (int) (f2 * 255.0f)));
        dm1Var.invalidate();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b == 2) {
            if (this.c2 && motionEvent != null) {
                if (motionEvent.getY() > a.getCurrentActionBarHeight() + hm.m) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void j1() {
        if (this.v0 != null && this.M0 != null && this.w.g != 0) {
            SharedPreferences f1 = ye7.f1();
            if (!f1.getBoolean("bganimationhint", false)) {
                if (this.C0 == null) {
                    fi5 fi5Var = new fi5(getParentActivity(), 8);
                    this.C0 = fi5Var;
                    fi5Var.setShowingDuration(5000L);
                    this.C0.setAlpha(0.0f);
                    this.C0.setVisibility(4);
                    this.C0.setText(nd6.M0(2131753712, null));
                    this.C0.setExtraTranslationY(hm.L(6.0f));
                    this.m0.addView(this.C0, dve.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                }
                hm.d3(new wbb(this, f1, (byte) 9), 500L);
            }
        }
    }

    public final void k1(int i, boolean z, boolean z2) {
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
                    this.T0.g1(i6, (this.R0.getMeasuredWidth() - hm.L(124.0f)) / 2);
                }
            }
        }
        if (b == 1 || b == 2) {
            kyc[] kycVarArr = this.L0;
            if (z3) {
                c = 2;
            } else {
                c = 0;
            }
            kycVarArr[c].setVisibility(0);
        }
        if (i == 1) {
            b01 b01Var = this.V0;
            if (!b01Var.N) {
                float f11 = this.n1;
                if (f11 < 0.0f) {
                    float f12 = -f11;
                    this.n1 = f12;
                    b01Var.setProgress(f12);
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
                    osb osbVar = this.w0;
                    Property property = View.TRANSLATION_Y;
                    if (i == 1) {
                        f8 = -hm.L(21.0f);
                    } else {
                        f8 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(osbVar, property, f8));
                    kyc kycVar = this.L0[2];
                    Property property2 = View.ALPHA;
                    if (z3) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(kycVar, property2, f9));
                    kyc kycVar2 = this.L0[0];
                    if (z3) {
                        f10 = 0.0f;
                    } else {
                        f10 = 1.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(kycVar2, property2, f10));
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property2, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property2, 0.0f));
                    }
                    hm.t1(this.X.F[1]);
                } else if (b == 2) {
                    osb osbVar2 = this.w0;
                    Property property3 = View.TRANSLATION_Y;
                    int i12 = -frameLayoutArr[i].getMeasuredHeight();
                    if (this.C1 == null) {
                        i11 = 0;
                    }
                    int L = hm.L(i11 + 72) + i12;
                    if (W0()) {
                        i4 = hm.n;
                    } else {
                        i4 = 0;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(osbVar2, property3, L + i4));
                    kyc kycVar3 = this.L0[2];
                    Property property4 = View.ALPHA;
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(kycVar3, property4, f7));
                    kyc kycVar4 = this.L0[0];
                    if (z3) {
                        f13 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(kycVar4, property4, f13));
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
                    hm.t1(this.X.F[1]);
                }
            } else {
                osb osbVar3 = this.w0;
                Property property5 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(osbVar3, property5, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property5, frameLayout2.getMeasuredHeight()));
                kyc kycVar5 = this.L0[0];
                Property property6 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(kycVar5, property6, 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], property6, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, property6, 1.0f));
            }
            this.t1.playTogether(arrayList2);
            this.t1.addListener(new atb(this, z, i3, i, z3));
            this.t1.setInterpolator(r53.g);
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
                osb osbVar4 = this.w0;
                if (i == 1) {
                    f4 = -hm.L(21.0f);
                } else {
                    f4 = 0.0f;
                }
                osbVar4.setTranslationY(f4);
                kyc kycVar6 = this.L0[2];
                if (z3) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                kycVar6.setAlpha(f5);
                kyc kycVar7 = this.L0[0];
                if (z3) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                kycVar7.setAlpha(f6);
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                hm.t1(this.X.F[1]);
            } else if (b == 2) {
                osb osbVar5 = this.w0;
                if (i == 0) {
                    f = 343.0f;
                } else {
                    f = 316.0f;
                }
                int i13 = -hm.L(f);
                if (this.C1 == null) {
                    i11 = 0;
                }
                int L2 = hm.L(i11 + 72) + i13;
                if (W0()) {
                    i2 = hm.n;
                } else {
                    i2 = 0;
                }
                osbVar5.setTranslationY(L2 + i2);
                kyc kycVar8 = this.L0[2];
                if (z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                kycVar8.setAlpha(f2);
                kyc kycVar9 = this.L0[0];
                if (z3) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                kycVar9.setAlpha(f3);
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
                hm.t1(this.X.F[1]);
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
        kyc[] kycVarArr2 = this.L0;
        if (!z3) {
            c3 = 2;
        }
        kycVarArr2[c3].setVisibility(4);
    }

    public final void l1() {
        Window window;
        if (this.j2 != null) {
            return;
        }
        if (W0()) {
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        gi1 gi1Var = new gi1(this, getParentActivity(), canvas, (this.Q1.getMeasuredWidth() / 2.0f) + f, (this.Q1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.j2 = gi1Var;
        gi1Var.setOnTouchListener(new a12((byte) 28));
        this.k2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l2 = ofFloat;
        ofFloat.addUpdateListener(new hi1(this, (byte) 3));
        this.l2.addListener(new xsb(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(mu3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        hm.c3(new gsb(this, (byte) 2));
    }

    public final void m1(boolean z) {
        int i = (this.L1 > 0L ? 1 : (this.L1 == 0L ? 0 : -1));
        if (i > 0) {
            this.B1.c(nd6.M0(2131754173, null));
        } else if (i < 0) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.L1));
            jtb jtbVar = this.B1;
            if (N0 != null) {
                jtbVar.c(nd6.a0(null, null, 2131754174, N0.title));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < T0()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                    do2 do2Var = this.s1;
                    if (do2Var == null) {
                        do2Var = new do2(2131231981, 0);
                        this.s1 = do2Var;
                        do2Var.n = 1;
                    }
                    spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.G(T0(), "ReactionLevelRequiredBtn", new Object[0]));
                    this.B1.b(spannableStringBuilder, z);
                    return;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.X1;
                if (tL_premium_boostsStatus2 == null) {
                    if (this.L1 < 0 && !this.V1 && !this.W1 && tL_premium_boostsStatus2 == null) {
                        this.V1 = true;
                        getMessagesController().H0().a(this.L1, new jsb(this, (byte) 1));
                        return;
                    }
                    return;
                }
                this.B1.b(null, z);
                return;
            }
            jtbVar.c(nd6.a0(null, null, 2131754174, nd6.M0(2131754900, null).toLowerCase()));
        } else {
            this.B1.c(nd6.M0(2131754175, null));
        }
    }

    public final void n1() {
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
        g1(false);
    }

    public final void o1() {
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
            if (obj instanceof pq6) {
                pq6 pq6Var = (pq6) obj;
                TLRPC.Photo photo = pq6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize w = ad4.w(photo.sizes, this.J1, true, null, false);
                    ad4.G(this.currentAccount);
                    file = ad4.J(w, null, true, true);
                    str = ad4.r(null, w);
                    i = w.size;
                } else {
                    file = dp5.w(pq6Var.C);
                    str = file.getName();
                    i = pq6Var.G;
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
            String r = ad4.r(null, tL_wallPaper.document);
            if (!TextUtils.isEmpty(r)) {
                ad4.G(this.currentAccount);
                File J = ad4.J(tL_wallPaper.document, null, true, true);
                j = tL_wallPaper.document.size;
                str = r;
                file = J;
            } else {
                return;
            }
        }
        boolean exists = file.exists();
        int i2 = this.currentAccount;
        byte b = this.b;
        if (exists) {
            sr3.q(i2).v(this);
            this.z0.invalidate();
            if (b == 2) {
                if (j != 0 && this.L1 == 0) {
                    this.u0.setSubtitle(hm.i0(j, false, false));
                } else {
                    this.u0.setSubtitle(null);
                }
            }
        } else {
            sr3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(nd6.M0(2131748500, null));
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
            jtb jtbVar = this.B1;
            if (jtbVar != null) {
                if (exists) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                jtbVar.setAlpha(f);
            }
            jtb jtbVar2 = this.C1;
            if (jtbVar2 != null) {
                if (exists) {
                    f3 = 1.0f;
                }
                jtbVar2.setAlpha(f3);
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

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!R0(z)) {
            return false;
        }
        P0(true);
        return super.onBackPressed(z);
    }

    @Override
    public final void onBottomSheetCreated() {
        super.onBottomSheetCreated();
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && qm5Var.getBottomSheet() != null) {
            this.parentLayout.getBottomSheet().K(getThemedColor(brb.h5));
            if (this.b == 2 && this.L1 != 0) {
                this.parentLayout.getBottomSheet().y0(-16777216);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.q3);
        op7.e().b(this, op7.l4);
        op7.e().b(this, op7.m4);
        getNotificationCenter().b(this, op7.x5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            op7.e().b(this, op7.C4);
        }
        if (b == 2 || b == 1) {
            brb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = brb.h0;
        } else {
            Point point = hm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / hm.p));
            sb.append("_");
            this.I1 = mk9.l(sb, (int) (max / hm.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            op7.e().b(this, op7.i4);
            op7.e().b(this, op7.h4);
            this.v1 = sr3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                nh7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        op7.f(this.currentAccount).n(this, op7.q3);
        op7.e().n(this, op7.l4);
        op7.e().n(this, op7.m4);
        getNotificationCenter().n(this, op7.x5);
        vsb vsbVar = this.m0;
        if (vsbVar != null && this.S != null) {
            vsbVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            hm.c3(new jva((byte) 8));
        }
        int i = op7.C4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.k(null, null, null);
            op7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            op7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            op7.e().n(this, op7.i4);
            op7.e().n(this, op7.h4);
        }
        super.onFragmentDestroy();
        Q0(null);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.G1) {
            this.x1.b(false);
        }
        brb.b = false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        s30 s30Var = this.q0;
        if (s30Var != null) {
            s30Var.f();
        }
        otb otbVar = this.x0;
        if (otbVar != null) {
            otbVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        brb.b = true;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            S0();
            try {
                hlc hlcVar = this.l0;
                if (hlcVar != null) {
                    hm.w3(hlcVar, getThemedColor(brb.s8));
                }
                b01 b01Var = this.V0;
                if (b01Var != null) {
                    b01Var.setOuterColor(getThemedColor(brb.Mj));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (!z && this.b == 2) {
            this.a.k(null, null, null);
            op7.e().k(op7.C4, new Object[0]);
        }
    }

    public final void p1() {
        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
        this.z0.invalidate();
        this.R0.j1();
        if (this.n1 >= 0.0f) {
            this.z0.getImageReceiver().W(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.z0.getImageReceiver().P(null);
            }
            if (this.z0.getBackground() instanceof lj7) {
                this.z0.getImageReceiver().W(((lj7) this.z0.getBackground()).k);
            }
        }
        this.a.k(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        X0();
    }

    public final void q1() {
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
            kyc kycVar = this.L0[0];
            if (this.Y0 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            kycVar.setEnabled(z2);
            if (this.Y0 != null) {
                this.L0[0].setVisibility(0);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            int L = (hm.L(9.0f) + ((FrameLayout.LayoutParams) this.L0[1].getLayoutParams()).width) / 2;
            kyc kycVar2 = this.L0[0];
            Property property = View.ALPHA;
            if (this.Y0 == null) {
                f3 = 0.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(kycVar2, property, f3));
            kyc kycVar3 = this.L0[0];
            Property property2 = View.TRANSLATION_X;
            if (this.Y0 != null) {
                f2 = 0.0f;
            } else {
                f2 = L;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(kycVar3, property2, f2));
            kyc kycVar4 = this.L0[1];
            if (this.Y0 == null) {
                f4 = -L;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(kycVar4, property2, f4));
            animatorSet.setInterpolator(r53.g);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new zsb(this));
            animatorSet.start();
            return;
        }
        if (this.Y0 == null && (this.D1 instanceof ezc)) {
            this.L0[2].a(false, true);
        }
        kyc[] kycVarArr = this.L0;
        if (this.Y0 != null) {
            c = 2;
        } else {
            c = 0;
        }
        kycVarArr[c].setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        kyc kycVar5 = this.L0[2];
        Property property3 = View.ALPHA;
        if (this.Y0 != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(kycVar5, property3, f);
        kyc kycVar6 = this.L0[0];
        if (this.Y0 != null) {
            f3 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(kycVar6, property3, f3));
        animatorSet2.addListener(new ysb(this));
        animatorSet2.setInterpolator(r53.g);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }

    public final void r1(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.stb.r1(boolean):void");
    }

    public final void s1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof z38) {
                ((z38) childAt).w(true);
            }
        }
    }

    @Override
    public final void setResourceProvider(wqb wqbVar) {
        this.a.a = wqbVar;
    }

    @Override
    public final void h(long j, long j2) {
    }

    @Override
    public final void l(long j, long j2) {
    }

    public stb(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new tsb(this);
        this.d = true;
        this.n = 1;
        nqb nqbVar = new nqb(this, 0, false);
        this.T = nqbVar;
        nqb nqbVar2 = new nqb(this, 0, true);
        this.U = nqbVar2;
        nqb nqbVar3 = new nqb(this, 1, false);
        this.V = nqbVar3;
        nqb nqbVar4 = new nqb(this, 1, true);
        this.W = nqbVar4;
        this.Z = -1;
        this.a0 = new gsb(this, (byte) 0);
        this.y0 = new itb[2];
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
        this.U1 = new jw4(getParentActivity(), new ha9(this, (byte) 16));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof ezc) {
            ezc ezcVar = (ezc) obj;
            this.G1 = ezcVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = ezcVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = ezcVar.h;
                this.n1 = f;
                if (f < 0.0f && !brb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        nqbVar.v = true;
        nqbVar3.v = true;
        nqbVar2.v = true;
        nqbVar4.v = true;
    }

    public stb(arb arbVar) {
        this(arbVar, false, 0, false, false);
    }
}
