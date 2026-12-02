package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;
public final class q6b extends fd9 {
    public final byte a;
    public final Object b;

    public q6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        wb9 wb9Var;
        tzc tzcVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 3:
                if (i == 0) {
                    ((nwb) obj).t0 = false;
                    return;
                }
                return;
            case 4:
                if (i == 1) {
                    ol.u1(((tyb) obj).getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 5:
                if (i == 1) {
                    ol.u1(((a3c) obj).getParentActivity().getCurrentFocus());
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
                    ol.u1(((thc) obj).Q1.getEditText());
                    return;
                }
                return;
            case 8:
                yhc yhcVar = (yhc) obj;
                s1a s1aVar = yhcVar.j1;
                if (i == 0 && yhcVar.w1) {
                    if (ol.M(13.0f) + yhcVar.t1 + yhcVar.r0 < (ol.m << 1) && s1aVar.canScrollVertically(1) && (wb9Var = (wb9) s1aVar.L(0)) != null) {
                        View view = wb9Var.a;
                        if (view.getTop() > 0) {
                            s1aVar.A0(0, view.getTop(), null);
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
                if (i == 1 && (tzcVar = ((ywc) obj).o0) != null) {
                    tzcVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q6b.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
