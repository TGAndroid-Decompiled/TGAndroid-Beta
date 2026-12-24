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
public final class j2b extends z97 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public ia7 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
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
    public final uq r = new uq(this, (byte) 6);
    public final id s = new id(this, (byte) 19);
    public int J = 0;

    public j2b(Context context, p97 p97Var, View view, int i, boolean z) {
        this.b = context;
        this.c = p97Var;
        this.e = z;
        this.d = new m97(p97Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new xe6(context, null, i);
        p97Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(nqb nqbVar) {
        boolean z;
        if (nqbVar.hasVisibleItems()) {
            ca7 ca7Var = new ca7(this.b, nqbVar, this.y, this.e, this.h, 0);
            ia7 ia7Var = this.E;
            ca7Var.h = ia7Var;
            z97 z97Var = ca7Var.i;
            if (z97Var != null) {
                z97Var.h(ia7Var);
            }
            int size = nqbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = nqbVar.getItem(i);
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
            int m = ha7Var.m();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = cvc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!ca7Var.b()) {
                if (ca7Var.e != null) {
                    ca7Var.d(i2, m, true, true);
                }
            }
            ia7 ia7Var2 = this.E;
            if (ia7Var2 != null) {
                ia7Var2.g0(nqbVar);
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
    public final wu3 e() {
        return this.n.c;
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
            ha7 ha7Var = this.n;
            nq nqVar = ha7Var.P;
            nq nqVar2 = ha7Var.P;
            nqVar.setOnDismissListener(this);
            ha7Var.G = this;
            ha7Var.O = true;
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
            ha7Var.F = view2;
            ha7Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            m97 m97Var = this.d;
            if (!z2) {
                this.I = z97.m(m97Var, context, this.f);
                this.H = true;
            }
            ha7Var.p(this.I);
            nqVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            ha7Var.N = rect;
            ha7Var.f();
            wu3 wu3Var = ha7Var.c;
            wu3Var.setOnKeyListener(this);
            if (this.K) {
                p97 p97Var = this.c;
                if (p97Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) wu3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(p97Var.m);
                    }
                    frameLayout.setEnabled(false);
                    wu3Var.addHeaderView(frameLayout, null, false);
                }
            }
            ha7Var.n(m97Var);
            ha7Var.f();
            return;
        }
        cub.b("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void g(p97 p97Var, boolean z) {
        if (p97Var == this.c) {
            dismiss();
            ia7 ia7Var = this.E;
            if (ia7Var != null) {
                ia7Var.g(p97Var, z);
            }
        }
    }

    @Override
    public final void h(ia7 ia7Var) {
        this.E = ia7Var;
    }

    @Override
    public final void j() {
        this.H = false;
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
        this.J = i;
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
        this.K = z;
    }

    @Override
    public final void t(int i) {
        this.n.j(i);
    }
}
