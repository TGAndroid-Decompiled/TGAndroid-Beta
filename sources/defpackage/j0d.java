package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class j0d extends d6 {
    public final WallpapersListActivity a;

    public j0d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        cpa cpaVar;
        cpa cpaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            cpaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (cpaVar.y()) {
                longSparseArray.clear();
                cpaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                cpaVar2.x();
                wallpapersListActivity.H0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = xd6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                id idVar = alertDialog$Builder.a;
                idVar.S = G;
                idVar.U = xd6.a0("DeleteChatBackgroundsAlert", null, 2131751511, new Object[0]);
                alertDialog$Builder.j(xd6.M0(2131751555, null), new i0d(this));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                wallpapersListActivity.showDialog(idVar);
                TextView textView = (TextView) idVar.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, null);
                }
            }
        } else if (i == 3) {
            gk3 gk3Var = new gk3(se4.j(3, "onlySelect", "dialogsType", true));
            gk3Var.E2 = new i0d(this);
            wallpapersListActivity.presentFragment(gk3Var);
        }
    }
}
