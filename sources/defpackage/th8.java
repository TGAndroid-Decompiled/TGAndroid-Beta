package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class th8 implements ij8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final wh8 d;

    public th8(wh8 wh8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = wh8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void g() {
        byte b = this.a;
    }

    @Override
    public final void h(Editable editable) {
        byte b = this.a;
        wh8 wh8Var = this.d;
        switch (b) {
            case 0:
                ay3 ay3Var = wh8Var.S;
                wh8Var.a = editable;
                ay3Var.setText(editable);
                return;
            default:
                ay3 ay3Var2 = wh8Var.S;
                wh8Var.a = editable;
                ay3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void j() {
        byte b = this.a;
    }

    @Override
    public final void n(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        wh8 wh8Var = this.d;
        switch (b) {
            case 0:
                wh8Var.removeSelfFromStack();
                if (!z) {
                    wh8Var.i0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                wh8Var.removeSelfFromStack();
                if (!z) {
                    wh8Var.i0(hashMap, arrayList, z2, i);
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
