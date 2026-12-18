package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class jhd extends d6 {
    public final WallpapersListActivity a;

    public jhd(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        z2b z2bVar;
        z2b z2bVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        if (i == -1) {
            z2bVar = ((e) wallpapersListActivity).simpleActionBar;
            if (z2bVar.K()) {
                longSparseArray.clear();
                z2bVar2 = ((e) wallpapersListActivity).simpleActionBar;
                z2bVar2.J();
                wallpapersListActivity.Q0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = on6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = G;
                eeVar.X = on6.a0("DeleteChatBackgroundsAlert", null, 2131751513, new Object[0]);
                alertDialog$Builder.j(on6.M0(2131751557, null), new ihd(this));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                wallpapersListActivity.showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                }
            }
        } else if (i == 3) {
            bp3 bp3Var = new bp3(nk4.k(3, "onlySelect", "dialogsType", true));
            bp3Var.H2 = new ihd(this);
            wallpapersListActivity.presentFragment(bp3Var);
        }
    }
}
