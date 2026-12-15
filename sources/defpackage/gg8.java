package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class gg8 implements uh8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final jg8 d;

    public gg8(jg8 jg8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = jg8Var;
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
        jg8 jg8Var = this.d;
        switch (b) {
            case 0:
                jx3 jx3Var = jg8Var.P;
                jg8Var.a = editable;
                jx3Var.setText(editable);
                return;
            default:
                jx3 jx3Var2 = jg8Var.P;
                jg8Var.a = editable;
                jx3Var2.setText(editable);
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
        jg8 jg8Var = this.d;
        switch (b) {
            case 0:
                jg8Var.removeSelfFromStack();
                if (!z) {
                    jg8Var.b0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                jg8Var.removeSelfFromStack();
                if (!z) {
                    jg8Var.b0(hashMap, arrayList, z2, i);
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
