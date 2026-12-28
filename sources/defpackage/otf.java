package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class otf extends c6 {
    public final WallpapersListActivity a;

    public otf(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        mta mtaVar;
        mta mtaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        if (i == -1) {
            mtaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (mtaVar.N()) {
                longSparseArray.clear();
                mtaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                mtaVar2.M();
                wallpapersListActivity.Q0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = ki6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = G;
                zeVar.X = ki6.a0("DeleteChatBackgroundsAlert", null, 2131751477, new Object[0]);
                alertDialog$Builder.j(ki6.M0(2131751521, null), new ntf(this));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                wallpapersListActivity.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                }
            }
        } else if (i == 3) {
            zm3 zm3Var = new zm3(rh4.k(3, "onlySelect", "dialogsType", true));
            zm3Var.H2 = new ntf(this);
            wallpapersListActivity.presentFragment(zm3Var);
        }
    }
}
