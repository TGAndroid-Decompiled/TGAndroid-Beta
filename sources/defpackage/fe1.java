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
public final class fe1 extends m67 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public v67 N;
    public ViewTreeObserver O;
    public n67 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final gq r = new gq(this, (byte) 2);
    public final ed s = new ed(this, (byte) 5);
    public final ks9 w = new ks9(this, (byte) 14);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public fe1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = jnc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override
    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList.size() <= 0 || !((ee1) arrayList.get(0)).a.P.isShowing()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean b(vjb vjbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ee1 ee1Var = (ee1) obj;
            if (vjbVar == ee1Var.b) {
                ee1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!vjbVar.hasVisibleItems()) {
            return false;
        }
        l(vjbVar);
        v67 v67Var = this.N;
        if (v67Var != null) {
            v67Var.C(vjbVar);
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            ee1[] ee1VarArr = (ee1[]) arrayList.toArray(new ee1[size]);
            for (int i = size - 1; i >= 0; i--) {
                ee1 ee1Var = ee1VarArr[i];
                if (ee1Var.a.P.isShowing()) {
                    ee1Var.a.dismiss();
                }
            }
        }
    }

    @Override
    public final wt3 e() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ee1) z00.g(1, arrayList)).a.c;
    }

    @Override
    public final void f(c67 c67Var, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (c67Var == ((ee1) arrayList.get(i2)).b) {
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
                ((ee1) arrayList.get(i3)).b.c(false);
            }
            ee1 ee1Var = (ee1) arrayList.remove(i2);
            c67 c67Var2 = ee1Var.b;
            u67 u67Var = ee1Var.a;
            zp zpVar = u67Var.P;
            c67Var2.r(this);
            if (this.Q) {
                q67.b(zpVar, null);
                zpVar.setAnimationStyle(0);
            }
            u67Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((ee1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = jnc.a;
                if (view.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.G = i;
            }
            if (size2 == 0) {
                dismiss();
                v67 v67Var = this.N;
                if (v67Var != null) {
                    v67Var.f(c67Var, true);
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
                ((ee1) arrayList.get(0)).b.c(false);
            }
        }
    }

    @Override
    public final void g(v67 v67Var) {
        this.N = v67Var;
    }

    @Override
    public final void h() {
        if (!a()) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u((c67) obj);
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
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((ee1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((z57) adapter).notifyDataSetChanged();
        }
    }

    @Override
    public final void l(c67 c67Var) {
        c67Var.b(this, this.b);
        if (a()) {
            u(c67Var);
        } else {
            this.h.add(c67Var);
        }
    }

    @Override
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = jnc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void o(boolean z) {
        this.L = z;
    }

    @Override
    public final void onDismiss() {
        ee1 ee1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                ee1Var = (ee1) arrayList.get(i);
                if (!ee1Var.a.P.isShowing()) {
                    break;
                }
                i++;
            } else {
                ee1Var = null;
                break;
            }
        }
        if (ee1Var != null) {
            ee1Var.b.c(false);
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
            WeakHashMap weakHashMap = jnc.a;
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
        this.P = (n67) onDismissListener;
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

    public final void u(defpackage.c67 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe1.u(c67):void");
    }
}
