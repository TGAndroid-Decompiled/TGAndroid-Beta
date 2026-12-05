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
public final class c9 implements i77 {
    public int E;
    public int F;
    public int G;
    public boolean H;
    public z8 J;
    public z8 K;
    public yv4 L;
    public a9 M;
    public final Context a;
    public Context b;
    public o67 c;
    public final LayoutInflater d;
    public h77 e;
    public l77 n;
    public b9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = 2131492867;
    public final int h = 2131492866;
    public final SparseBooleanArray I = new SparseBooleanArray();
    public final qt9 N = new qt9(this, (byte) 3);

    public c9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    public final View a(s67 s67Var, View view, ViewGroup viewGroup) {
        k77 k77Var;
        View actionView = s67Var.getActionView();
        int i = 0;
        if (actionView == null || s67Var.e()) {
            if (view instanceof k77) {
                k77Var = (k77) view;
            } else {
                k77Var = (k77) this.d.inflate(this.h, viewGroup, false);
            }
            k77Var.a(s67Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) k77Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.n);
            a9 a9Var = this.M;
            if (a9Var == null) {
                a9Var = new a9(this);
                this.M = a9Var;
            }
            actionMenuItemView.setPopupCallback(a9Var);
            actionView = (View) k77Var;
        }
        if (s67Var.C) {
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
    public final boolean b(jlb jlbVar) {
        boolean z;
        if (jlbVar.hasVisibleItems()) {
            jlb jlbVar2 = jlbVar;
            while (true) {
                o67 o67Var = jlbVar2.z;
                if (o67Var == this.c) {
                    break;
                }
                jlbVar2 = (jlb) o67Var;
            }
            s67 s67Var = jlbVar2.A;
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
                    if ((childAt instanceof k77) && ((k77) childAt).getItemData() == s67Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = jlbVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        MenuItem item = jlbVar.getItem(i2);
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
                z8 z8Var = new z8(this, this.b, jlbVar, view);
                this.K = z8Var;
                z8Var.g = z;
                y67 y67Var = z8Var.i;
                if (y67Var != null) {
                    y67Var.o(z);
                }
                z8 z8Var2 = this.K;
                if (!z8Var2.b()) {
                    if (z8Var2.e != null) {
                        z8Var2.d(0, 0, false, false);
                    } else {
                        xob.c("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                }
                h77 h77Var = this.e;
                if (h77Var != null) {
                    h77Var.L(jlbVar);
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
        o67 o67Var = this.c;
        View view = null;
        if (o67Var != null) {
            arrayList = o67Var.l();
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
            s67 s67Var = (s67) arrayList.get(i5);
            int i8 = s67Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z7 = true;
            }
            if (this.H && s67Var.C) {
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
            s67 s67Var2 = (s67) arrayList.get(i10);
            int i12 = s67Var2.y;
            if ((i12 & 2) == i2) {
                z2 = z;
            } else {
                z2 = false;
            }
            int i13 = s67Var2.b;
            if (z2) {
                View a = a(s67Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                s67Var2.f(z);
                z3 = z;
            } else if ((i12 & 1) == z) {
                boolean z8 = sparseBooleanArray.get(i13);
                if ((i9 > 0 || z8) && i4 > 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                if (z4) {
                    View a2 = a(s67Var2, view, viewGroup);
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
                        s67 s67Var3 = (s67) arrayList.get(i14);
                        if (s67Var3.b == i13) {
                            z5 = z;
                            if ((s67Var3.x & 32) == 32) {
                                i9++;
                            }
                            s67Var3.f(false);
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
                s67Var2.f(z4);
            } else {
                z3 = z;
                s67Var2.f(false);
            }
            i10++;
            z = z3;
            view = null;
            i2 = 2;
        }
        return z;
    }

    @Override
    public final boolean d(s67 s67Var) {
        return false;
    }

    public final boolean e() {
        l77 l77Var;
        yv4 yv4Var = this.L;
        if (yv4Var != null && (l77Var = this.n) != null) {
            ((View) l77Var).removeCallbacks(yv4Var);
            this.L = null;
            return true;
        }
        z8 z8Var = this.J;
        if (z8Var != null) {
            if (z8Var.b()) {
                z8Var.i.dismiss();
            }
            return true;
        }
        return false;
    }

    @Override
    public final void f(o67 o67Var, boolean z) {
        e();
        z8 z8Var = this.K;
        if (z8Var != null && z8Var.b()) {
            z8Var.i.dismiss();
        }
        h77 h77Var = this.e;
        if (h77Var != null) {
            h77Var.f(o67Var, z);
        }
    }

    public final boolean g() {
        z8 z8Var = this.J;
        if (z8Var != null && z8Var.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final void h(h77 h77Var) {
        throw null;
    }

    @Override
    public final boolean i(s67 s67Var) {
        return false;
    }

    @Override
    public final void j() {
        int i;
        s67 s67Var;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            o67 o67Var = this.c;
            if (o67Var != null) {
                o67Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    s67 s67Var2 = (s67) l.get(i2);
                    if ((s67Var2.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof k77) {
                            s67Var = ((k77) childAt).getItemData();
                        } else {
                            s67Var = null;
                        }
                        View a = a(s67Var2, childAt, viewGroup);
                        if (s67Var2 != s67Var) {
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
        o67 o67Var2 = this.c;
        if (o67Var2 != null) {
            o67Var2.i();
            ArrayList arrayList2 = o67Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                t67 t67Var = ((s67) arrayList2.get(i3)).A;
            }
        }
        o67 o67Var3 = this.c;
        if (o67Var3 != null) {
            o67Var3.i();
            arrayList = o67Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((s67) arrayList.get(0)).C;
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
            l77 l77Var = this.n;
            if (parent == l77Var) {
                ((ViewGroup) l77Var).removeView(this.r);
            }
        }
        ((ActionMenuView) this.n).setOverflowReserved(this.x);
    }

    @Override
    public final void k(Context context, o67 o67Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = o67Var;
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
        this.F = i4;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean l() {
        o67 o67Var;
        if (this.x && !g() && (o67Var = this.c) != null && this.n != null && this.L == null) {
            o67Var.i();
            if (!o67Var.j.isEmpty()) {
                yv4 yv4Var = new yv4(this, new z8(this, this.b, this.c, this.r), false, (byte) 1);
                this.L = yv4Var;
                ((View) this.n).post(yv4Var);
                return true;
            }
        }
        return false;
    }
}
