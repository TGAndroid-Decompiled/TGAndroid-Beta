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
public class df extends Dialog implements Drawable.Callback, a38 {
    public static final int n1 = 0;
    public de6 A0;
    public boolean B0;
    public final Drawable C0;
    public final Rect D0;
    public final float E0;
    public ab5 F0;
    public final Matrix G0;
    public final BitmapDrawable[] H;
    public eo0 H0;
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
    public df O;
    public final ArrayList O0;
    public int P;
    public float P0;
    public DialogInterface.OnClickListener Q;
    public boolean Q0;
    public DialogInterface.OnDismissListener R;
    public float R0;
    public qhe S;
    public final krd S0;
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
    public ah0 a1;
    public View b;
    public int b0;
    public qe b1;
    public TextView c;
    public byte c0;
    public int c1;
    public t14 d;
    public HashMap d0;
    public int d1;
    public int e;
    public short e0;
    public int e1;
    public x8b f;
    public Drawable f0;
    public int f1;
    public int g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public krd i0;
    public boolean i1;
    public final byte j0;
    public cf j1;
    public int k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public final ze m1;
    public t14 n;
    public boolean n0;
    public tj9 o0;
    public CharSequence p0;
    public ve q0;
    public FrameLayout r;
    public String r0;
    public FrameLayout s;
    public ve s0;
    public String t0;
    public c0a u0;
    public String v0;
    public le w;
    public ve w0;
    public LinearLayout x;
    public ViewGroup x0;
    public pe y;
    public mh6 y0;
    public TextView z0;

    public df(int i, krd krdVar, Context context) {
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
        this.M = ord.B5;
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
        this.m1 = new ze(this, (byte) 0);
        this.S0 = krdVar;
        this.j0 = i;
        int i2 = ord.b5;
        this.c1 = i2;
        int f2 = f(i2);
        this.V0 = f2;
        if (an.B(f2) < 0.721f) {
            z = true;
        } else {
            z = false;
        }
        if (pxa.o() >= 2 && ((Build.VERSION.SDK_INT < 31 || il6.e(256)) && z)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.U0 = z2;
        Rect rect = new Rect();
        this.D0 = rect;
        if (i != 3 || this.U0) {
            Drawable e = w50.e(context, 2131232598);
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
            an.i3(new ge(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        cf cfVar = this.j1;
        if (cfVar != null) {
            cfVar.b = false;
            an.r(cfVar.f);
            cfVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        an.r(this.N0);
        ab5 ab5Var = this.F0;
        if (ab5Var != null) {
            Bitmap bitmap = ab5Var.f;
            ab5Var.b(null);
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
        t14 t14Var;
        if (i == e38.r4 && (t14Var = this.n) != null) {
            t14Var.invalidate();
        }
    }

    @Override
    public void dismiss() {
        Activity X;
        qhe qheVar = this.S;
        boolean z = false;
        View view = null;
        if (qheVar != null) {
            this.S = null;
            qheVar.a(new ge(this, (byte) 0));
        } else if (this.i1) {
        } else {
            this.i1 = true;
            e38.e().n(this, e38.r4);
            DialogInterface.OnDismissListener onDismissListener = this.R;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
            df dfVar = this.O;
            if (dfVar != null) {
                dfVar.dismiss();
            }
            cf cfVar = this.j1;
            if (cfVar != null) {
                df dfVar2 = cfVar.j;
                if (cfVar.i && dfVar2.b1 != null && super.isShowing()) {
                    Window window = dfVar2.getWindow();
                    if (window != null) {
                        view = window.peekDecorView();
                    }
                    if (view != null && view.isAttachedToWindow() && ((X = an.X(dfVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                        cfVar.b();
                        cfVar.b = true;
                        cfVar.e++;
                        cfVar.c = false;
                        if (Build.VERSION.SDK_INT < 30 || !y2b.y(view, new b1(cfVar, (byte) 12))) {
                            z = true;
                        }
                        cfVar.d = z;
                        AnimatorSet d = cfVar.d(0.9f, 0.0f, cfVar.e());
                        cfVar.a = d;
                        d.addListener(new v5(cfVar, d, (byte) 3));
                        d.start();
                        ge geVar = cfVar.f;
                        float f = 1.0f;
                        try {
                            f = Math.max(0.0f, Settings.Global.getFloat(dfVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                        } catch (Throwable unused) {
                        }
                        an.i3(geVar, (f * 220.0f) + 500);
                        return;
                    }
                }
            }
            c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        cf cfVar = this.j1;
        if ((cfVar != null && cfVar.b) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cf cfVar = this.j1;
        if ((cfVar != null && cfVar.b) || super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final int e() {
        int M;
        int M2 = (an.q.x - an.M(48.0f)) - (this.W0 << 1);
        if (an.S1()) {
            if (an.R1()) {
                M = an.M(446.0f);
            } else {
                M = an.M(496.0f);
            }
        } else {
            M = an.M(356.0f);
        }
        int min = Math.min(M, M2);
        Rect rect = this.D0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return ord.u0(i, this.S0);
    }

    public final android.view.View g(boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df.g(boolean):android.view.View");
    }

    public final f31 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.n0 = false;
        }
        he heVar = new he(d, (byte) 0);
        pn7 pn7Var = new pn7(this, d, z, (byte) 4);
        ?? obj = new Object();
        obj.a = heVar;
        obj.c = pn7Var;
        return obj;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, this.m1);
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
            cf cfVar = this.j1;
            if (cfVar == null || !cfVar.b) {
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
            mk4.g(e, true);
        }
    }

    public final void k(int i) {
        this.c1 = -1;
        this.V0 = i;
        Drawable drawable = this.C0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
        }
        eo0 eo0Var = this.H0;
        if (eo0Var != null) {
            eo0Var.updateColors();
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
            t14 t14Var = this.n;
            if (!isEmpty) {
                t14Var.setText(this.X);
                this.n.setVisibility(0);
                return;
            }
            t14Var.setVisibility(8);
        }
    }

    public final void o(int i) {
        this.k0 = i;
        mh6 mh6Var = this.y0;
        if (mh6Var != null) {
            mh6Var.a(true, i / 100.0f);
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        }
    }

    @Override
    public final void onBackPressed() {
        super.onBackPressed();
        de6 de6Var = this.A0;
        if (de6Var != null) {
            de6Var.o(this, -2);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        e38.e().b(this, e38.r4);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        cf cfVar = this.j1;
        if (cfVar != null) {
            cfVar.k(z);
        }
    }

    public final void p(int i) {
        this.h1 = true;
        x8b x8bVar = this.f;
        if (x8bVar != null) {
            x8bVar.setTextColor(i);
        }
        t14 t14Var = this.n;
        if (t14Var != null) {
            t14Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.m0 && this.O == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = qo6.M0(2131744285, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131744286, null);
            alertDialog$Builder.j(qo6.M0(2131742658, null), null);
            alertDialog$Builder.g(qo6.M0(2131744294, null), new je(this));
            alertDialog$Builder.i(new n1(this, (byte) 1));
            try {
                this.O = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        ge geVar = this.N0;
        an.r(geVar);
        an.i3(geVar, j);
    }

    public final void s() {
        tj9 tj9Var;
        int u0;
        if (this.h0 >= 0 && this.d0 != null && (tj9Var = this.o0) != null && tj9Var.getAnimatedDrawable() != null && (u0 = ord.u0(this.h0, this.i0)) != this.d1) {
            qj9 animatedDrawable = this.o0.getAnimatedDrawable();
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
        x8b x8bVar = this.f;
        if (x8bVar != null) {
            x8bVar.setText(charSequence);
        }
    }

    @Override
    public void show() {
        View view;
        if (!an.O1(getContext())) {
            return;
        }
        this.i1 = false;
        super.show();
        cf cfVar = this.j1;
        if (cfVar != null) {
            df dfVar = cfVar.j;
            if (cfVar.i && dfVar.b1 != null) {
                boolean z = cfVar.b;
                cfVar.b = false;
                cfVar.e++;
                an.r(cfVar.f);
                cfVar.b();
                if (!z) {
                    if (cfVar.m()) {
                        dfVar.b1.setScaleX(0.9f);
                        dfVar.b1.setScaleY(0.9f);
                    }
                    View j = cfVar.j();
                    if (j != null) {
                        j.setScaleX(0.8f);
                        j.setScaleY(0.8f);
                    }
                    cfVar.i().setAlpha(0.0f);
                }
                Window window = dfVar.getWindow();
                if (window != null) {
                    view = window.peekDecorView();
                } else {
                    view = null;
                }
                if (!z && view != null && view.isAttachedToWindow() && !view.isLaidOut()) {
                    cfVar.g = view;
                    cfVar.h = new gc(cfVar, (byte) 2);
                    view.getViewTreeObserver().addOnPreDrawListener(cfVar.h);
                } else {
                    AnimatorSet d = cfVar.d(1.0f, 1.0f, null);
                    cfVar.a = d;
                    d.start();
                    cfVar.q();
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

    public df(Context context) {
        this(3, null, context);
    }
}
