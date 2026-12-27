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
public final class eg1 extends rf7 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public ag7 Q;
    public ViewTreeObserver R;
    public sf7 S;
    public boolean T;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final tr r = new tr(this, (byte) 2);
    public final ke s = new ke(this, (byte) 5);
    public final g4a w = new g4a(this, (byte) 16);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public eg1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = sne.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override
    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList.size() <= 0 || !((dg1) arrayList.get(0)).a.S.isShowing()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean b(byb bybVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dg1 dg1Var = (dg1) obj;
            if (bybVar == dg1Var.b) {
                dg1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!bybVar.hasVisibleItems()) {
            return false;
        }
        l(bybVar);
        ag7 ag7Var = this.Q;
        if (ag7Var != null) {
            ag7Var.C0(bybVar);
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final ly3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((dg1) w50.g(1, arrayList)).a.c;
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            dg1[] dg1VarArr = (dg1[]) arrayList.toArray(new dg1[size]);
            for (int i = size - 1; i >= 0; i--) {
                dg1 dg1Var = dg1VarArr[i];
                if (dg1Var.a.S.isShowing()) {
                    dg1Var.a.dismiss();
                }
            }
        }
    }

    @Override
    public final void e(hf7 hf7Var, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (hf7Var == ((dg1) arrayList.get(i2)).b) {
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
                ((dg1) arrayList.get(i3)).b.c(false);
            }
            dg1 dg1Var = (dg1) arrayList.remove(i2);
            hf7 hf7Var2 = dg1Var.b;
            zf7 zf7Var = dg1Var.a;
            mr mrVar = zf7Var.S;
            hf7Var2.r(this);
            if (this.T) {
                vf7.b(mrVar, null);
                mrVar.setAnimationStyle(0);
            }
            zf7Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((dg1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = sne.a;
                if (view.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.J = i;
            }
            if (size2 == 0) {
                dismiss();
                ag7 ag7Var = this.Q;
                if (ag7Var != null) {
                    ag7Var.e(hf7Var, true);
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
                ((dg1) arrayList.get(0)).b.c(false);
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
                u((hf7) obj);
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
    public final void h(ag7 ag7Var) {
        this.Q = ag7Var;
    }

    @Override
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((dg1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((ef7) adapter).notifyDataSetChanged();
        }
    }

    @Override
    public final void l(hf7 hf7Var) {
        hf7Var.b(this, this.b);
        if (a()) {
            u(hf7Var);
        } else {
            this.h.add(hf7Var);
        }
    }

    @Override
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = sne.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void o(boolean z) {
        this.O = z;
    }

    @Override
    public final void onDismiss() {
        dg1 dg1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                dg1Var = (dg1) arrayList.get(i);
                if (!dg1Var.a.S.isShowing()) {
                    break;
                }
                i++;
            } else {
                dg1Var = null;
                break;
            }
        }
        if (dg1Var != null) {
            dg1Var.b.c(false);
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
            WeakHashMap weakHashMap = sne.a;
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
        this.S = (sf7) onDismissListener;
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

    public final void u(defpackage.hf7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg1.u(hf7):void");
    }
}
