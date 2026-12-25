package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class sid extends tn9 {
    public final Context c;
    public final WallpapersListActivity d;

    public sid(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 0) {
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
    public final void t(defpackage.vo9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sid.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View w3cVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                w3cVar = new v52(this, context, (byte) 1);
                w3cVar.setTag(-33024);
            } else {
                w3cVar = new m4c(context);
            }
        } else {
            w3cVar = new w3c(context);
        }
        return new vo9(w3cVar);
    }
}
