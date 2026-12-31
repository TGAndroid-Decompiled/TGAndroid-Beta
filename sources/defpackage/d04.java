package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
public final class d04 extends qb9 {
    public final l04 c;

    public d04(l04 l04Var) {
        this.c = l04Var;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        l04 l04Var = this.c;
        c04 c04Var = l04Var.n1;
        if (l04Var.B1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = c04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (c04Var.c.length > 1) {
                size = Math.min(l04Var.w1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    @Override
    public final int b() {
        ?? r1;
        int i;
        int min;
        ArrayList arrayList;
        l04 l04Var = this.c;
        c04 c04Var = l04Var.n1;
        if (!zhf.h(l04Var.a).p() && (arrayList = c04Var.b) != null && arrayList.size() == 1 && z77.i4((dpd) c04Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        l04Var.B1 = r1;
        int i2 = r1 + 1;
        if (c04Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = c04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(c04Var.f.w1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, c04Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        l04 l04Var = this.c;
        c04 c04Var = l04Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (l04Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = c04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (c04Var.c.length > 1) {
                size = Math.min(l04Var.w1.J << 1, size);
            }
            int i5 = size + 1 + i4;
            if (i3 == i5) {
                return 4;
            }
            i4 = i5 + 1;
            i2++;
        }
    }

    @Override
    public final void t(defpackage.rc9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d04.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        l04 l04Var = this.c;
        if (i == 0) {
            view = l04Var.m1;
        } else {
            boolean z = true;
            if (i == 1) {
                view2 = new View(l04Var.getContext());
            } else if (i == 2) {
                Context context = l04Var.getContext();
                if (l04Var.n1.c.length > 1) {
                    z = false;
                }
                view = new h04(l04Var, context, z);
            } else if (i == 3) {
                view2 = new TextView(l04Var.getContext());
            } else if (i == 4) {
                view2 = new View(l04Var.getContext());
                int i2 = ave.wf;
                Pattern pattern = l04.O1;
                bwe.h(i2, l04Var.K0, view2);
                dc9 dc9Var = new dc9(-1, pm.i1());
                ((ViewGroup.MarginLayoutParams) dc9Var).topMargin = pm.M(14.0f);
                view2.setLayoutParams(dc9Var);
            } else {
                view = null;
            }
            view = view2;
        }
        return new rc9(view);
    }
}
