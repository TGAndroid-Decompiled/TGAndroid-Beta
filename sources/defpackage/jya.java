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
public final class jya extends e77 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public n77 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final u67 c;
    public final r67 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final m77 n;
    public f77 w;
    public View x;
    public View y;
    public final mq r = new mq(this, (byte) 6);
    public final jd s = new jd(this, (byte) 20);
    public int J = 0;

    public jya(Context context, u67 u67Var, View view, int i, boolean z) {
        this.b = context;
        this.c = u67Var;
        this.e = z;
        this.d = new r67(u67Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new gc6(context, null, i);
        u67Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(rlb rlbVar) {
        boolean z;
        if (rlbVar.hasVisibleItems()) {
            h77 h77Var = new h77(this.b, rlbVar, this.y, this.e, this.h, 0);
            n77 n77Var = this.E;
            h77Var.h = n77Var;
            e77 e77Var = h77Var.i;
            if (e77Var != null) {
                e77Var.h(n77Var);
            }
            int size = rlbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = rlbVar.getItem(i);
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
            h77Var.g = z;
            e77 e77Var2 = h77Var.i;
            if (e77Var2 != null) {
                e77Var2.o(z);
            }
            h77Var.j = this.w;
            this.w = null;
            this.c.c(false);
            m77 m77Var = this.n;
            int i2 = m77Var.f;
            int o = m77Var.o();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = gpc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!h77Var.b()) {
                if (h77Var.e != null) {
                    h77Var.d(i2, o, true, true);
                }
            }
            n77 n77Var2 = this.E;
            if (n77Var2 != null) {
                n77Var2.I0(rlbVar);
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
    public final cu3 d() {
        return this.n.c;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void e(u67 u67Var, boolean z) {
        if (u67Var == this.c) {
            dismiss();
            n77 n77Var = this.E;
            if (n77Var != null) {
                n77Var.e(u67Var, z);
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
            m77 m77Var = this.n;
            fq fqVar = m77Var.P;
            fq fqVar2 = m77Var.P;
            fqVar.setOnDismissListener(this);
            m77Var.G = this;
            m77Var.O = true;
            fqVar2.setFocusable(true);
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
            m77Var.F = view2;
            m77Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            r67 r67Var = this.d;
            if (!z2) {
                this.I = e77.m(r67Var, context, this.f);
                this.H = true;
            }
            m77Var.r(this.I);
            fqVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            m77Var.N = rect;
            m77Var.g();
            cu3 cu3Var = m77Var.c;
            cu3Var.setOnKeyListener(this);
            if (this.K) {
                u67 u67Var = this.c;
                if (u67Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) cu3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(u67Var.m);
                    }
                    frameLayout.setEnabled(false);
                    cu3Var.addHeaderView(frameLayout, null, false);
                }
            }
            m77Var.p(r67Var);
            m77Var.g();
            return;
        }
        fpb.c("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(n77 n77Var) {
        this.E = n77Var;
    }

    @Override
    public final void j() {
        this.H = false;
        r67 r67Var = this.d;
        if (r67Var != null) {
            r67Var.notifyDataSetChanged();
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
        f77 f77Var = this.w;
        if (f77Var != null) {
            f77Var.onDismiss();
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
        this.w = (f77) onDismissListener;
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
