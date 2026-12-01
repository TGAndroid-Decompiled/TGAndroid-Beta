package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class cc8 implements rd8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final fc8 d;

    public cc8(fc8 fc8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = fc8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final void b() {
        byte b = this.a;
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void h(Editable editable) {
        byte b = this.a;
        fc8 fc8Var = this.d;
        switch (b) {
            case 0:
                uv3 uv3Var = fc8Var.P;
                fc8Var.a = editable;
                uv3Var.setText(editable);
                return;
            default:
                uv3 uv3Var2 = fc8Var.P;
                fc8Var.a = editable;
                uv3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        fc8 fc8Var = this.d;
        switch (b) {
            case 0:
                fc8Var.removeSelfFromStack();
                if (!z) {
                    fc8Var.Z(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                fc8Var.removeSelfFromStack();
                if (!z) {
                    fc8Var.Z(hashMap, arrayList, z2, i);
                    return;
                }
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    private final void e() {
    }

    private final void f() {
    }
}
