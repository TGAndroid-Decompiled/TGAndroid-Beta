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
public final class pua extends v47 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public e57 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final l47 c;
    public final i47 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final d57 n;
    public w47 w;
    public View x;
    public View y;
    public final up r = new up(this, (byte) 6);
    public final xc s = new xc(this, (byte) 19);
    public int J = 0;

    public pua(Context context, l47 l47Var, View view, int i, boolean z) {
        this.b = context;
        this.c = l47Var;
        this.e = z;
        this.d = new i47(l47Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new y96(context, null, i);
        l47Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(xhb xhbVar) {
        boolean z;
        if (xhbVar.hasVisibleItems()) {
            y47 y47Var = new y47(this.b, xhbVar, this.y, this.e, this.h, 0);
            e57 e57Var = this.E;
            y47Var.h = e57Var;
            v47 v47Var = y47Var.i;
            if (v47Var != null) {
                v47Var.h(e57Var);
            }
            int size = xhbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = xhbVar.getItem(i);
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
            y47Var.g = z;
            v47 v47Var2 = y47Var.i;
            if (v47Var2 != null) {
                v47Var2.o(z);
            }
            y47Var.j = this.w;
            this.w = null;
            this.c.c(false);
            d57 d57Var = this.n;
            int i2 = d57Var.f;
            int m = d57Var.m();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = hlc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!y47Var.b()) {
                if (y47Var.e != null) {
                    y47Var.d(i2, m, true, true);
                }
            }
            e57 e57Var2 = this.E;
            if (e57Var2 != null) {
                e57Var2.x0(xhbVar);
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
    public final is3 d() {
        return this.n.c;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void f(l47 l47Var, boolean z) {
        if (l47Var == this.c) {
            dismiss();
            e57 e57Var = this.E;
            if (e57Var != null) {
                e57Var.f(l47Var, z);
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
            d57 d57Var = this.n;
            np npVar = d57Var.P;
            np npVar2 = d57Var.P;
            npVar.setOnDismissListener(this);
            d57Var.G = this;
            d57Var.O = true;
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
            d57Var.F = view2;
            d57Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            i47 i47Var = this.d;
            if (!z2) {
                this.I = v47.m(i47Var, context, this.f);
                this.H = true;
            }
            d57Var.p(this.I);
            npVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            d57Var.N = rect;
            d57Var.g();
            is3 is3Var = d57Var.c;
            is3Var.setOnKeyListener(this);
            if (this.K) {
                l47 l47Var = this.c;
                if (l47Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) is3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(l47Var.m);
                    }
                    frameLayout.setEnabled(false);
                    is3Var.addHeaderView(frameLayout, null, false);
                }
            }
            d57Var.n(i47Var);
            d57Var.g();
            return;
        }
        llb.g("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(e57 e57Var) {
        this.E = e57Var;
    }

    @Override
    public final void j() {
        this.H = false;
        i47 i47Var = this.d;
        if (i47Var != null) {
            i47Var.notifyDataSetChanged();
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
        w47 w47Var = this.w;
        if (w47Var != null) {
            w47Var.onDismiss();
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
        this.w = (w47) onDismissListener;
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
