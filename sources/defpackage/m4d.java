package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class m4d extends be9 {
    public final Context c;
    public final WallpapersListActivity d;

    public m4d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 0) {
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
    public final void t(defpackage.ef9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m4d.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View ksbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                ksbVar = new y32(this, context, (byte) 1);
                ksbVar.setTag(-33024);
            } else {
                ksbVar = new atb(context);
            }
        } else {
            ksbVar = new ksb(context);
        }
        return new ef9(ksbVar);
    }
}
