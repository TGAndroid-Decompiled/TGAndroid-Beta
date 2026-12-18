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
public final class i8b extends ne7 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public we7 H;
    public ViewTreeObserver I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean N;
    public final Context b;
    public final de7 c;
    public final ae7 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final ve7 n;
    public oe7 w;
    public View x;
    public View y;
    public final vq r = new vq(this, (byte) 6);
    public final jd s = new jd(this, (byte) 19);
    public int M = 0;

    public i8b(Context context, de7 de7Var, View view, int i, boolean z) {
        this.b = context;
        this.c = de7Var;
        this.e = z;
        this.d = new ae7(de7Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new pj6(context, null, i);
        de7Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.J && this.n.S.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(gwb gwbVar) {
        boolean z;
        if (gwbVar.hasVisibleItems()) {
            qe7 qe7Var = new qe7(this.b, gwbVar, this.y, this.e, this.h, 0);
            we7 we7Var = this.H;
            qe7Var.h = we7Var;
            ne7 ne7Var = qe7Var.i;
            if (ne7Var != null) {
                ne7Var.h(we7Var);
            }
            int size = gwbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = gwbVar.getItem(i);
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
            qe7Var.g = z;
            ne7 ne7Var2 = qe7Var.i;
            if (ne7Var2 != null) {
                ne7Var2.o(z);
            }
            qe7Var.j = this.w;
            this.w = null;
            this.c.c(false);
            ve7 ve7Var = this.n;
            int i2 = ve7Var.f;
            int m = ve7Var.m();
            int i3 = this.M;
            View view = this.x;
            WeakHashMap weakHashMap = c2d.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!qe7Var.b()) {
                if (qe7Var.e != null) {
                    qe7Var.d(i2, m, true, true);
                }
            }
            we7 we7Var2 = this.H;
            if (we7Var2 != null) {
                we7Var2.P(gwbVar);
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
    public final jx3 d() {
        return this.n.c;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void f(de7 de7Var, boolean z) {
        if (de7Var == this.c) {
            dismiss();
            we7 we7Var = this.H;
            if (we7Var != null) {
                we7Var.f(de7Var, z);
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
        if (!this.J && (view = this.x) != null) {
            this.y = view;
            ve7 ve7Var = this.n;
            oq oqVar = ve7Var.S;
            oq oqVar2 = ve7Var.S;
            oqVar.setOnDismissListener(this);
            ve7Var.J = this;
            ve7Var.R = true;
            oqVar2.setFocusable(true);
            View view2 = this.y;
            if (this.I == null) {
                z = true;
            } else {
                z = false;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.I = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.r);
            }
            view2.addOnAttachStateChangeListener(this.s);
            ve7Var.I = view2;
            ve7Var.x = this.M;
            boolean z2 = this.K;
            Context context = this.b;
            ae7 ae7Var = this.d;
            if (!z2) {
                this.L = ne7.m(ae7Var, context, this.f);
                this.K = true;
            }
            ve7Var.q(this.L);
            oqVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            ve7Var.Q = rect;
            ve7Var.g();
            jx3 jx3Var = ve7Var.c;
            jx3Var.setOnKeyListener(this);
            if (this.N) {
                de7 de7Var = this.c;
                if (de7Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) jx3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(de7Var.m);
                    }
                    frameLayout.setEnabled(false);
                    jx3Var.addHeaderView(frameLayout, null, false);
                }
            }
            ve7Var.n(ae7Var);
            ve7Var.g();
            return;
        }
        wzb.b("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(we7 we7Var) {
        this.H = we7Var;
    }

    @Override
    public final void j() {
        this.K = false;
        ae7 ae7Var = this.d;
        if (ae7Var != null) {
            ae7Var.notifyDataSetChanged();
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
        this.J = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.I;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.I = this.y.getViewTreeObserver();
            }
            this.I.removeGlobalOnLayoutListener(this.r);
            this.I = null;
        }
        this.y.removeOnAttachStateChangeListener(this.s);
        oe7 oe7Var = this.w;
        if (oe7Var != null) {
            oe7Var.onDismiss();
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
        this.M = i;
    }

    @Override
    public final void q(int i) {
        this.n.f = i;
    }

    @Override
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (oe7) onDismissListener;
    }

    @Override
    public final void s(boolean z) {
        this.N = z;
    }

    @Override
    public final void t(int i) {
        this.n.j(i);
    }
}
