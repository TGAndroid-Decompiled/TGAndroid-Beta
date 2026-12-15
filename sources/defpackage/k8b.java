package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class k8b extends rg9 {
    public final byte a;
    public final Object b;

    public k8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        kf9 kf9Var;
        s3d s3dVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((p0c) obj).t0 = false;
                    return;
                }
                return;
            case 6:
                if (i == 1) {
                    bm.w1(((w2c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
                if (i == 1) {
                    bm.w1(((c7c) obj).getParentActivity().getCurrentFocus());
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
                    bm.w1(((rlc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 10:
                xlc xlcVar = (xlc) obj;
                tc9 tc9Var = xlcVar.j1;
                if (i == 0 && xlcVar.w1) {
                    if (bm.M(13.0f) + xlcVar.t1 + xlcVar.r0 < (bm.m << 1) && tc9Var.canScrollVertically(1) && (kf9Var = (kf9) tc9Var.M(0)) != null) {
                        View view = kf9Var.a;
                        if (view.getTop() > 0) {
                            tc9Var.B0(0, view.getTop(), null);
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
                if (i == 1 && (s3dVar = ((z0d) obj).o0) != null) {
                    s3dVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k8b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
