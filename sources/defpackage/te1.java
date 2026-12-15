package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class te1 extends x87 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public g97 N;
    public ViewTreeObserver O;
    public y87 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final uq r = new uq(this, (byte) 2);
    public final id s = new id(this, (byte) 5);
    public final bw9 w = new bw9(this, (byte) 16);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public te1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = vrc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override
    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList.size() <= 0 || !((se1) arrayList.get(0)).a.P.isShowing()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean b(gob gobVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            se1 se1Var = (se1) obj;
            if (gobVar == se1Var.b) {
                se1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!gobVar.hasVisibleItems()) {
            return false;
        }
        l(gobVar);
        g97 g97Var = this.N;
        if (g97Var != null) {
            g97Var.I(gobVar);
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final vu3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((se1) o40.h(1, arrayList)).a.c;
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            se1[] se1VarArr = (se1[]) arrayList.toArray(new se1[size]);
            for (int i = size - 1; i >= 0; i--) {
                se1 se1Var = se1VarArr[i];
                if (se1Var.a.P.isShowing()) {
                    se1Var.a.dismiss();
                }
            }
        }
    }

    @Override
    public final void e(n87 n87Var, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (n87Var == ((se1) arrayList.get(i2)).b) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            int i3 = i2 + 1;
            if (i3 < arrayList.size()) {
                ((se1) arrayList.get(i3)).b.c(false);
            }
            se1 se1Var = (se1) arrayList.remove(i2);
            n87 n87Var2 = se1Var.b;
            f97 f97Var = se1Var.a;
            nq nqVar = f97Var.P;
            n87Var2.r(this);
            if (this.Q) {
                b97.b(nqVar, null);
                nqVar.setAnimationStyle(0);
            }
            f97Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((se1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = vrc.a;
                if (view.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.G = i;
            }
            if (size2 == 0) {
                dismiss();
                g97 g97Var = this.N;
                if (g97Var != null) {
                    g97Var.e(n87Var, true);
                }
                ViewTreeObserver viewTreeObserver = this.O;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.O.removeGlobalOnLayoutListener(this.r);
                    }
                    this.O = null;
                }
                this.F.removeOnAttachStateChangeListener(this.s);
                this.P.onDismiss();
            } else if (z) {
                ((se1) arrayList.get(0)).b.c(false);
            }
        }
    }

    @Override
    public final void f() {
        if (!a()) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u((n87) obj);
            }
            arrayList.clear();
            View view = this.E;
            this.F = view;
            if (view != null) {
                if (this.O == null) {
                    z = true;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.O = viewTreeObserver;
                if (z) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.r);
                }
                this.F.addOnAttachStateChangeListener(this.s);
            }
        }
    }

    @Override
    public final void h(g97 g97Var) {
        this.N = g97Var;
    }

    @Override
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((se1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((k87) adapter).notifyDataSetChanged();
        }
    }

    @Override
    public final void l(n87 n87Var) {
        n87Var.b(this, this.b);
        if (a()) {
            u(n87Var);
        } else {
            this.h.add(n87Var);
        }
    }

    @Override
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = vrc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void o(boolean z) {
        this.L = z;
    }

    @Override
    public final void onDismiss() {
        se1 se1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                se1Var = (se1) arrayList.get(i);
                if (!se1Var.a.P.isShowing()) {
                    break;
                }
                i++;
            } else {
                se1Var = null;
                break;
            }
        }
        if (se1Var != null) {
            se1Var.b.c(false);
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
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = vrc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (y87) onDismissListener;
    }

    @Override
    public final void s(boolean z) {
        this.M = z;
    }

    @Override
    public final void t(int i) {
        this.I = true;
        this.K = i;
    }

    public final void u(defpackage.n87 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te1.u(n87):void");
    }
}
