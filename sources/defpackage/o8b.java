package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class o8b extends vg9 {
    public final byte a;
    public final Object b;

    public o8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        of9 of9Var;
        e4d e4dVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((y0c) obj).t0 = false;
                    return;
                }
                return;
            case 6:
                if (i == 1) {
                    bm.w1(((g3c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
                if (i == 1) {
                    bm.w1(((l7c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
            case 12:
            case 14:
            case 15:
            default:
                return;
            case 9:
                if (i == 1) {
                    bm.w1(((amc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 10:
                gmc gmcVar = (gmc) obj;
                xc9 xc9Var = gmcVar.j1;
                if (i == 0 && gmcVar.w1) {
                    if (bm.M(13.0f) + gmcVar.t1 + gmcVar.r0 < (bm.m << 1) && xc9Var.canScrollVertically(1) && (of9Var = (of9) xc9Var.M(0)) != null) {
                        View view = of9Var.a;
                        if (view.getTop() > 0) {
                            xc9Var.B0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 11:
                if (i == 1) {
                    bm.w1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 13:
                if (i == 1 && (e4dVar = ((k1d) obj).o0) != null) {
                    e4dVar.a();
                    return;
                }
                return;
            case 16:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    bm.w1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o8b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
