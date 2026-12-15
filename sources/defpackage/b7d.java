package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class b7d extends d6 {
    public final WallpapersListActivity a;

    public b7d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        eva evaVar;
        eva evaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            evaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (evaVar.M()) {
                longSparseArray.clear();
                evaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                evaVar2.L();
                wallpapersListActivity.J0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = ki6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                de deVar = alertDialog$Builder.a;
                deVar.S = G;
                deVar.U = ki6.a0("DeleteChatBackgroundsAlert", null, 2131751513, new Object[0]);
                alertDialog$Builder.j(ki6.M0(2131751557, null), new a7d(this));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                wallpapersListActivity.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    izb.X(textView, gyb.k7, null);
                }
            }
        } else if (i == 3) {
            om3 om3Var = new om3(jo4.j(3, "onlySelect", "dialogsType", true));
            om3Var.E2 = new a7d(this);
            wallpapersListActivity.presentFragment(om3Var);
        }
    }
}
