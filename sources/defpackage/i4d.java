package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class i4d extends d6 {
    public final WallpapersListActivity a;

    public i4d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        ata ataVar;
        ata ataVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            ataVar = ((e) wallpapersListActivity).simpleActionBar;
            if (ataVar.M()) {
                longSparseArray.clear();
                ataVar2 = ((e) wallpapersListActivity).simpleActionBar;
                ataVar2.L();
                wallpapersListActivity.I0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = fg6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = G;
                wdVar.U = fg6.a0("DeleteChatBackgroundsAlert", null, 2131751512, new Object[0]);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new h4d(this));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                wallpapersListActivity.showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
                }
            }
        } else if (i == 3) {
            xl3 xl3Var = new xl3(xg4.j(3, "onlySelect", "dialogsType", true));
            xl3Var.E2 = new h4d(this);
            wallpapersListActivity.presentFragment(xl3Var);
        }
    }
}
