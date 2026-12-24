package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class bkd extends to9 {
    public final Context c;
    public final WallpapersListActivity d;

    public bkd(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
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
    public final void t(defpackage.vp9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bkd.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View c5cVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                c5cVar = new x52(this, context, (byte) 1);
                c5cVar.setTag(-33024);
            } else {
                c5cVar = new s5c(context);
            }
        } else {
            c5cVar = new c5c(context);
        }
        return new vp9(c5cVar);
    }
}
