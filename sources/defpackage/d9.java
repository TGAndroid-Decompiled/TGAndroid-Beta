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
public final class d9 implements g87 {
    public int E;
    public int F;
    public int G;
    public boolean H;
    public a9 J;
    public a9 K;
    public gw4 L;
    public b9 M;
    public final Context a;
    public Context b;
    public m77 c;
    public final LayoutInflater d;
    public f87 e;
    public j87 n;
    public c9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = 2131492867;
    public final int h = 2131492866;
    public final SparseBooleanArray I = new SparseBooleanArray();
    public final ou9 N = new ou9(this, (byte) 4);

    public d9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    public final View a(q77 q77Var, View view, ViewGroup viewGroup) {
        i87 i87Var;
        View actionView = q77Var.getActionView();
        int i = 0;
        if (actionView == null || q77Var.e()) {
            if (view instanceof i87) {
                i87Var = (i87) view;
            } else {
                i87Var = (i87) this.d.inflate(this.h, viewGroup, false);
            }
            i87Var.a(q77Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) i87Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.n);
            b9 b9Var = this.M;
            if (b9Var == null) {
                b9Var = new b9(this);
                this.M = b9Var;
            }
            actionMenuItemView.setPopupCallback(b9Var);
            actionView = (View) i87Var;
        }
        if (q77Var.C) {
            i = 8;
        }
        actionView.setVisibility(i);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof f9)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override
    public final boolean b(imb imbVar) {
        boolean z;
        if (imbVar.hasVisibleItems()) {
            imb imbVar2 = imbVar;
            while (true) {
                m77 m77Var = imbVar2.z;
                if (m77Var == this.c) {
                    break;
                }
                imbVar2 = (imb) m77Var;
            }
            q77 q77Var = imbVar2.A;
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
                    if ((childAt instanceof i87) && ((i87) childAt).getItemData() == q77Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = imbVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        MenuItem item = imbVar.getItem(i2);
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
                a9 a9Var = new a9(this, this.b, imbVar, view);
                this.K = a9Var;
                a9Var.g = z;
                w77 w77Var = a9Var.i;
                if (w77Var != null) {
                    w77Var.o(z);
                }
                a9 a9Var2 = this.K;
                if (!a9Var2.b()) {
                    if (a9Var2.e != null) {
                        a9Var2.d(0, 0, false, false);
                    } else {
                        xpb.d("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                }
                f87 f87Var = this.e;
                if (f87Var != null) {
                    f87Var.K(imbVar);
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
        m77 m77Var = this.c;
        View view = null;
        if (m77Var != null) {
            arrayList = m77Var.l();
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
            q77 q77Var = (q77) arrayList.get(i5);
            int i8 = q77Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z7 = true;
            }
            if (this.H && q77Var.C) {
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
            q77 q77Var2 = (q77) arrayList.get(i10);
            int i12 = q77Var2.y;
            if ((i12 & 2) == i2) {
                z2 = z;
            } else {
                z2 = false;
            }
            int i13 = q77Var2.b;
            if (z2) {
                View a = a(q77Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                q77Var2.f(z);
                z3 = z;
            } else if ((i12 & 1) == z) {
                boolean z8 = sparseBooleanArray.get(i13);
                if ((i9 > 0 || z8) && i4 > 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                if (z4) {
                    View a2 = a(q77Var2, view, viewGroup);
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
                        q77 q77Var3 = (q77) arrayList.get(i14);
                        if (q77Var3.b == i13) {
                            z5 = z;
                            if ((q77Var3.x & 32) == 32) {
                                i9++;
                            }
                            q77Var3.f(false);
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
                q77Var2.f(z4);
            } else {
                z3 = z;
                q77Var2.f(false);
            }
            i10++;
            z = z3;
            view = null;
            i2 = 2;
        }
        return z;
    }

    public final boolean d() {
        j87 j87Var;
        gw4 gw4Var = this.L;
        if (gw4Var != null && (j87Var = this.n) != null) {
            ((View) j87Var).removeCallbacks(gw4Var);
            this.L = null;
            return true;
        }
        a9 a9Var = this.J;
        if (a9Var != null) {
            if (a9Var.b()) {
                a9Var.i.dismiss();
            }
            return true;
        }
        return false;
    }

    @Override
    public final void e(m77 m77Var, boolean z) {
        d();
        a9 a9Var = this.K;
        if (a9Var != null && a9Var.b()) {
            a9Var.i.dismiss();
        }
        f87 f87Var = this.e;
        if (f87Var != null) {
            f87Var.e(m77Var, z);
        }
    }

    public final boolean f() {
        a9 a9Var = this.J;
        if (a9Var != null && a9Var.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean g(q77 q77Var) {
        return false;
    }

    @Override
    public final void h(f87 f87Var) {
        throw null;
    }

    @Override
    public final boolean i(q77 q77Var) {
        return false;
    }

    @Override
    public final void j() {
        int i;
        q77 q77Var;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            m77 m77Var = this.c;
            if (m77Var != null) {
                m77Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    q77 q77Var2 = (q77) l.get(i2);
                    if ((q77Var2.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof i87) {
                            q77Var = ((i87) childAt).getItemData();
                        } else {
                            q77Var = null;
                        }
                        View a = a(q77Var2, childAt, viewGroup);
                        if (q77Var2 != q77Var) {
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
        m77 m77Var2 = this.c;
        if (m77Var2 != null) {
            m77Var2.i();
            ArrayList arrayList2 = m77Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                r77 r77Var = ((q77) arrayList2.get(i3)).A;
            }
        }
        m77 m77Var3 = this.c;
        if (m77Var3 != null) {
            m77Var3.i();
            arrayList = m77Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((q77) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        c9 c9Var = this.r;
        if (z) {
            if (c9Var == null) {
                c9Var = new c9(this, this.a);
                this.r = c9Var;
            }
            ViewGroup viewGroup3 = (ViewGroup) c9Var.getParent();
            if (viewGroup3 != this.n) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.r);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.n;
                c9 c9Var2 = this.r;
                actionMenuView.getClass();
                f9 i4 = ActionMenuView.i();
                i4.a = true;
                actionMenuView.addView(c9Var2, i4);
            }
        } else if (c9Var != null) {
            ViewParent parent = c9Var.getParent();
            j87 j87Var = this.n;
            if (parent == j87Var) {
                ((ViewGroup) j87Var).removeView(this.r);
            }
        }
        ((ActionMenuView) this.n).setOverflowReserved(this.x);
    }

    @Override
    public final void k(Context context, m77 m77Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = m77Var;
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
                c9 c9Var = new c9(this, this.a);
                this.r = c9Var;
                if (this.w) {
                    c9Var.setImageDrawable(this.s);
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
        m77 m77Var;
        if (this.x && !f() && (m77Var = this.c) != null && this.n != null && this.L == null) {
            m77Var.i();
            if (!m77Var.j.isEmpty()) {
                gw4 gw4Var = new gw4(this, new a9(this, this.b, this.c, this.r), false, (byte) 1);
                this.L = gw4Var;
                ((View) this.n).post(gw4Var);
                return true;
            }
        }
        return false;
    }
}
