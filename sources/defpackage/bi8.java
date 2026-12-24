package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class bi8 implements pj8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final ei8 d;

    public bi8(ei8 ei8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = ei8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void h() {
        byte b = this.a;
    }

    @Override
    public final void k(Editable editable) {
        byte b = this.a;
        ei8 ei8Var = this.d;
        switch (b) {
            case 0:
                nx3 nx3Var = ei8Var.P;
                ei8Var.a = editable;
                nx3Var.setText(editable);
                return;
            default:
                nx3 nx3Var2 = ei8Var.P;
                ei8Var.a = editable;
                nx3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void m() {
        byte b = this.a;
    }

    @Override
    public final void q(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        ei8 ei8Var = this.d;
        switch (b) {
            case 0:
                ei8Var.removeSelfFromStack();
                if (!z) {
                    ei8Var.a0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                ei8Var.removeSelfFromStack();
                if (!z) {
                    ei8Var.a0(hashMap, arrayList, z2, i);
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
