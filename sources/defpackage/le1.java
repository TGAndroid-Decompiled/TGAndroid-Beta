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
public final class le1 extends e77 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public n77 N;
    public ViewTreeObserver O;
    public f77 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final mq r = new mq(this, (byte) 2);
    public final jd s = new jd(this, (byte) 5);
    public final mhd w = new mhd(this);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public le1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = gpc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override
    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList.size() <= 0 || !((ke1) arrayList.get(0)).a.P.isShowing()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean b(rlb rlbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ke1 ke1Var = (ke1) obj;
            if (rlbVar == ke1Var.b) {
                ke1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!rlbVar.hasVisibleItems()) {
            return false;
        }
        l(rlbVar);
        n77 n77Var = this.N;
        if (n77Var != null) {
            n77Var.I0(rlbVar);
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final cu3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ke1) f10.g(1, arrayList)).a.c;
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            ke1[] ke1VarArr = (ke1[]) arrayList.toArray(new ke1[size]);
            for (int i = size - 1; i >= 0; i--) {
                ke1 ke1Var = ke1VarArr[i];
                if (ke1Var.a.P.isShowing()) {
                    ke1Var.a.dismiss();
                }
            }
        }
    }

    @Override
    public final void e(u67 u67Var, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (u67Var == ((ke1) arrayList.get(i2)).b) {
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
                ((ke1) arrayList.get(i3)).b.c(false);
            }
            ke1 ke1Var = (ke1) arrayList.remove(i2);
            u67 u67Var2 = ke1Var.b;
            m77 m77Var = ke1Var.a;
            fq fqVar = m77Var.P;
            u67Var2.r(this);
            if (this.Q) {
                i77.b(fqVar, null);
                fqVar.setAnimationStyle(0);
            }
            m77Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((ke1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = gpc.a;
                if (view.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.G = i;
            }
            if (size2 == 0) {
                dismiss();
                n77 n77Var = this.N;
                if (n77Var != null) {
                    n77Var.e(u67Var, true);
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
                ((ke1) arrayList.get(0)).b.c(false);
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
                u((u67) obj);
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
    public final void h(n77 n77Var) {
        this.N = n77Var;
    }

    @Override
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((ke1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((r67) adapter).notifyDataSetChanged();
        }
    }

    @Override
    public final void l(u67 u67Var) {
        u67Var.b(this, this.b);
        if (a()) {
            u(u67Var);
        } else {
            this.h.add(u67Var);
        }
    }

    @Override
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = gpc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void o(boolean z) {
        this.L = z;
    }

    @Override
    public final void onDismiss() {
        ke1 ke1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                ke1Var = (ke1) arrayList.get(i);
                if (!ke1Var.a.P.isShowing()) {
                    break;
                }
                i++;
            } else {
                ke1Var = null;
                break;
            }
        }
        if (ke1Var != null) {
            ke1Var.b.c(false);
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
            WeakHashMap weakHashMap = gpc.a;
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
        this.P = (f77) onDismissListener;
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

    public final void u(defpackage.u67 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le1.u(u67):void");
    }
}
