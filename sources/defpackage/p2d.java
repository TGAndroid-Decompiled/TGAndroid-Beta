package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class p2d extends kc9 {
    public final Context c;
    public final WallpapersListActivity d;

    public p2d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 0) {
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
    public final void t(defpackage.od9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p2d.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View pqbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                pqbVar = new t32(this, context, (byte) 1);
                pqbVar.setTag(-33024);
            } else {
                pqbVar = new frb(context);
            }
        } else {
            pqbVar = new pqb(context);
        }
        return new od9(pqbVar);
    }
}
