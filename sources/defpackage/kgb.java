package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class kgb extends sn9 {
    public final byte a;
    public final Object b;

    public kgb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        lm9 lm9Var;
        ped pedVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((f9c) obj).w0 = false;
                    return;
                }
                return;
            case 6:
                if (i == 1) {
                    cm.w1(((qbc) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
                if (i == 1) {
                    cm.w1(((ufc) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
            case 9:
            case 13:
            case 15:
            case 16:
            default:
                return;
            case 10:
                if (i == 1) {
                    cm.w1(((tuc) obj).T1.getEditText());
                    return;
                }
                return;
            case 11:
                fvc fvcVar = (fvc) obj;
                mca mcaVar = fvcVar.m1;
                if (i == 0 && fvcVar.z1) {
                    if (cm.M(13.0f) + fvcVar.w1 + fvcVar.u0 < (cm.m << 1) && mcaVar.canScrollVertically(1) && (lm9Var = (lm9) mcaVar.N(0)) != null) {
                        View view = lm9Var.a;
                        if (view.getTop() > 0) {
                            mcaVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
                if (i == 1) {
                    cm.w1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 14:
                if (i == 1 && (pedVar = ((vbd) obj).r0) != null) {
                    pedVar.a();
                    return;
                }
                return;
            case 17:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    cm.w1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kgb.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
