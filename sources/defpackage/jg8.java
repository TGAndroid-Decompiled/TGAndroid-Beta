package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class jg8 implements xh8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final mg8 d;

    public jg8(mg8 mg8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = mg8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void h() {
        byte b = this.a;
    }

    @Override
    public final void i(Editable editable) {
        byte b = this.a;
        mg8 mg8Var = this.d;
        switch (b) {
            case 0:
                lx3 lx3Var = mg8Var.P;
                mg8Var.a = editable;
                lx3Var.setText(editable);
                return;
            default:
                lx3 lx3Var2 = mg8Var.P;
                mg8Var.a = editable;
                lx3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void j() {
        byte b = this.a;
    }

    @Override
    public final void l(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        mg8 mg8Var = this.d;
        switch (b) {
            case 0:
                mg8Var.removeSelfFromStack();
                if (!z) {
                    mg8Var.b0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                mg8Var.removeSelfFromStack();
                if (!z) {
                    mg8Var.b0(hashMap, arrayList, z2, i);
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
