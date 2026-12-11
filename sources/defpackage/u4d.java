package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class u4d extends d6 {
    public final WallpapersListActivity a;

    public u4d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        qta qtaVar;
        qta qtaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            qtaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (qtaVar.M()) {
                longSparseArray.clear();
                qtaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                qtaVar2.L();
                wallpapersListActivity.J0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = jh6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = G;
                ceVar.U = jh6.a0("DeleteChatBackgroundsAlert", null, 2131751513, new Object[0]);
                alertDialog$Builder.j(jh6.M0(2131751557, null), new t4d(this));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                wallpapersListActivity.showDialog(ceVar);
                TextView textView = (TextView) ceVar.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, null);
                }
            }
        } else if (i == 3) {
            am3 am3Var = new am3(ah4.j(3, "onlySelect", "dialogsType", true));
            am3Var.E2 = new t4d(this);
            wallpapersListActivity.presentFragment(am3Var);
        }
    }
}
