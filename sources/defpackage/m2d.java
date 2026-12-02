package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class m2d extends d6 {
    public final WallpapersListActivity a;

    public m2d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        bra braVar;
        bra braVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            braVar = ((e) wallpapersListActivity).simpleActionBar;
            if (braVar.N()) {
                longSparseArray.clear();
                braVar2 = ((e) wallpapersListActivity).simpleActionBar;
                braVar2.M();
                wallpapersListActivity.I0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = pf6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = G;
                pdVar.U = pf6.a0("DeleteChatBackgroundsAlert", null, 2131751511, new Object[0]);
                alertDialog$Builder.j(pf6.M0(2131751555, null), new l2d(this));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                wallpapersListActivity.showDialog(pdVar);
                TextView textView = (TextView) pdVar.c(-1);
                if (textView != null) {
                    vub.X(textView, xtb.q7, null);
                }
            }
        } else if (i == 3) {
            rl3 rl3Var = new rl3(jg4.j(3, "onlySelect", "dialogsType", true));
            rl3Var.E2 = new l2d(this);
            wallpapersListActivity.presentFragment(rl3Var);
        }
    }
}
