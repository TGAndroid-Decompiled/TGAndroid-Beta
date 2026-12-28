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
public final class ve1 extends t87 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public c97 Q;
    public ViewTreeObserver R;
    public u87 S;
    public boolean T;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final gr r = new gr(this, (byte) 2);
    public final ge s = new ge(this, (byte) 5);
    public final pp6 w = new pp6(this, (byte) 13);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public ve1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = fef.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override
    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList.size() <= 0 || !((ue1) arrayList.get(0)).a.S.isShowing()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean b(fmb fmbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ue1 ue1Var = (ue1) obj;
            if (fmbVar == ue1Var.b) {
                ue1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!fmbVar.hasVisibleItems()) {
            return false;
        }
        l(fmbVar);
        c97 c97Var = this.Q;
        if (c97Var != null) {
            c97Var.A0(fmbVar);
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
            ue1[] ue1VarArr = (ue1[]) arrayList.toArray(new ue1[size]);
            for (int i = size - 1; i >= 0; i--) {
                ue1 ue1Var = ue1VarArr[i];
                if (ue1Var.a.S.isShowing()) {
                    ue1Var.a.dismiss();
                }
            }
        }
    }

    @Override
    public final void e(j87 j87Var, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (j87Var == ((ue1) arrayList.get(i2)).b) {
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
                ((ue1) arrayList.get(i3)).b.c(false);
            }
            ue1 ue1Var = (ue1) arrayList.remove(i2);
            j87 j87Var2 = ue1Var.b;
            b97 b97Var = ue1Var.a;
            zq zqVar = b97Var.S;
            j87Var2.r(this);
            if (this.T) {
                x87.b(zqVar, null);
                zqVar.setAnimationStyle(0);
            }
            b97Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((ue1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = fef.a;
                if (view.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.J = i;
            }
            if (size2 == 0) {
                dismiss();
                c97 c97Var = this.Q;
                if (c97Var != null) {
                    c97Var.e(j87Var, true);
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
                ((ue1) arrayList.get(0)).b.c(false);
            }
        }
    }

    @Override
    public final kv3 f() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ue1) h50.g(1, arrayList)).a.c;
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
                u((j87) obj);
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
    public final void h(c97 c97Var) {
        this.Q = c97Var;
    }

    @Override
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((ue1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((g87) adapter).notifyDataSetChanged();
        }
    }

    @Override
    public final void l(j87 j87Var) {
        j87Var.b(this, this.b);
        if (a()) {
            u(j87Var);
        } else {
            this.h.add(j87Var);
        }
    }

    @Override
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = fef.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void o(boolean z) {
        this.O = z;
    }

    @Override
    public final void onDismiss() {
        ue1 ue1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                ue1Var = (ue1) arrayList.get(i);
                if (!ue1Var.a.S.isShowing()) {
                    break;
                }
                i++;
            } else {
                ue1Var = null;
                break;
            }
        }
        if (ue1Var != null) {
            ue1Var.b.c(false);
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
            WeakHashMap weakHashMap = fef.a;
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
        this.S = (u87) onDismissListener;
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

    public final void u(defpackage.j87 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve1.u(j87):void");
    }
}
