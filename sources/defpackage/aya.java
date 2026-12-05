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
public final class aya extends y67 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public h77 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final o67 c;
    public final l67 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final g77 n;
    public z67 w;
    public View x;
    public View y;
    public final hq r = new hq(this, (byte) 6);
    public final fd s = new fd(this, (byte) 20);
    public int J = 0;

    public aya(Context context, o67 o67Var, View view, int i, boolean z) {
        this.b = context;
        this.c = o67Var;
        this.e = z;
        this.d = new l67(o67Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new bc6(context, null, i);
        o67Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(jlb jlbVar) {
        boolean z;
        if (jlbVar.hasVisibleItems()) {
            b77 b77Var = new b77(this.b, jlbVar, this.y, this.e, this.h, 0);
            h77 h77Var = this.E;
            b77Var.h = h77Var;
            y67 y67Var = b77Var.i;
            if (y67Var != null) {
                y67Var.h(h77Var);
            }
            int size = jlbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = jlbVar.getItem(i);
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
            b77Var.g = z;
            y67 y67Var2 = b77Var.i;
            if (y67Var2 != null) {
                y67Var2.o(z);
            }
            b77Var.j = this.w;
            this.w = null;
            this.c.c(false);
            g77 g77Var = this.n;
            int i2 = g77Var.f;
            int n = g77Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = zoc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!b77Var.b()) {
                if (b77Var.e != null) {
                    b77Var.d(i2, n, true, true);
                }
            }
            h77 h77Var2 = this.E;
            if (h77Var2 != null) {
                h77Var2.L(jlbVar);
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
    public final yt3 e() {
        return this.n.c;
    }

    @Override
    public final void f(o67 o67Var, boolean z) {
        if (o67Var == this.c) {
            dismiss();
            h77 h77Var = this.E;
            if (h77Var != null) {
                h77Var.f(o67Var, z);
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
            g77 g77Var = this.n;
            aq aqVar = g77Var.P;
            aq aqVar2 = g77Var.P;
            aqVar.setOnDismissListener(this);
            g77Var.G = this;
            g77Var.O = true;
            aqVar2.setFocusable(true);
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
            g77Var.F = view2;
            g77Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            l67 l67Var = this.d;
            if (!z2) {
                this.I = y67.m(l67Var, context, this.f);
                this.H = true;
            }
            g77Var.r(this.I);
            aqVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            g77Var.N = rect;
            g77Var.g();
            yt3 yt3Var = g77Var.c;
            yt3Var.setOnKeyListener(this);
            if (this.K) {
                o67 o67Var = this.c;
                if (o67Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) yt3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(o67Var.m);
                    }
                    frameLayout.setEnabled(false);
                    yt3Var.addHeaderView(frameLayout, null, false);
                }
            }
            g77Var.p(l67Var);
            g77Var.g();
            return;
        }
        xob.c("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(h77 h77Var) {
        this.E = h77Var;
    }

    @Override
    public final void j() {
        this.H = false;
        l67 l67Var = this.d;
        if (l67Var != null) {
            l67Var.notifyDataSetChanged();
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
        z67 z67Var = this.w;
        if (z67Var != null) {
            z67Var.onDismiss();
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
        this.w = (z67) onDismissListener;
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
