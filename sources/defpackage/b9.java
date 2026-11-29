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
public final class b9 implements x47 {
    public int E;
    public int F;
    public int G;
    public boolean H;
    public y8 J;
    public y8 K;
    public zt4 L;
    public z8 M;
    public final Context a;
    public Context b;
    public d47 c;
    public final LayoutInflater d;
    public w47 e;
    public a57 n;
    public a9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = 2131492867;
    public final int h = 2131492866;
    public final SparseBooleanArray I = new SparseBooleanArray();
    public final tp9 N = new tp9(this, (byte) 4);

    public b9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    public final View a(h47 h47Var, View view, ViewGroup viewGroup) {
        z47 z47Var;
        View actionView = h47Var.getActionView();
        int i = 0;
        if (actionView == null || h47Var.e()) {
            if (view instanceof z47) {
                z47Var = (z47) view;
            } else {
                z47Var = (z47) this.d.inflate(this.h, viewGroup, false);
            }
            z47Var.a(h47Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) z47Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.n);
            z8 z8Var = this.M;
            if (z8Var == null) {
                z8Var = new z8(this);
                this.M = z8Var;
            }
            actionMenuItemView.setPopupCallback(z8Var);
            actionView = (View) z47Var;
        }
        if (h47Var.C) {
            i = 8;
        }
        actionView.setVisibility(i);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof d9)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override
    public final boolean b(ahb ahbVar) {
        boolean z;
        if (ahbVar.hasVisibleItems()) {
            ahb ahbVar2 = ahbVar;
            while (true) {
                d47 d47Var = ahbVar2.z;
                if (d47Var == this.c) {
                    break;
                }
                ahbVar2 = (ahb) d47Var;
            }
            h47 h47Var = ahbVar2.A;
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
                    if ((childAt instanceof z47) && ((z47) childAt).getItemData() == h47Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = ahbVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        MenuItem item = ahbVar.getItem(i2);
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
                y8 y8Var = new y8(this, this.b, ahbVar, view);
                this.K = y8Var;
                y8Var.g = z;
                n47 n47Var = y8Var.i;
                if (n47Var != null) {
                    n47Var.o(z);
                }
                y8 y8Var2 = this.K;
                if (!y8Var2.b()) {
                    if (y8Var2.e != null) {
                        y8Var2.d(0, 0, false, false);
                    } else {
                        okb.g("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                }
                w47 w47Var = this.e;
                if (w47Var != null) {
                    w47Var.x0(ahbVar);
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
        d47 d47Var = this.c;
        View view = null;
        if (d47Var != null) {
            arrayList = d47Var.l();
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
            h47 h47Var = (h47) arrayList.get(i5);
            int i8 = h47Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z7 = true;
            }
            if (this.H && h47Var.C) {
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
            h47 h47Var2 = (h47) arrayList.get(i10);
            int i12 = h47Var2.y;
            if ((i12 & 2) == i2) {
                z2 = z;
            } else {
                z2 = false;
            }
            int i13 = h47Var2.b;
            if (z2) {
                View a = a(h47Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                h47Var2.f(z);
                z3 = z;
            } else if ((i12 & 1) == z) {
                boolean z8 = sparseBooleanArray.get(i13);
                if ((i9 > 0 || z8) && i4 > 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                if (z4) {
                    View a2 = a(h47Var2, view, viewGroup);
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
                        h47 h47Var3 = (h47) arrayList.get(i14);
                        if (h47Var3.b == i13) {
                            z5 = z;
                            if ((h47Var3.x & 32) == 32) {
                                i9++;
                            }
                            h47Var3.f(false);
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
                h47Var2.f(z4);
            } else {
                z3 = z;
                h47Var2.f(false);
            }
            i10++;
            z = z3;
            view = null;
            i2 = 2;
        }
        return z;
    }

    public final boolean d() {
        a57 a57Var;
        zt4 zt4Var = this.L;
        if (zt4Var != null && (a57Var = this.n) != null) {
            ((View) a57Var).removeCallbacks(zt4Var);
            this.L = null;
            return true;
        }
        y8 y8Var = this.J;
        if (y8Var != null) {
            if (y8Var.b()) {
                y8Var.i.dismiss();
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(h47 h47Var) {
        return false;
    }

    @Override
    public final void f(d47 d47Var, boolean z) {
        d();
        y8 y8Var = this.K;
        if (y8Var != null && y8Var.b()) {
            y8Var.i.dismiss();
        }
        w47 w47Var = this.e;
        if (w47Var != null) {
            w47Var.f(d47Var, z);
        }
    }

    public final boolean g() {
        y8 y8Var = this.J;
        if (y8Var != null && y8Var.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final void h(w47 w47Var) {
        throw null;
    }

    @Override
    public final boolean i(h47 h47Var) {
        return false;
    }

    @Override
    public final void j() {
        int i;
        h47 h47Var;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            d47 d47Var = this.c;
            if (d47Var != null) {
                d47Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    h47 h47Var2 = (h47) l.get(i2);
                    if ((h47Var2.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof z47) {
                            h47Var = ((z47) childAt).getItemData();
                        } else {
                            h47Var = null;
                        }
                        View a = a(h47Var2, childAt, viewGroup);
                        if (h47Var2 != h47Var) {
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
        d47 d47Var2 = this.c;
        if (d47Var2 != null) {
            d47Var2.i();
            ArrayList arrayList2 = d47Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                i47 i47Var = ((h47) arrayList2.get(i3)).A;
            }
        }
        d47 d47Var3 = this.c;
        if (d47Var3 != null) {
            d47Var3.i();
            arrayList = d47Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((h47) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        a9 a9Var = this.r;
        if (z) {
            if (a9Var == null) {
                a9Var = new a9(this, this.a);
                this.r = a9Var;
            }
            ViewGroup viewGroup3 = (ViewGroup) a9Var.getParent();
            if (viewGroup3 != this.n) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.r);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.n;
                a9 a9Var2 = this.r;
                actionMenuView.getClass();
                d9 i4 = ActionMenuView.i();
                i4.a = true;
                actionMenuView.addView(a9Var2, i4);
            }
        } else if (a9Var != null) {
            ViewParent parent = a9Var.getParent();
            a57 a57Var = this.n;
            if (parent == a57Var) {
                ((ViewGroup) a57Var).removeView(this.r);
            }
        }
        ((ActionMenuView) this.n).setOverflowReserved(this.x);
    }

    @Override
    public final void k(Context context, d47 d47Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = d47Var;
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
                a9 a9Var = new a9(this, this.a);
                this.r = a9Var;
                if (this.w) {
                    a9Var.setImageDrawable(this.s);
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
        d47 d47Var;
        if (this.x && !g() && (d47Var = this.c) != null && this.n != null && this.L == null) {
            d47Var.i();
            if (!d47Var.j.isEmpty()) {
                zt4 zt4Var = new zt4(this, new y8(this, this.b, this.c, this.r), false, (byte) 1);
                this.L = zt4Var;
                ((View) this.n).post(zt4Var);
                return true;
            }
        }
        return false;
    }
}
