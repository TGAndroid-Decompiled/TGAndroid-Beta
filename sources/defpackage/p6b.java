package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class p6b extends ed9 {
    public final byte a;
    public final Object b;

    public p6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        vb9 vb9Var;
        szc szcVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 3:
                if (i == 0) {
                    ((mwb) obj).t0 = false;
                    return;
                }
                return;
            case 4:
                if (i == 1) {
                    ol.u1(((syb) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 5:
                if (i == 1) {
                    ol.u1(((z2c) obj).getParentActivity().getCurrentFocus());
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
                    ol.u1(((shc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 8:
                xhc xhcVar = (xhc) obj;
                r1a r1aVar = xhcVar.j1;
                if (i == 0 && xhcVar.w1) {
                    if (ol.M(13.0f) + xhcVar.t1 + xhcVar.r0 < (ol.m << 1) && r1aVar.canScrollVertically(1) && (vb9Var = (vb9) r1aVar.L(0)) != null) {
                        View view = vb9Var.a;
                        if (view.getTop() > 0) {
                            r1aVar.A0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 9:
                if (i == 1) {
                    ol.u1(((UsersSelectActivity) obj).c);
                    return;
                }
                return;
            case 11:
                if (i == 1 && (szcVar = ((xwc) obj).o0) != null) {
                    szcVar.a();
                    return;
                }
                return;
            case 14:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    ol.u1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
