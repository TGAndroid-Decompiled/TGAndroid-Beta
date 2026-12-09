package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class e5d extends d6 {
    public final WallpapersListActivity a;

    public e5d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        xta xtaVar;
        xta xtaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            xtaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (xtaVar.M()) {
                longSparseArray.clear();
                xtaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                xtaVar2.L();
                wallpapersListActivity.I0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = kh6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                de deVar = alertDialog$Builder.a;
                deVar.S = G;
                deVar.U = kh6.a0("DeleteChatBackgroundsAlert", null, 2131751512, new Object[0]);
                alertDialog$Builder.j(kh6.M0(2131751556, null), new d5d(this));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                wallpapersListActivity.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, null);
                }
            }
        } else if (i == 3) {
            bm3 bm3Var = new bm3(bh4.j(3, "onlySelect", "dialogsType", true));
            bm3Var.E2 = new d5d(this);
            wallpapersListActivity.presentFragment(bm3Var);
        }
    }
}
