package defpackage;

import android.content.Context;
public final class ik4 extends po4 {
    public final byte V;
    public final Object W;

    public ik4(byte b, Context context, Object obj) {
        super(context, null);
        this.V = b;
        this.W = obj;
    }

    @Override
    public final int getColumnsCount() {
        byte b = this.V;
        Object obj = this.W;
        switch (b) {
            case 0:
                return ((vk4) obj).s;
            default:
                return ((tk4) obj).d.s;
        }
    }
}
