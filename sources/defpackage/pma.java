package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class pma extends hc9 {
    public final byte a;
    public final Object b;

    public pma(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        int top;
        bb9 bb9Var;
        o2g o2gVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 11:
                if (i == 0) {
                    ((kxe) obj).w0 = false;
                    return;
                }
                return;
            case 12:
                if (i == 1) {
                    pm.x1(((xz7) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 13:
                if (i == 1) {
                    pm.x1(((a4f) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 14:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                return;
            case 15:
                paf pafVar = (paf) obj;
                u98 u98Var = pafVar.F1;
                if (i == 0) {
                    pafVar.E1 = false;
                } else if (i != 2) {
                    return;
                }
                if (pafVar.C0(false) > 0.0f && pafVar.C0(false) < pm.M(96.0f) && u98Var.canScrollVertically(1) && pafVar.F0()) {
                    if (u98Var.getChildCount() <= 0) {
                        top = 0;
                    } else {
                        top = u98Var.getChildAt(u98Var.getChildCount() - 1).getTop() - u98Var.getPaddingTop();
                    }
                    if (top > 0) {
                        pafVar.E1 = true;
                        u98Var.C0(0, top, null);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                hc9 hc9Var = ((edf) obj).H;
                if (hc9Var != null) {
                    hc9Var.a(recyclerView, i);
                    return;
                }
                return;
            case 18:
                if (i == 1) {
                    pm.x1(((qif) obj).T1.getEditText());
                    return;
                }
                return;
            case 19:
                ajf ajfVar = (ajf) obj;
                if (i == 1) {
                    ajfVar.V1 = false;
                    return;
                } else if (i == 0) {
                    if (ajfVar.V1) {
                        ajfVar.V1 = false;
                        return;
                    }
                    rb9 rb9Var = ajfVar.m1;
                    rc9 N = rb9Var.N(0);
                    rc9 N2 = rb9Var.N(1);
                    if (N != null && N2 != null && !ajfVar.L) {
                        int top2 = N.a.getTop() - rb9Var.getPaddingTop();
                        int top3 = (N2.a.getTop() + ((int) rb9Var.getY())) - pm.m;
                        if (top2 < 0 && top3 > 0) {
                            if (top3 <= (-top2)) {
                                top2 = top3;
                            }
                            if (rb9Var.canScrollVertically(top2)) {
                                ajfVar.V1 = true;
                                rb9Var.C0(0, top2, t43.h);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                fjf fjfVar = (fjf) obj;
                u98 u98Var2 = fjfVar.m1;
                if (i == 0 && fjfVar.z1) {
                    if (pm.M(13.0f) + fjfVar.w1 + fjfVar.u0 < (pm.m << 1) && u98Var2.canScrollVertically(1) && (bb9Var = (bb9) u98Var2.N(0)) != null) {
                        View view = bb9Var.a;
                        if (view.getTop() > 0) {
                            u98Var2.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                if (i == 1) {
                    pm.x1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 23:
                if (i == 1 && (o2gVar = ((wzf) obj).r0) != null) {
                    o2gVar.a();
                    return;
                }
                return;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    pm.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                wallpapersListActivity.j0 = z;
                return;
        }
    }

    @Override
    public final void b(androidx.recyclerview.widget.RecyclerView r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pma.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
