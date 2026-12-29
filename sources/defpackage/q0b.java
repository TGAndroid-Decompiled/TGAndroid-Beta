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
public final class q0b extends z97 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public ia7 H;
    public ViewTreeObserver I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean N;
    public final Context b;
    public final p97 c;
    public final m97 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final ha7 n;
    public aa7 w;
    public View x;
    public View y;
    public final gr r = new gr(this, (byte) 6);
    public final ge s = new ge(this, (byte) 19);
    public int M = 0;

    public q0b(Context context, p97 p97Var, View view, int i, boolean z) {
        this.b = context;
        this.c = p97Var;
        this.e = z;
        this.d = new m97(p97Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new re6(context, null, i);
        p97Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.J && this.n.S.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(nob nobVar) {
        boolean z;
        if (nobVar.hasVisibleItems()) {
            ca7 ca7Var = new ca7(this.b, nobVar, this.y, this.e, this.h, 0);
            ia7 ia7Var = this.H;
            ca7Var.h = ia7Var;
            z97 z97Var = ca7Var.i;
            if (z97Var != null) {
                z97Var.h(ia7Var);
            }
            int size = nobVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = nobVar.getItem(i);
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
            ca7Var.g = z;
            z97 z97Var2 = ca7Var.i;
            if (z97Var2 != null) {
                z97Var2.o(z);
            }
            ca7Var.j = this.w;
            this.w = null;
            this.c.c(false);
            ha7 ha7Var = this.n;
            int i2 = ha7Var.f;
            int o = ha7Var.o();
            int i3 = this.M;
            View view = this.x;
            WeakHashMap weakHashMap = cif.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!ca7Var.b()) {
                if (ca7Var.e != null) {
                    ca7Var.d(i2, o, true, true);
                }
            }
            ia7 ia7Var2 = this.H;
            if (ia7Var2 != null) {
                ia7Var2.z0(nobVar);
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
    public final void e(p97 p97Var, boolean z) {
        if (p97Var == this.c) {
            dismiss();
            ia7 ia7Var = this.H;
            if (ia7Var != null) {
                ia7Var.e(p97Var, z);
            }
        }
    }

    @Override
    public final lv3 f() {
        return this.n.c;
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
            ha7 ha7Var = this.n;
            zq zqVar = ha7Var.S;
            zq zqVar2 = ha7Var.S;
            zqVar.setOnDismissListener(this);
            ha7Var.J = this;
            ha7Var.R = true;
            zqVar2.setFocusable(true);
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
            ha7Var.I = view2;
            ha7Var.x = this.M;
            boolean z2 = this.K;
            Context context = this.b;
            m97 m97Var = this.d;
            if (!z2) {
                this.L = z97.m(m97Var, context, this.f);
                this.K = true;
            }
            ha7Var.r(this.L);
            zqVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            ha7Var.Q = rect;
            ha7Var.g();
            lv3 lv3Var = ha7Var.c;
            lv3Var.setOnKeyListener(this);
            if (this.N) {
                p97 p97Var = this.c;
                if (p97Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) lv3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(p97Var.m);
                    }
                    frameLayout.setEnabled(false);
                    lv3Var.addHeaderView(frameLayout, null, false);
                }
            }
            ha7Var.p(m97Var);
            ha7Var.g();
            return;
        }
        rfe.b("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(ia7 ia7Var) {
        this.H = ia7Var;
    }

    @Override
    public final void j() {
        this.K = false;
        m97 m97Var = this.d;
        if (m97Var != null) {
            m97Var.notifyDataSetChanged();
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
        aa7 aa7Var = this.w;
        if (aa7Var != null) {
            aa7Var.onDismiss();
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
        this.w = (aa7) onDismissListener;
    }

    @Override
    public final void s(boolean z) {
        this.N = z;
    }

    @Override
    public final void t(int i) {
        this.n.l(i);
    }
}
