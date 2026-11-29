package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class ca8 implements qb8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final fa8 d;

    public ca8(fa8 fa8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = fa8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void k() {
        byte b = this.a;
    }

    @Override
    public final void l(Editable editable) {
        byte b = this.a;
        fa8 fa8Var = this.d;
        switch (b) {
            case 0:
                qv3 qv3Var = fa8Var.P;
                fa8Var.a = editable;
                qv3Var.setText(editable);
                return;
            default:
                qv3 qv3Var2 = fa8Var.P;
                fa8Var.a = editable;
                qv3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void p() {
        byte b = this.a;
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        fa8 fa8Var = this.d;
        switch (b) {
            case 0:
                fa8Var.removeSelfFromStack();
                if (!z) {
                    fa8Var.a0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                fa8Var.removeSelfFromStack();
                if (!z) {
                    fa8Var.a0(hashMap, arrayList, z2, i);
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
