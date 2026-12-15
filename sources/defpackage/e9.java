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
public final class e9 implements b97 {
    public int E;
    public int F;
    public int G;
    public boolean H;
    public b9 J;
    public b9 K;
    public tw4 L;
    public c9 M;
    public final Context a;
    public Context b;
    public h87 c;
    public final LayoutInflater d;
    public a97 e;
    public e97 n;
    public d9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = 2131492867;
    public final int h = 2131492866;
    public final SparseBooleanArray I = new SparseBooleanArray();
    public final vv9 N = new vv9(this, (byte) 3);

    public e9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    public final View a(l87 l87Var, View view, ViewGroup viewGroup) {
        d97 d97Var;
        View actionView = l87Var.getActionView();
        int i = 0;
        if (actionView == null || l87Var.e()) {
            if (view instanceof d97) {
                d97Var = (d97) view;
            } else {
                d97Var = (d97) this.d.inflate(this.h, viewGroup, false);
            }
            d97Var.a(l87Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) d97Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.n);
            c9 c9Var = this.M;
            if (c9Var == null) {
                c9Var = new c9(this);
                this.M = c9Var;
            }
            actionMenuItemView.setPopupCallback(c9Var);
            actionView = (View) d97Var;
        }
        if (l87Var.C) {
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
    public final boolean b(unb unbVar) {
        boolean z;
        if (unbVar.hasVisibleItems()) {
            unb unbVar2 = unbVar;
            while (true) {
                h87 h87Var = unbVar2.z;
                if (h87Var == this.c) {
                    break;
                }
                unbVar2 = (unb) h87Var;
            }
            l87 l87Var = unbVar2.A;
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
                    if ((childAt instanceof d97) && ((d97) childAt).getItemData() == l87Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = unbVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        MenuItem item = unbVar.getItem(i2);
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
                b9 b9Var = new b9(this, this.b, unbVar, view);
                this.K = b9Var;
                b9Var.g = z;
                r87 r87Var = b9Var.i;
                if (r87Var != null) {
                    r87Var.o(z);
                }
                b9 b9Var2 = this.K;
                if (!b9Var2.b()) {
                    if (b9Var2.e != null) {
                        b9Var2.d(0, 0, false, false);
                    } else {
                        irb.b("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                }
                a97 a97Var = this.e;
                if (a97Var != null) {
                    a97Var.I(unbVar);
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
        h87 h87Var = this.c;
        View view = null;
        if (h87Var != null) {
            arrayList = h87Var.l();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i3 = this.G;
        int i4 = this.F;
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
            l87 l87Var = (l87) arrayList.get(i5);
            int i8 = l87Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z7 = true;
            }
            if (this.H && l87Var.C) {
                i3 = 0;
            }
            i5++;
        }
        if (this.x && (z7 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = this.I;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            l87 l87Var2 = (l87) arrayList.get(i10);
            int i12 = l87Var2.y;
            if ((i12 & 2) == i2) {
                z2 = z;
            } else {
                z2 = false;
            }
            int i13 = l87Var2.b;
            if (z2) {
                View a = a(l87Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                l87Var2.f(z);
                z3 = z;
            } else if ((i12 & 1) == z) {
                boolean z8 = sparseBooleanArray.get(i13);
                if ((i9 > 0 || z8) && i4 > 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                if (z4) {
                    View a2 = a(l87Var2, view, viewGroup);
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
                        l87 l87Var3 = (l87) arrayList.get(i14);
                        if (l87Var3.b == i13) {
                            z5 = z;
                            if ((l87Var3.x & 32) == 32) {
                                i9++;
                            }
                            l87Var3.f(false);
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
                l87Var2.f(z4);
            } else {
                z3 = z;
                l87Var2.f(false);
            }
            i10++;
            z = z3;
            view = null;
            i2 = 2;
        }
        return z;
    }

    public final boolean d() {
        e97 e97Var;
        tw4 tw4Var = this.L;
        if (tw4Var != null && (e97Var = this.n) != null) {
            ((View) e97Var).removeCallbacks(tw4Var);
            this.L = null;
            return true;
        }
        b9 b9Var = this.J;
        if (b9Var != null) {
            if (b9Var.b()) {
                b9Var.i.dismiss();
            }
            return true;
        }
        return false;
    }

    @Override
    public final void e(h87 h87Var, boolean z) {
        d();
        b9 b9Var = this.K;
        if (b9Var != null && b9Var.b()) {
            b9Var.i.dismiss();
        }
        a97 a97Var = this.e;
        if (a97Var != null) {
            a97Var.e(h87Var, z);
        }
    }

    public final boolean f() {
        b9 b9Var = this.J;
        if (b9Var != null && b9Var.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean g(l87 l87Var) {
        return false;
    }

    @Override
    public final void h(a97 a97Var) {
        throw null;
    }

    @Override
    public final boolean i(l87 l87Var) {
        return false;
    }

    @Override
    public final void j() {
        int i;
        l87 l87Var;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            h87 h87Var = this.c;
            if (h87Var != null) {
                h87Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    l87 l87Var2 = (l87) l.get(i2);
                    if ((l87Var2.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof d97) {
                            l87Var = ((d97) childAt).getItemData();
                        } else {
                            l87Var = null;
                        }
                        View a = a(l87Var2, childAt, viewGroup);
                        if (l87Var2 != l87Var) {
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
        h87 h87Var2 = this.c;
        if (h87Var2 != null) {
            h87Var2.i();
            ArrayList arrayList2 = h87Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                m87 m87Var = ((l87) arrayList2.get(i3)).A;
            }
        }
        h87 h87Var3 = this.c;
        if (h87Var3 != null) {
            h87Var3.i();
            arrayList = h87Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((l87) arrayList.get(0)).C;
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
            e97 e97Var = this.n;
            if (parent == e97Var) {
                ((ViewGroup) e97Var).removeView(this.r);
            }
        }
        ((ActionMenuView) this.n).setOverflowReserved(this.x);
    }

    @Override
    public final void k(Context context, h87 h87Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = h87Var;
        Resources resources = context.getResources();
        if (!this.y) {
            this.x = true;
        }
        int i = 2;
        this.E = context.getResources().getDisplayMetrics().widthPixels / 2;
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
        this.G = i;
        int i4 = this.E;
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
        this.F = i4;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean l() {
        h87 h87Var;
        if (this.x && !f() && (h87Var = this.c) != null && this.n != null && this.L == null) {
            h87Var.i();
            if (!h87Var.j.isEmpty()) {
                tw4 tw4Var = new tw4(this, new b9(this, this.b, this.c, this.r), false, (byte) 1);
                this.L = tw4Var;
                ((View) this.n).post(tw4Var);
                return true;
            }
        }
        return false;
    }
}
