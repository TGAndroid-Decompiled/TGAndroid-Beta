package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class nf8 implements ch8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final qf8 d;

    public nf8(qf8 qf8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = qf8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void g() {
        byte b = this.a;
    }

    @Override
    public final void k(Editable editable) {
        byte b = this.a;
        qf8 qf8Var = this.d;
        switch (b) {
            case 0:
                xw3 xw3Var = qf8Var.P;
                qf8Var.a = editable;
                xw3Var.setText(editable);
                return;
            default:
                xw3 xw3Var2 = qf8Var.P;
                qf8Var.a = editable;
                xw3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void v() {
        byte b = this.a;
    }

    @Override
    public final void z(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        qf8 qf8Var = this.d;
        switch (b) {
            case 0:
                qf8Var.removeSelfFromStack();
                if (!z) {
                    qf8Var.a0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                qf8Var.removeSelfFromStack();
                if (!z) {
                    qf8Var.a0(hashMap, arrayList, z2, i);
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

    private final void d() {
    }
}
