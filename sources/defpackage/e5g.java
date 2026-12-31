package defpackage;

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class e5g extends e6 {
    public final WallpapersListActivity a;

    public e5g(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(int i) {
        poa poaVar;
        poa poaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        if (i == -1) {
            poaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (poaVar.M()) {
                longSparseArray.clear();
                poaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                poaVar2.L();
                wallpapersListActivity.Q0();
                return;
            }
            wallpapersListActivity.finishFragment();
        } else if (i == 4) {
            if (wallpapersListActivity.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                String G = rf6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = G;
                bfVar.X = rf6.a0("DeleteChatBackgroundsAlert", null, 2131751477, new Object[0]);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new c5g(this));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                wallpapersListActivity.showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                }
            }
        } else if (i == 3) {
            jl3 jl3Var = new jl3(of4.l(3, "onlySelect", "dialogsType", true));
            jl3Var.H2 = new c5g(this);
            wallpapersListActivity.presentFragment(jl3Var);
        }
    }
}
