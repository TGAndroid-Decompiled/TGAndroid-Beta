package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class cn8 implements qo8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final fn8 d;

    public cn8(fn8 fn8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = fn8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final void J() {
        byte b = this.a;
    }

    @Override
    public final void N(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        fn8 fn8Var = this.d;
        switch (b) {
            case 0:
                fn8Var.removeSelfFromStack();
                if (!z) {
                    fn8Var.h0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                fn8Var.removeSelfFromStack();
                if (!z) {
                    fn8Var.h0(hashMap, arrayList, z2, i);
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
    public final void q() {
        byte b = this.a;
    }

    @Override
    public final void t(Editable editable) {
        byte b = this.a;
        fn8 fn8Var = this.d;
        switch (b) {
            case 0:
                yz3 yz3Var = fn8Var.S;
                fn8Var.a = editable;
                yz3Var.setText(editable);
                return;
            default:
                yz3 yz3Var2 = fn8Var.S;
                fn8Var.a = editable;
                yz3Var2.setText(editable);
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
