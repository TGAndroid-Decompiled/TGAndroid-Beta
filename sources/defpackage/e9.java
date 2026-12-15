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
public final class e9 implements f97 {
    public int E;
    public int F;
    public int G;
    public boolean H;
    public b9 J;
    public b9 K;
    public ww4 L;
    public c9 M;
    public final Context a;
    public Context b;
    public l87 c;
    public final LayoutInflater d;
    public e97 e;
    public i97 n;
    public d9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = 2131492867;
    public final int h = 2131492866;
    public final SparseBooleanArray I = new SparseBooleanArray();
    public final zv9 N = new zv9(this, (byte) 3);

    public e9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    public final View a(p87 p87Var, View view, ViewGroup viewGroup) {
        h97 h97Var;
        View actionView = p87Var.getActionView();
        int i = 0;
        if (actionView == null || p87Var.e()) {
            if (view instanceof h97) {
                h97Var = (h97) view;
            } else {
                h97Var = (h97) this.d.inflate(this.h, viewGroup, false);
            }
            h97Var.a(p87Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) h97Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.n);
            c9 c9Var = this.M;
            if (c9Var == null) {
                c9Var = new c9(this);
                this.M = c9Var;
            }
            actionMenuItemView.setPopupCallback(c9Var);
            actionView = (View) h97Var;
        }
        if (p87Var.C) {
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
    public final boolean b(eob eobVar) {
        boolean z;
        if (eobVar.hasVisibleItems()) {
            eob eobVar2 = eobVar;
            while (true) {
                l87 l87Var = eobVar2.z;
                if (l87Var == this.c) {
                    break;
                }
                eobVar2 = (eob) l87Var;
            }
            p87 p87Var = eobVar2.A;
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
                    if ((childAt instanceof h97) && ((h97) childAt).getItemData() == p87Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = eobVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        MenuItem item = eobVar.getItem(i2);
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
                b9 b9Var = new b9(this, this.b, eobVar, view);
                this.K = b9Var;
                b9Var.g = z;
                v87 v87Var = b9Var.i;
                if (v87Var != null) {
                    v87Var.o(z);
                }
                b9 b9Var2 = this.K;
                if (!b9Var2.b()) {
                    if (b9Var2.e != null) {
                        b9Var2.d(0, 0, false, false);
                    } else {
                        trb.b("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                }
                e97 e97Var = this.e;
                if (e97Var != null) {
                    e97Var.I(eobVar);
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
        l87 l87Var = this.c;
        View view = null;
        if (l87Var != null) {
            arrayList = l87Var.l();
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
            p87 p87Var = (p87) arrayList.get(i5);
            int i8 = p87Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z7 = true;
            }
            if (this.H && p87Var.C) {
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
            p87 p87Var2 = (p87) arrayList.get(i10);
            int i12 = p87Var2.y;
            if ((i12 & 2) == i2) {
                z2 = z;
            } else {
                z2 = false;
            }
            int i13 = p87Var2.b;
            if (z2) {
                View a = a(p87Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                p87Var2.f(z);
                z3 = z;
            } else if ((i12 & 1) == z) {
                boolean z8 = sparseBooleanArray.get(i13);
                if ((i9 > 0 || z8) && i4 > 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                if (z4) {
                    View a2 = a(p87Var2, view, viewGroup);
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
                        p87 p87Var3 = (p87) arrayList.get(i14);
                        if (p87Var3.b == i13) {
                            z5 = z;
                            if ((p87Var3.x & 32) == 32) {
                                i9++;
                            }
                            p87Var3.f(false);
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
                p87Var2.f(z4);
            } else {
                z3 = z;
                p87Var2.f(false);
            }
            i10++;
            z = z3;
            view = null;
            i2 = 2;
        }
        return z;
    }

    public final boolean d() {
        i97 i97Var;
        ww4 ww4Var = this.L;
        if (ww4Var != null && (i97Var = this.n) != null) {
            ((View) i97Var).removeCallbacks(ww4Var);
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
    public final void e(l87 l87Var, boolean z) {
        d();
        b9 b9Var = this.K;
        if (b9Var != null && b9Var.b()) {
            b9Var.i.dismiss();
        }
        e97 e97Var = this.e;
        if (e97Var != null) {
            e97Var.e(l87Var, z);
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
    public final boolean g(p87 p87Var) {
        return false;
    }

    @Override
    public final void h(e97 e97Var) {
        throw null;
    }

    @Override
    public final boolean i(p87 p87Var) {
        return false;
    }

    @Override
    public final void j() {
        int i;
        p87 p87Var;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            l87 l87Var = this.c;
            if (l87Var != null) {
                l87Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    p87 p87Var2 = (p87) l.get(i2);
                    if ((p87Var2.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof h97) {
                            p87Var = ((h97) childAt).getItemData();
                        } else {
                            p87Var = null;
                        }
                        View a = a(p87Var2, childAt, viewGroup);
                        if (p87Var2 != p87Var) {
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
        l87 l87Var2 = this.c;
        if (l87Var2 != null) {
            l87Var2.i();
            ArrayList arrayList2 = l87Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                q87 q87Var = ((p87) arrayList2.get(i3)).A;
            }
        }
        l87 l87Var3 = this.c;
        if (l87Var3 != null) {
            l87Var3.i();
            arrayList = l87Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((p87) arrayList.get(0)).C;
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
            i97 i97Var = this.n;
            if (parent == i97Var) {
                ((ViewGroup) i97Var).removeView(this.r);
            }
        }
        ((ActionMenuView) this.n).setOverflowReserved(this.x);
    }

    @Override
    public final void k(Context context, l87 l87Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = l87Var;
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
        l87 l87Var;
        if (this.x && !f() && (l87Var = this.c) != null && this.n != null && this.L == null) {
            l87Var.i();
            if (!l87Var.j.isEmpty()) {
                ww4 ww4Var = new ww4(this, new b9(this, this.b, this.c, this.r), false, (byte) 1);
                this.L = ww4Var;
                ((View) this.n).post(ww4Var);
                return true;
            }
        }
        return false;
    }
}
