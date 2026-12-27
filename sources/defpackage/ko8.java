package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class ko8 implements zp8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final no8 d;

    public ko8(no8 no8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = no8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final void Q() {
        byte b = this.a;
    }

    @Override
    public final void U(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        no8 no8Var = this.d;
        switch (b) {
            case 0:
                no8Var.removeSelfFromStack();
                if (!z) {
                    no8Var.i0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                no8Var.removeSelfFromStack();
                if (!z) {
                    no8Var.i0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean g() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void u() {
        byte b = this.a;
    }

    @Override
    public final void x(Editable editable) {
        byte b = this.a;
        no8 no8Var = this.d;
        switch (b) {
            case 0:
                b14 b14Var = no8Var.S;
                no8Var.a = editable;
                b14Var.setText(editable);
                return;
            default:
                b14 b14Var2 = no8Var.S;
                no8Var.a = editable;
                b14Var2.setText(editable);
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
