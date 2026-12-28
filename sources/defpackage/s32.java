package defpackage;

import android.content.Context;
import org.telegram.ui.WallpapersListActivity;
public final class s32 extends usf {
    public final byte x;
    public final jf9 y;

    public s32(zq0 zq0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = zq0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        jf9 jf9Var = this.y;
        switch (b) {
            case 0:
                ov2 ov2Var = ((t32) ((zq0) jf9Var).f).R;
                if (ov2Var != null) {
                    ov2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((WallpapersListActivity) ((stf) jf9Var).e).N0(this, obj, i);
                return;
            default:
                ((ttf) jf9Var).I.presentFragment(new ple(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((WallpapersListActivity) ((stf) this.y).e).O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public s32(jf9 jf9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = jf9Var;
    }
}
