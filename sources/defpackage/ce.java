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
public class ce extends Dialog implements Drawable.Callback, nu7 {
    public static final int k1 = 0;
    public final Rect A0;
    public final float B0;
    public r45 C0;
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
    public final ed J0;
    public DialogInterface.OnCancelListener K;
    public final ed K0;
    public ce L;
    public final ArrayList L0;
    public int M;
    public float M0;
    public DialogInterface.OnClickListener N;
    public boolean N0;
    public DialogInterface.OnDismissListener O;
    public float O0;
    public xkc P;
    public final ewb P0;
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
    public qf0 X0;
    public int Y;
    public od Y0;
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
    public fx3 d;
    public int d0;
    public int d1;
    public int e;
    public int e0;
    public boolean e1;
    public xxa f;
    public ewb f0;
    public boolean f1;
    public final byte g0;
    public be g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public boolean j0;
    public final yd j1;
    public boolean k0;
    public ca9 l0;
    public CharSequence m0;
    public fx3 n;
    public ud n0;
    public String o0;
    public ud p0;
    public String q0;
    public FrameLayout r;
    public kq9 r0;
    public FrameLayout s;
    public String s0;
    public ud t0;
    public ViewGroup u0;
    public fa6 v0;
    public id w;
    public TextView w0;
    public LinearLayout x;
    public u66 x0;
    public nd y;
    public boolean y0;
    public final Drawable z0;

    public ce(int i, ewb ewbVar, Context context) {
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
        this.J = jwb.H5;
        this.b0 = (short) 132;
        this.e0 = -1;
        this.i0 = true;
        this.j0 = true;
        this.k0 = true;
        this.y0 = true;
        this.D0 = new Matrix();
        this.J0 = new ed(this, (byte) 0);
        this.K0 = new ed(this, (byte) 1);
        this.L0 = new ArrayList();
        this.N0 = true;
        this.O0 = 0.5f;
        this.Q0 = true;
        this.Z0 = -1;
        this.h1 = true;
        this.i1 = true;
        this.j1 = new yd(this, (byte) 0);
        this.P0 = jwb.b1(ewbVar);
        this.g0 = i;
        int i2 = jwb.h5;
        this.Z0 = i2;
        int f2 = f(i2);
        this.S0 = f2;
        if (am.B(f2) < 0.721f) {
            z = true;
        } else {
            z = false;
        }
        if (uma.o() >= 2 && ((Build.VERSION.SDK_INT < 31 || ae6.e(256)) && z)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.R0 = z2;
        Rect rect = new Rect();
        this.A0 = rect;
        if (i != 3 || this.R0) {
            Drawable e = j10.e(context, 2131232593);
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
            am.g3(new ed(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        be beVar = this.g1;
        if (beVar != null) {
            beVar.b = false;
            am.r(beVar.f);
            beVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        am.r(this.K0);
        r45 r45Var = this.C0;
        if (r45Var != null) {
            Bitmap bitmap = r45Var.d;
            r45Var.b(null);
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
        fx3 fx3Var;
        if (i == ru7.n4 && (fx3Var = this.n) != null) {
            fx3Var.invalidate();
        }
    }

    @Override
    public void dismiss() {
        Activity X;
        xkc xkcVar = this.P;
        boolean z = false;
        View view = null;
        if (xkcVar != null) {
            this.P = null;
            xkcVar.a(new ed(this, (byte) 0));
        } else if (this.f1) {
        } else {
            this.f1 = true;
            ru7.e().n(this, ru7.n4);
            DialogInterface.OnDismissListener onDismissListener = this.O;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
            ce ceVar = this.L;
            if (ceVar != null) {
                ceVar.dismiss();
            }
            be beVar = this.g1;
            if (beVar != null) {
                ce ceVar2 = beVar.j;
                if (beVar.i && ceVar2.Y0 != null && super.isShowing()) {
                    Window window = ceVar2.getWindow();
                    if (window != null) {
                        view = window.peekDecorView();
                    }
                    if (view != null && view.isAttachedToWindow() && ((X = am.X(ceVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                        beVar.b();
                        beVar.b = true;
                        beVar.e++;
                        beVar.c = false;
                        if (Build.VERSION.SDK_INT < 30 || !ksa.y(view, new c1(beVar, (byte) 10))) {
                            z = true;
                        }
                        beVar.d = z;
                        AnimatorSet d = beVar.d(0.9f, 0.0f, beVar.e());
                        beVar.a = d;
                        d.addListener(new v5(beVar, d, (byte) 3));
                        d.start();
                        ed edVar = beVar.f;
                        float f = 1.0f;
                        try {
                            f = Math.max(0.0f, Settings.Global.getFloat(ceVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                        } catch (Throwable unused) {
                        }
                        am.g3(edVar, (f * 220.0f) + 500);
                        return;
                    }
                }
            }
            c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        be beVar = this.g1;
        if ((beVar != null && beVar.b) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        be beVar = this.g1;
        if ((beVar != null && beVar.b) || super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final int e() {
        int M;
        int M2 = (am.q.x - am.M(48.0f)) - (this.T0 << 1);
        if (am.R1()) {
            if (am.Q1()) {
                M = am.M(446.0f);
            } else {
                M = am.M(496.0f);
            }
        } else {
            M = am.M(356.0f);
        }
        int min = Math.min(M, M2);
        Rect rect = this.A0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return jwb.w0(i, this.P0);
    }

    public final android.view.View g(boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce.g(boolean):android.view.View");
    }

    public final u11 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.k0 = false;
        }
        fd fdVar = new fd(d, (byte) 0);
        pf7 pf7Var = new pf7(this, d, z, (byte) 4);
        ?? obj = new Object();
        obj.a = fdVar;
        obj.c = pf7Var;
        return obj;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, this.j1);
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
            be beVar = this.g1;
            if (beVar == null || !beVar.b) {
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
            lf4.g(e, true);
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
                ld ldVar = (ld) arrayList.get(i);
                ldVar.a.setTextColor(i2);
                ldVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void n(String str) {
        this.U = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            fx3 fx3Var = this.n;
            if (!isEmpty) {
                fx3Var.setText(this.U);
                this.n.setVisibility(0);
                return;
            }
            fx3Var.setVisibility(8);
        }
    }

    public final void o(int i) {
        this.h0 = i;
        fa6 fa6Var = this.v0;
        if (fa6Var != null) {
            fa6Var.a(true, i / 100.0f);
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        }
    }

    @Override
    public final void onBackPressed() {
        super.onBackPressed();
        u66 u66Var = this.x0;
        if (u66Var != null) {
            u66Var.p(this, -2);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        ru7.e().b(this, ru7.n4);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        be beVar = this.g1;
        if (beVar != null) {
            beVar.k(z);
        }
    }

    public final void p(int i) {
        this.e1 = true;
        xxa xxaVar = this.f;
        if (xxaVar != null) {
            xxaVar.setTextColor(i);
        }
        fx3 fx3Var = this.n;
        if (fx3Var != null) {
            fx3Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.j0 && this.L == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P0, getContext());
            String M0 = jh6.M0(2131744408, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131744409, null);
            alertDialog$Builder.j(jh6.M0(2131742784, null), null);
            alertDialog$Builder.g(jh6.M0(2131744417, null), new gd(this));
            alertDialog$Builder.i(new o1(this, (byte) 1));
            try {
                this.L = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        ed edVar = this.K0;
        am.r(edVar);
        am.g3(edVar, j);
    }

    public final void s() {
        ca9 ca9Var;
        int w0;
        if (this.e0 >= 0 && this.a0 != null && (ca9Var = this.l0) != null && ca9Var.getAnimatedDrawable() != null && (w0 = jwb.w0(this.e0, this.f0)) != this.a1) {
            z99 animatedDrawable = this.l0.getAnimatedDrawable();
            for (Map.Entry entry : this.a0.entrySet()) {
                if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.a1) {
                    entry.setValue(Integer.valueOf(w0));
                    animatedDrawable.M(w0, (String) entry.getKey());
                }
            }
            this.a1 = w0;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        id idVar = this.w;
        if (idVar != null) {
            idVar.postDelayed(runnable, j);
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
        xxa xxaVar = this.f;
        if (xxaVar != null) {
            xxaVar.setText(charSequence);
        }
    }

    @Override
    public void show() {
        View view;
        if (!am.N1(getContext())) {
            return;
        }
        this.f1 = false;
        super.show();
        be beVar = this.g1;
        if (beVar != null) {
            ce ceVar = beVar.j;
            if (beVar.i && ceVar.Y0 != null) {
                boolean z = beVar.b;
                beVar.b = false;
                beVar.e++;
                am.r(beVar.f);
                beVar.b();
                if (!z) {
                    if (beVar.m()) {
                        ceVar.Y0.setScaleX(0.9f);
                        ceVar.Y0.setScaleY(0.9f);
                    }
                    View j = beVar.j();
                    if (j != null) {
                        j.setScaleX(0.8f);
                        j.setScaleY(0.8f);
                    }
                    beVar.i().setAlpha(0.0f);
                }
                Window window = ceVar.getWindow();
                if (window != null) {
                    view = window.peekDecorView();
                } else {
                    view = null;
                }
                if (!z && view != null && view.isAttachedToWindow() && !view.isLaidOut()) {
                    beVar.g = view;
                    beVar.h = new md(beVar, (byte) 1);
                    view.getViewTreeObserver().addOnPreDrawListener(beVar.h);
                } else {
                    AnimatorSet d = beVar.d(1.0f, 1.0f, null);
                    beVar.a = d;
                    d.start();
                    beVar.q();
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
        id idVar = this.w;
        if (idVar != null) {
            idVar.removeCallbacks(runnable);
        }
    }

    public ce(Context context) {
        this(3, null, context);
    }
}
