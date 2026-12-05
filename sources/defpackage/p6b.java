package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class p6b extends ke9 {
    public final byte a;
    public final Object b;

    public p6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        dd9 dd9Var;
        h1d h1dVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 4:
                if (i == 0) {
                    ((cyb) obj).t0 = false;
                    return;
                }
                return;
            case 5:
                if (i == 1) {
                    pl.v1(((i0c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 6:
                if (i == 1) {
                    pl.v1(((o4c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
            case 11:
            case 13:
            case 14:
            default:
                return;
            case 8:
                if (i == 1) {
                    pl.v1(((ijc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 9:
                njc njcVar = (njc) obj;
                y2a y2aVar = njcVar.j1;
                if (i == 0 && njcVar.w1) {
                    if (pl.M(13.0f) + njcVar.t1 + njcVar.r0 < (pl.m << 1) && y2aVar.canScrollVertically(1) && (dd9Var = (dd9) y2aVar.L(0)) != null) {
                        View view = dd9Var.a;
                        if (view.getTop() > 0) {
                            y2aVar.A0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                if (i == 1) {
                    pl.v1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 12:
                if (i == 1 && (h1dVar = ((pyc) obj).o0) != null) {
                    h1dVar.a();
                    return;
                }
                return;
            case 15:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    pl.v1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p6b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
