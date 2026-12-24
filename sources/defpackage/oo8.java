package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class oo8 implements eq8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final ro8 d;

    public oo8(ro8 ro8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = ro8Var;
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
        ro8 ro8Var = this.d;
        switch (b) {
            case 0:
                ro8Var.removeSelfFromStack();
                if (!z) {
                    ro8Var.h0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                ro8Var.removeSelfFromStack();
                if (!z) {
                    ro8Var.h0(hashMap, arrayList, z2, i);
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
        ro8 ro8Var = this.d;
        switch (b) {
            case 0:
                g14 g14Var = ro8Var.S;
                ro8Var.a = editable;
                g14Var.setText(editable);
                return;
            default:
                g14 g14Var2 = ro8Var.S;
                ro8Var.a = editable;
                g14Var2.setText(editable);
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
