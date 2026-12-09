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
public class dzb extends e implements us3, zu7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public uyb B1;
    public zl5 C0;
    public uyb C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public dd0 E0;
    public Bitmap E1;
    public final int F;
    public cyb F0;
    public boolean F1;
    public final int G;
    public cyb G0;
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
    public czb K1;
    public final long L;
    public j4d[] L0;
    public long L1;
    public final long M;
    public j4d[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public ia9 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public t7 Q1;
    public long R;
    public dxb R0;
    public ValueAnimator R1;
    public x95 S;
    public bzb S0;
    public rp0 S1;
    public final awb T;
    public ra6 T0;
    public byb T1;
    public final awb U;
    public zk5 U0;
    public final ty4 U1;
    public final awb V;
    public k01 V0;
    public boolean V1;
    public final awb W;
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
    public final eyb a;
    public final Runnable a0;
    public TLRPC.TL_wallPaper a1;
    public float a2;
    public final byte b;
    public boolean b0;
    public int b1;
    public float b2;
    public Scroller c;
    public k91 c0;
    public int c1;
    public boolean c2;
    public final boolean d;
    public FrameLayout d0;
    public int d1;
    public int d2;
    public g72 e;
    public TextView e0;
    public int e1;
    public ValueAnimator e2;
    public t7 f;
    public TextView f0;
    public int f1;
    public boolean f2;
    public final mwb g0;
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
    public ri1 j2;
    public ArrayList k0;
    public int k1;
    public float k2;
    public wqc l0;
    public int l1;
    public ValueAnimator l2;
    public gyb m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public hf9 p0;
    public float p1;
    public a40 q0;
    public float q1;
    public Drawable r;
    public it4 r0;
    public vyb r1;
    public int s;
    public pa7 s0;
    public wo2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public m7 v0;
    public int v1;
    public final lwb w;
    public zxb w0;
    public cf0 w1;
    public boolean x;
    public zyb x0;
    public w4d x1;
    public final int y;
    public final tyb[] y0;
    public Bitmap y1;
    public tyb z0;
    public Bitmap z1;

    public dzb(mwb mwbVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        lwb i2;
        this.a = new eyb(this);
        this.d = true;
        this.n = 1;
        awb awbVar = new awb(this, 0, false);
        this.T = awbVar;
        awb awbVar2 = new awb(this, 0, true);
        this.U = awbVar2;
        awb awbVar3 = new awb(this, 1, false);
        this.V = awbVar3;
        awb awbVar4 = new awb(this, 1, true);
        this.W = awbVar4;
        this.Z = -1;
        this.a0 = new rxb(this, (byte) 0);
        this.y0 = new tyb[2];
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
        this.U1 = new ty4(getParentActivity(), new wl8(this, (byte) 23));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = mwbVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = mwbVar.i(!z2);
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
            i2 = mwbVar.i(false);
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
            nwb.M = nwb.C0();
            nwb.O = true;
            nwb.P = true;
            nwb.t(mwbVar, false, false);
        }
        dv7.e().k(dv7.z4, new Object[0]);
        awbVar.v = true;
        awbVar3.v = true;
        awbVar2.v = true;
        awbVar4.v = true;
    }

    @Override
    public final void C(boolean z) {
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
        tyb tybVar = this.z0;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(tybVar, View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(tybVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(t63.g);
        this.D0.addListener(new iyb(this, (byte) 1));
        this.D0.start();
    }

    @Override
    public final void O(String str) {
        o1();
    }

    public final void O0(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dzb.O0(boolean):void");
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
        nwb.o();
        dv7.e().n(this, dv7.E4);
        lwb lwbVar = this.w;
        if (b == 1) {
            if (this.i0) {
                lwbVar.c = this.y;
                lwbVar.d = this.E;
                lwbVar.e = this.F;
                lwbVar.f = this.G;
                lwbVar.g = this.H;
                lwbVar.h = this.I;
                lwbVar.i = this.J;
                lwbVar.j = this.K;
                lwbVar.k = this.L;
                lwbVar.l = this.M;
                lwbVar.m = this.N;
                lwbVar.n = this.Q;
                lwbVar.o = this.P;
                lwbVar.p = this.O;
            }
            nwb.z1(this.g0, false, true, false, false, false);
        } else {
            if (lwbVar != null) {
                nwb.z1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.j0) {
                mwb mwbVar = this.g0;
                if (mwbVar.b != null && nwb.H.get(mwbVar.k()) == null) {
                    new File(mwbVar.b).delete();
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
            bm.o2(colorMatrix, 0.94f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dzb.R0(boolean):boolean");
    }

    public final void S0() {
        int themedColor;
        g72 g72Var = this.e;
        int i = 0;
        if (g72Var != null) {
            g72Var.I(getThemedColor(nwb.G8));
            this.e.O(getThemedColor(nwb.E8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(nwb.d6)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        dd0 dd0Var = this.E0;
        if (dd0Var != null) {
            dd0Var.invalidate();
        }
        if (this.r1 != null) {
            jq5 jq5Var = this.parentLayout;
            if (jq5Var != null && jq5Var.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().H(getThemedColor(nwb.h5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            } else {
                setNavigationBarColor(getThemedColor(nwb.h5));
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                j4d[] j4dVarArr = this.L0;
                if (i2 >= j4dVarArr.length) {
                    break;
                }
                j4d j4dVar = j4dVarArr[i2];
                if (j4dVar != null) {
                    j4dVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                j4d[] j4dVarArr2 = this.M0;
                if (i >= j4dVarArr2.length) {
                    break;
                }
                j4d j4dVar2 = j4dVarArr2[i];
                if (j4dVar2 != null) {
                    j4dVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            lxb.X(textView, nwb.G6, this.a);
        }
        p pVar = this.X;
        if (pVar != null) {
            pVar.invalidate();
        }
        it4 it4Var = this.r0;
        if (it4Var != null) {
            it4Var.updateColors();
        }
    }

    public final int T0() {
        if (we2.U(this.currentAccount, -this.L1)) {
            return getMessagesController().n4.r2.f();
        }
        return getMessagesController().n4.j2.f();
    }

    public final ArrayList U0() {
        c20 c20Var = new c20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s8));
        arrayList.add(new nxb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.C8));
        arrayList.add(new nxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.D8));
        arrayList.add(new nxb(this.u0, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.G8));
        arrayList.add(new nxb(this.u0, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.E8));
        p pVar = this.X;
        if (pVar != null) {
            t7 t7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new nxb(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.L6));
                arrayList.add(new nxb(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
                arrayList.add(new nxb(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l6));
            }
            arrayList.add(new nxb(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.I5));
            if (t7Var != null) {
                c20 c20Var2 = new c20(pVar, (byte) 5);
                arrayList.add(new nxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var2, nwb.G6));
                arrayList.add(new nxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var2, nwb.E8));
                arrayList.add(new nxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var2, nwb.F8));
                arrayList.add(new nxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var2, nwb.G8));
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
            awb awbVar = this.T;
            awb awbVar2 = this.V;
            arrayList.add(new nxb(this.w0, 0, new Class[]{vd2.class}, (Paint) null, new Drawable[]{awbVar, awbVar2}, (mxb) null, nwb.ub));
            arrayList.add(new nxb(this.w0, 0, new Class[]{vd2.class}, (Paint) null, new Drawable[]{awbVar, awbVar2}, (mxb) null, nwb.vb));
            arrayList.add(new nxb(this.w0, 0, new Class[]{vd2.class}, (Paint) null, new Drawable[]{awbVar, awbVar2}, (mxb) null, nwb.wb));
            arrayList.add(new nxb(this.w0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Nd));
            arrayList.add(new nxb(this.w0, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Tb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((nxb) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    public final boolean V0(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dzb.V0(int):boolean");
    }

    public boolean W0() {
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && jq5Var.getBottomSheet() != null) {
            return true;
        }
        return false;
    }

    public final void X0() {
        float f;
        rp0 rp0Var = this.S1;
        if (rp0Var != null) {
            rp0Var.invalidate();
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
                j4d[] j4dVarArr = this.L0;
                if (i3 >= j4dVarArr.length) {
                    break;
                }
                j4d j4dVar = j4dVarArr[i3];
                if (j4dVar != null) {
                    if (this.O1) {
                        f = this.p1 * this.q1;
                    } else {
                        f = 0.0f;
                    }
                    j4dVar.setDimAmount(f);
                    this.L0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.p0 != null) {
            for (int i4 = 0; i4 < this.p0.getChildCount(); i4++) {
                View childAt = this.p0.getChildAt(i4);
                if (childAt instanceof pm1) {
                    i1((pm1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.w0 != null) {
            for (int i5 = 0; i5 < this.w0.getChildCount(); i5++) {
                View childAt2 = this.w0.getChildAt(i5);
                if (childAt2 instanceof pm1) {
                    i1((pm1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        uyb uybVar = this.B1;
        if (uybVar != null) {
            uybVar.invalidate();
        }
        uyb uybVar2 = this.C1;
        if (uybVar2 != null) {
            uybVar2.invalidate();
        }
        dd0 dd0Var = this.E0;
        if (dd0Var != null) {
            dd0Var.invalidate();
        }
    }

    public final void Y0(hi1 hi1Var) {
        if (getParentActivity() == null) {
            return;
        }
        fa6 fa6Var = new fa6(23, this.currentAccount, this.a, getParentActivity(), this);
        fa6Var.m1(hi1Var);
        fa6Var.l1(this.X1, true);
        fa6Var.n1(this.L1);
        if (!W0()) {
            fa6Var.H2 = new rxb(this, (byte) 1);
        }
        showDialog(fa6Var);
    }

    public final void Z0() {
        lwb i;
        mwb mwbVar = nwb.M;
        if (mwbVar == null) {
            return;
        }
        int i2 = mwbVar.a0;
        if (i2 >= 0) {
            i = (lwb) mwbVar.b0.get(i2);
        } else {
            i = mwbVar.i(false);
        }
        if (this.w != null) {
            b1();
            nwb.z1(this.g0, true, false, false, false, false);
            if (nwb.M != null) {
                nwb.O = false;
                nwb.P = false;
                nwb.M = null;
            }
            nwb.t(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.g0.b);
            mwb mwbVar2 = this.g0;
            nwb.u(file, mwbVar2.a, mwbVar2.G, false);
            xi7.s1(this.g0.F).J4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            dv7.e().k(dv7.u4, mwbVar, i, Boolean.valueOf(this.j0));
        }
        nwb.M1(eVar);
    }

    public final void a1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        lwb lwbVar = this.w;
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
                        if (lwbVar != null && (str = lwbVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            g1(false);
                            o1();
                        } else if (lwbVar == null) {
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
            bzb bzbVar = this.S0;
            if (bzbVar != null) {
                bzbVar.f();
            }
            ml7.a0(this.currentAccount).r1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 == null && lwbVar != null && !TextUtils.isEmpty(lwbVar.o)) {
            TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = lwbVar.o;
            getwallpaper.wallpaper = tL_inputWallPaperSlug;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new xxb(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.i5));
        hashSet.add(Integer.valueOf(nwb.h5));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.ec));
        hashSet.add(Integer.valueOf(nwb.fe));
        hashSet.add(Integer.valueOf(nwb.jc));
        hashSet.add(Integer.valueOf(nwb.ee));
        hashSet.add(Integer.valueOf(nwb.Wb));
        hashSet.add(Integer.valueOf(nwb.Rd));
        hashSet.add(Integer.valueOf(nwb.Ub));
        hashSet.add(Integer.valueOf(nwb.Pd));
        hashSet.add(Integer.valueOf(nwb.Rb));
        hashSet.add(Integer.valueOf(nwb.Ld));
        hashSet.add(Integer.valueOf(nwb.jd));
        hashSet.add(Integer.valueOf(nwb.Db));
        hashSet.add(Integer.valueOf(nwb.Cb));
        hashSet.add(Integer.valueOf(nwb.Bb));
        hashSet.add(Integer.valueOf(nwb.Ab));
        hashSet.add(Integer.valueOf(nwb.Wc));
        hashSet.add(Integer.valueOf(nwb.Vc));
        hashSet.add(Integer.valueOf(nwb.tb));
        hashSet.add(Integer.valueOf(nwb.sb));
        hashSet.add(Integer.valueOf(nwb.rb));
        hashSet.add(Integer.valueOf(nwb.ta));
        hashSet.add(Integer.valueOf(nwb.Uc));
        hashSet.add(Integer.valueOf(nwb.ra));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.Kj));
        hashSet.add(Integer.valueOf(nwb.Ij));
        hashSet.add(Integer.valueOf(nwb.Je));
        hashSet.add(Integer.valueOf(nwb.Ke));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.B8));
    }

    public final void b1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        lwb lwbVar = this.w;
        if (lwbVar != null && !TextUtils.isEmpty(lwbVar.o) && (tL_wallPaper = this.Y0) != null && tL_wallPaper.document != null) {
            try {
                hf4.H(this.currentAccount);
                s4d.e(co5.c(lwbVar.o), new mgb(hf4.L(this.Y0.document, null, true, true), (byte) 3));
            } catch (Throwable th) {
                mf4.g(th, true);
            }
        }
    }

    public final void c1() {
        d1(2, true);
    }

    @Override
    public final android.view.View createView(android.content.Context r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dzb.createView(android.content.Context):android.view.View");
    }

    public final void d1(int i, boolean z) {
        lwb lwbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (getParentActivity() != null && this.n != i && this.t1 == null && (lwbVar = this.w) != null) {
            if (z && i == 2 && (nwb.c1() || lwbVar.j == 4294967296L)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = kh6.M0(2131752524, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (nwb.c1() && (!nwb.c1() || nwb.I.j0.d == 0)) {
                    deVar.U = kh6.M0(2131752503, null);
                    alertDialog$Builder.j(kh6.M0(2131752526, null), new txb(this, (byte) 7));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                } else {
                    deVar.U = kh6.M0(2131752523, null);
                    alertDialog$Builder.j(kh6.M0(2131745781, null), new txb(this, (byte) 5));
                    alertDialog$Builder.g(kh6.M0(2131751729, null), new txb(this, (byte) 6));
                }
                showDialog(deVar);
                return;
            }
            int i9 = this.n;
            this.n = i;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.h.setText(kh6.M0(2131751972, null));
                        if (lwbVar.f != 0) {
                            if (lwbVar.h != 0) {
                                i8 = 4;
                            } else if (lwbVar.g != 0) {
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
                        this.X.e(lwbVar.h, 3);
                        this.X.e(lwbVar.g, 2);
                        this.X.e(lwbVar.f, 1);
                        p pVar2 = this.X;
                        int i10 = lwbVar.e;
                        if (i10 == 0) {
                            i10 = lwbVar.c;
                        }
                        pVar2.e(i10, 0);
                        this.M0[1].b(0, lwbVar.e);
                        this.M0[1].b(1, lwbVar.f);
                        this.M0[1].b(2, lwbVar.g);
                        this.M0[1].b(3, lwbVar.h);
                        if (lwbVar.g != 0) {
                            zyb zybVar = this.x0;
                            if (i9 == 1) {
                                zybVar.i(0);
                            } else {
                                zybVar.g(0);
                            }
                        } else if (i9 == 2) {
                            this.x0.s(0);
                        }
                        this.w0.A0(0, bm.M(60.0f), null);
                        j1();
                    }
                    i2 = i9;
                } else {
                    this.h.setText(kh6.M0(2131751974, null));
                    int themedColor = getThemedColor(nwb.Ee);
                    int i11 = nwb.Fe;
                    if (nwb.f1(i11)) {
                        i4 = getThemedColor(i11);
                    } else {
                        i4 = 0;
                    }
                    int i12 = nwb.Ge;
                    if (nwb.f1(i12)) {
                        i5 = getThemedColor(i12);
                    } else {
                        i5 = 0;
                    }
                    int i13 = nwb.He;
                    if (nwb.f1(i13)) {
                        i6 = getThemedColor(i13);
                    } else {
                        i6 = 0;
                    }
                    long j = lwbVar.k;
                    int i14 = (int) j;
                    if (i14 == 0 && j != 0) {
                        i4 = 0;
                    }
                    long j2 = lwbVar.l;
                    int i15 = (int) j2;
                    if (i15 == 0 && j2 != 0) {
                        i5 = 0;
                    }
                    long j3 = lwbVar.m;
                    int i16 = (int) j3;
                    if (i16 == 0 && j3 != 0) {
                        i6 = 0;
                    }
                    int i17 = (int) lwbVar.j;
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
                    if (i2 != 1 && lwbVar.g != 0) {
                        this.x0.g(0);
                    } else {
                        this.x0.i(0);
                    }
                    this.w0.A0(0, bm.M(60.0f), null);
                }
            } else {
                i2 = i9;
                this.h.setText(kh6.M0(2131751973, null));
                if (lwbVar.d != 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                p pVar8 = this.X;
                V0(1);
                pVar8.f(1, 2, i3, false);
                this.X.e(lwbVar.c, 0);
                int i18 = lwbVar.d;
                if (i18 != 0) {
                    this.X.e(i18, 1);
                }
                if (i2 == 2 || (i2 == 3 && lwbVar.g != 0)) {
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
        if (i == dv7.s3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                m1(true);
            }
        } else if (i == dv7.n4) {
            hf9 hf9Var = this.p0;
            if (hf9Var != null) {
                int childCount = hf9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof yh3) {
                        ((yh3) childAt).i0(0, true);
                    }
                }
            }
        } else if (i == dv7.o4) {
            zxb zxbVar = this.w0;
            if (zxbVar != null) {
                zxbVar.m1();
            }
        } else if (i == dv7.E4) {
            if (this.v0 != null) {
                g1(true);
            }
        } else if (i == dv7.k4) {
            Object obj = this.D1;
            if (obj instanceof h5d) {
                h5d h5dVar = (h5d) obj;
                if (h5dVar.a == null) {
                    h5dVar.a = (String) objArr[0];
                }
            }
        } else {
            long j = 0;
            if (i == dv7.j4) {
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
                        lwb lwbVar = this.w;
                        if (lwbVar != null && (str = lwbVar.o) != null && str.equals(wallPaper.slug)) {
                            this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                            g1(false);
                            o1();
                        } else if (lwbVar == null) {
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
                bzb bzbVar = this.S0;
                if (bzbVar != null) {
                    bzbVar.f();
                }
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
                    if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                        j = dy6.r(j, wallPaper2.id);
                    }
                }
                TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
                getwallpapers.hash = j;
                ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new xxb(this, (byte) 1)), this.classGuid);
            } else if (i == dv7.z5 && this.L1 != 0) {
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
        tyb[] tybVarArr = this.y0;
        tyb tybVar = tybVarArr[0];
        tyb tybVar2 = tybVarArr[1];
        tybVarArr[0] = tybVar2;
        tybVarArr[1] = tybVar;
        this.v0.removeView(tybVar2);
        this.v0.addView(tybVarArr[0], this.v0.indexOfChild(tybVarArr[1]) + 1);
        tyb tybVar3 = tybVarArr[0];
        this.z0 = tybVar3;
        tybVar3.setBackground(tybVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        r1(false);
        p1();
        tybVarArr[1].setVisibility(0);
        tybVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new kf0(this, (byte) 15));
        this.e2.addListener(new iyb(this, (byte) 0));
        this.e2.setInterpolator(t63.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(ws5.b(tL_wallPaper2.document), this.I1, null, null, null, tL_wallPaper2.document.size, "jpg", tL_wallPaper2, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper2;
        this.G1 = this.L0[2].s;
        o1();
    }

    public final void f1(int i, int i2, boolean z) {
        kn7 kn7Var;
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
                j4d[] j4dVarArr = this.L0;
                if (i3 >= j4dVarArr.length) {
                    break;
                }
                j4d j4dVar = j4dVarArr[i3];
                if (j4dVar != null) {
                    j4dVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && nwb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof kn7) {
                kn7Var = (kn7) background;
            } else {
                kn7Var = new kn7();
                kn7Var.s(this.z0);
                if (this.F1) {
                    kn7Var.o(false);
                }
            }
            kn7 kn7Var2 = kn7Var;
            kn7Var2.p(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(kn7Var2);
            this.l1 = kn7.f(this.b1, this.d1, this.e1, this.f1);
            this.m1 = 754974720;
        } else if (this.d1 != 0) {
            this.z0.setBackground(new GradientDrawable(gf0.c(this.j1), new int[]{this.b1, this.d1}));
            int W0 = bm.W0(bm.x0(this.b1, this.d1), false);
            this.m1 = W0;
            this.l1 = W0;
        } else {
            this.z0.setBackgroundColor(this.b1);
            int W02 = bm.W0(this.b1, false);
            this.m1 = W02;
            this.l1 = W02;
        }
        int i4 = nwb.cd;
        boolean f1 = nwb.f1(i4);
        eyb eybVar = this.a;
        if (f1 && !(this.z0.getBackground() instanceof kn7)) {
            if (nwb.s0() instanceof kn7) {
                getThemedColor(i4);
                eybVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
            }
        } else {
            eybVar.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            lxb.s(imageView, nwb.Zc, eybVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            lxb.s(imageView2, nwb.Zc, eybVar, PorterDuff.Mode.MULTIPLY);
        }
        tyb tybVar = this.z0;
        if (tybVar != null) {
            tybVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (nwb.I.o() && (this.z0.getBackground() instanceof kn7)) {
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((kn7) this.z0.getBackground()).h);
                }
            } else {
                this.z0.getImageReceiver().W(null);
                k01 k01Var2 = this.V0;
                if (k01Var2 != null) {
                    k01Var2.setTwoSided(false);
                }
            }
            k01 k01Var3 = this.V0;
            if (k01Var3 != null) {
                k01Var3.setProgress(this.n1);
            }
        }
        zxb zxbVar = this.w0;
        if (zxbVar != null) {
            zxbVar.m1();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dzb.g1(boolean):void");
    }

    @Override
    public final int getObserverTag() {
        return this.v1;
    }

    @Override
    public final iwb getResourceProvider() {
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

    public final void i1(pm1 pm1Var) {
        eyb eybVar;
        float f;
        if (this.z0 == null) {
            return;
        }
        Bitmap bitmap = this.a.i;
        float f2 = 0.0f;
        if (bitmap != null) {
            float width = bitmap.getWidth();
            f = ((this.z0.getMeasuredWidth() - (Math.max(this.z0.getMeasuredWidth() / width, this.z0.getMeasuredHeight() / eybVar.i.getHeight()) * width)) / 2.0f) + this.Z1 + 0.0f;
        } else {
            f = this.Z1 + 0.0f;
        }
        float y = pm1Var.getY() - ((-this.z0.K) + 0.0f);
        int measuredHeight = this.z0.getMeasuredHeight();
        if (this.O1) {
            f2 = this.p1 * this.q1;
        }
        pm1Var.w0 = true;
        pm1Var.v0 = measuredHeight;
        pm1Var.t0 = y;
        pm1Var.u0 = f;
        pm1Var.g2 = f2;
        pm1Var.h2.setColor(vo2.o(-16777216, (int) (f2 * 255.0f)));
        pm1Var.invalidate();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b == 2) {
            if (this.c2 && motionEvent != null) {
                if (motionEvent.getY() > a.getCurrentActionBarHeight() + bm.m) {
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
            SharedPreferences e1 = xi7.e1();
            if (!e1.getBoolean("bganimationhint", false)) {
                if (this.C0 == null) {
                    zl5 zl5Var = new zl5(getParentActivity(), 8);
                    this.C0 = zl5Var;
                    zl5Var.setShowingDuration(5000L);
                    this.C0.setAlpha(0.0f);
                    this.C0.setVisibility(4);
                    this.C0.setText(kh6.M0(2131753736, null));
                    this.C0.setExtraTranslationY(bm.M(6.0f));
                    this.m0.addView(this.C0, k1f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                }
                bm.g3(new rqb(this, e1, (byte) 4), 500L);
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
                    this.T0.g1(i6, (this.R0.getMeasuredWidth() - bm.M(124.0f)) / 2);
                }
            }
        }
        if (b == 1 || b == 2) {
            j4d[] j4dVarArr = this.L0;
            if (z3) {
                c = 2;
            } else {
                c = 0;
            }
            j4dVarArr[c].setVisibility(0);
        }
        if (i == 1) {
            k01 k01Var = this.V0;
            if (!k01Var.N) {
                float f11 = this.n1;
                if (f11 < 0.0f) {
                    float f12 = -f11;
                    this.n1 = f12;
                    k01Var.setProgress(f12);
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
                    zxb zxbVar = this.w0;
                    Property property = View.TRANSLATION_Y;
                    if (i == 1) {
                        f8 = -bm.M(21.0f);
                    } else {
                        f8 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(zxbVar, property, f8));
                    j4d j4dVar = this.L0[2];
                    Property property2 = View.ALPHA;
                    if (z3) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(j4dVar, property2, f9));
                    j4d j4dVar2 = this.L0[0];
                    if (z3) {
                        f10 = 0.0f;
                    } else {
                        f10 = 1.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(j4dVar2, property2, f10));
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property2, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property2, 0.0f));
                    }
                    bm.w1(this.X.F[1]);
                } else if (b == 2) {
                    zxb zxbVar2 = this.w0;
                    Property property3 = View.TRANSLATION_Y;
                    int i12 = -frameLayoutArr[i].getMeasuredHeight();
                    if (this.C1 == null) {
                        i11 = 0;
                    }
                    int M = bm.M(i11 + 72) + i12;
                    if (W0()) {
                        i4 = bm.n;
                    } else {
                        i4 = 0;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(zxbVar2, property3, M + i4));
                    j4d j4dVar3 = this.L0[2];
                    Property property4 = View.ALPHA;
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(j4dVar3, property4, f7));
                    j4d j4dVar4 = this.L0[0];
                    if (z3) {
                        f13 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(j4dVar4, property4, f13));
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
                    bm.w1(this.X.F[1]);
                }
            } else {
                zxb zxbVar3 = this.w0;
                Property property5 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(zxbVar3, property5, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property5, frameLayout2.getMeasuredHeight()));
                j4d j4dVar5 = this.L0[0];
                Property property6 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(j4dVar5, property6, 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], property6, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, property6, 1.0f));
            }
            this.t1.playTogether(arrayList2);
            this.t1.addListener(new lyb(this, z, i3, i, z3));
            this.t1.setInterpolator(t63.g);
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
                zxb zxbVar4 = this.w0;
                if (i == 1) {
                    f4 = -bm.M(21.0f);
                } else {
                    f4 = 0.0f;
                }
                zxbVar4.setTranslationY(f4);
                j4d j4dVar6 = this.L0[2];
                if (z3) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                j4dVar6.setAlpha(f5);
                j4d j4dVar7 = this.L0[0];
                if (z3) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                j4dVar7.setAlpha(f6);
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                bm.w1(this.X.F[1]);
            } else if (b == 2) {
                zxb zxbVar5 = this.w0;
                if (i == 0) {
                    f = 343.0f;
                } else {
                    f = 316.0f;
                }
                int i13 = -bm.M(f);
                if (this.C1 == null) {
                    i11 = 0;
                }
                int M2 = bm.M(i11 + 72) + i13;
                if (W0()) {
                    i2 = bm.n;
                } else {
                    i2 = 0;
                }
                zxbVar5.setTranslationY(M2 + i2);
                j4d j4dVar8 = this.L0[2];
                if (z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                j4dVar8.setAlpha(f2);
                j4d j4dVar9 = this.L0[0];
                if (z3) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                j4dVar9.setAlpha(f3);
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
                bm.w1(this.X.F[1]);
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
        j4d[] j4dVarArr2 = this.L0;
        if (!z3) {
            c3 = 2;
        }
        j4dVarArr2[c3].setVisibility(4);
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ri1 ri1Var = new ri1(this, getParentActivity(), canvas, (this.Q1.getMeasuredWidth() / 2.0f) + f, (this.Q1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.j2 = ri1Var;
        ri1Var.setOnTouchListener(new m12((byte) 28));
        this.k2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l2 = ofFloat;
        ofFloat.addUpdateListener(new si1(this, (byte) 3));
        this.l2.addListener(new iyb(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(pv3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        bm.f3(new rxb(this, (byte) 2));
    }

    public final void m1(boolean z) {
        int i = (this.L1 > 0L ? 1 : (this.L1 == 0L ? 0 : -1));
        if (i > 0) {
            this.B1.c(kh6.M0(2131754197, null));
        } else if (i < 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
            uyb uybVar = this.B1;
            if (M0 != null) {
                uybVar.c(kh6.a0(null, null, 2131754198, M0.title));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < T0()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                    wo2 wo2Var = this.s1;
                    if (wo2Var == null) {
                        wo2Var = new wo2(2131231985, 0);
                        this.s1 = wo2Var;
                        wo2Var.n = 1;
                    }
                    spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.G(T0(), "ReactionLevelRequiredBtn", new Object[0]));
                    this.B1.b(spannableStringBuilder, z);
                    return;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.X1;
                if (tL_premium_boostsStatus2 == null) {
                    if (this.L1 < 0 && !this.V1 && !this.W1 && tL_premium_boostsStatus2 == null) {
                        this.V1 = true;
                        getMessagesController().G0().a(this.L1, new uxb(this, (byte) 1));
                        return;
                    }
                    return;
                }
                this.B1.b(null, z);
                return;
            }
            uybVar.c(kh6.a0(null, null, 2131754198, kh6.M0(2131754900, null).toLowerCase()));
        } else {
            this.B1.c(kh6.M0(2131754199, null));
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
            if (obj instanceof lu6) {
                lu6 lu6Var = (lu6) obj;
                TLRPC.Photo photo = lu6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize x = hf4.x(photo.sizes, this.J1, true, null, false);
                    hf4.H(this.currentAccount);
                    file = hf4.L(x, null, true, true);
                    str = hf4.s(null, x);
                    i = x.size;
                } else {
                    file = vs5.w(lu6Var.C);
                    str = file.getName();
                    i = lu6Var.G;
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
            String s = hf4.s(null, tL_wallPaper.document);
            if (!TextUtils.isEmpty(s)) {
                hf4.H(this.currentAccount);
                File L = hf4.L(tL_wallPaper.document, null, true, true);
                j = tL_wallPaper.document.size;
                str = s;
                file = L;
            } else {
                return;
            }
        }
        boolean exists = file.exists();
        int i2 = this.currentAccount;
        byte b = this.b;
        if (exists) {
            ws3.q(i2).v(this);
            this.z0.invalidate();
            if (b == 2) {
                if (j != 0 && this.L1 == 0) {
                    this.u0.setSubtitle(bm.j0(j, false, false));
                } else {
                    this.u0.setSubtitle(null);
                }
            }
        } else {
            ws3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(kh6.M0(2131748513, null));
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
            uyb uybVar = this.B1;
            if (uybVar != null) {
                if (exists) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                uybVar.setAlpha(f);
            }
            uyb uybVar2 = this.C1;
            if (uybVar2 != null) {
                if (exists) {
                    f3 = 1.0f;
                }
                uybVar2.setAlpha(f3);
            }
        } else {
            this.f.setEnabled(exists);
            t7 t7Var = this.f;
            if (exists) {
                f3 = 1.0f;
            }
            t7Var.setAlpha(f3);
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
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && jq5Var.getBottomSheet() != null) {
            this.parentLayout.getBottomSheet().H(getThemedColor(nwb.h5));
            if (this.b == 2 && this.L1 != 0) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.s3);
        dv7.e().b(this, dv7.n4);
        dv7.e().b(this, dv7.o4);
        getNotificationCenter().b(this, dv7.z5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            dv7.e().b(this, dv7.E4);
        }
        if (b == 2 || b == 1) {
            nwb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = nwb.h0;
        } else {
            Point point = bm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / bm.p));
            sb.append("_");
            this.I1 = op9.l(sb, (int) (max / bm.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            dv7.e().b(this, dv7.k4);
            dv7.e().b(this, dv7.j4);
            this.v1 = ws3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                ml7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        dv7.f(this.currentAccount).n(this, dv7.s3);
        dv7.e().n(this, dv7.n4);
        dv7.e().n(this, dv7.o4);
        getNotificationCenter().n(this, dv7.z5);
        gyb gybVar = this.m0;
        if (gybVar != null && this.S != null) {
            gybVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            bm.f3(new mta((byte) 11));
        }
        int i = dv7.E4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.a(null, null, null);
            dv7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            dv7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            dv7.e().n(this, dv7.k4);
            dv7.e().n(this, dv7.j4);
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
        nwb.b = false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        a40 a40Var = this.q0;
        if (a40Var != null) {
            a40Var.f();
        }
        zyb zybVar = this.x0;
        if (zybVar != null) {
            zybVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        nwb.b = true;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            S0();
            try {
                wqc wqcVar = this.l0;
                if (wqcVar != null) {
                    bm.z3(wqcVar, getThemedColor(nwb.s8));
                }
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setOuterColor(getThemedColor(nwb.Kj));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (!z && this.b == 2) {
            this.a.a(null, null, null);
            dv7.e().k(dv7.E4, new Object[0]);
        }
    }

    public final void p1() {
        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
        this.z0.invalidate();
        this.R0.m1();
        if (this.n1 >= 0.0f) {
            this.z0.getImageReceiver().W(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.z0.getImageReceiver().P(null);
            }
            if (this.z0.getBackground() instanceof kn7) {
                this.z0.getImageReceiver().W(((kn7) this.z0.getBackground()).h);
            }
        }
        this.a.a(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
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
            j4d j4dVar = this.L0[0];
            if (this.Y0 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            j4dVar.setEnabled(z2);
            if (this.Y0 != null) {
                this.L0[0].setVisibility(0);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            int M = (bm.M(9.0f) + ((FrameLayout.LayoutParams) this.L0[1].getLayoutParams()).width) / 2;
            j4d j4dVar2 = this.L0[0];
            Property property = View.ALPHA;
            if (this.Y0 == null) {
                f3 = 0.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(j4dVar2, property, f3));
            j4d j4dVar3 = this.L0[0];
            Property property2 = View.TRANSLATION_X;
            if (this.Y0 != null) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(j4dVar3, property2, f2));
            j4d j4dVar4 = this.L0[1];
            if (this.Y0 == null) {
                f4 = -M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(j4dVar4, property2, f4));
            animatorSet.setInterpolator(t63.g);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new kyb(this));
            animatorSet.start();
            return;
        }
        if (this.Y0 == null && (this.D1 instanceof g5d)) {
            this.L0[2].a(false, true);
        }
        j4d[] j4dVarArr = this.L0;
        if (this.Y0 != null) {
            c = 2;
        } else {
            c = 0;
        }
        j4dVarArr[c].setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        j4d j4dVar5 = this.L0[2];
        Property property3 = View.ALPHA;
        if (this.Y0 != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(j4dVar5, property3, f);
        j4d j4dVar6 = this.L0[0];
        if (this.Y0 != null) {
            f3 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(j4dVar6, property3, f3));
        animatorSet2.addListener(new jyb(this));
        animatorSet2.setInterpolator(t63.g);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }

    public final void r1(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dzb.r1(boolean):void");
    }

    public final void s1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof m98) {
                ((m98) childAt).w(true);
            }
        }
    }

    @Override
    public final void setResourceProvider(iwb iwbVar) {
        this.a.a = iwbVar;
    }

    @Override
    public final void h(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }

    public dzb(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new eyb(this);
        this.d = true;
        this.n = 1;
        awb awbVar = new awb(this, 0, false);
        this.T = awbVar;
        awb awbVar2 = new awb(this, 0, true);
        this.U = awbVar2;
        awb awbVar3 = new awb(this, 1, false);
        this.V = awbVar3;
        awb awbVar4 = new awb(this, 1, true);
        this.W = awbVar4;
        this.Z = -1;
        this.a0 = new rxb(this, (byte) 0);
        this.y0 = new tyb[2];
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
        this.U1 = new ty4(getParentActivity(), new wl8(this, (byte) 23));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof g5d) {
            g5d g5dVar = (g5d) obj;
            this.G1 = g5dVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = g5dVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = g5dVar.h;
                this.n1 = f;
                if (f < 0.0f && !nwb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        awbVar.v = true;
        awbVar3.v = true;
        awbVar2.v = true;
        awbVar4.v = true;
    }

    public dzb(mwb mwbVar) {
        this(mwbVar, false, 0, false, false);
    }
}
