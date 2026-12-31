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
public final class he1 extends z57 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public i67 Q;
    public ViewTreeObserver R;
    public a67 S;
    public boolean T;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ir r = new ir(this, (byte) 2);
    public final ie s = new ie(this, (byte) 5);
    public final tm6 w = new tm6(this, (byte) 13);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public he1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = fqf.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override
    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList.size() <= 0 || !((ge1) arrayList.get(0)).a.S.isShowing()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean b(chb chbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ge1 ge1Var = (ge1) obj;
            if (chbVar == ge1Var.b) {
                ge1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!chbVar.hasVisibleItems()) {
            return false;
        }
        l(chbVar);
        i67 i67Var = this.Q;
        if (i67Var != null) {
            i67Var.l0(chbVar);
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void d(p57 p57Var, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (p57Var == ((ge1) arrayList.get(i2)).b) {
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
                ((ge1) arrayList.get(i3)).b.c(false);
            }
            ge1 ge1Var = (ge1) arrayList.remove(i2);
            p57 p57Var2 = ge1Var.b;
            h67 h67Var = ge1Var.a;
            br brVar = h67Var.S;
            p57Var2.r(this);
            if (this.T) {
                d67.b(brVar, null);
                brVar.setAnimationStyle(0);
            }
            h67Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((ge1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = fqf.a;
                if (view.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.J = i;
            }
            if (size2 == 0) {
                dismiss();
                i67 i67Var = this.Q;
                if (i67Var != null) {
                    i67Var.d(p57Var, true);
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
                ((ge1) arrayList.get(0)).b.c(false);
            }
        }
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            ge1[] ge1VarArr = (ge1[]) arrayList.toArray(new ge1[size]);
            for (int i = size - 1; i >= 0; i--) {
                ge1 ge1Var = ge1VarArr[i];
                if (ge1Var.a.S.isShowing()) {
                    ge1Var.a.dismiss();
                }
            }
        }
    }

    @Override
    public final void e() {
        if (!a()) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u((p57) obj);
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
    public final vt3 f() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ge1) c50.g(1, arrayList)).a.c;
    }

    @Override
    public final void h(i67 i67Var) {
        this.Q = i67Var;
    }

    @Override
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((ge1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((m57) adapter).notifyDataSetChanged();
        }
    }

    @Override
    public final void l(p57 p57Var) {
        p57Var.b(this, this.b);
        if (a()) {
            u(p57Var);
        } else {
            this.h.add(p57Var);
        }
    }

    @Override
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = fqf.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void o(boolean z) {
        this.O = z;
    }

    @Override
    public final void onDismiss() {
        ge1 ge1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                ge1Var = (ge1) arrayList.get(i);
                if (!ge1Var.a.S.isShowing()) {
                    break;
                }
                i++;
            } else {
                ge1Var = null;
                break;
            }
        }
        if (ge1Var != null) {
            ge1Var.b.c(false);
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
            WeakHashMap weakHashMap = fqf.a;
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
        this.S = (a67) onDismissListener;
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

    public final void u(defpackage.p57 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he1.u(p57):void");
    }
}
