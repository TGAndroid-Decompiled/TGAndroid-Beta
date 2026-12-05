package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class be8 implements qf8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final ee8 d;

    public be8(ee8 ee8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = ee8Var;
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
    public final void l(Editable editable) {
        byte b = this.a;
        ee8 ee8Var = this.d;
        switch (b) {
            case 0:
                pw3 pw3Var = ee8Var.P;
                ee8Var.a = editable;
                pw3Var.setText(editable);
                return;
            default:
                pw3 pw3Var2 = ee8Var.P;
                ee8Var.a = editable;
                pw3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void p() {
        byte b = this.a;
    }

    @Override
    public final void r(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        ee8 ee8Var = this.d;
        switch (b) {
            case 0:
                ee8Var.removeSelfFromStack();
                if (!z) {
                    ee8Var.a0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                ee8Var.removeSelfFromStack();
                if (!z) {
                    ee8Var.a0(hashMap, arrayList, z2, i);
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
