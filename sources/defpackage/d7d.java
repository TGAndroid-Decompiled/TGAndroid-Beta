package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class d7d extends dg9 {
    public final Context c;
    public final WallpapersListActivity d;

    public d7d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 0) {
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
    public final void t(defpackage.fh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7d.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View yubVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                yubVar = new y32(this, context, (byte) 1);
                yubVar.setTag(-33024);
            } else {
                yubVar = new ovb(context);
            }
        } else {
            yubVar = new yub(context);
        }
        return new fh9(yubVar);
    }
}
