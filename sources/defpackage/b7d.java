package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class b7d extends cg9 {
    public final Context c;
    public final WallpapersListActivity d;

    public b7d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 0) {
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
    public final void t(defpackage.eh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7d.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View wubVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                wubVar = new y32(this, context, (byte) 1);
                wubVar.setTag(-33024);
            } else {
                wubVar = new mvb(context);
            }
        } else {
            wubVar = new wub(context);
        }
        return new eh9(wubVar);
    }
}
