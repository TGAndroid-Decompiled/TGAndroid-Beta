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
public final class m0b extends u87 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public d97 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final k87 c;
    public final h87 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final c97 n;
    public v87 w;
    public View x;
    public View y;
    public final uq r = new uq(this, (byte) 6);
    public final id s = new id(this, (byte) 19);
    public int J = 0;

    public m0b(Context context, k87 k87Var, View view, int i, boolean z) {
        this.b = context;
        this.c = k87Var;
        this.e = z;
        this.d = new h87(k87Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new ie6(context, null, i);
        k87Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(bob bobVar) {
        boolean z;
        if (bobVar.hasVisibleItems()) {
            x87 x87Var = new x87(this.b, bobVar, this.y, this.e, this.h, 0);
            d97 d97Var = this.E;
            x87Var.h = d97Var;
            u87 u87Var = x87Var.i;
            if (u87Var != null) {
                u87Var.h(d97Var);
            }
            int size = bobVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = bobVar.getItem(i);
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
            x87Var.g = z;
            u87 u87Var2 = x87Var.i;
            if (u87Var2 != null) {
                u87Var2.o(z);
            }
            x87Var.j = this.w;
            this.w = null;
            this.c.c(false);
            c97 c97Var = this.n;
            int i2 = c97Var.f;
            int n = c97Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = rrc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!x87Var.b()) {
                if (x87Var.e != null) {
                    x87Var.d(i2, n, true, true);
                }
            }
            d97 d97Var2 = this.E;
            if (d97Var2 != null) {
                d97Var2.I(bobVar);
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
    public final uu3 d() {
        return this.n.c;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void e(k87 k87Var, boolean z) {
        if (k87Var == this.c) {
            dismiss();
            d97 d97Var = this.E;
            if (d97Var != null) {
                d97Var.e(k87Var, z);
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
            c97 c97Var = this.n;
            nq nqVar = c97Var.P;
            nq nqVar2 = c97Var.P;
            nqVar.setOnDismissListener(this);
            c97Var.G = this;
            c97Var.O = true;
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
            c97Var.F = view2;
            c97Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            h87 h87Var = this.d;
            if (!z2) {
                this.I = u87.m(h87Var, context, this.f);
                this.H = true;
            }
            c97Var.q(this.I);
            nqVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            c97Var.N = rect;
            c97Var.f();
            uu3 uu3Var = c97Var.c;
            uu3Var.setOnKeyListener(this);
            if (this.K) {
                k87 k87Var = this.c;
                if (k87Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) uu3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(k87Var.m);
                    }
                    frameLayout.setEnabled(false);
                    uu3Var.addHeaderView(frameLayout, null, false);
                }
            }
            c97Var.o(h87Var);
            c97Var.f();
            return;
        }
        prb.b("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(d97 d97Var) {
        this.E = d97Var;
    }

    @Override
    public final void j() {
        this.H = false;
        h87 h87Var = this.d;
        if (h87Var != null) {
            h87Var.notifyDataSetChanged();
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
        v87 v87Var = this.w;
        if (v87Var != null) {
            v87Var.onDismiss();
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
        this.w = (v87) onDismissListener;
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
