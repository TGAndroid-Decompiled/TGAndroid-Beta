package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class c8b extends kb9 {
    public final byte a;
    public final Object b;

    public c8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ba9 ba9Var;
        sxc sxcVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 0) {
                    ((nub) obj).t0 = false;
                    return;
                }
                return;
            case 3:
                if (i == 1) {
                    hl.u1(((swb) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                if (i == 1) {
                    hl.u1(((y0c) obj).getParentActivity().getCurrentFocus());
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
                    hl.u1(((qfc) obj).U1.getEditText());
                    return;
                }
                return;
            case 7:
                vfc vfcVar = (vfc) obj;
                yz9 yz9Var = vfcVar.n1;
                if (i == 0 && vfcVar.A1) {
                    if (hl.M(13.0f) + vfcVar.x1 + vfcVar.t0 < (hl.m << 1) && yz9Var.canScrollVertically(1) && (ba9Var = (ba9) yz9Var.L(0)) != null) {
                        View view = ba9Var.a;
                        if (view.getTop() > 0) {
                            yz9Var.z0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                if (i == 1) {
                    hl.u1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 10:
                if (i == 1 && (sxcVar = ((zuc) obj).o0) != null) {
                    sxcVar.a();
                    return;
                }
                return;
            case 13:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    hl.u1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c8b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
