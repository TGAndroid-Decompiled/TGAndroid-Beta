package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class oxf extends bh9 {
    public final byte c;
    public final Context d;
    public final Object e;

    public oxf(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                if (ci9Var.f == 0) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((WallpapersListActivity) obj).a;
            default:
                return ((pjf) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        switch (this.c) {
            case 1:
                return ((mjf) ((pjf) this.e).h.get(i)).a;
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        int i2;
        switch (this.c) {
            case 0:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.e;
                i2 = wallpapersListActivity.uploadImageRow;
                if (i == i2 || i == wallpapersListActivity.h || i == wallpapersListActivity.b || i == wallpapersListActivity.e) {
                    return 0;
                }
                if (i != wallpapersListActivity.f && i != wallpapersListActivity.n) {
                    return 2;
                }
                return 3;
            default:
                return 0;
        }
    }

    @Override
    public final void t(defpackage.ci9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oxf.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View pieVar;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    if (i != 3) {
                        pieVar = new t32(this, context, (byte) 1);
                        pieVar.setTag(-33024);
                    } else {
                        pieVar = new fje(context);
                    }
                } else {
                    pieVar = new pie(context);
                }
                return new ci9(pieVar);
            default:
                return new ci9(new njf((pjf) this.e, context));
        }
    }
}
