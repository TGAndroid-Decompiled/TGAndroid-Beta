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
public final class nwa extends o67 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public x67 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final e67 c;
    public final b67 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final w67 n;
    public p67 w;
    public View x;
    public View y;
    public final hq r = new hq(this, (byte) 6);
    public final fd s = new fd(this, (byte) 20);
    public int J = 0;

    public nwa(Context context, e67 e67Var, View view, int i, boolean z) {
        this.b = context;
        this.c = e67Var;
        this.e = z;
        this.d = new b67(e67Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new rb6(context, null, i);
        e67Var.b(this, context);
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
            r67 r67Var = new r67(this.b, wjbVar, this.y, this.e, this.h, 0);
            x67 x67Var = this.E;
            r67Var.h = x67Var;
            o67 o67Var = r67Var.i;
            if (o67Var != null) {
                o67Var.g(x67Var);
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
            r67Var.g = z;
            o67 o67Var2 = r67Var.i;
            if (o67Var2 != null) {
                o67Var2.o(z);
            }
            r67Var.j = this.w;
            this.w = null;
            this.c.c(false);
            w67 w67Var = this.n;
            int i2 = w67Var.f;
            int n = w67Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = knc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!r67Var.b()) {
                if (r67Var.e != null) {
                    r67Var.d(i2, n, true, true);
                }
            }
            x67 x67Var2 = this.E;
            if (x67Var2 != null) {
                x67Var2.C(wjbVar);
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
    public final xt3 e() {
        return this.n.c;
    }

    @Override
    public final void f(e67 e67Var, boolean z) {
        if (e67Var == this.c) {
            dismiss();
            x67 x67Var = this.E;
            if (x67Var != null) {
                x67Var.f(e67Var, z);
            }
        }
    }

    @Override
    public final void g(x67 x67Var) {
        this.E = x67Var;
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
            w67 w67Var = this.n;
            aq aqVar = w67Var.P;
            aq aqVar2 = w67Var.P;
            aqVar.setOnDismissListener(this);
            w67Var.G = this;
            w67Var.O = true;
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
            w67Var.F = view2;
            w67Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            b67 b67Var = this.d;
            if (!z2) {
                this.I = o67.m(b67Var, context, this.f);
                this.H = true;
            }
            w67Var.r(this.I);
            aqVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            w67Var.N = rect;
            w67Var.h();
            xt3 xt3Var = w67Var.c;
            xt3Var.setOnKeyListener(this);
            if (this.K) {
                e67 e67Var = this.c;
                if (e67Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) xt3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(e67Var.m);
                    }
                    frameLayout.setEnabled(false);
                    xt3Var.addHeaderView(frameLayout, null, false);
                }
            }
            w67Var.p(b67Var);
            w67Var.h();
            return;
        }
        knb.g("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void j() {
        this.H = false;
        b67 b67Var = this.d;
        if (b67Var != null) {
            b67Var.notifyDataSetChanged();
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
        p67 p67Var = this.w;
        if (p67Var != null) {
            p67Var.onDismiss();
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
        this.w = (p67) onDismissListener;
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
