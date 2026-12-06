package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class ie8 implements xf8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final le8 d;

    public ie8(le8 le8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = le8Var;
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
        le8 le8Var = this.d;
        switch (b) {
            case 0:
                tw3 tw3Var = le8Var.P;
                le8Var.a = editable;
                tw3Var.setText(editable);
                return;
            default:
                tw3 tw3Var2 = le8Var.P;
                le8Var.a = editable;
                tw3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
    }

    @Override
    public final void q(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        le8 le8Var = this.d;
        switch (b) {
            case 0:
                le8Var.removeSelfFromStack();
                if (!z) {
                    le8Var.a0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                le8Var.removeSelfFromStack();
                if (!z) {
                    le8Var.a0(hashMap, arrayList, z2, i);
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
