package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class nhd extends an9 {
    public final Context c;
    public final WallpapersListActivity d;

    public nhd(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 0) {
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
    public final void t(defpackage.co9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhd.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View b3cVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                b3cVar = new a52(this, context, (byte) 1);
                b3cVar.setTag(-33024);
            } else {
                b3cVar = new r3c(context);
            }
        } else {
            b3cVar = new b3c(context);
        }
        return new co9(b3cVar);
    }
}
