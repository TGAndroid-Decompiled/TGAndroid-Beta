package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class dc8 implements sd8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final gc8 d;

    public dc8(gc8 gc8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = gc8Var;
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
        gc8 gc8Var = this.d;
        switch (b) {
            case 0:
                tv3 tv3Var = gc8Var.P;
                gc8Var.a = editable;
                tv3Var.setText(editable);
                return;
            default:
                tv3 tv3Var2 = gc8Var.P;
                gc8Var.a = editable;
                tv3Var2.setText(editable);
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
        gc8 gc8Var = this.d;
        switch (b) {
            case 0:
                gc8Var.removeSelfFromStack();
                if (!z) {
                    gc8Var.a0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                gc8Var.removeSelfFromStack();
                if (!z) {
                    gc8Var.a0(hashMap, arrayList, z2, i);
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
