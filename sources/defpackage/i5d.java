package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class i5d extends gf9 {
    public final Context c;
    public final WallpapersListActivity d;

    public i5d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 0) {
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
    public final void t(defpackage.ig9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5d.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View gtbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                gtbVar = new c42(this, context, (byte) 1);
                gtbVar.setTag(-33024);
            } else {
                gtbVar = new wtb(context);
            }
        } else {
            gtbVar = new gtb(context);
        }
        return new ig9(gtbVar);
    }
}
