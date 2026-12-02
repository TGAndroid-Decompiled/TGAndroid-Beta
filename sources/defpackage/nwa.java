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
public final class nwa extends n67 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public w67 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final d67 c;
    public final a67 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final v67 n;
    public o67 w;
    public View x;
    public View y;
    public final gq r = new gq(this, (byte) 6);
    public final ed s = new ed(this, (byte) 20);
    public int J = 0;

    public nwa(Context context, d67 d67Var, View view, int i, boolean z) {
        this.b = context;
        this.c = d67Var;
        this.e = z;
        this.d = new a67(d67Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new qb6(context, null, i);
        d67Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(wjb wjbVar) {
        boolean z;
        if (wjbVar.hasVisibleItems()) {
            q67 q67Var = new q67(this.b, wjbVar, this.y, this.e, this.h, 0);
            w67 w67Var = this.E;
            q67Var.h = w67Var;
            n67 n67Var = q67Var.i;
            if (n67Var != null) {
                n67Var.g(w67Var);
            }
            int size = wjbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = wjbVar.getItem(i);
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
            q67Var.g = z;
            n67 n67Var2 = q67Var.i;
            if (n67Var2 != null) {
                n67Var2.o(z);
            }
            q67Var.j = this.w;
            this.w = null;
            this.c.c(false);
            v67 v67Var = this.n;
            int i2 = v67Var.f;
            int n = v67Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = knc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!q67Var.b()) {
                if (q67Var.e != null) {
                    q67Var.d(i2, n, true, true);
                }
            }
            w67 w67Var2 = this.E;
            if (w67Var2 != null) {
                w67Var2.C(wjbVar);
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
    public final wt3 e() {
        return this.n.c;
    }

    @Override
    public final void f(d67 d67Var, boolean z) {
        if (d67Var == this.c) {
            dismiss();
            w67 w67Var = this.E;
            if (w67Var != null) {
                w67Var.f(d67Var, z);
            }
        }
    }

    @Override
    public final void g(w67 w67Var) {
        this.E = w67Var;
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
            v67 v67Var = this.n;
            zp zpVar = v67Var.P;
            zp zpVar2 = v67Var.P;
            zpVar.setOnDismissListener(this);
            v67Var.G = this;
            v67Var.O = true;
            zpVar2.setFocusable(true);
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
            v67Var.F = view2;
            v67Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            a67 a67Var = this.d;
            if (!z2) {
                this.I = n67.m(a67Var, context, this.f);
                this.H = true;
            }
            v67Var.r(this.I);
            zpVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            v67Var.N = rect;
            v67Var.h();
            wt3 wt3Var = v67Var.c;
            wt3Var.setOnKeyListener(this);
            if (this.K) {
                d67 d67Var = this.c;
                if (d67Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) wt3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(d67Var.m);
                    }
                    frameLayout.setEnabled(false);
                    wt3Var.addHeaderView(frameLayout, null, false);
                }
            }
            v67Var.p(a67Var);
            v67Var.h();
            return;
        }
        knb.g("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void j() {
        this.H = false;
        a67 a67Var = this.d;
        if (a67Var != null) {
            a67Var.notifyDataSetChanged();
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
        o67 o67Var = this.w;
        if (o67Var != null) {
            o67Var.onDismiss();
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
        this.w = (o67) onDismissListener;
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
