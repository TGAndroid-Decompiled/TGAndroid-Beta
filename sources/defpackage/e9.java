package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
public final class e9 implements j67 {
    public int H;
    public int I;
    public int J;
    public boolean K;
    public b9 M;
    public b9 N;
    public kv4 O;
    public c9 P;
    public final Context a;
    public Context b;
    public p57 c;
    public final LayoutInflater d;
    public i67 e;
    public m67 n;
    public d9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = 2131492867;
    public final int h = 2131492866;
    public final SparseBooleanArray L = new SparseBooleanArray();
    public final tq9 Q = new tq9(this, (byte) 3);

    public e9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    public final View a(t57 t57Var, View view, ViewGroup viewGroup) {
        l67 l67Var;
        View actionView = t57Var.getActionView();
        int i = 0;
        if (actionView == null || t57Var.e()) {
            if (view instanceof l67) {
                l67Var = (l67) view;
            } else {
                l67Var = (l67) this.d.inflate(this.h, viewGroup, false);
            }
            l67Var.a(t57Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) l67Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.n);
            c9 c9Var = this.P;
            if (c9Var == null) {
                c9Var = new c9(this);
                this.P = c9Var;
            }
            actionMenuItemView.setPopupCallback(c9Var);
            actionView = (View) l67Var;
        }
        if (t57Var.C) {
            i = 8;
        }
        actionView.setVisibility(i);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof g9)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override
    public final boolean b(chb chbVar) {
        boolean z;
        if (chbVar.hasVisibleItems()) {
            chb chbVar2 = chbVar;
            while (true) {
                p57 p57Var = chbVar2.z;
                if (p57Var == this.c) {
                    break;
                }
                chbVar2 = (chb) p57Var;
            }
            t57 t57Var = chbVar2.A;
            ViewGroup viewGroup = (ViewGroup) this.n;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof l67) && ((l67) childAt).getItemData() == t57Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = chbVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        MenuItem item = chbVar.getItem(i2);
                        if (item.isVisible() && item.getIcon() != null) {
                            z = true;
                            break;
                        }
                        i2++;
                    } else {
                        z = false;
                        break;
                    }
                }
                b9 b9Var = new b9(this, this.b, chbVar, view);
                this.N = b9Var;
                b9Var.g = z;
                z57 z57Var = b9Var.i;
                if (z57Var != null) {
                    z57Var.o(z);
                }
                b9 b9Var2 = this.N;
                if (!b9Var2.b()) {
                    if (b9Var2.e != null) {
                        b9Var2.d(0, 0, false, false);
                    } else {
                        une.b("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                }
                i67 i67Var = this.e;
                if (i67Var != null) {
                    i67Var.l0(chbVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean c() {
        ArrayList arrayList;
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        p57 p57Var = this.c;
        View view = null;
        if (p57Var != null) {
            arrayList = p57Var.l();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i3 = this.J;
        int i4 = this.I;
        ViewGroup viewGroup = (ViewGroup) this.n;
        int i5 = 0;
        boolean z7 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= i) {
                break;
            }
            t57 t57Var = (t57) arrayList.get(i5);
            int i8 = t57Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z7 = true;
            }
            if (this.K && t57Var.C) {
                i3 = 0;
            }
            i5++;
        }
        if (this.x && (z7 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = this.L;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            t57 t57Var2 = (t57) arrayList.get(i10);
            int i12 = t57Var2.y;
            if ((i12 & 2) == i2) {
                z2 = z;
            } else {
                z2 = false;
            }
            int i13 = t57Var2.b;
            if (z2) {
                View a = a(t57Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                t57Var2.f(z);
                z3 = z;
            } else if ((i12 & 1) == z) {
                boolean z8 = sparseBooleanArray.get(i13);
                if ((i9 > 0 || z8) && i4 > 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                if (z4) {
                    View a2 = a(t57Var2, view, viewGroup);
                    a2.measure(0, 0);
                    int measuredWidth2 = a2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    if (i4 + i11 > 0) {
                        z6 = z;
                    } else {
                        z6 = false;
                    }
                    z4 &= z6;
                }
                if (z4 && i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                } else if (z8) {
                    sparseBooleanArray.put(i13, false);
                    int i14 = 0;
                    while (i14 < i10) {
                        t57 t57Var3 = (t57) arrayList.get(i14);
                        if (t57Var3.b == i13) {
                            z5 = z;
                            if ((t57Var3.x & 32) == 32) {
                                i9++;
                            }
                            t57Var3.f(false);
                        } else {
                            z5 = z;
                        }
                        i14++;
                        z = z5;
                    }
                }
                z3 = z;
                if (z4) {
                    i9--;
                }
                t57Var2.f(z4);
            } else {
                z3 = z;
                t57Var2.f(false);
            }
            i10++;
            z = z3;
            view = null;
            i2 = 2;
        }
        return z;
    }

    @Override
    public final void d(p57 p57Var, boolean z) {
        e();
        b9 b9Var = this.N;
        if (b9Var != null && b9Var.b()) {
            b9Var.i.dismiss();
        }
        i67 i67Var = this.e;
        if (i67Var != null) {
            i67Var.d(p57Var, z);
        }
    }

    public final boolean e() {
        m67 m67Var;
        kv4 kv4Var = this.O;
        if (kv4Var != null && (m67Var = this.n) != null) {
            ((View) m67Var).removeCallbacks(kv4Var);
            this.O = null;
            return true;
        }
        b9 b9Var = this.M;
        if (b9Var != null) {
            if (b9Var.b()) {
                b9Var.i.dismiss();
            }
            return true;
        }
        return false;
    }

    public final boolean f() {
        b9 b9Var = this.M;
        if (b9Var != null && b9Var.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean g(t57 t57Var) {
        return false;
    }

    @Override
    public final void h(i67 i67Var) {
        throw null;
    }

    @Override
    public final boolean i(t57 t57Var) {
        return false;
    }

    @Override
    public final void j() {
        int i;
        t57 t57Var;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            p57 p57Var = this.c;
            if (p57Var != null) {
                p57Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    t57 t57Var2 = (t57) l.get(i2);
                    if ((t57Var2.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof l67) {
                            t57Var = ((l67) childAt).getItemData();
                        } else {
                            t57Var = null;
                        }
                        View a = a(t57Var2, childAt, viewGroup);
                        if (t57Var2 != t57Var) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a);
                            }
                            ((ViewGroup) this.n).addView(a, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.r) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.n).requestLayout();
        p57 p57Var2 = this.c;
        if (p57Var2 != null) {
            p57Var2.i();
            ArrayList arrayList2 = p57Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                u57 u57Var = ((t57) arrayList2.get(i3)).A;
            }
        }
        p57 p57Var3 = this.c;
        if (p57Var3 != null) {
            p57Var3.i();
            arrayList = p57Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((t57) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        d9 d9Var = this.r;
        if (z) {
            if (d9Var == null) {
                d9Var = new d9(this, this.a);
                this.r = d9Var;
            }
            ViewGroup viewGroup3 = (ViewGroup) d9Var.getParent();
            if (viewGroup3 != this.n) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.r);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.n;
                d9 d9Var2 = this.r;
                actionMenuView.getClass();
                g9 i4 = ActionMenuView.i();
                i4.a = true;
                actionMenuView.addView(d9Var2, i4);
            }
        } else if (d9Var != null) {
            ViewParent parent = d9Var.getParent();
            m67 m67Var = this.n;
            if (parent == m67Var) {
                ((ViewGroup) m67Var).removeView(this.r);
            }
        }
        ((ActionMenuView) this.n).setOverflowReserved(this.x);
    }

    @Override
    public final void k(Context context, p57 p57Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = p57Var;
        Resources resources = context.getResources();
        if (!this.y) {
            this.x = true;
        }
        int i = 2;
        this.H = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp <= 600 && i2 <= 600 && ((i2 <= 960 || i3 <= 720) && (i2 <= 720 || i3 <= 960))) {
            if (i2 < 500 && ((i2 <= 640 || i3 <= 480) && (i2 <= 480 || i3 <= 640))) {
                if (i2 >= 360) {
                    i = 3;
                }
            } else {
                i = 4;
            }
        } else {
            i = 5;
        }
        this.J = i;
        int i4 = this.H;
        if (this.x) {
            if (this.r == null) {
                d9 d9Var = new d9(this, this.a);
                this.r = d9Var;
                if (this.w) {
                    d9Var.setImageDrawable(this.s);
                    this.s = null;
                    this.w = false;
                }
                this.r.measure(0, 0);
            }
            i4 -= this.r.getMeasuredWidth();
        } else {
            this.r = null;
        }
        this.I = i4;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean l() {
        p57 p57Var;
        if (this.x && !f() && (p57Var = this.c) != null && this.n != null && this.O == null) {
            p57Var.i();
            if (!p57Var.j.isEmpty()) {
                kv4 kv4Var = new kv4((Object) this, (Object) new b9(this, this.b, this.c, this.r), false, (byte) 1);
                this.O = kv4Var;
                ((View) this.n).post(kv4Var);
                return true;
            }
        }
        return false;
    }
}
