package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class bg8 implements qh8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final eg8 d;

    public bg8(eg8 eg8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = eg8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void g() {
        byte b = this.a;
    }

    @Override
    public final void h(Editable editable) {
        byte b = this.a;
        eg8 eg8Var = this.d;
        switch (b) {
            case 0:
                zx3 zx3Var = eg8Var.S;
                eg8Var.a = editable;
                zx3Var.setText(editable);
                return;
            default:
                zx3 zx3Var2 = eg8Var.S;
                eg8Var.a = editable;
                zx3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void j() {
        byte b = this.a;
    }

    @Override
    public final void m(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        eg8 eg8Var = this.d;
        switch (b) {
            case 0:
                eg8Var.removeSelfFromStack();
                if (!z) {
                    eg8Var.i0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                eg8Var.removeSelfFromStack();
                if (!z) {
                    eg8Var.i0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void e() {
    }
}
