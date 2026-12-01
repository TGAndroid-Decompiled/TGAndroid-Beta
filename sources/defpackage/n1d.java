package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class n1d extends pb9 {
    public final Context c;
    public final WallpapersListActivity d;

    public n1d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.a;
    }

    @Override
    public final int d(int i) {
        int i2;
        WallpapersListActivity wallpapersListActivity = this.d;
        i2 = wallpapersListActivity.uploadImageRow;
        if (i != i2 && i != wallpapersListActivity.h && i != wallpapersListActivity.b && i != wallpapersListActivity.e) {
            if (i != wallpapersListActivity.f && i != wallpapersListActivity.n) {
                return 2;
            }
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.vc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n1d.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View spbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                spbVar = new g32(this, context, (byte) 1);
                spbVar.setTag(-33024);
            } else {
                spbVar = new iqb(context);
            }
        } else {
            spbVar = new spb(context);
        }
        return new vc9(spbVar);
    }
}
