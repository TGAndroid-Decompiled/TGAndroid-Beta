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
public class ef extends Dialog implements Drawable.Callback, r28 {
    public static final int n1 = 0;
    public ie6 A0;
    public boolean B0;
    public final Drawable C0;
    public final Rect D0;
    public final float E0;
    public eb5 F0;
    public final Matrix G0;
    public final BitmapDrawable[] H;
    public ho0 H0;
    public final boolean[] I;
    public boolean I0;
    public final AnimatorSet[] J;
    public boolean J0;
    public byte K;
    public boolean K0;
    public boolean L;
    public boolean L0;
    public int M;
    public final ge M0;
    public DialogInterface.OnCancelListener N;
    public final ge N0;
    public ef O;
    public final ArrayList O0;
    public int P;
    public float P0;
    public DialogInterface.OnClickListener Q;
    public boolean Q0;
    public DialogInterface.OnDismissListener R;
    public float R0;
    public cxc S;
    public final z6c S0;
    public CharSequence[] T;
    public boolean T0;
    public int[] U;
    public boolean U0;
    public CharSequence V;
    public int V0;
    public String W;
    public int W0;
    public CharSequence X;
    public long X0;
    public int Y;
    public boolean Y0;
    public View Z;
    public FrameLayout Z0;
    public int a;
    public boolean a0;
    public dh0 a1;
    public View b;
    public int b0;
    public qe b1;
    public TextView c;
    public byte c0;
    public int c1;
    public w14 d;
    public HashMap d0;
    public int d1;
    public int e;
    public short e0;
    public int e1;
    public f8b f;
    public Drawable f0;
    public int f1;
    public int g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public z6c i0;
    public boolean i1;
    public final byte j0;
    public df j1;
    public int k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public final af m1;
    public w14 n;
    public boolean n0;
    public yi9 o0;
    public CharSequence p0;
    public we q0;
    public FrameLayout r;
    public String r0;
    public FrameLayout s;
    public we s0;
    public String t0;
    public iz9 u0;
    public String v0;
    public le w;
    public we w0;
    public LinearLayout x;
    public ViewGroup x0;
    public pe y;
    public rh6 y0;
    public TextView z0;

    public ef(int i, z6c z6cVar, Context context) {
        super(context, 2131755352);
        boolean z;
        boolean z2;
        float f;
        this.a = -1;
        this.e = -2;
        this.H = new BitmapDrawable[2];
        this.I = new boolean[2];
        this.J = new AnimatorSet[2];
        this.K = (byte) 12;
        this.M = d7c.B5;
        this.e0 = (short) 132;
        this.h0 = -1;
        this.l0 = true;
        this.m0 = true;
        this.n0 = true;
        this.B0 = true;
        this.G0 = new Matrix();
        this.M0 = new ge(this, (byte) 0);
        this.N0 = new ge(this, (byte) 1);
        this.O0 = new ArrayList();
        this.Q0 = true;
        this.R0 = 0.5f;
        this.T0 = true;
        this.c1 = -1;
        this.k1 = true;
        this.l1 = true;
        this.m1 = new af(this, (byte) 0);
        this.S0 = z6cVar;
        this.j0 = i;
        int i2 = d7c.b5;
        this.c1 = i2;
        int f2 = f(i2);
        this.V0 = f2;
        if (cn.B(f2) < 0.721f) {
            z = true;
        } else {
            z = false;
        }
        if (xwa.o() >= 2 && ((Build.VERSION.SDK_INT < 31 || ml6.e(256)) && z)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.U0 = z2;
        Rect rect = new Rect();
        this.D0 = rect;
        if (i != 3 || this.U0) {
            Drawable e = y50.e(context, 2131232598);
            this.C0 = e;
            if (i == 3) {
                f = 0.55f;
            } else if (z) {
                f = 0.8f;
            } else {
                f = 0.985f;
            }
            this.E0 = f;
            e.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
            e.getPadding(rect);
        }
        this.L = i == 3;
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
        long currentTimeMillis = System.currentTimeMillis() - this.X0;
        if (currentTimeMillis < j) {
            cn.h3(new ge(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        df dfVar = this.j1;
        if (dfVar != null) {
            dfVar.b = false;
            cn.r(dfVar.f);
            dfVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        cn.r(this.N0);
        eb5 eb5Var = this.F0;
        if (eb5Var != null) {
            Bitmap bitmap = eb5Var.f;
            eb5Var.b(null);
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.F0 = null;
        }
        this.H0 = null;
    }

    public final View d(int i) {
        ViewGroup viewGroup = this.x0;
        if (viewGroup != null) {
            return viewGroup.findViewWithTag(Integer.valueOf(i));
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        w14 w14Var;
        if (i == v28.r4 && (w14Var = this.n) != null) {
            w14Var.invalidate();
        }
    }

    @Override
    public void dismiss() {
        Activity X;
        cxc cxcVar = this.S;
        boolean z = false;
        View view = null;
        if (cxcVar != null) {
            this.S = null;
            cxcVar.a(new ge(this, (byte) 0));
        } else if (this.i1) {
        } else {
            this.i1 = true;
            v28.e().n(this, v28.r4);
            DialogInterface.OnDismissListener onDismissListener = this.R;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
            ef efVar = this.O;
            if (efVar != null) {
                efVar.dismiss();
            }
            df dfVar = this.j1;
            if (dfVar != null) {
                ef efVar2 = dfVar.j;
                if (dfVar.i && efVar2.b1 != null && super.isShowing()) {
                    Window window = efVar2.getWindow();
                    if (window != null) {
                        view = window.peekDecorView();
                    }
                    if (view != null && view.isAttachedToWindow() && ((X = cn.X(efVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                        dfVar.b();
                        dfVar.b = true;
                        dfVar.e++;
                        dfVar.c = false;
                        if (Build.VERSION.SDK_INT < 30 || !g2b.y(view, new b1(dfVar, (byte) 12))) {
                            z = true;
                        }
                        dfVar.d = z;
                        AnimatorSet d = dfVar.d(0.9f, 0.0f, dfVar.e());
                        dfVar.a = d;
                        d.addListener(new v5(dfVar, d, (byte) 3));
                        d.start();
                        ge geVar = dfVar.f;
                        float f = 1.0f;
                        try {
                            f = Math.max(0.0f, Settings.Global.getFloat(efVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                        } catch (Throwable unused) {
                        }
                        cn.h3(geVar, (f * 220.0f) + 500);
                        return;
                    }
                }
            }
            c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        df dfVar = this.j1;
        if ((dfVar != null && dfVar.b) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        df dfVar = this.j1;
        if ((dfVar != null && dfVar.b) || super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final int e() {
        int M;
        int M2 = (cn.q.x - cn.M(48.0f)) - (this.W0 << 1);
        if (cn.S1()) {
            if (cn.R1()) {
                M = cn.M(446.0f);
            } else {
                M = cn.M(496.0f);
            }
        } else {
            M = cn.M(356.0f);
        }
        int min = Math.min(M, M2);
        Rect rect = this.D0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return d7c.u0(i, this.S0);
    }

    public final android.view.View g(boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef.g(boolean):android.view.View");
    }

    public final j31 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.n0 = false;
        }
        he heVar = new he(d, (byte) 0);
        jn7 jn7Var = new jn7(this, d, z, (byte) 4);
        ?? obj = new Object();
        obj.a = heVar;
        obj.c = jn7Var;
        return obj;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, this.m1);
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
            df dfVar = this.j1;
            if (dfVar == null || !dfVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j(int i, boolean z) {
        int i2;
        boolean[] zArr = this.I;
        if (z) {
            if (zArr[i]) {
                return;
            }
        } else if (!zArr[i]) {
            return;
        }
        zArr[i] = z;
        AnimatorSet[] animatorSetArr = this.J;
        AnimatorSet animatorSet = animatorSetArr[i];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[i] = animatorSet2;
        BitmapDrawable bitmapDrawable = this.H[i];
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
            rk4.g(e, true);
        }
    }

    public final void k(int i) {
        this.c1 = -1;
        this.V0 = i;
        Drawable drawable = this.C0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
        }
        ho0 ho0Var = this.H0;
        if (ho0Var != null) {
            ho0Var.updateColors();
        }
    }

    public final void l(boolean z) {
        if (this.I0) {
            return;
        }
        this.I0 = true;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.I0) {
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
            ArrayList arrayList = this.O0;
            if (i < arrayList.size()) {
                oe oeVar = (oe) arrayList.get(i);
                oeVar.a.setTextColor(i2);
                oeVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void n(String str) {
        this.X = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            w14 w14Var = this.n;
            if (!isEmpty) {
                w14Var.setText(this.X);
                this.n.setVisibility(0);
                return;
            }
            w14Var.setVisibility(8);
        }
    }

    public final void o(int i) {
        this.k0 = i;
        rh6 rh6Var = this.y0;
        if (rh6Var != null) {
            rh6Var.a(true, i / 100.0f);
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        }
    }

    @Override
    public final void onBackPressed() {
        super.onBackPressed();
        ie6 ie6Var = this.A0;
        if (ie6Var != null) {
            ie6Var.y(this, -2);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        v28.e().b(this, v28.r4);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        df dfVar = this.j1;
        if (dfVar != null) {
            dfVar.k(z);
        }
    }

    public final void p(int i) {
        this.h1 = true;
        f8b f8bVar = this.f;
        if (f8bVar != null) {
            f8bVar.setTextColor(i);
        }
        w14 w14Var = this.n;
        if (w14Var != null) {
            w14Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.m0 && this.O == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = uo6.M0(2131744285, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131744286, null);
            alertDialog$Builder.j(uo6.M0(2131742658, null), null);
            alertDialog$Builder.g(uo6.M0(2131744294, null), new je(this));
            alertDialog$Builder.i(new n1(this, (byte) 1));
            try {
                this.O = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        ge geVar = this.N0;
        cn.r(geVar);
        cn.h3(geVar, j);
    }

    public final void s() {
        yi9 yi9Var;
        int u0;
        if (this.h0 >= 0 && this.d0 != null && (yi9Var = this.o0) != null && yi9Var.getAnimatedDrawable() != null && (u0 = d7c.u0(this.h0, this.i0)) != this.d1) {
            vi9 animatedDrawable = this.o0.getAnimatedDrawable();
            for (Map.Entry entry : this.d0.entrySet()) {
                if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.d1) {
                    entry.setValue(Integer.valueOf(u0));
                    animatedDrawable.M(u0, (String) entry.getKey());
                }
            }
            this.d1 = u0;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        le leVar = this.w;
        if (leVar != null) {
            leVar.postDelayed(runnable, j);
        }
    }

    @Override
    public final void setCancelable(boolean z) {
        super.setCancelable(z);
        this.k1 = z;
    }

    @Override
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        this.l1 = z;
        if (z) {
            this.k1 = true;
        }
    }

    @Override
    public final void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.N = onCancelListener;
        super.setOnCancelListener(onCancelListener);
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.V = charSequence;
        f8b f8bVar = this.f;
        if (f8bVar != null) {
            f8bVar.setText(charSequence);
        }
    }

    @Override
    public void show() {
        View view;
        if (!cn.O1(getContext())) {
            return;
        }
        this.i1 = false;
        super.show();
        df dfVar = this.j1;
        if (dfVar != null) {
            ef efVar = dfVar.j;
            if (dfVar.i && efVar.b1 != null) {
                boolean z = dfVar.b;
                dfVar.b = false;
                dfVar.e++;
                cn.r(dfVar.f);
                dfVar.b();
                if (!z) {
                    if (dfVar.m()) {
                        efVar.b1.setScaleX(0.9f);
                        efVar.b1.setScaleY(0.9f);
                    }
                    View j = dfVar.j();
                    if (j != null) {
                        j.setScaleX(0.8f);
                        j.setScaleY(0.8f);
                    }
                    dfVar.i().setAlpha(0.0f);
                }
                Window window = efVar.getWindow();
                if (window != null) {
                    view = window.peekDecorView();
                } else {
                    view = null;
                }
                if (!z && view != null && view.isAttachedToWindow() && !view.isLaidOut()) {
                    dfVar.g = view;
                    dfVar.h = new gc(dfVar, (byte) 2);
                    view.getViewTreeObserver().addOnPreDrawListener(dfVar.h);
                } else {
                    AnimatorSet d = dfVar.d(1.0f, 1.0f, null);
                    dfVar.a = d;
                    d.start();
                    dfVar.q();
                }
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null && this.j0 == 3) {
            frameLayout.setScaleX(0.0f);
            this.r.setScaleY(0.0f);
            this.r.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.3f)).setDuration(190L).start();
        }
        this.X0 = System.currentTimeMillis();
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        le leVar = this.w;
        if (leVar != null) {
            leVar.removeCallbacks(runnable);
        }
    }

    public ef(Context context) {
        this(3, null, context);
    }
}
