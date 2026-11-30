package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class v6b extends da9 {
    public final byte a;
    public final Object b;

    public v6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        v89 v89Var;
        hwc hwcVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 0) {
                    ((ftb) obj).t0 = false;
                    return;
                }
                return;
            case 3:
                if (i == 1) {
                    gl.u1(((mvb) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 4:
                if (i == 1) {
                    gl.u1(((rzb) obj).getParentActivity().getCurrentFocus());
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
                    gl.u1(((jec) obj).U1.getEditText());
                    return;
                }
                return;
            case 7:
                oec oecVar = (oec) obj;
                ry9 ry9Var = oecVar.n1;
                if (i == 0 && oecVar.A1) {
                    if (gl.M(13.0f) + oecVar.x1 + oecVar.t0 < (gl.m << 1) && ry9Var.canScrollVertically(1) && (v89Var = (v89) ry9Var.L(0)) != null) {
                        View view = v89Var.a;
                        if (view.getTop() > 0) {
                            ry9Var.z0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                if (i == 1) {
                    gl.u1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 10:
                if (i == 1 && (hwcVar = ((otc) obj).j0) != null) {
                    hwcVar.a();
                    return;
                }
                return;
            case 13:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    gl.u1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v6b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
