package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class stf extends jf9 {
    public final byte c;
    public final Context d;
    public final Object e;

    public stf(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                if (kg9Var.f == 0) {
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
                return ((sff) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        switch (this.c) {
            case 1:
                return ((pff) ((sff) this.e).h.get(i)).a;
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
    public final void t(defpackage.kg9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.stf.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View tfeVar;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    if (i != 3) {
                        tfeVar = new s32(this, context, (byte) 1);
                        tfeVar.setTag(-33024);
                    } else {
                        tfeVar = new jge(context);
                    }
                } else {
                    tfeVar = new tfe(context);
                }
                return new kg9(tfeVar);
            default:
                return new kg9(new qff((sff) this.e, context));
        }
    }
}
