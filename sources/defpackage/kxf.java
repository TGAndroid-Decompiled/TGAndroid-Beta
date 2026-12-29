package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class kxf extends c6 {
    public final WallpapersListActivity a;

    public kxf(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        gva gvaVar;
        gva gvaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        if (i == -1) {
            gvaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (gvaVar.N()) {
                longSparseArray.clear();
                gvaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                gvaVar2.M();
                wallpapersListActivity.Q0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = fj6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = G;
                zeVar.X = fj6.a0("DeleteChatBackgroundsAlert", null, 2131751477, new Object[0]);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new ixf(this));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                wallpapersListActivity.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
                }
            }
        } else if (i == 3) {
            an3 an3Var = new an3(sh4.k(3, "onlySelect", "dialogsType", true));
            an3Var.H2 = new ixf(this);
            wallpapersListActivity.presentFragment(an3Var);
        }
    }
}
