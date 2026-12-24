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
public final class eab extends ag7 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public jg7 H;
    public ViewTreeObserver I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean N;
    public final Context b;
    public final qf7 c;
    public final nf7 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final ig7 n;
    public bg7 w;
    public View x;
    public View y;
    public final vr r = new vr(this, (byte) 6);
    public final ke s = new ke(this, (byte) 19);
    public int M = 0;

    public eab(Context context, qf7 qf7Var, View view, int i, boolean z) {
        this.b = context;
        this.c = qf7Var;
        this.e = z;
        this.d = new nf7(qf7Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new yk6(context, null, i);
        qf7Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.J && this.n.S.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(hyb hybVar) {
        boolean z;
        if (hybVar.hasVisibleItems()) {
            dg7 dg7Var = new dg7(this.b, hybVar, this.y, this.e, this.h, 0);
            jg7 jg7Var = this.H;
            dg7Var.h = jg7Var;
            ag7 ag7Var = dg7Var.i;
            if (ag7Var != null) {
                ag7Var.h(jg7Var);
            }
            int size = hybVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = hybVar.getItem(i);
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
            dg7Var.g = z;
            ag7 ag7Var2 = dg7Var.i;
            if (ag7Var2 != null) {
                ag7Var2.o(z);
            }
            dg7Var.j = this.w;
            this.w = null;
            this.c.c(false);
            ig7 ig7Var = this.n;
            int i2 = ig7Var.f;
            int n = ig7Var.n();
            int i3 = this.M;
            View view = this.x;
            WeakHashMap weakHashMap = m4d.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!dg7Var.b()) {
                if (dg7Var.e != null) {
                    dg7Var.d(i2, n, true, true);
                }
            }
            jg7 jg7Var2 = this.H;
            if (jg7Var2 != null) {
                jg7Var2.P(hybVar);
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
    public final ry3 d() {
        return this.n.c;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void f(qf7 qf7Var, boolean z) {
        if (qf7Var == this.c) {
            dismiss();
            jg7 jg7Var = this.H;
            if (jg7Var != null) {
                jg7Var.f(qf7Var, z);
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
            ig7 ig7Var = this.n;
            or orVar = ig7Var.S;
            or orVar2 = ig7Var.S;
            orVar.setOnDismissListener(this);
            ig7Var.J = this;
            ig7Var.R = true;
            orVar2.setFocusable(true);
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
            ig7Var.I = view2;
            ig7Var.x = this.M;
            boolean z2 = this.K;
            Context context = this.b;
            nf7 nf7Var = this.d;
            if (!z2) {
                this.L = ag7.m(nf7Var, context, this.f);
                this.K = true;
            }
            ig7Var.q(this.L);
            orVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            ig7Var.Q = rect;
            ig7Var.g();
            ry3 ry3Var = ig7Var.c;
            ry3Var.setOnKeyListener(this);
            if (this.N) {
                qf7 qf7Var = this.c;
                if (qf7Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) ry3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(qf7Var.m);
                    }
                    frameLayout.setEnabled(false);
                    ry3Var.addHeaderView(frameLayout, null, false);
                }
            }
            ig7Var.o(nf7Var);
            ig7Var.g();
            return;
        }
        w5c.h("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(jg7 jg7Var) {
        this.H = jg7Var;
    }

    @Override
    public final void j() {
        this.K = false;
        nf7 nf7Var = this.d;
        if (nf7Var != null) {
            nf7Var.notifyDataSetChanged();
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
        bg7 bg7Var = this.w;
        if (bg7Var != null) {
            bg7Var.onDismiss();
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
        this.w = (bg7) onDismissListener;
    }

    @Override
    public final void s(boolean z) {
        this.N = z;
    }

    @Override
    public final void t(int i) {
        this.n.k(i);
    }
}
