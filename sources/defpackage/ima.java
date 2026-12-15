package defpackage;

import android.view.View;
public final class ima implements ov3 {
    public final byte a;
    public final int[] b;
    public final kv7 c;
    public final View d;

    public ima(kv7 kv7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = kv7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(jza jzaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                ((qna) kv7Var).F0((tna) view, iArr, f / 1000.0f);
                return;
            default:
                ((xma) kv7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
