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
public final class f9b extends lf7 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public uf7 H;
    public ViewTreeObserver I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean N;
    public final Context b;
    public final bf7 c;
    public final ye7 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final tf7 n;
    public mf7 w;
    public View x;
    public View y;
    public final vr r = new vr(this, (byte) 6);
    public final ke s = new ke(this, (byte) 19);
    public int M = 0;

    public f9b(Context context, bf7 bf7Var, View view, int i, boolean z) {
        this.b = context;
        this.c = bf7Var;
        this.e = z;
        this.d = new ye7(bf7Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new wk6(context, null, i);
        bf7Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.J && this.n.S.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(cxb cxbVar) {
        boolean z;
        if (cxbVar.hasVisibleItems()) {
            of7 of7Var = new of7(this.b, cxbVar, this.y, this.e, this.h, 0);
            uf7 uf7Var = this.H;
            of7Var.h = uf7Var;
            lf7 lf7Var = of7Var.i;
            if (lf7Var != null) {
                lf7Var.h(uf7Var);
            }
            int size = cxbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = cxbVar.getItem(i);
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
            of7Var.g = z;
            lf7 lf7Var2 = of7Var.i;
            if (lf7Var2 != null) {
                lf7Var2.o(z);
            }
            of7Var.j = this.w;
            this.w = null;
            this.c.c(false);
            tf7 tf7Var = this.n;
            int i2 = tf7Var.f;
            int n = tf7Var.n();
            int i3 = this.M;
            View view = this.x;
            WeakHashMap weakHashMap = b3d.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!of7Var.b()) {
                if (of7Var.e != null) {
                    of7Var.d(i2, n, true, true);
                }
            }
            uf7 uf7Var2 = this.H;
            if (uf7Var2 != null) {
                uf7Var2.P(cxbVar);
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
    public final py3 d() {
        return this.n.c;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void f(bf7 bf7Var, boolean z) {
        if (bf7Var == this.c) {
            dismiss();
            uf7 uf7Var = this.H;
            if (uf7Var != null) {
                uf7Var.f(bf7Var, z);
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
            tf7 tf7Var = this.n;
            or orVar = tf7Var.S;
            or orVar2 = tf7Var.S;
            orVar.setOnDismissListener(this);
            tf7Var.J = this;
            tf7Var.R = true;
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
            tf7Var.I = view2;
            tf7Var.x = this.M;
            boolean z2 = this.K;
            Context context = this.b;
            ye7 ye7Var = this.d;
            if (!z2) {
                this.L = lf7.m(ye7Var, context, this.f);
                this.K = true;
            }
            tf7Var.q(this.L);
            orVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            tf7Var.Q = rect;
            tf7Var.g();
            py3 py3Var = tf7Var.c;
            py3Var.setOnKeyListener(this);
            if (this.N) {
                bf7 bf7Var = this.c;
                if (bf7Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) py3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(bf7Var.m);
                    }
                    frameLayout.setEnabled(false);
                    py3Var.addHeaderView(frameLayout, null, false);
                }
            }
            tf7Var.o(ye7Var);
            tf7Var.g();
            return;
        }
        qac.g("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(uf7 uf7Var) {
        this.H = uf7Var;
    }

    @Override
    public final void j() {
        this.K = false;
        ye7 ye7Var = this.d;
        if (ye7Var != null) {
            ye7Var.notifyDataSetChanged();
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
        mf7 mf7Var = this.w;
        if (mf7Var != null) {
            mf7Var.onDismiss();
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
        this.w = (mf7) onDismissListener;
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
