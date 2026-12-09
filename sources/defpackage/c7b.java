package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class c7b extends yf9 {
    public final byte a;
    public final Object b;

    public c7b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        re9 re9Var;
        i2d i2dVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((dzb) obj).t0 = false;
                    return;
                }
                return;
            case 6:
                if (i == 1) {
                    bm.w1(((k1c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
                if (i == 1) {
                    bm.w1(((p5c) obj).getParentActivity().getCurrentFocus());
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
                    bm.w1(((ikc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 10:
                nkc nkcVar = (nkc) obj;
                t3a t3aVar = nkcVar.j1;
                if (i == 0 && nkcVar.w1) {
                    if (bm.M(13.0f) + nkcVar.t1 + nkcVar.r0 < (bm.m << 1) && t3aVar.canScrollVertically(1) && (re9Var = (re9) t3aVar.L(0)) != null) {
                        View view = re9Var.a;
                        if (view.getTop() > 0) {
                            t3aVar.A0(0, view.getTop(), null);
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
                if (i == 1 && (i2dVar = ((ozc) obj).o0) != null) {
                    i2dVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
