package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class r98 implements hb8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final u98 d;

    public r98(u98 u98Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = u98Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final void C(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        u98 u98Var = this.d;
        switch (b) {
            case 0:
                u98Var.removeSelfFromStack();
                if (!z) {
                    u98Var.Y(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                u98Var.removeSelfFromStack();
                if (!z) {
                    u98Var.Y(hashMap, arrayList, z2, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void h() {
        byte b = this.a;
    }

    @Override
    public final void l(Editable editable) {
        byte b = this.a;
        u98 u98Var = this.d;
        switch (b) {
            case 0:
                su3 su3Var = u98Var.N;
                u98Var.a = editable;
                su3Var.setText(editable);
                return;
            default:
                su3 su3Var2 = u98Var.N;
                u98Var.a = editable;
                su3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void y() {
        byte b = this.a;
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
