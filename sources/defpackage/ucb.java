package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class ucb extends lp9 {
    public final byte a;
    public final Object b;

    public ucb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        eo9 eo9Var;
        chd chdVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 6:
                if (i == 0) {
                    ((hbc) obj).w0 = false;
                    return;
                }
                return;
            case 7:
                if (i == 1) {
                    cn.x1(((vdc) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
                if (i == 1) {
                    cn.x1(((aic) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 9:
            case 10:
            case 12:
            case 15:
            case 17:
            case 18:
            default:
                return;
            case 11:
                if (i == 1) {
                    cn.x1(((bxc) obj).T1.getEditText());
                    return;
                }
                return;
            case 13:
                rxc rxcVar = (rxc) obj;
                bea beaVar = rxcVar.m1;
                if (i == 0 && rxcVar.z1) {
                    if (cn.M(13.0f) + rxcVar.w1 + rxcVar.u0 < (cn.m << 1) && beaVar.canScrollVertically(1) && (eo9Var = (eo9) beaVar.N(0)) != null) {
                        View view = eo9Var.a;
                        if (view.getTop() > 0) {
                            beaVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                if (i == 1) {
                    cn.x1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 16:
                if (i == 1 && (chdVar = ((ied) obj).r0) != null) {
                    chdVar.a();
                    return;
                }
                return;
            case 19:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    cn.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ucb.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
