package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class c7b extends na9 {
    public final byte a;
    public final Object b;

    public c7b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        e99 e99Var;
        twc twcVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 0) {
                    ((stb) obj).t0 = false;
                    return;
                }
                return;
            case 3:
                if (i == 1) {
                    hm.t1(((xvb) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                if (i == 1) {
                    hm.t1(((b0c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 5:
            case 9:
            case 11:
            case 12:
            default:
                return;
            case 6:
                if (i == 1) {
                    hm.t1(((uec) obj).U1.getEditText());
                    return;
                }
                return;
            case 7:
                zec zecVar = (zec) obj;
                az9 az9Var = zecVar.n1;
                if (i == 0 && zecVar.A1) {
                    if (hm.L(13.0f) + zecVar.x1 + zecVar.t0 < (hm.m << 1) && az9Var.canScrollVertically(1) && (e99Var = (e99) az9Var.L(0)) != null) {
                        View view = e99Var.a;
                        if (view.getTop() > 0) {
                            az9Var.y0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                if (i == 1) {
                    hm.t1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 10:
                if (i == 1 && (twcVar = ((ytc) obj).j0) != null) {
                    twcVar.a();
                    return;
                }
                return;
            case 13:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    hm.t1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                if (i != 0) {
                    z = true;
                }
                wallpapersListActivity.g0 = z;
                return;
        }
    }

    @Override
    public final void b(androidx.recyclerview.widget.RecyclerView r5, int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
