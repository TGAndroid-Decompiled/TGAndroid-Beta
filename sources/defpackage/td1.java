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
public final class td1 extends t57 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public c67 N;
    public ViewTreeObserver O;
    public u57 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final tp r = new tp(this, (byte) 2);
    public final wc s = new wc(this, (byte) 5);
    public final vr9 w = new vr9(this, (byte) 14);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public td1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = pmc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override
    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList.size() <= 0 || !((sd1) arrayList.get(0)).a.P.isShowing()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean b(djb djbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sd1 sd1Var = (sd1) obj;
            if (djbVar == sd1Var.b) {
                sd1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!djbVar.hasVisibleItems()) {
            return false;
        }
        l(djbVar);
        c67 c67Var = this.N;
        if (c67Var != null) {
            c67Var.L(djbVar);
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
            sd1[] sd1VarArr = (sd1[]) arrayList.toArray(new sd1[size]);
            for (int i = size - 1; i >= 0; i--) {
                sd1 sd1Var = sd1VarArr[i];
                if (sd1Var.a.P.isShowing()) {
                    sd1Var.a.dismiss();
                }
            }
        }
    }

    @Override
    public final ct3 e() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((sd1) m00.g(1, arrayList)).a.c;
    }

    @Override
    public final void f(j57 j57Var, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (j57Var == ((sd1) arrayList.get(i2)).b) {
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
                ((sd1) arrayList.get(i3)).b.c(false);
            }
            sd1 sd1Var = (sd1) arrayList.remove(i2);
            j57 j57Var2 = sd1Var.b;
            b67 b67Var = sd1Var.a;
            mp mpVar = b67Var.P;
            j57Var2.r(this);
            if (this.Q) {
                x57.b(mpVar, null);
                mpVar.setAnimationStyle(0);
            }
            b67Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((sd1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = pmc.a;
                if (view.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.G = i;
            }
            if (size2 == 0) {
                dismiss();
                c67 c67Var = this.N;
                if (c67Var != null) {
                    c67Var.f(j57Var, true);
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
                ((sd1) arrayList.get(0)).b.c(false);
            }
        }
    }

    @Override
    public final void g(c67 c67Var) {
        this.N = c67Var;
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
                u((j57) obj);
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
            ListAdapter adapter = ((sd1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((g57) adapter).notifyDataSetChanged();
        }
    }

    @Override
    public final void l(j57 j57Var) {
        j57Var.b(this, this.b);
        if (a()) {
            u(j57Var);
        } else {
            this.h.add(j57Var);
        }
    }

    @Override
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = pmc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void o(boolean z) {
        this.L = z;
    }

    @Override
    public final void onDismiss() {
        sd1 sd1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                sd1Var = (sd1) arrayList.get(i);
                if (!sd1Var.a.P.isShowing()) {
                    break;
                }
                i++;
            } else {
                sd1Var = null;
                break;
            }
        }
        if (sd1Var != null) {
            sd1Var.b.c(false);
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
            WeakHashMap weakHashMap = pmc.a;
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
        this.P = (u57) onDismissListener;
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

    public final void u(defpackage.j57 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td1.u(j57):void");
    }
}
