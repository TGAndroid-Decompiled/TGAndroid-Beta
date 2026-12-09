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
public final class fza extends i87 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public r87 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final y77 c;
    public final v77 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final q87 n;
    public j87 w;
    public View x;
    public View y;
    public final tq r = new tq(this, (byte) 6);
    public final id s = new id(this, (byte) 19);
    public int J = 0;

    public fza(Context context, y77 y77Var, View view, int i, boolean z) {
        this.b = context;
        this.c = y77Var;
        this.e = z;
        this.d = new v77(y77Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new ld6(context, null, i);
        y77Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(nmb nmbVar) {
        boolean z;
        if (nmbVar.hasVisibleItems()) {
            l87 l87Var = new l87(this.b, nmbVar, this.y, this.e, this.h, 0);
            r87 r87Var = this.E;
            l87Var.h = r87Var;
            i87 i87Var = l87Var.i;
            if (i87Var != null) {
                i87Var.h(r87Var);
            }
            int size = nmbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = nmbVar.getItem(i);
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
            l87Var.g = z;
            i87 i87Var2 = l87Var.i;
            if (i87Var2 != null) {
                i87Var2.o(z);
            }
            l87Var.j = this.w;
            this.w = null;
            this.c.c(false);
            q87 q87Var = this.n;
            int i2 = q87Var.f;
            int n = q87Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = aqc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!l87Var.b()) {
                if (l87Var.e != null) {
                    l87Var.d(i2, n, true, true);
                }
            }
            r87 r87Var2 = this.E;
            if (r87Var2 != null) {
                r87Var2.I0(nmbVar);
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
    public final gu3 d() {
        return this.n.c;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void e(y77 y77Var, boolean z) {
        if (y77Var == this.c) {
            dismiss();
            r87 r87Var = this.E;
            if (r87Var != null) {
                r87Var.e(y77Var, z);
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
            q87 q87Var = this.n;
            mq mqVar = q87Var.P;
            mq mqVar2 = q87Var.P;
            mqVar.setOnDismissListener(this);
            q87Var.G = this;
            q87Var.O = true;
            mqVar2.setFocusable(true);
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
            q87Var.F = view2;
            q87Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            v77 v77Var = this.d;
            if (!z2) {
                this.I = i87.m(v77Var, context, this.f);
                this.H = true;
            }
            q87Var.r(this.I);
            mqVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            q87Var.N = rect;
            q87Var.g();
            gu3 gu3Var = q87Var.c;
            gu3Var.setOnKeyListener(this);
            if (this.K) {
                y77 y77Var = this.c;
                if (y77Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) gu3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(y77Var.m);
                    }
                    frameLayout.setEnabled(false);
                    gu3Var.addHeaderView(frameLayout, null, false);
                }
            }
            q87Var.o(v77Var);
            q87Var.g();
            return;
        }
        bqb.d("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(r87 r87Var) {
        this.E = r87Var;
    }

    @Override
    public final void j() {
        this.H = false;
        v77 v77Var = this.d;
        if (v77Var != null) {
            v77Var.notifyDataSetChanged();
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
        j87 j87Var = this.w;
        if (j87Var != null) {
            j87Var.onDismiss();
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
        this.w = (j87) onDismissListener;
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
