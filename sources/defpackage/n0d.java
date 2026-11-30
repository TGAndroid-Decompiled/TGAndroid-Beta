package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class n0d extends qa9 {
    public final Context c;
    public final WallpapersListActivity d;

    public n0d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 0) {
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
    public final void t(defpackage.ub9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n0d.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View pobVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                pobVar = new q22(this, context, (byte) 1);
                pobVar.setTag(-33024);
            } else {
                pobVar = new fpb(context);
            }
        } else {
            pobVar = new pob(context);
        }
        return new ub9(pobVar);
    }
}
