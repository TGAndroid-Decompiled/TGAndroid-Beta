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
public final class c9 implements d97 {
    public int H;
    public int I;
    public int J;
    public boolean K;
    public z8 M;
    public z8 N;
    public zx4 O;
    public a9 P;
    public final Context a;
    public Context b;
    public j87 c;
    public final LayoutInflater d;
    public c97 e;
    public g97 n;
    public b9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = 2131492867;
    public final int h = 2131492866;
    public final SparseBooleanArray L = new SparseBooleanArray();
    public final yu9 Q = new yu9(this, (byte) 3);

    public c9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    public final View a(n87 n87Var, View view, ViewGroup viewGroup) {
        f97 f97Var;
        View actionView = n87Var.getActionView();
        int i = 0;
        if (actionView == null || n87Var.e()) {
            if (view instanceof f97) {
                f97Var = (f97) view;
            } else {
                f97Var = (f97) this.d.inflate(this.h, viewGroup, false);
            }
            f97Var.a(n87Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) f97Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.n);
            a9 a9Var = this.P;
            if (a9Var == null) {
                a9Var = new a9(this);
                this.P = a9Var;
            }
            actionMenuItemView.setPopupCallback(a9Var);
            actionView = (View) f97Var;
        }
        if (n87Var.C) {
            i = 8;
        }
        actionView.setVisibility(i);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof e9)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override
    public final boolean b(fmb fmbVar) {
        boolean z;
        if (fmbVar.hasVisibleItems()) {
            fmb fmbVar2 = fmbVar;
            while (true) {
                j87 j87Var = fmbVar2.z;
                if (j87Var == this.c) {
                    break;
                }
                fmbVar2 = (fmb) j87Var;
            }
            n87 n87Var = fmbVar2.A;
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
                    if ((childAt instanceof f97) && ((f97) childAt).getItemData() == n87Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = fmbVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        MenuItem item = fmbVar.getItem(i2);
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
                z8 z8Var = new z8(this, this.b, fmbVar, view);
                this.N = z8Var;
                z8Var.g = z;
                t87 t87Var = z8Var.i;
                if (t87Var != null) {
                    t87Var.o(z);
                }
                z8 z8Var2 = this.N;
                if (!z8Var2.b()) {
                    if (z8Var2.e != null) {
                        z8Var2.d(0, 0, false, false);
                    } else {
                        vce.b("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                }
                c97 c97Var = this.e;
                if (c97Var != null) {
                    c97Var.A0(fmbVar);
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
        j87 j87Var = this.c;
        View view = null;
        if (j87Var != null) {
            arrayList = j87Var.l();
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
            n87 n87Var = (n87) arrayList.get(i5);
            int i8 = n87Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z7 = true;
            }
            if (this.K && n87Var.C) {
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
            n87 n87Var2 = (n87) arrayList.get(i10);
            int i12 = n87Var2.y;
            if ((i12 & 2) == i2) {
                z2 = z;
            } else {
                z2 = false;
            }
            int i13 = n87Var2.b;
            if (z2) {
                View a = a(n87Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                n87Var2.f(z);
                z3 = z;
            } else if ((i12 & 1) == z) {
                boolean z8 = sparseBooleanArray.get(i13);
                if ((i9 > 0 || z8) && i4 > 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                if (z4) {
                    View a2 = a(n87Var2, view, viewGroup);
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
                        n87 n87Var3 = (n87) arrayList.get(i14);
                        if (n87Var3.b == i13) {
                            z5 = z;
                            if ((n87Var3.x & 32) == 32) {
                                i9++;
                            }
                            n87Var3.f(false);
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
                n87Var2.f(z4);
            } else {
                z3 = z;
                n87Var2.f(false);
            }
            i10++;
            z = z3;
            view = null;
            i2 = 2;
        }
        return z;
    }

    @Override
    public final boolean d(n87 n87Var) {
        return false;
    }

    @Override
    public final void e(j87 j87Var, boolean z) {
        f();
        z8 z8Var = this.N;
        if (z8Var != null && z8Var.b()) {
            z8Var.i.dismiss();
        }
        c97 c97Var = this.e;
        if (c97Var != null) {
            c97Var.e(j87Var, z);
        }
    }

    public final boolean f() {
        g97 g97Var;
        zx4 zx4Var = this.O;
        if (zx4Var != null && (g97Var = this.n) != null) {
            ((View) g97Var).removeCallbacks(zx4Var);
            this.O = null;
            return true;
        }
        z8 z8Var = this.M;
        if (z8Var != null) {
            if (z8Var.b()) {
                z8Var.i.dismiss();
            }
            return true;
        }
        return false;
    }

    public final boolean g() {
        z8 z8Var = this.M;
        if (z8Var != null && z8Var.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final void h(c97 c97Var) {
        throw null;
    }

    @Override
    public final boolean i(n87 n87Var) {
        return false;
    }

    @Override
    public final void j() {
        int i;
        n87 n87Var;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            j87 j87Var = this.c;
            if (j87Var != null) {
                j87Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    n87 n87Var2 = (n87) l.get(i2);
                    if ((n87Var2.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof f97) {
                            n87Var = ((f97) childAt).getItemData();
                        } else {
                            n87Var = null;
                        }
                        View a = a(n87Var2, childAt, viewGroup);
                        if (n87Var2 != n87Var) {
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
        j87 j87Var2 = this.c;
        if (j87Var2 != null) {
            j87Var2.i();
            ArrayList arrayList2 = j87Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                o87 o87Var = ((n87) arrayList2.get(i3)).A;
            }
        }
        j87 j87Var3 = this.c;
        if (j87Var3 != null) {
            j87Var3.i();
            arrayList = j87Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((n87) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        b9 b9Var = this.r;
        if (z) {
            if (b9Var == null) {
                b9Var = new b9(this, this.a);
                this.r = b9Var;
            }
            ViewGroup viewGroup3 = (ViewGroup) b9Var.getParent();
            if (viewGroup3 != this.n) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.r);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.n;
                b9 b9Var2 = this.r;
                actionMenuView.getClass();
                e9 i4 = ActionMenuView.i();
                i4.a = true;
                actionMenuView.addView(b9Var2, i4);
            }
        } else if (b9Var != null) {
            ViewParent parent = b9Var.getParent();
            g97 g97Var = this.n;
            if (parent == g97Var) {
                ((ViewGroup) g97Var).removeView(this.r);
            }
        }
        ((ActionMenuView) this.n).setOverflowReserved(this.x);
    }

    @Override
    public final void k(Context context, j87 j87Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = j87Var;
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
                b9 b9Var = new b9(this, this.a);
                this.r = b9Var;
                if (this.w) {
                    b9Var.setImageDrawable(this.s);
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
        j87 j87Var;
        if (this.x && !g() && (j87Var = this.c) != null && this.n != null && this.O == null) {
            j87Var.i();
            if (!j87Var.j.isEmpty()) {
                zx4 zx4Var = new zx4((Object) this, (Object) new z8(this, this.b, this.c, this.r), false, (byte) 1);
                this.O = zx4Var;
                ((View) this.n).post(zx4Var);
                return true;
            }
        }
        return false;
    }
}
