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
public final class ig1 extends lf7 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public uf7 Q;
    public ViewTreeObserver R;
    public mf7 S;
    public boolean T;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final vr r = new vr(this, (byte) 2);
    public final ke s = new ke(this, (byte) 5);
    public final m3a w = new m3a(this, (byte) 16);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public ig1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = b3d.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override
    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList.size() <= 0 || !((hg1) arrayList.get(0)).a.S.isShowing()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean b(cxb cxbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hg1 hg1Var = (hg1) obj;
            if (cxbVar == hg1Var.b) {
                hg1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!cxbVar.hasVisibleItems()) {
            return false;
        }
        l(cxbVar);
        uf7 uf7Var = this.Q;
        if (uf7Var != null) {
            uf7Var.P(cxbVar);
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final py3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((hg1) y50.g(1, arrayList)).a.c;
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            hg1[] hg1VarArr = (hg1[]) arrayList.toArray(new hg1[size]);
            for (int i = size - 1; i >= 0; i--) {
                hg1 hg1Var = hg1VarArr[i];
                if (hg1Var.a.S.isShowing()) {
                    hg1Var.a.dismiss();
                }
            }
        }
    }

    @Override
    public final void f(bf7 bf7Var, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (bf7Var == ((hg1) arrayList.get(i2)).b) {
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
                ((hg1) arrayList.get(i3)).b.c(false);
            }
            hg1 hg1Var = (hg1) arrayList.remove(i2);
            bf7 bf7Var2 = hg1Var.b;
            tf7 tf7Var = hg1Var.a;
            or orVar = tf7Var.S;
            bf7Var2.r(this);
            if (this.T) {
                pf7.b(orVar, null);
                orVar.setAnimationStyle(0);
            }
            tf7Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((hg1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = b3d.a;
                if (view.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.J = i;
            }
            if (size2 == 0) {
                dismiss();
                uf7 uf7Var = this.Q;
                if (uf7Var != null) {
                    uf7Var.f(bf7Var, true);
                }
                ViewTreeObserver viewTreeObserver = this.R;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.R.removeGlobalOnLayoutListener(this.r);
                    }
                    this.R = null;
                }
                this.I.removeOnAttachStateChangeListener(this.s);
                this.S.onDismiss();
            } else if (z) {
                ((hg1) arrayList.get(0)).b.c(false);
            }
        }
    }

    @Override
    public final void g() {
        if (!a()) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u((bf7) obj);
            }
            arrayList.clear();
            View view = this.H;
            this.I = view;
            if (view != null) {
                if (this.R == null) {
                    z = true;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.R = viewTreeObserver;
                if (z) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.r);
                }
                this.I.addOnAttachStateChangeListener(this.s);
            }
        }
    }

    @Override
    public final void h(uf7 uf7Var) {
        this.Q = uf7Var;
    }

    @Override
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((hg1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((ye7) adapter).notifyDataSetChanged();
        }
    }

    @Override
    public final void l(bf7 bf7Var) {
        bf7Var.b(this, this.b);
        if (a()) {
            u(bf7Var);
        } else {
            this.h.add(bf7Var);
        }
    }

    @Override
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = b3d.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void o(boolean z) {
        this.O = z;
    }

    @Override
    public final void onDismiss() {
        hg1 hg1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                hg1Var = (hg1) arrayList.get(i);
                if (!hg1Var.a.S.isShowing()) {
                    break;
                }
                i++;
            } else {
                hg1Var = null;
                break;
            }
        }
        if (hg1Var != null) {
            hg1Var.b.c(false);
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
            View view = this.H;
            WeakHashMap weakHashMap = b3d.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void q(int i) {
        this.K = true;
        this.M = i;
    }

    @Override
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.S = (mf7) onDismissListener;
    }

    @Override
    public final void s(boolean z) {
        this.P = z;
    }

    @Override
    public final void t(int i) {
        this.L = true;
        this.N = i;
    }

    public final void u(defpackage.bf7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig1.u(bf7):void");
    }
}
