package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class r8b extends xg9 {
    public final byte a;
    public final Object b;

    public r8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        qf9 qf9Var;
        g4d g4dVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((a1c) obj).t0 = false;
                    return;
                }
                return;
            case 6:
                if (i == 1) {
                    bm.w1(((i3c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
                if (i == 1) {
                    bm.w1(((n7c) obj).getParentActivity().getCurrentFocus());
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
                    bm.w1(((dmc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 10:
                jmc jmcVar = (jmc) obj;
                zc9 zc9Var = jmcVar.j1;
                if (i == 0 && jmcVar.w1) {
                    if (bm.M(13.0f) + jmcVar.t1 + jmcVar.r0 < (bm.m << 1) && zc9Var.canScrollVertically(1) && (qf9Var = (qf9) zc9Var.M(0)) != null) {
                        View view = qf9Var.a;
                        if (view.getTop() > 0) {
                            zc9Var.B0(0, view.getTop(), null);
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
                if (i == 1 && (g4dVar = ((m1d) obj).o0) != null) {
                    g4dVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r8b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
