package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class kg8 implements yh8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final ng8 d;

    public kg8(ng8 ng8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = ng8Var;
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
        ng8 ng8Var = this.d;
        switch (b) {
            case 0:
                mx3 mx3Var = ng8Var.P;
                ng8Var.a = editable;
                mx3Var.setText(editable);
                return;
            default:
                mx3 mx3Var2 = ng8Var.P;
                ng8Var.a = editable;
                mx3Var2.setText(editable);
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
        ng8 ng8Var = this.d;
        switch (b) {
            case 0:
                ng8Var.removeSelfFromStack();
                if (!z) {
                    ng8Var.b0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                ng8Var.removeSelfFromStack();
                if (!z) {
                    ng8Var.b0(hashMap, arrayList, z2, i);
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
