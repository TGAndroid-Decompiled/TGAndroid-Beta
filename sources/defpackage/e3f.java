package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class e3f extends d6 {
    public final WallpapersListActivity a;

    public e3f(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        n4b n4bVar;
        n4b n4bVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        if (i == -1) {
            n4bVar = ((e) wallpapersListActivity).simpleActionBar;
            if (n4bVar.M()) {
                longSparseArray.clear();
                n4bVar2 = ((e) wallpapersListActivity).simpleActionBar;
                n4bVar2.L();
                wallpapersListActivity.Q0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = qo6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = G;
                dfVar.X = qo6.a0("DeleteChatBackgroundsAlert", null, 2131751477, new Object[0]);
                alertDialog$Builder.j(qo6.M0(2131751521, null), new d3f(this));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                wallpapersListActivity.showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
                }
            }
        } else if (i == 3) {
            zp3 zp3Var = new zp3(kl4.k(3, "onlySelect", "dialogsType", true));
            zp3Var.H2 = new d3f(this);
            wallpapersListActivity.presentFragment(zp3Var);
        }
    }
}
