package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class t5b extends lc9 {
    public final byte a;
    public final Object b;

    public t5b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ab9 ab9Var;
        tyc tycVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 3:
                if (i == 0) {
                    ((pvb) obj).t0 = false;
                    return;
                }
                return;
            case 4:
                if (i == 1) {
                    gl.u1(((wxb) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 5:
                if (i == 1) {
                    gl.u1(((c2c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 6:
            case 10:
            case 12:
            case 13:
            default:
                return;
            case 7:
                if (i == 1) {
                    gl.u1(((sgc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 8:
                xgc xgcVar = (xgc) obj;
                y0a y0aVar = xgcVar.j1;
                if (i == 0 && xgcVar.w1) {
                    if (gl.M(13.0f) + xgcVar.t1 + xgcVar.r0 < (gl.m << 1) && y0aVar.canScrollVertically(1) && (ab9Var = (ab9) y0aVar.L(0)) != null) {
                        View view = ab9Var.a;
                        if (view.getTop() > 0) {
                            y0aVar.A0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 9:
                if (i == 1) {
                    gl.u1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 11:
                if (i == 1 && (tycVar = ((zvc) obj).o0) != null) {
                    tycVar.a();
                    return;
                }
                return;
            case 14:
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t5b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
