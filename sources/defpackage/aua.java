package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class aua extends sh9 {
    public final byte a;
    public final Object b;

    public aua(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        int top;
        mg9 mg9Var;
        quf qufVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 10:
                if (i == 0) {
                    ((ooe) obj).w0 = false;
                    return;
                }
                return;
            case 11:
                if (i == 1) {
                    nm.x1(((cre) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 12:
                if (i == 1) {
                    nm.x1(((eve) obj).getParentActivity().getCurrentFocus());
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
                h2f h2fVar = (h2f) obj;
                le8 le8Var = h2fVar.F1;
                if (i == 0) {
                    h2fVar.E1 = false;
                } else if (i != 2) {
                    return;
                }
                if (h2fVar.D0(false) > 0.0f && h2fVar.D0(false) < nm.M(96.0f) && le8Var.canScrollVertically(1) && h2fVar.G0()) {
                    if (le8Var.getChildCount() <= 0) {
                        top = 0;
                    } else {
                        top = le8Var.getChildAt(le8Var.getChildCount() - 1).getTop() - le8Var.getPaddingTop();
                    }
                    if (top > 0) {
                        h2fVar.E1 = true;
                        le8Var.C0(0, top, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                sh9 sh9Var = ((y4f) obj).H;
                if (sh9Var != null) {
                    sh9Var.a(recyclerView, i);
                    return;
                }
                return;
            case 17:
                if (i == 1) {
                    nm.x1(((naf) obj).T1.getEditText());
                    return;
                }
                return;
            case 18:
                xaf xafVar = (xaf) obj;
                if (i == 1) {
                    xafVar.V1 = false;
                    return;
                } else if (i == 0) {
                    if (xafVar.V1) {
                        xafVar.V1 = false;
                        return;
                    }
                    ch9 ch9Var = xafVar.m1;
                    ci9 N = ch9Var.N(0);
                    ci9 N2 = ch9Var.N(1);
                    if (N != null && N2 != null && !xafVar.L) {
                        int top2 = N.a.getTop() - ch9Var.getPaddingTop();
                        int top3 = (N2.a.getTop() + ((int) ch9Var.getY())) - nm.m;
                        if (top2 < 0 && top3 > 0) {
                            if (top3 <= (-top2)) {
                                top2 = top3;
                            }
                            if (ch9Var.canScrollVertically(top2)) {
                                xafVar.V1 = true;
                                ch9Var.C0(0, top2, i63.h);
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
                cbf cbfVar = (cbf) obj;
                le8 le8Var2 = cbfVar.m1;
                if (i == 0 && cbfVar.z1) {
                    if (nm.M(13.0f) + cbfVar.w1 + cbfVar.u0 < (nm.m << 1) && le8Var2.canScrollVertically(1) && (mg9Var = (mg9) le8Var2.N(0)) != null) {
                        View view = mg9Var.a;
                        if (view.getTop() > 0) {
                            le8Var2.C0(0, view.getTop(), null);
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
                if (i == 1 && (qufVar = ((wrf) obj).r0) != null) {
                    qufVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aua.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
