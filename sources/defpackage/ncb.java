package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class ncb extends fp9 {
    public final byte a;
    public final Object b;

    public ncb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        yn9 yn9Var;
        k0f k0fVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 6:
                if (i == 0) {
                    ((jud) obj).w0 = false;
                    return;
                }
                return;
            case 7:
                if (i == 1) {
                    an.x1(((axd) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                if (i == 1) {
                    an.x1(((d1e) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
            case 10:
            case 15:
            case 17:
            case 18:
            default:
                return;
            case 11:
                if (i == 1) {
                    an.x1(((gge) obj).T1.getEditText());
                    return;
                }
                return;
            case 12:
                sge sgeVar = (sge) obj;
                if (i == 1) {
                    sgeVar.V1 = false;
                    return;
                } else if (i == 0) {
                    if (sgeVar.V1) {
                        sgeVar.V1 = false;
                        return;
                    }
                    oo9 oo9Var = sgeVar.m1;
                    pp9 N = oo9Var.N(0);
                    pp9 N2 = oo9Var.N(1);
                    if (N != null && N2 != null && !sgeVar.L) {
                        int top = N.a.getTop() - oo9Var.getPaddingTop();
                        int top2 = (N2.a.getTop() + ((int) oo9Var.getY())) - an.m;
                        if (top < 0 && top2 > 0) {
                            if (top2 <= (-top)) {
                                top = top2;
                            }
                            if (oo9Var.canScrollVertically(top)) {
                                sgeVar.V1 = true;
                                oo9Var.C0(0, top, d93.h);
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
            case 13:
                xge xgeVar = (xge) obj;
                tda tdaVar = xgeVar.m1;
                if (i == 0 && xgeVar.z1) {
                    if (an.M(13.0f) + xgeVar.w1 + xgeVar.u0 < (an.m << 1) && tdaVar.canScrollVertically(1) && (yn9Var = (yn9) tdaVar.N(0)) != null) {
                        View view = yn9Var.a;
                        if (view.getTop() > 0) {
                            tdaVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                if (i == 1) {
                    an.x1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 16:
                if (i == 1 && (k0fVar = ((pxe) obj).r0) != null) {
                    k0fVar.a();
                    return;
                }
                return;
            case 19:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    an.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                wallpapersListActivity.j0 = z;
                return;
        }
    }

    @Override
    public final void b(androidx.recyclerview.widget.RecyclerView r5, int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ncb.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
