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
public final class tva extends u57 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public d67 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final k57 c;
    public final h57 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final c67 n;
    public v57 w;
    public View x;
    public View y;
    public final tp r = new tp(this, (byte) 6);
    public final wc s = new wc(this, (byte) 20);
    public int J = 0;

    public tva(Context context, k57 k57Var, View view, int i, boolean z) {
        this.b = context;
        this.c = k57Var;
        this.e = z;
        this.d = new h57(k57Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new wa6(context, null, i);
        k57Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(cjb cjbVar) {
        boolean z;
        if (cjbVar.hasVisibleItems()) {
            x57 x57Var = new x57(this.b, cjbVar, this.y, this.e, this.h, 0);
            d67 d67Var = this.E;
            x57Var.h = d67Var;
            u57 u57Var = x57Var.i;
            if (u57Var != null) {
                u57Var.g(d67Var);
            }
            int size = cjbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = cjbVar.getItem(i);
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
            x57Var.g = z;
            u57 u57Var2 = x57Var.i;
            if (u57Var2 != null) {
                u57Var2.o(z);
            }
            x57Var.j = this.w;
            this.w = null;
            this.c.c(false);
            c67 c67Var = this.n;
            int i2 = c67Var.f;
            int n = c67Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = lmc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!x57Var.b()) {
                if (x57Var.e != null) {
                    x57Var.d(i2, n, true, true);
                }
            }
            d67 d67Var2 = this.E;
            if (d67Var2 != null) {
                d67Var2.L(cjbVar);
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
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final dt3 e() {
        return this.n.c;
    }

    @Override
    public final void f(k57 k57Var, boolean z) {
        if (k57Var == this.c) {
            dismiss();
            d67 d67Var = this.E;
            if (d67Var != null) {
                d67Var.f(k57Var, z);
            }
        }
    }

    @Override
    public final void g(d67 d67Var) {
        this.E = d67Var;
    }

    @Override
    public final void h() {
        View view;
        boolean z;
        Rect rect;
        if (a()) {
            return;
        }
        if (!this.G && (view = this.x) != null) {
            this.y = view;
            c67 c67Var = this.n;
            mp mpVar = c67Var.P;
            mp mpVar2 = c67Var.P;
            mpVar.setOnDismissListener(this);
            c67Var.G = this;
            c67Var.O = true;
            mpVar2.setFocusable(true);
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
            c67Var.F = view2;
            c67Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            h57 h57Var = this.d;
            if (!z2) {
                this.I = u57.m(h57Var, context, this.f);
                this.H = true;
            }
            c67Var.r(this.I);
            mpVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            c67Var.N = rect;
            c67Var.h();
            dt3 dt3Var = c67Var.c;
            dt3Var.setOnKeyListener(this);
            if (this.K) {
                k57 k57Var = this.c;
                if (k57Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) dt3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(k57Var.m);
                    }
                    frameLayout.setEnabled(false);
                    dt3Var.addHeaderView(frameLayout, null, false);
                }
            }
            c67Var.p(h57Var);
            c67Var.h();
            return;
        }
        qmb.g("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void j() {
        this.H = false;
        h57 h57Var = this.d;
        if (h57Var != null) {
            h57Var.notifyDataSetChanged();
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
        v57 v57Var = this.w;
        if (v57Var != null) {
            v57Var.onDismiss();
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
        this.w = (v57) onDismissListener;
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
