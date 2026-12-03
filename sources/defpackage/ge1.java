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
public final class ge1 extends o67 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public x67 N;
    public ViewTreeObserver O;
    public p67 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final hq r = new hq(this, (byte) 2);
    public final fd s = new fd(this, (byte) 5);
    public final ls9 w = new ls9(this, (byte) 14);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public ge1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = knc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override
    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList.size() <= 0 || !((fe1) arrayList.get(0)).a.P.isShowing()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean b(wjb wjbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fe1 fe1Var = (fe1) obj;
            if (wjbVar == fe1Var.b) {
                fe1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!wjbVar.hasVisibleItems()) {
            return false;
        }
        l(wjbVar);
        x67 x67Var = this.N;
        if (x67Var != null) {
            x67Var.C(wjbVar);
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
            fe1[] fe1VarArr = (fe1[]) arrayList.toArray(new fe1[size]);
            for (int i = size - 1; i >= 0; i--) {
                fe1 fe1Var = fe1VarArr[i];
                if (fe1Var.a.P.isShowing()) {
                    fe1Var.a.dismiss();
                }
            }
        }
    }

    @Override
    public final xt3 e() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((fe1) a10.g(1, arrayList)).a.c;
    }

    @Override
    public final void f(e67 e67Var, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (e67Var == ((fe1) arrayList.get(i2)).b) {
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
                ((fe1) arrayList.get(i3)).b.c(false);
            }
            fe1 fe1Var = (fe1) arrayList.remove(i2);
            e67 e67Var2 = fe1Var.b;
            w67 w67Var = fe1Var.a;
            aq aqVar = w67Var.P;
            e67Var2.r(this);
            if (this.Q) {
                s67.b(aqVar, null);
                aqVar.setAnimationStyle(0);
            }
            w67Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((fe1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = knc.a;
                if (view.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.G = i;
            }
            if (size2 == 0) {
                dismiss();
                x67 x67Var = this.N;
                if (x67Var != null) {
                    x67Var.f(e67Var, true);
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
                ((fe1) arrayList.get(0)).b.c(false);
            }
        }
    }

    @Override
    public final void g(x67 x67Var) {
        this.N = x67Var;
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
                u((e67) obj);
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
            ListAdapter adapter = ((fe1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((b67) adapter).notifyDataSetChanged();
        }
    }

    @Override
    public final void l(e67 e67Var) {
        e67Var.b(this, this.b);
        if (a()) {
            u(e67Var);
        } else {
            this.h.add(e67Var);
        }
    }

    @Override
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = knc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void o(boolean z) {
        this.L = z;
    }

    @Override
    public final void onDismiss() {
        fe1 fe1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                fe1Var = (fe1) arrayList.get(i);
                if (!fe1Var.a.P.isShowing()) {
                    break;
                }
                i++;
            } else {
                fe1Var = null;
                break;
            }
        }
        if (fe1Var != null) {
            fe1Var.b.c(false);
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
            WeakHashMap weakHashMap = knc.a;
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
        this.P = (p67) onDismissListener;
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

    public final void u(defpackage.e67 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge1.u(e67):void");
    }
}
