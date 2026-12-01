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
public final class qva extends t57 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public c67 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final j57 c;
    public final g57 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final b67 n;
    public u57 w;
    public View x;
    public View y;
    public final tp r = new tp(this, (byte) 6);
    public final wc s = new wc(this, (byte) 20);
    public int J = 0;

    public qva(Context context, j57 j57Var, View view, int i, boolean z) {
        this.b = context;
        this.c = j57Var;
        this.e = z;
        this.d = new g57(j57Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new wa6(context, null, i);
        j57Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(zib zibVar) {
        boolean z;
        if (zibVar.hasVisibleItems()) {
            w57 w57Var = new w57(this.b, zibVar, this.y, this.e, this.h, 0);
            c67 c67Var = this.E;
            w57Var.h = c67Var;
            t57 t57Var = w57Var.i;
            if (t57Var != null) {
                t57Var.g(c67Var);
            }
            int size = zibVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = zibVar.getItem(i);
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
            w57Var.g = z;
            t57 t57Var2 = w57Var.i;
            if (t57Var2 != null) {
                t57Var2.o(z);
            }
            w57Var.j = this.w;
            this.w = null;
            this.c.c(false);
            b67 b67Var = this.n;
            int i2 = b67Var.f;
            int n = b67Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = imc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!w57Var.b()) {
                if (w57Var.e != null) {
                    w57Var.d(i2, n, true, true);
                }
            }
            c67 c67Var2 = this.E;
            if (c67Var2 != null) {
                c67Var2.L(zibVar);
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
    public final ct3 e() {
        return this.n.c;
    }

    @Override
    public final void f(j57 j57Var, boolean z) {
        if (j57Var == this.c) {
            dismiss();
            c67 c67Var = this.E;
            if (c67Var != null) {
                c67Var.f(j57Var, z);
            }
        }
    }

    @Override
    public final void g(c67 c67Var) {
        this.E = c67Var;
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
            b67 b67Var = this.n;
            mp mpVar = b67Var.P;
            mp mpVar2 = b67Var.P;
            mpVar.setOnDismissListener(this);
            b67Var.G = this;
            b67Var.O = true;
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
            b67Var.F = view2;
            b67Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            g57 g57Var = this.d;
            if (!z2) {
                this.I = t57.m(g57Var, context, this.f);
                this.H = true;
            }
            b67Var.r(this.I);
            mpVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            b67Var.N = rect;
            b67Var.h();
            ct3 ct3Var = b67Var.c;
            ct3Var.setOnKeyListener(this);
            if (this.K) {
                j57 j57Var = this.c;
                if (j57Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) ct3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(j57Var.m);
                    }
                    frameLayout.setEnabled(false);
                    ct3Var.addHeaderView(frameLayout, null, false);
                }
            }
            b67Var.p(g57Var);
            b67Var.h();
            return;
        }
        nmb.g("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void j() {
        this.H = false;
        g57 g57Var = this.d;
        if (g57Var != null) {
            g57Var.notifyDataSetChanged();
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
        u57 u57Var = this.w;
        if (u57Var != null) {
            u57Var.onDismiss();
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
        this.w = (u57) onDismissListener;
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
