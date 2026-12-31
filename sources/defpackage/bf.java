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
public class bf extends Dialog implements Drawable.Callback, ss7 {
    public static final int n1 = 0;
    public x46 A0;
    public boolean B0;
    public final Drawable C0;
    public final Rect D0;
    public final float E0;
    public f45 F0;
    public final Matrix G0;
    public final BitmapDrawable[] H;
    public cn0 H0;
    public final boolean[] I;
    public boolean I0;
    public final AnimatorSet[] J;
    public boolean J0;
    public byte K;
    public boolean K0;
    public boolean L;
    public boolean L0;
    public int M;
    public final ee M0;
    public DialogInterface.OnCancelListener N;
    public final ee N0;
    public bf O;
    public final ArrayList O0;
    public int P;
    public float P0;
    public DialogInterface.OnClickListener Q;
    public boolean Q0;
    public DialogInterface.OnDismissListener R;
    public float R0;
    public yjf S;
    public final wue S0;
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
    public bg0 a1;
    public View b;
    public int b0;
    public oe b1;
    public TextView c;
    public byte c0;
    public int c1;
    public bx3 d;
    public HashMap d0;
    public int d1;
    public int e;
    public short e0;
    public int e1;
    public ysa f;
    public Drawable f0;
    public int f1;
    public int g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public wue i0;
    public boolean i1;
    public final byte j0;
    public af j1;
    public int k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public final xe m1;
    public bx3 n;
    public boolean n0;
    public d79 o0;
    public CharSequence p0;
    public te q0;
    public FrameLayout r;
    public String r0;
    public FrameLayout s;
    public te s0;
    public String t0;
    public wm9 u0;
    public String v0;
    public je w;
    public te w0;
    public LinearLayout x;
    public ViewGroup x0;
    public ne y;
    public b86 y0;
    public TextView z0;

    public bf(int i, wue wueVar, Context context) {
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
        this.M = ave.B5;
        this.e0 = (short) 132;
        this.h0 = -1;
        this.l0 = true;
        this.m0 = true;
        this.n0 = true;
        this.B0 = true;
        this.G0 = new Matrix();
        this.M0 = new ee(this, (byte) 0);
        this.N0 = new ee(this, (byte) 1);
        this.O0 = new ArrayList();
        this.Q0 = true;
        this.R0 = 0.5f;
        this.T0 = true;
        this.c1 = -1;
        this.k1 = true;
        this.l1 = true;
        this.m1 = new xe(this, (byte) 0);
        this.S0 = wueVar;
        this.j0 = i;
        int i2 = ave.b5;
        this.c1 = i2;
        int f2 = f(i2);
        this.V0 = f2;
        if (pm.B(f2) < 0.721f) {
            z = true;
        } else {
            z = false;
        }
        if (oia.o() >= 2 && ((Build.VERSION.SDK_INT < 31 || a3i.e(256)) && z)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.U0 = z2;
        Rect rect = new Rect();
        this.D0 = rect;
        if (i != 3 || this.U0) {
            Drawable e = c50.e(context, 2131232598);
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
            pm.i3(new ee(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        af afVar = this.j1;
        if (afVar != null) {
            afVar.b = false;
            pm.r(afVar.f);
            afVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        pm.r(this.N0);
        f45 f45Var = this.F0;
        if (f45Var != null) {
            Bitmap bitmap = f45Var.f;
            f45Var.b(null);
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
        bx3 bx3Var;
        if (i == ws7.r4 && (bx3Var = this.n) != null) {
            bx3Var.invalidate();
        }
    }

    @Override
    public void dismiss() {
        Activity X;
        yjf yjfVar = this.S;
        boolean z = false;
        View view = null;
        if (yjfVar != null) {
            this.S = null;
            yjfVar.a(new ee(this, (byte) 0));
        } else if (this.i1) {
        } else {
            this.i1 = true;
            ws7.e().n(this, ws7.r4);
            DialogInterface.OnDismissListener onDismissListener = this.R;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
            bf bfVar = this.O;
            if (bfVar != null) {
                bfVar.dismiss();
            }
            af afVar = this.j1;
            if (afVar != null) {
                bf bfVar2 = afVar.j;
                if (afVar.i && bfVar2.b1 != null && super.isShowing()) {
                    Window window = bfVar2.getWindow();
                    if (window != null) {
                        view = window.peekDecorView();
                    }
                    if (view != null && view.isAttachedToWindow() && ((X = pm.X(bfVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                        afVar.b();
                        afVar.b = true;
                        afVar.e++;
                        afVar.c = false;
                        if (Build.VERSION.SDK_INT < 30 || !bna.y(view, new b1(afVar, (byte) 12))) {
                            z = true;
                        }
                        afVar.d = z;
                        AnimatorSet d = afVar.d(0.9f, 0.0f, afVar.e());
                        afVar.a = d;
                        d.addListener(new w5(afVar, d, (byte) 3));
                        d.start();
                        ee eeVar = afVar.f;
                        float f = 1.0f;
                        try {
                            f = Math.max(0.0f, Settings.Global.getFloat(bfVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                        } catch (Throwable unused) {
                        }
                        pm.i3(eeVar, (f * 220.0f) + 500);
                        return;
                    }
                }
            }
            c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        af afVar = this.j1;
        if ((afVar != null && afVar.b) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        af afVar = this.j1;
        if ((afVar != null && afVar.b) || super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final int e() {
        int M;
        int M2 = (pm.q.x - pm.M(48.0f)) - (this.W0 << 1);
        if (pm.S1()) {
            if (pm.R1()) {
                M = pm.M(446.0f);
            } else {
                M = pm.M(496.0f);
            }
        } else {
            M = pm.M(356.0f);
        }
        int min = Math.min(M, M2);
        Rect rect = this.D0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return ave.u0(i, this.S0);
    }

    public final android.view.View g(boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf.g(boolean):android.view.View");
    }

    public final t11 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.n0 = false;
        }
        fe feVar = new fe(d, (byte) 0);
        kd7 kd7Var = new kd7(this, d, z, (byte) 4);
        ?? obj = new Object();
        obj.a = feVar;
        obj.c = kd7Var;
        return obj;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, this.m1);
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
            af afVar = this.j1;
            if (afVar == null || !afVar.b) {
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
            qe4.g(e, true);
        }
    }

    public final void k(int i) {
        this.c1 = -1;
        this.V0 = i;
        Drawable drawable = this.C0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
        }
        cn0 cn0Var = this.H0;
        if (cn0Var != null) {
            cn0Var.updateColors();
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
                me meVar = (me) arrayList.get(i);
                meVar.a.setTextColor(i2);
                meVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void n(String str) {
        this.X = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            bx3 bx3Var = this.n;
            if (!isEmpty) {
                bx3Var.setText(this.X);
                this.n.setVisibility(0);
                return;
            }
            bx3Var.setVisibility(8);
        }
    }

    public final void o(int i) {
        this.k0 = i;
        b86 b86Var = this.y0;
        if (b86Var != null) {
            b86Var.a(true, i / 100.0f);
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        }
    }

    @Override
    public final void onBackPressed() {
        super.onBackPressed();
        x46 x46Var = this.A0;
        if (x46Var != null) {
            x46Var.q(this, -2);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        ws7.e().b(this, ws7.r4);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        af afVar = this.j1;
        if (afVar != null) {
            afVar.k(z);
        }
    }

    public final void p(int i) {
        this.h1 = true;
        ysa ysaVar = this.f;
        if (ysaVar != null) {
            ysaVar.setTextColor(i);
        }
        bx3 bx3Var = this.n;
        if (bx3Var != null) {
            bx3Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.m0 && this.O == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = rf6.M0(2131744250, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131744251, null);
            alertDialog$Builder.j(rf6.M0(2131742621, null), null);
            alertDialog$Builder.g(rf6.M0(2131744259, null), new he(this));
            alertDialog$Builder.i(new n1(this, (byte) 1));
            try {
                this.O = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        ee eeVar = this.N0;
        pm.r(eeVar);
        pm.i3(eeVar, j);
    }

    public final void s() {
        d79 d79Var;
        int u0;
        if (this.h0 >= 0 && this.d0 != null && (d79Var = this.o0) != null && d79Var.getAnimatedDrawable() != null && (u0 = ave.u0(this.h0, this.i0)) != this.d1) {
            a79 animatedDrawable = this.o0.getAnimatedDrawable();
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
        je jeVar = this.w;
        if (jeVar != null) {
            jeVar.postDelayed(runnable, j);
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
        ysa ysaVar = this.f;
        if (ysaVar != null) {
            ysaVar.setText(charSequence);
        }
    }

    @Override
    public void show() {
        View view;
        if (!pm.O1(getContext())) {
            return;
        }
        this.i1 = false;
        super.show();
        af afVar = this.j1;
        if (afVar != null) {
            bf bfVar = afVar.j;
            if (afVar.i && bfVar.b1 != null) {
                boolean z = afVar.b;
                afVar.b = false;
                afVar.e++;
                pm.r(afVar.f);
                afVar.b();
                if (!z) {
                    if (afVar.m()) {
                        bfVar.b1.setScaleX(0.9f);
                        bfVar.b1.setScaleY(0.9f);
                    }
                    View j = afVar.j();
                    if (j != null) {
                        j.setScaleX(0.8f);
                        j.setScaleY(0.8f);
                    }
                    afVar.i().setAlpha(0.0f);
                }
                Window window = bfVar.getWindow();
                if (window != null) {
                    view = window.peekDecorView();
                } else {
                    view = null;
                }
                if (!z && view != null && view.isAttachedToWindow() && !view.isLaidOut()) {
                    afVar.g = view;
                    afVar.h = new gc(afVar, (byte) 2);
                    view.getViewTreeObserver().addOnPreDrawListener(afVar.h);
                } else {
                    AnimatorSet d = afVar.d(1.0f, 1.0f, null);
                    afVar.a = d;
                    d.start();
                    afVar.q();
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
        je jeVar = this.w;
        if (jeVar != null) {
            jeVar.removeCallbacks(runnable);
        }
    }

    public bf(Context context) {
        this(3, null, context);
    }
}
