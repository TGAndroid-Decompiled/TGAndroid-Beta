package defpackage;

import android.content.Context;
public final class m32 extends jyc {
    public final byte x;
    public final t99 y;

    public m32(lz0 lz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = lz0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        t99 t99Var = this.y;
        switch (b) {
            case 0:
                uu2 uu2Var = ((n32) ((lz0) t99Var).f).y;
                if (uu2Var != null) {
                    uu2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((gzc) t99Var).d.F0(this, obj, i);
                return;
            default:
                ((izc) t99Var).F.presentFragment(new stb(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((gzc) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public m32(t99 t99Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = t99Var;
    }
}
