package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class n8b extends ug9 {
    public final byte a;
    public final Object b;

    public n8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        nf9 nf9Var;
        c4d c4dVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((w0c) obj).t0 = false;
                    return;
                }
                return;
            case 6:
                if (i == 1) {
                    bm.w1(((e3c) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 7:
                if (i == 1) {
                    bm.w1(((j7c) obj).getParentActivity().getCurrentFocus());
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
                    bm.w1(((ylc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 10:
                emc emcVar = (emc) obj;
                wc9 wc9Var = emcVar.j1;
                if (i == 0 && emcVar.w1) {
                    if (bm.M(13.0f) + emcVar.t1 + emcVar.r0 < (bm.m << 1) && wc9Var.canScrollVertically(1) && (nf9Var = (nf9) wc9Var.M(0)) != null) {
                        View view = nf9Var.a;
                        if (view.getTop() > 0) {
                            wc9Var.B0(0, view.getTop(), null);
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
                if (i == 1 && (c4dVar = ((i1d) obj).o0) != null) {
                    c4dVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n8b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
