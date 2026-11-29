package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class gzc extends t99 {
    public final Context c;
    public final WallpapersListActivity d;

    public gzc(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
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
    public final void t(defpackage.xa9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gzc.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View tnbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                tnbVar = new m32(this, context, (byte) 1);
                tnbVar.setTag(-33024);
            } else {
                tnbVar = new job(context);
            }
        } else {
            tnbVar = new tnb(context);
        }
        return new xa9(tnbVar);
    }
}
