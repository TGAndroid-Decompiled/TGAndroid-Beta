package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class sc8 implements he8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final vc8 d;

    public sc8(vc8 vc8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = vc8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final void b() {
        byte b = this.a;
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void j(Editable editable) {
        byte b = this.a;
        vc8 vc8Var = this.d;
        switch (b) {
            case 0:
                nw3 nw3Var = vc8Var.P;
                vc8Var.a = editable;
                nw3Var.setText(editable);
                return;
            default:
                nw3 nw3Var2 = vc8Var.P;
                vc8Var.a = editable;
                nw3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void q() {
        byte b = this.a;
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        vc8 vc8Var = this.d;
        switch (b) {
            case 0:
                vc8Var.removeSelfFromStack();
                if (!z) {
                    vc8Var.a0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                vc8Var.removeSelfFromStack();
                if (!z) {
                    vc8Var.a0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    private final void e() {
    }

    private final void f() {
    }
}
