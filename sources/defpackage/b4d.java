package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class b4d extends d6 {
    public final WallpapersListActivity a;

    public b4d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        nsa nsaVar;
        nsa nsaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            nsaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (nsaVar.M()) {
                longSparseArray.clear();
                nsaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                nsaVar2.L();
                wallpapersListActivity.I0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = ag6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = G;
                qdVar.U = ag6.a0("DeleteChatBackgroundsAlert", null, 2131751511, new Object[0]);
                alertDialog$Builder.j(ag6.M0(2131751555, null), new a4d(this));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                wallpapersListActivity.showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    jwb.X(textView, lvb.q7, null);
                }
            }
        } else if (i == 3) {
            rl3 rl3Var = new rl3(tg4.j(3, "onlySelect", "dialogsType", true));
            rl3Var.E2 = new a4d(this);
            wallpapersListActivity.presentFragment(rl3Var);
        }
    }
}
