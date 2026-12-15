package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class mg8 implements ai8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final pg8 d;

    public mg8(pg8 pg8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = pg8Var;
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
        pg8 pg8Var = this.d;
        switch (b) {
            case 0:
                mx3 mx3Var = pg8Var.P;
                pg8Var.a = editable;
                mx3Var.setText(editable);
                return;
            default:
                mx3 mx3Var2 = pg8Var.P;
                pg8Var.a = editable;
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
        pg8 pg8Var = this.d;
        switch (b) {
            case 0:
                pg8Var.removeSelfFromStack();
                if (!z) {
                    pg8Var.b0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                pg8Var.removeSelfFromStack();
                if (!z) {
                    pg8Var.b0(hashMap, arrayList, z2, i);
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
