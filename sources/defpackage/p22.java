package defpackage;

import android.content.Context;
import org.telegram.ui.WallpapersListActivity;
public final class p22 extends i4g {
    public final byte x;
    public final qb9 y;

    public p22(rq0 rq0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = rq0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        qb9 qb9Var = this.y;
        switch (b) {
            case 0:
                au2 au2Var = ((q22) ((rq0) qb9Var).f).R;
                if (au2Var != null) {
                    au2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((WallpapersListActivity) ((qma) qb9Var).e).N0(this, obj, i);
                return;
            default:
                ((i5g) qb9Var).I.presentFragment(new kxe(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((WallpapersListActivity) ((qma) this.y).e).O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public p22(qb9 qb9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = qb9Var;
    }
}
