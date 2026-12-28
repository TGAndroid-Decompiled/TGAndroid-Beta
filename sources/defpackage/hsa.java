package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class hsa extends ag9 {
    public final byte a;
    public final Object b;

    public hsa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ue9 ue9Var;
        xqf xqfVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 10:
                if (i == 0) {
                    ((ple) obj).w0 = false;
                    return;
                }
                return;
            case 11:
                if (i == 1) {
                    nm.x1(((boe) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 12:
                if (i == 1) {
                    nm.x1(((dse) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 13:
            case 16:
            case 21:
            case 23:
            case 24:
            default:
                return;
            case 14:
                yye yyeVar = (yye) obj;
                sc8 sc8Var = yyeVar.F1;
                if (i == 0) {
                    yyeVar.E1 = false;
                } else if (i != 2) {
                    return;
                }
                if (yyeVar.C0(false) > 0.0f && yyeVar.C0(false) < nm.M(96.0f) && sc8Var.canScrollVertically(1) && yyeVar.F0()) {
                    yyeVar.E1 = true;
                    sc8Var.C0(0, (int) yyeVar.C0(false), null);
                    return;
                }
                return;
            case 15:
                ag9 ag9Var = ((g1f) obj).H;
                if (ag9Var != null) {
                    ag9Var.a(recyclerView, i);
                    return;
                }
                return;
            case 17:
                if (i == 1) {
                    nm.x1(((u6f) obj).T1.getEditText());
                    return;
                }
                return;
            case 18:
                e7f e7fVar = (e7f) obj;
                if (i == 1) {
                    e7fVar.V1 = false;
                    return;
                } else if (i == 0) {
                    if (e7fVar.V1) {
                        e7fVar.V1 = false;
                        return;
                    }
                    kf9 kf9Var = e7fVar.m1;
                    kg9 N = kf9Var.N(0);
                    kg9 N2 = kf9Var.N(1);
                    if (N != null && N2 != null && !e7fVar.L) {
                        int top = N.a.getTop() - kf9Var.getPaddingTop();
                        int top2 = (N2.a.getTop() + ((int) kf9Var.getY())) - nm.m;
                        if (top < 0 && top2 > 0) {
                            if (top2 <= (-top)) {
                                top = top2;
                            }
                            if (kf9Var.canScrollVertically(top)) {
                                e7fVar.V1 = true;
                                kf9Var.C0(0, top, h63.h);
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
            case 19:
                k7f k7fVar = (k7f) obj;
                sc8 sc8Var2 = k7fVar.m1;
                if (i == 0 && k7fVar.z1) {
                    if (nm.M(13.0f) + k7fVar.w1 + k7fVar.u0 < (nm.m << 1) && sc8Var2.canScrollVertically(1) && (ue9Var = (ue9) sc8Var2.N(0)) != null) {
                        View view = ue9Var.a;
                        if (view.getTop() > 0) {
                            sc8Var2.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                if (i == 1) {
                    nm.x1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 22:
                if (i == 1 && (xqfVar = ((cof) obj).r0) != null) {
                    xqfVar.a();
                    return;
                }
                return;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    nm.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hsa.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
