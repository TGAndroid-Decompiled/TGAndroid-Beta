package defpackage;

import android.view.View;
public final class ria implements tu3 {
    public final byte a;
    public final int[] b;
    public final as7 c;
    public final View d;

    public ria(as7 as7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = as7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                ((zja) as7Var).F0((cka) view, iArr, f / 1000.0f);
                return;
            default:
                ((hja) as7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
