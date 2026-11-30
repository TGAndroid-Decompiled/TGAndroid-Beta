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
public final class hta extends t37 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public c47 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final j37 c;
    public final g37 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final b47 n;
    public u37 w;
    public View x;
    public View y;
    public final up r = new up(this, (byte) 6);
    public final wc s = new wc(this, (byte) 19);
    public int J = 0;

    public hta(Context context, j37 j37Var, View view, int i, boolean z) {
        this.b = context;
        this.c = j37Var;
        this.e = z;
        this.d = new g37(j37Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new v86(context, null, i);
        j37Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(qgb qgbVar) {
        boolean z;
        if (qgbVar.hasVisibleItems()) {
            w37 w37Var = new w37(this.b, qgbVar, this.y, this.e, this.h, 0);
            c47 c47Var = this.E;
            w37Var.h = c47Var;
            t37 t37Var = w37Var.i;
            if (t37Var != null) {
                t37Var.h(c47Var);
            }
            int size = qgbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = qgbVar.getItem(i);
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
            w37Var.g = z;
            t37 t37Var2 = w37Var.i;
            if (t37Var2 != null) {
                t37Var2.o(z);
            }
            w37Var.j = this.w;
            this.w = null;
            this.c.c(false);
            b47 b47Var = this.n;
            int i2 = b47Var.f;
            int m = b47Var.m();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = zjc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!w37Var.b()) {
                if (w37Var.e != null) {
                    w37Var.d(i2, m, true, true);
                }
            }
            c47 c47Var2 = this.E;
            if (c47Var2 != null) {
                c47Var2.z0(qgbVar);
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
    public final fs3 d() {
        return this.n.c;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void f(j37 j37Var, boolean z) {
        if (j37Var == this.c) {
            dismiss();
            c47 c47Var = this.E;
            if (c47Var != null) {
                c47Var.f(j37Var, z);
            }
        }
    }

    @Override
    public final void g() {
        View view;
        boolean z;
        Rect rect;
        if (a()) {
            return;
        }
        if (!this.G && (view = this.x) != null) {
            this.y = view;
            b47 b47Var = this.n;
            np npVar = b47Var.P;
            np npVar2 = b47Var.P;
            npVar.setOnDismissListener(this);
            b47Var.G = this;
            b47Var.O = true;
            npVar2.setFocusable(true);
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
            b47Var.F = view2;
            b47Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            g37 g37Var = this.d;
            if (!z2) {
                this.I = t37.m(g37Var, context, this.f);
                this.H = true;
            }
            b47Var.p(this.I);
            npVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            b47Var.N = rect;
            b47Var.g();
            fs3 fs3Var = b47Var.c;
            fs3Var.setOnKeyListener(this);
            if (this.K) {
                j37 j37Var = this.c;
                if (j37Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) fs3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(j37Var.m);
                    }
                    frameLayout.setEnabled(false);
                    fs3Var.addHeaderView(frameLayout, null, false);
                }
            }
            b47Var.n(g37Var);
            b47Var.g();
            return;
        }
        wtb.i("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(c47 c47Var) {
        this.E = c47Var;
    }

    @Override
    public final void j() {
        this.H = false;
        g37 g37Var = this.d;
        if (g37Var != null) {
            g37Var.notifyDataSetChanged();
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
        u37 u37Var = this.w;
        if (u37Var != null) {
            u37Var.onDismiss();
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
        this.w = (u37) onDismissListener;
    }

    @Override
    public final void s(boolean z) {
        this.K = z;
    }

    @Override
    public final void t(int i) {
        this.n.j(i);
    }
}
