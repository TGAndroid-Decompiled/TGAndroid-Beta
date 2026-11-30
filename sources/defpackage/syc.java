package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class syc extends d6 {
    public final WallpapersListActivity a;

    public syc(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        vna vnaVar;
        vna vnaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            vnaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (vnaVar.z()) {
                longSparseArray.clear();
                vnaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                vnaVar2.y();
                wallpapersListActivity.H0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = sc6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = G;
                hdVar.U = sc6.a0("DeleteChatBackgroundsAlert", null, 2131751511, new Object[0]);
                alertDialog$Builder.j(sc6.M0(2131751555, null), new qyc(this));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                wallpapersListActivity.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
                }
            }
        } else if (i == 3) {
            dk3 dk3Var = new dk3(me4.j(3, "onlySelect", "dialogsType", true));
            dk3Var.E2 = new qyc(this);
            wallpapersListActivity.presentFragment(dk3Var);
        }
    }
}
