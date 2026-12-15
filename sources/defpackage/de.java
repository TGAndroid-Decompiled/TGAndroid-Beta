package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class de extends Dialog implements Drawable.Callback, ov7 {
    public static final int k1 = 0;
    public final Rect A0;
    public final float B0;
    public i55 C0;
    public final Matrix D0;
    public final BitmapDrawable[] E;
    public rm0 E0;
    public final boolean[] F;
    public boolean F0;
    public final AnimatorSet[] G;
    public boolean G0;
    public byte H;
    public boolean H0;
    public boolean I;
    public boolean I0;
    public int J;
    public final fd J0;
    public DialogInterface.OnCancelListener K;
    public final fd K0;
    public de L;
    public final ArrayList L0;
    public int M;
    public float M0;
    public DialogInterface.OnClickListener N;
    public boolean N0;
    public DialogInterface.OnDismissListener O;
    public float O0;
    public zmc P;
    public final ayb P0;
    public CharSequence[] Q;
    public boolean Q0;
    public int[] R;
    public boolean R0;
    public CharSequence S;
    public int S0;
    public String T;
    public int T0;
    public CharSequence U;
    public long U0;
    public int V;
    public boolean V0;
    public View W;
    public FrameLayout W0;
    public boolean X;
    public rf0 X0;
    public int Y;
    public pd Y0;
    public byte Z;
    public int Z0;
    public int a;
    public HashMap a0;
    public int a1;
    public View b;
    public short b0;
    public int b1;
    public TextView c;
    public Drawable c0;
    public int c1;
    public wx3 d;
    public int d0;
    public int d1;
    public int e;
    public int e0;
    public boolean e1;
    public lza f;
    public ayb f0;
    public boolean f1;
    public final byte g0;
    public ce g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public boolean j0;
    public final zd j1;
    public boolean k0;
    public hb9 l0;
    public CharSequence m0;
    public wx3 n;
    public vd n0;
    public String o0;
    public vd p0;
    public String q0;
    public FrameLayout r;
    public sr9 r0;
    public FrameLayout s;
    public String s0;
    public vd t0;
    public ViewGroup u0;
    public eb6 v0;
    public jd w;
    public TextView w0;
    public LinearLayout x;
    public t76 x0;
    public od y;
    public boolean y0;
    public final Drawable z0;

    public de(int i, ayb aybVar, Context context) {
        super(context, 2131755352);
        boolean z;
        boolean z2;
        float f;
        this.a = -1;
        this.e = -2;
        this.E = new BitmapDrawable[2];
        this.F = new boolean[2];
        this.G = new AnimatorSet[2];
        this.H = (byte) 12;
        this.J = eyb.B5;
        this.b0 = (short) 132;
        this.e0 = -1;
        this.i0 = true;
        this.j0 = true;
        this.k0 = true;
        this.y0 = true;
        this.D0 = new Matrix();
        this.J0 = new fd(this, (byte) 0);
        this.K0 = new fd(this, (byte) 1);
        this.L0 = new ArrayList();
        this.N0 = true;
        this.O0 = 0.5f;
        this.Q0 = true;
        this.Z0 = -1;
        this.h1 = true;
        this.i1 = true;
        this.j1 = new zd(this, (byte) 0);
        this.P0 = eyb.a1(aybVar);
        this.g0 = i;
        int i2 = eyb.b5;
        this.Z0 = i2;
        int f2 = f(i2);
        this.S0 = f2;
        if (bm.B(f2) < 0.721f) {
            z = true;
        } else {
            z = false;
        }
        if (hoa.o() >= 2 && ((Build.VERSION.SDK_INT < 31 || ze6.e(256)) && z)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.R0 = z2;
        Rect rect = new Rect();
        this.A0 = rect;
        if (i != 3 || this.R0) {
            Drawable e = o40.e(context, 2131232593);
            this.z0 = e;
            if (i == 3) {
                f = 0.55f;
            } else if (z) {
                f = 0.8f;
            } else {
                f = 0.985f;
            }
            this.B0 = f;
            e.setColorFilter(new PorterDuffColorFilter(this.S0, PorterDuff.Mode.MULTIPLY));
            e.getPadding(rect);
        }
        this.I = i == 3;
    }

    public static boolean a(View view) {
        if (!view.onCheckIsTextEditor()) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                while (childCount > 0) {
                    childCount--;
                    if (a(viewGroup.getChildAt(childCount))) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void b(long j) {
        long currentTimeMillis = System.currentTimeMillis() - this.U0;
        if (currentTimeMillis < j) {
            bm.g3(new fd(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        ce ceVar = this.g1;
        if (ceVar != null) {
            ceVar.b = false;
            bm.r(ceVar.f);
            ceVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        bm.r(this.K0);
        i55 i55Var = this.C0;
        if (i55Var != null) {
            Bitmap bitmap = i55Var.f;
            i55Var.c(null);
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.C0 = null;
        }
        this.E0 = null;
    }

    public final View d(int i) {
        ViewGroup viewGroup = this.u0;
        if (viewGroup != null) {
            return viewGroup.findViewWithTag(Integer.valueOf(i));
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wx3 wx3Var;
        if (i == sv7.n4 && (wx3Var = this.n) != null) {
            wx3Var.invalidate();
        }
    }

    @Override
    public void dismiss() {
        Activity X;
        zmc zmcVar = this.P;
        boolean z = false;
        View view = null;
        if (zmcVar != null) {
            this.P = null;
            zmcVar.a(new fd(this, (byte) 0));
        } else if (this.f1) {
        } else {
            this.f1 = true;
            sv7.e().n(this, sv7.n4);
            DialogInterface.OnDismissListener onDismissListener = this.O;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
            de deVar = this.L;
            if (deVar != null) {
                deVar.dismiss();
            }
            ce ceVar = this.g1;
            if (ceVar != null) {
                de deVar2 = ceVar.j;
                if (ceVar.i && deVar2.Y0 != null && super.isShowing()) {
                    Window window = deVar2.getWindow();
                    if (window != null) {
                        view = window.peekDecorView();
                    }
                    if (view != null && view.isAttachedToWindow() && ((X = bm.X(deVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                        ceVar.b();
                        ceVar.b = true;
                        ceVar.e++;
                        ceVar.c = false;
                        if (Build.VERSION.SDK_INT < 30 || !xta.y(view, new c1(ceVar, (byte) 10))) {
                            z = true;
                        }
                        ceVar.d = z;
                        AnimatorSet d = ceVar.d(0.9f, 0.0f, ceVar.e());
                        ceVar.a = d;
                        d.addListener(new v5(ceVar, d, (byte) 3));
                        d.start();
                        fd fdVar = ceVar.f;
                        float f = 1.0f;
                        try {
                            f = Math.max(0.0f, Settings.Global.getFloat(deVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                        } catch (Throwable unused) {
                        }
                        bm.g3(fdVar, (f * 220.0f) + 500);
                        return;
                    }
                }
            }
            c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ce ceVar = this.g1;
        if ((ceVar != null && ceVar.b) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ce ceVar = this.g1;
        if ((ceVar != null && ceVar.b) || super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final int e() {
        int M;
        int M2 = (bm.q.x - bm.M(48.0f)) - (this.T0 << 1);
        if (bm.R1()) {
            if (bm.Q1()) {
                M = bm.M(446.0f);
            } else {
                M = bm.M(496.0f);
            }
        } else {
            M = bm.M(356.0f);
        }
        int min = Math.min(M, M2);
        Rect rect = this.A0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return eyb.u0(i, this.P0);
    }

    public final android.view.View g(boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de.g(boolean):android.view.View");
    }

    public final u11 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.k0 = false;
        }
        gd gdVar = new gd(d, (byte) 0);
        qg7 qg7Var = new qg7(this, d, z, (byte) 4);
        ?? obj = new Object();
        obj.a = gdVar;
        obj.c = qg7Var;
        return obj;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            gzb.X(textView, eyb.k7, this.j1);
        }
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        this.w.invalidate();
        this.x.invalidate();
    }

    @Override
    public boolean isShowing() {
        if (super.isShowing()) {
            ce ceVar = this.g1;
            if (ceVar == null || !ceVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j(int i, boolean z) {
        int i2;
        boolean[] zArr = this.F;
        if (z) {
            if (zArr[i]) {
                return;
            }
        } else if (!zArr[i]) {
            return;
        }
        zArr[i] = z;
        AnimatorSet[] animatorSetArr = this.G;
        AnimatorSet animatorSet = animatorSetArr[i];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[i] = animatorSet2;
        BitmapDrawable bitmapDrawable = this.E[i];
        if (bitmapDrawable != null) {
            if (z) {
                i2 = 255;
            } else {
                i2 = 0;
            }
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", i2));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new a8(this, i, (byte) 1));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void k(int i) {
        this.Z0 = -1;
        this.S0 = i;
        Drawable drawable = this.z0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.S0, PorterDuff.Mode.MULTIPLY));
        }
        rm0 rm0Var = this.E0;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
    }

    public final void l(boolean z) {
        if (this.F0) {
            return;
        }
        this.F0 = true;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.F0) {
            attributes.softInputMode = 16;
            attributes.flags &= -131073;
        } else {
            attributes.softInputMode = 48;
            attributes.flags |= 131072;
        }
        window.setAttributes(attributes);
    }

    public final void m(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                md mdVar = (md) arrayList.get(i);
                mdVar.a.setTextColor(i2);
                mdVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void n(String str) {
        this.U = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            wx3 wx3Var = this.n;
            if (!isEmpty) {
                wx3Var.setText(this.U);
                this.n.setVisibility(0);
                return;
            }
            wx3Var.setVisibility(8);
        }
    }

    public final void o(int i) {
        this.h0 = i;
        eb6 eb6Var = this.v0;
        if (eb6Var != null) {
            eb6Var.a(true, i / 100.0f);
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        }
    }

    @Override
    public final void onBackPressed() {
        super.onBackPressed();
        t76 t76Var = this.x0;
        if (t76Var != null) {
            t76Var.o(this, -2);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        sv7.e().b(this, sv7.n4);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        ce ceVar = this.g1;
        if (ceVar != null) {
            ceVar.k(z);
        }
    }

    public final void p(int i) {
        this.e1 = true;
        lza lzaVar = this.f;
        if (lzaVar != null) {
            lzaVar.setTextColor(i);
        }
        wx3 wx3Var = this.n;
        if (wx3Var != null) {
            wx3Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.j0 && this.L == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P0, getContext());
            String M0 = ii6.M0(2131744392, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.M0(2131744393, null);
            alertDialog$Builder.j(ii6.M0(2131742767, null), null);
            alertDialog$Builder.g(ii6.M0(2131744401, null), new hd(this));
            alertDialog$Builder.i(new o1(this, (byte) 1));
            try {
                this.L = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        fd fdVar = this.K0;
        bm.r(fdVar);
        bm.g3(fdVar, j);
    }

    public final void s() {
        hb9 hb9Var;
        int u0;
        if (this.e0 >= 0 && this.a0 != null && (hb9Var = this.l0) != null && hb9Var.getAnimatedDrawable() != null && (u0 = eyb.u0(this.e0, this.f0)) != this.a1) {
            eb9 animatedDrawable = this.l0.getAnimatedDrawable();
            for (Map.Entry entry : this.a0.entrySet()) {
                if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.a1) {
                    entry.setValue(Integer.valueOf(u0));
                    animatedDrawable.M(u0, (String) entry.getKey());
                }
            }
            this.a1 = u0;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        jd jdVar = this.w;
        if (jdVar != null) {
            jdVar.postDelayed(runnable, j);
        }
    }

    @Override
    public final void setCancelable(boolean z) {
        super.setCancelable(z);
        this.h1 = z;
    }

    @Override
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        this.i1 = z;
        if (z) {
            this.h1 = true;
        }
    }

    @Override
    public final void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.K = onCancelListener;
        super.setOnCancelListener(onCancelListener);
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.S = charSequence;
        lza lzaVar = this.f;
        if (lzaVar != null) {
            lzaVar.setText(charSequence);
        }
    }

    @Override
    public void show() {
        View view;
        if (!bm.N1(getContext())) {
            return;
        }
        this.f1 = false;
        super.show();
        ce ceVar = this.g1;
        if (ceVar != null) {
            de deVar = ceVar.j;
            if (ceVar.i && deVar.Y0 != null) {
                boolean z = ceVar.b;
                ceVar.b = false;
                ceVar.e++;
                bm.r(ceVar.f);
                ceVar.b();
                if (!z) {
                    if (ceVar.m()) {
                        deVar.Y0.setScaleX(0.9f);
                        deVar.Y0.setScaleY(0.9f);
                    }
                    View j = ceVar.j();
                    if (j != null) {
                        j.setScaleX(0.8f);
                        j.setScaleY(0.8f);
                    }
                    ceVar.i().setAlpha(0.0f);
                }
                Window window = deVar.getWindow();
                if (window != null) {
                    view = window.peekDecorView();
                } else {
                    view = null;
                }
                if (!z && view != null && view.isAttachedToWindow() && !view.isLaidOut()) {
                    ceVar.g = view;
                    ceVar.h = new nd(ceVar, (byte) 1);
                    view.getViewTreeObserver().addOnPreDrawListener(ceVar.h);
                } else {
                    AnimatorSet d = ceVar.d(1.0f, 1.0f, null);
                    ceVar.a = d;
                    d.start();
                    ceVar.q();
                }
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null && this.g0 == 3) {
            frameLayout.setScaleX(0.0f);
            this.r.setScaleY(0.0f);
            this.r.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.3f)).setDuration(190L).start();
        }
        this.U0 = System.currentTimeMillis();
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        jd jdVar = this.w;
        if (jdVar != null) {
            jdVar.removeCallbacks(runnable);
        }
    }

    public de(Context context) {
        this(3, null, context);
    }
}
