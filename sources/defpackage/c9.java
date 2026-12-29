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
public final class c9 implements ja7 {
    public int H;
    public int I;
    public int J;
    public boolean K;
    public z8 M;
    public z8 N;
    public ay4 O;
    public a9 P;
    public final Context a;
    public Context b;
    public p97 c;
    public final LayoutInflater d;
    public ia7 e;
    public ma7 n;
    public b9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = 2131492867;
    public final int h = 2131492866;
    public final SparseBooleanArray L = new SparseBooleanArray();
    public final sw9 Q = new sw9(this, (byte) 3);

    public c9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    public final View a(t97 t97Var, View view, ViewGroup viewGroup) {
        la7 la7Var;
        View actionView = t97Var.getActionView();
        int i = 0;
        if (actionView == null || t97Var.e()) {
            if (view instanceof la7) {
                la7Var = (la7) view;
            } else {
                la7Var = (la7) this.d.inflate(this.h, viewGroup, false);
            }
            la7Var.a(t97Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) la7Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.n);
            a9 a9Var = this.P;
            if (a9Var == null) {
                a9Var = new a9(this);
                this.P = a9Var;
            }
            actionMenuItemView.setPopupCallback(a9Var);
            actionView = (View) la7Var;
        }
        if (t97Var.C) {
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
    public final boolean b(nob nobVar) {
        boolean z;
        if (nobVar.hasVisibleItems()) {
            nob nobVar2 = nobVar;
            while (true) {
                p97 p97Var = nobVar2.z;
                if (p97Var == this.c) {
                    break;
                }
                nobVar2 = (nob) p97Var;
            }
            t97 t97Var = nobVar2.A;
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
                    if ((childAt instanceof la7) && ((la7) childAt).getItemData() == t97Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = nobVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        MenuItem item = nobVar.getItem(i2);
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
                z8 z8Var = new z8(this, this.b, nobVar, view);
                this.N = z8Var;
                z8Var.g = z;
                z97 z97Var = z8Var.i;
                if (z97Var != null) {
                    z97Var.o(z);
                }
                z8 z8Var2 = this.N;
                if (!z8Var2.b()) {
                    if (z8Var2.e != null) {
                        z8Var2.d(0, 0, false, false);
                    } else {
                        rfe.b("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                }
                ia7 ia7Var = this.e;
                if (ia7Var != null) {
                    ia7Var.z0(nobVar);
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
        p97 p97Var = this.c;
        View view = null;
        if (p97Var != null) {
            arrayList = p97Var.l();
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
            t97 t97Var = (t97) arrayList.get(i5);
            int i8 = t97Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z7 = true;
            }
            if (this.K && t97Var.C) {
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
            t97 t97Var2 = (t97) arrayList.get(i10);
            int i12 = t97Var2.y;
            if ((i12 & 2) == i2) {
                z2 = z;
            } else {
                z2 = false;
            }
            int i13 = t97Var2.b;
            if (z2) {
                View a = a(t97Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                t97Var2.f(z);
                z3 = z;
            } else if ((i12 & 1) == z) {
                boolean z8 = sparseBooleanArray.get(i13);
                if ((i9 > 0 || z8) && i4 > 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                if (z4) {
                    View a2 = a(t97Var2, view, viewGroup);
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
                        t97 t97Var3 = (t97) arrayList.get(i14);
                        if (t97Var3.b == i13) {
                            z5 = z;
                            if ((t97Var3.x & 32) == 32) {
                                i9++;
                            }
                            t97Var3.f(false);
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
                t97Var2.f(z4);
            } else {
                z3 = z;
                t97Var2.f(false);
            }
            i10++;
            z = z3;
            view = null;
            i2 = 2;
        }
        return z;
    }

    @Override
    public final boolean d(t97 t97Var) {
        return false;
    }

    @Override
    public final void e(p97 p97Var, boolean z) {
        f();
        z8 z8Var = this.N;
        if (z8Var != null && z8Var.b()) {
            z8Var.i.dismiss();
        }
        ia7 ia7Var = this.e;
        if (ia7Var != null) {
            ia7Var.e(p97Var, z);
        }
    }

    public final boolean f() {
        ma7 ma7Var;
        ay4 ay4Var = this.O;
        if (ay4Var != null && (ma7Var = this.n) != null) {
            ((View) ma7Var).removeCallbacks(ay4Var);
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
    public final void h(ia7 ia7Var) {
        throw null;
    }

    @Override
    public final boolean i(t97 t97Var) {
        return false;
    }

    @Override
    public final void j() {
        int i;
        t97 t97Var;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            p97 p97Var = this.c;
            if (p97Var != null) {
                p97Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    t97 t97Var2 = (t97) l.get(i2);
                    if ((t97Var2.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof la7) {
                            t97Var = ((la7) childAt).getItemData();
                        } else {
                            t97Var = null;
                        }
                        View a = a(t97Var2, childAt, viewGroup);
                        if (t97Var2 != t97Var) {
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
        p97 p97Var2 = this.c;
        if (p97Var2 != null) {
            p97Var2.i();
            ArrayList arrayList2 = p97Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                u97 u97Var = ((t97) arrayList2.get(i3)).A;
            }
        }
        p97 p97Var3 = this.c;
        if (p97Var3 != null) {
            p97Var3.i();
            arrayList = p97Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((t97) arrayList.get(0)).C;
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
            ma7 ma7Var = this.n;
            if (parent == ma7Var) {
                ((ViewGroup) ma7Var).removeView(this.r);
            }
        }
        ((ActionMenuView) this.n).setOverflowReserved(this.x);
    }

    @Override
    public final void k(Context context, p97 p97Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = p97Var;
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
        p97 p97Var;
        if (this.x && !g() && (p97Var = this.c) != null && this.n != null && this.O == null) {
            p97Var.i();
            if (!p97Var.j.isEmpty()) {
                ay4 ay4Var = new ay4((Object) this, (Object) new z8(this, this.b, this.c, this.r), false, (byte) 1);
                this.O = ay4Var;
                ((View) this.n).post(ay4Var);
                return true;
            }
        }
        return false;
    }
}
