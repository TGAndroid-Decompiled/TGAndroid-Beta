package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class on8 implements ep8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final rn8 d;

    public on8(rn8 rn8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = rn8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final void I() {
        byte b = this.a;
    }

    @Override
    public final void L(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        rn8 rn8Var = this.d;
        switch (b) {
            case 0:
                rn8Var.removeSelfFromStack();
                if (!z) {
                    rn8Var.h0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                rn8Var.removeSelfFromStack();
                if (!z) {
                    rn8Var.h0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void n() {
        byte b = this.a;
    }

    @Override
    public final void s(Editable editable) {
        byte b = this.a;
        rn8 rn8Var = this.d;
        switch (b) {
            case 0:
                e14 e14Var = rn8Var.S;
                rn8Var.a = editable;
                e14Var.setText(editable);
                return;
            default:
                e14 e14Var2 = rn8Var.S;
                rn8Var.a = editable;
                e14Var2.setText(editable);
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
