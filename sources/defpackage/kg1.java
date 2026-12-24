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
public final class kg1 extends ag7 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public jg7 Q;
    public ViewTreeObserver R;
    public bg7 S;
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
    public final n4a w = new n4a(this, (byte) 16);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public kg1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = m4d.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override
    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList.size() <= 0 || !((jg1) arrayList.get(0)).a.S.isShowing()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean b(hyb hybVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jg1 jg1Var = (jg1) obj;
            if (hybVar == jg1Var.b) {
                jg1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!hybVar.hasVisibleItems()) {
            return false;
        }
        l(hybVar);
        jg7 jg7Var = this.Q;
        if (jg7Var != null) {
            jg7Var.P(hybVar);
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final ry3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((jg1) y50.g(1, arrayList)).a.c;
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            jg1[] jg1VarArr = (jg1[]) arrayList.toArray(new jg1[size]);
            for (int i = size - 1; i >= 0; i--) {
                jg1 jg1Var = jg1VarArr[i];
                if (jg1Var.a.S.isShowing()) {
                    jg1Var.a.dismiss();
                }
            }
        }
    }

    @Override
    public final void f(qf7 qf7Var, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (qf7Var == ((jg1) arrayList.get(i2)).b) {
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
                ((jg1) arrayList.get(i3)).b.c(false);
            }
            jg1 jg1Var = (jg1) arrayList.remove(i2);
            qf7 qf7Var2 = jg1Var.b;
            ig7 ig7Var = jg1Var.a;
            or orVar = ig7Var.S;
            qf7Var2.r(this);
            if (this.T) {
                eg7.b(orVar, null);
                orVar.setAnimationStyle(0);
            }
            ig7Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((jg1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = m4d.a;
                if (view.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.J = i;
            }
            if (size2 == 0) {
                dismiss();
                jg7 jg7Var = this.Q;
                if (jg7Var != null) {
                    jg7Var.f(qf7Var, true);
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
                ((jg1) arrayList.get(0)).b.c(false);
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
                u((qf7) obj);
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
    public final void h(jg7 jg7Var) {
        this.Q = jg7Var;
    }

    @Override
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((jg1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((nf7) adapter).notifyDataSetChanged();
        }
    }

    @Override
    public final void l(qf7 qf7Var) {
        qf7Var.b(this, this.b);
        if (a()) {
            u(qf7Var);
        } else {
            this.h.add(qf7Var);
        }
    }

    @Override
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = m4d.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void o(boolean z) {
        this.O = z;
    }

    @Override
    public final void onDismiss() {
        jg1 jg1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                jg1Var = (jg1) arrayList.get(i);
                if (!jg1Var.a.S.isShowing()) {
                    break;
                }
                i++;
            } else {
                jg1Var = null;
                break;
            }
        }
        if (jg1Var != null) {
            jg1Var.b.c(false);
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
            WeakHashMap weakHashMap = m4d.a;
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
        this.S = (bg7) onDismissListener;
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

    public final void u(defpackage.qf7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg1.u(qf7):void");
    }
}
