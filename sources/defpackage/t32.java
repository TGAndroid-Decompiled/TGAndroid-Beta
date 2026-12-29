package defpackage;

import android.content.Context;
import org.telegram.ui.WallpapersListActivity;
public final class t32 extends owf {
    public final byte x;
    public final bh9 y;

    public t32(zq0 zq0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = zq0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        bh9 bh9Var = this.y;
        switch (b) {
            case 0:
                pv2 pv2Var = ((u32) ((zq0) bh9Var).f).R;
                if (pv2Var != null) {
                    pv2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((WallpapersListActivity) ((oxf) bh9Var).e).N0(this, obj, i);
                return;
            default:
                ((pxf) bh9Var).I.presentFragment(new ooe(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((WallpapersListActivity) ((oxf) this.y).e).O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public t32(bh9 bh9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = bh9Var;
    }
}
