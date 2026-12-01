package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class q1d extends sb9 {
    public final Context c;
    public final WallpapersListActivity d;

    public q1d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 0) {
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
    public final void t(defpackage.yc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q1d.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View vpbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                vpbVar = new g32(this, context, (byte) 1);
                vpbVar.setTag(-33024);
            } else {
                vpbVar = new lqb(context);
            }
        } else {
            vpbVar = new vpb(context);
        }
        return new yc9(vpbVar);
    }
}
