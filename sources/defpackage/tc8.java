package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class tc8 implements ie8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final wc8 d;

    public tc8(wc8 wc8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = wc8Var;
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
    public final void j(Editable editable) {
        byte b = this.a;
        wc8 wc8Var = this.d;
        switch (b) {
            case 0:
                ow3 ow3Var = wc8Var.P;
                wc8Var.a = editable;
                ow3Var.setText(editable);
                return;
            default:
                ow3 ow3Var2 = wc8Var.P;
                wc8Var.a = editable;
                ow3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void q() {
        byte b = this.a;
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        wc8 wc8Var = this.d;
        switch (b) {
            case 0:
                wc8Var.removeSelfFromStack();
                if (!z) {
                    wc8Var.a0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                wc8Var.removeSelfFromStack();
                if (!z) {
                    wc8Var.a0(hashMap, arrayList, z2, i);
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
