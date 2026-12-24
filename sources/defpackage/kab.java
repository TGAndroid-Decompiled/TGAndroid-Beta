package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class kab extends si9 {
    public final byte a;
    public final Object b;

    public kab(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        lh9 lh9Var;
        m7d m7dVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((k3c) obj).t0 = false;
                    return;
                }
                return;
            case 6:
                if (i == 1) {
                    bm.x1(((x5c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
                if (i == 1) {
                    bm.x1(((cac) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 8:
            case 9:
            case 11:
            case 14:
            case 16:
            case 17:
            default:
                return;
            case 10:
                if (i == 1) {
                    bm.x1(((toc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 12:
                jpc jpcVar = (jpc) obj;
                r6a r6aVar = jpcVar.j1;
                if (i == 0 && jpcVar.w1) {
                    if (bm.M(13.0f) + jpcVar.t1 + jpcVar.r0 < (bm.m << 1) && r6aVar.canScrollVertically(1) && (lh9Var = (lh9) r6aVar.N(0)) != null) {
                        View view = lh9Var.a;
                        if (view.getTop() > 0) {
                            r6aVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                if (i == 1) {
                    bm.x1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 15:
                if (i == 1 && (m7dVar = ((s4d) obj).o0) != null) {
                    m7dVar.a();
                    return;
                }
                return;
            case 18:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    bm.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kab.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
