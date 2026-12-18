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
public class ee extends Dialog implements Drawable.Callback, r18 {
    public static final int n1 = 0;
    public bd6 A0;
    public boolean B0;
    public final Drawable C0;
    public final Rect D0;
    public final float E0;
    public x95 F0;
    public final Matrix G0;
    public final BitmapDrawable[] H;
    public hn0 H0;
    public final boolean[] I;
    public boolean I0;
    public final AnimatorSet[] J;
    public boolean J0;
    public byte K;
    public boolean K0;
    public boolean L;
    public boolean L0;
    public int M;
    public final fd M0;
    public DialogInterface.OnCancelListener N;
    public final fd N0;
    public ee O;
    public final ArrayList O0;
    public int P;
    public float P0;
    public DialogInterface.OnClickListener Q;
    public boolean Q0;
    public DialogInterface.OnDismissListener R;
    public float R0;
    public yvc S;
    public final f6c S0;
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
    public cg0 a1;
    public View b;
    public int b0;
    public qd b1;
    public TextView c;
    public byte c0;
    public int c1;
    public r04 d;
    public HashMap d0;
    public int d1;
    public int e;
    public short e0;
    public int e1;
    public h7b f;
    public Drawable f0;
    public int f1;
    public int g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public f6c i0;
    public boolean i1;
    public final byte j0;
    public de j1;
    public int k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public final ae m1;
    public r04 n;
    public boolean n0;
    public ei9 o0;
    public CharSequence p0;
    public wd q0;
    public FrameLayout r;
    public String r0;
    public FrameLayout s;
    public wd s0;
    public String t0;
    public sy9 u0;
    public String v0;
    public kd w;
    public wd w0;
    public LinearLayout x;
    public ViewGroup x0;
    public pd y;
    public kg6 y0;
    public TextView z0;

    public ee(int i, f6c f6cVar, Context context) {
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
        this.M = j6c.B5;
        this.e0 = (short) 132;
        this.h0 = -1;
        this.l0 = true;
        this.m0 = true;
        this.n0 = true;
        this.B0 = true;
        this.G0 = new Matrix();
        this.M0 = new fd(this, (byte) 0);
        this.N0 = new fd(this, (byte) 1);
        this.O0 = new ArrayList();
        this.Q0 = true;
        this.R0 = 0.5f;
        this.T0 = true;
        this.c1 = -1;
        this.k1 = true;
        this.l1 = true;
        this.m1 = new ae(this, (byte) 0);
        this.S0 = j6c.a1(f6cVar);
        this.j0 = i;
        int i2 = j6c.b5;
        this.c1 = i2;
        int f2 = f(i2);
        this.V0 = f2;
        if (cm.B(f2) < 0.721f) {
            z = true;
        } else {
            z = false;
        }
        if (hwa.o() >= 2 && ((Build.VERSION.SDK_INT < 31 || fk6.e(256)) && z)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.U0 = z2;
        Rect rect = new Rect();
        this.D0 = rect;
        if (i != 3 || this.U0) {
            Drawable e = y40.e(context, 2131232597);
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
            cm.g3(new fd(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        de deVar = this.j1;
        if (deVar != null) {
            deVar.b = false;
            cm.r(deVar.f);
            deVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        cm.r(this.N0);
        x95 x95Var = this.F0;
        if (x95Var != null) {
            Bitmap bitmap = x95Var.f;
            x95Var.c(null);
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
        r04 r04Var;
        if (i == v18.n4 && (r04Var = this.n) != null) {
            r04Var.invalidate();
        }
    }

    @Override
    public void dismiss() {
        Activity X;
        yvc yvcVar = this.S;
        boolean z = false;
        View view = null;
        if (yvcVar != null) {
            this.S = null;
            yvcVar.a(new fd(this, (byte) 0));
        } else if (this.i1) {
        } else {
            this.i1 = true;
            v18.e().n(this, v18.n4);
            DialogInterface.OnDismissListener onDismissListener = this.R;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
            ee eeVar = this.O;
            if (eeVar != null) {
                eeVar.dismiss();
            }
            de deVar = this.j1;
            if (deVar != null) {
                ee eeVar2 = deVar.j;
                if (deVar.i && eeVar2.b1 != null && super.isShowing()) {
                    Window window = eeVar2.getWindow();
                    if (window != null) {
                        view = window.peekDecorView();
                    }
                    if (view != null && view.isAttachedToWindow() && ((X = cm.X(eeVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                        deVar.b();
                        deVar.b = true;
                        deVar.e++;
                        deVar.c = false;
                        if (Build.VERSION.SDK_INT < 30 || !s1b.y(view, new b1(deVar, (byte) 10))) {
                            z = true;
                        }
                        deVar.d = z;
                        AnimatorSet d = deVar.d(0.9f, 0.0f, deVar.e());
                        deVar.a = d;
                        d.addListener(new v5(deVar, d, (byte) 3));
                        d.start();
                        fd fdVar = deVar.f;
                        float f = 1.0f;
                        try {
                            f = Math.max(0.0f, Settings.Global.getFloat(eeVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                        } catch (Throwable unused) {
                        }
                        cm.g3(fdVar, (f * 220.0f) + 500);
                        return;
                    }
                }
            }
            c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        de deVar = this.j1;
        if ((deVar != null && deVar.b) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        de deVar = this.j1;
        if ((deVar != null && deVar.b) || super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final int e() {
        int M;
        int M2 = (cm.q.x - cm.M(48.0f)) - (this.W0 << 1);
        if (cm.R1()) {
            if (cm.Q1()) {
                M = cm.M(446.0f);
            } else {
                M = cm.M(496.0f);
            }
        } else {
            M = cm.M(356.0f);
        }
        int min = Math.min(M, M2);
        Rect rect = this.D0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return j6c.u0(i, this.S0);
    }

    public final android.view.View g(boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee.g(boolean):android.view.View");
    }

    public final k21 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.n0 = false;
        }
        gd gdVar = new gd(d, (byte) 0);
        hm7 hm7Var = new hm7(this, d, z, (byte) 4);
        ?? obj = new Object();
        obj.a = gdVar;
        obj.c = hm7Var;
        return obj;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, this.m1);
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
            de deVar = this.j1;
            if (deVar == null || !deVar.b) {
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
            pj4.g(e, true);
        }
    }

    public final void k(int i) {
        this.c1 = -1;
        this.V0 = i;
        Drawable drawable = this.C0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
        }
        hn0 hn0Var = this.H0;
        if (hn0Var != null) {
            hn0Var.updateColors();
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
                nd ndVar = (nd) arrayList.get(i);
                ndVar.a.setTextColor(i2);
                ndVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void n(String str) {
        this.X = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            r04 r04Var = this.n;
            if (!isEmpty) {
                r04Var.setText(this.X);
                this.n.setVisibility(0);
                return;
            }
            r04Var.setVisibility(8);
        }
    }

    public final void o(int i) {
        this.k0 = i;
        kg6 kg6Var = this.y0;
        if (kg6Var != null) {
            kg6Var.a(true, i / 100.0f);
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        }
    }

    @Override
    public final void onBackPressed() {
        super.onBackPressed();
        bd6 bd6Var = this.A0;
        if (bd6Var != null) {
            bd6Var.p(this, -2);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        v18.e().b(this, v18.n4);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        de deVar = this.j1;
        if (deVar != null) {
            deVar.k(z);
        }
    }

    public final void p(int i) {
        this.h1 = true;
        h7b h7bVar = this.f;
        if (h7bVar != null) {
            h7bVar.setTextColor(i);
        }
        r04 r04Var = this.n;
        if (r04Var != null) {
            r04Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.m0 && this.O == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = on6.M0(2131744356, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131744357, null);
            alertDialog$Builder.j(on6.M0(2131742731, null), null);
            alertDialog$Builder.g(on6.M0(2131744365, null), new id(this));
            alertDialog$Builder.i(new n1(this, (byte) 1));
            try {
                this.O = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        fd fdVar = this.N0;
        cm.r(fdVar);
        cm.g3(fdVar, j);
    }

    public final void s() {
        ei9 ei9Var;
        int u0;
        if (this.h0 >= 0 && this.d0 != null && (ei9Var = this.o0) != null && ei9Var.getAnimatedDrawable() != null && (u0 = j6c.u0(this.h0, this.i0)) != this.d1) {
            bi9 animatedDrawable = this.o0.getAnimatedDrawable();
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
        kd kdVar = this.w;
        if (kdVar != null) {
            kdVar.postDelayed(runnable, j);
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
        h7b h7bVar = this.f;
        if (h7bVar != null) {
            h7bVar.setText(charSequence);
        }
    }

    @Override
    public void show() {
        View view;
        if (!cm.N1(getContext())) {
            return;
        }
        this.i1 = false;
        super.show();
        de deVar = this.j1;
        if (deVar != null) {
            ee eeVar = deVar.j;
            if (deVar.i && eeVar.b1 != null) {
                boolean z = deVar.b;
                deVar.b = false;
                deVar.e++;
                cm.r(deVar.f);
                deVar.b();
                if (!z) {
                    if (deVar.m()) {
                        eeVar.b1.setScaleX(0.9f);
                        eeVar.b1.setScaleY(0.9f);
                    }
                    View j = deVar.j();
                    if (j != null) {
                        j.setScaleX(0.8f);
                        j.setScaleY(0.8f);
                    }
                    deVar.i().setAlpha(0.0f);
                }
                Window window = eeVar.getWindow();
                if (window != null) {
                    view = window.peekDecorView();
                } else {
                    view = null;
                }
                if (!z && view != null && view.isAttachedToWindow() && !view.isLaidOut()) {
                    deVar.g = view;
                    deVar.h = new od(deVar, (byte) 1);
                    view.getViewTreeObserver().addOnPreDrawListener(deVar.h);
                } else {
                    AnimatorSet d = deVar.d(1.0f, 1.0f, null);
                    deVar.a = d;
                    d.start();
                    deVar.q();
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
        kd kdVar = this.w;
        if (kdVar != null) {
            kdVar.removeCallbacks(runnable);
        }
    }

    public ee(Context context) {
        this(3, null, context);
    }
}
