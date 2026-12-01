package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class j1d extends d6 {
    public final WallpapersListActivity a;

    public j1d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        hqa hqaVar;
        hqa hqaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            hqaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (hqaVar.N()) {
                longSparseArray.clear();
                hqaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                hqaVar2.M();
                wallpapersListActivity.H0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = ue6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = G;
                hdVar.U = ue6.a0("DeleteChatBackgroundsAlert", null, 2131751511, new Object[0]);
                alertDialog$Builder.j(ue6.M0(2131751555, null), new i1d(this));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                wallpapersListActivity.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    xtb.X(textView, zsb.q7, null);
                }
            }
        } else if (i == 3) {
            yk3 yk3Var = new yk3(nf4.j(3, "onlySelect", "dialogsType", true));
            yk3Var.E2 = new i1d(this);
            wallpapersListActivity.presentFragment(yk3Var);
        }
    }
}
