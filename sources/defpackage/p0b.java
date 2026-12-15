package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.WeakHashMap;
public final class p0b extends x87 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public g97 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final n87 c;
    public final k87 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final f97 n;
    public y87 w;
    public View x;
    public View y;
    public final uq r = new uq(this, (byte) 6);
    public final id s = new id(this, (byte) 19);
    public int J = 0;

    public p0b(Context context, n87 n87Var, View view, int i, boolean z) {
        this.b = context;
        this.c = n87Var;
        this.e = z;
        this.d = new k87(n87Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new le6(context, null, i);
        n87Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(gob gobVar) {
        boolean z;
        if (gobVar.hasVisibleItems()) {
            a97 a97Var = new a97(this.b, gobVar, this.y, this.e, this.h, 0);
            g97 g97Var = this.E;
            a97Var.h = g97Var;
            x87 x87Var = a97Var.i;
            if (x87Var != null) {
                x87Var.h(g97Var);
            }
            int size = gobVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = gobVar.getItem(i);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i++;
                } else {
                    z = false;
                    break;
                }
            }
            a97Var.g = z;
            x87 x87Var2 = a97Var.i;
            if (x87Var2 != null) {
                x87Var2.o(z);
            }
            a97Var.j = this.w;
            this.w = null;
            this.c.c(false);
            f97 f97Var = this.n;
            int i2 = f97Var.f;
            int n = f97Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = vrc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!a97Var.b()) {
                if (a97Var.e != null) {
                    a97Var.d(i2, n, true, true);
                }
            }
            g97 g97Var2 = this.E;
            if (g97Var2 != null) {
                g97Var2.I(gobVar);
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final vu3 d() {
        return this.n.c;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void e(n87 n87Var, boolean z) {
        if (n87Var == this.c) {
            dismiss();
            g97 g97Var = this.E;
            if (g97Var != null) {
                g97Var.e(n87Var, z);
            }
        }
    }

    @Override
    public final void f() {
        View view;
        boolean z;
        Rect rect;
        if (a()) {
            return;
        }
        if (!this.G && (view = this.x) != null) {
            this.y = view;
            f97 f97Var = this.n;
            nq nqVar = f97Var.P;
            nq nqVar2 = f97Var.P;
            nqVar.setOnDismissListener(this);
            f97Var.G = this;
            f97Var.O = true;
            nqVar2.setFocusable(true);
            View view2 = this.y;
            if (this.F == null) {
                z = true;
            } else {
                z = false;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.F = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.r);
            }
            view2.addOnAttachStateChangeListener(this.s);
            f97Var.F = view2;
            f97Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            k87 k87Var = this.d;
            if (!z2) {
                this.I = x87.m(k87Var, context, this.f);
                this.H = true;
            }
            f97Var.q(this.I);
            nqVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            f97Var.N = rect;
            f97Var.f();
            vu3 vu3Var = f97Var.c;
            vu3Var.setOnKeyListener(this);
            if (this.K) {
                n87 n87Var = this.c;
                if (n87Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) vu3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(n87Var.m);
                    }
                    frameLayout.setEnabled(false);
                    vu3Var.addHeaderView(frameLayout, null, false);
                }
            }
            f97Var.o(k87Var);
            f97Var.f();
            return;
        }
        vrb.b("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(g97 g97Var) {
        this.E = g97Var;
    }

    @Override
    public final void j() {
        this.H = false;
        k87 k87Var = this.d;
        if (k87Var != null) {
            k87Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void n(View view) {
        this.x = view;
    }

    @Override
    public final void o(boolean z) {
        this.d.c = z;
    }

    @Override
    public final void onDismiss() {
        this.G = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.F;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.F = this.y.getViewTreeObserver();
            }
            this.F.removeGlobalOnLayoutListener(this.r);
            this.F = null;
        }
        this.y.removeOnAttachStateChangeListener(this.s);
        y87 y87Var = this.w;
        if (y87Var != null) {
            y87Var.onDismiss();
        }
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override
    public final void p(int i) {
        this.J = i;
    }

    @Override
    public final void q(int i) {
        this.n.f = i;
    }

    @Override
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (y87) onDismissListener;
    }

    @Override
    public final void s(boolean z) {
        this.K = z;
    }

    @Override
    public final void t(int i) {
        this.n.k(i);
    }
}
