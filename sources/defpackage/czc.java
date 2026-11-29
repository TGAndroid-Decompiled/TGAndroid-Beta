package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class czc extends d6 {
    public final WallpapersListActivity a;

    public czc(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        eoa eoaVar;
        eoa eoaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            eoaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (eoaVar.z()) {
                longSparseArray.clear();
                eoaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                eoaVar2.y();
                wallpapersListActivity.I0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = nd6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = G;
                ieVar.U = nd6.a0("DeleteChatBackgroundsAlert", null, 2131751487, new Object[0]);
                alertDialog$Builder.j(nd6.M0(2131751531, null), new bzc(this));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                wallpapersListActivity.showDialog(ieVar);
                TextView textView = (TextView) ieVar.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, null);
                }
            }
        } else if (i == 3) {
            bl3 bl3Var = new bl3(te4.j(3, "onlySelect", "dialogsType", true));
            bl3Var.E2 = new bzc(this);
            wallpapersListActivity.presentFragment(bl3Var);
        }
    }
}
