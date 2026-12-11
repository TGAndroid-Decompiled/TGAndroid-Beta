package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
public final class ef8 implements tg8 {
    public final byte a;
    public final HashMap b;
    public final ArrayList c;
    public final hf8 d;

    public ef8(hf8 hf8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = hf8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void g() {
        byte b = this.a;
    }

    @Override
    public final void k(Editable editable) {
        byte b = this.a;
        hf8 hf8Var = this.d;
        switch (b) {
            case 0:
                vw3 vw3Var = hf8Var.P;
                hf8Var.a = editable;
                vw3Var.setText(editable);
                return;
            default:
                vw3 vw3Var2 = hf8Var.P;
                hf8Var.a = editable;
                vw3Var2.setText(editable);
                return;
        }
    }

    @Override
    public final void p() {
        byte b = this.a;
    }

    @Override
    public final void q(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        hf8 hf8Var = this.d;
        switch (b) {
            case 0:
                hf8Var.removeSelfFromStack();
                if (!z) {
                    hf8Var.b0(hashMap, arrayList, z2, i);
                    return;
                }
                return;
            default:
                hf8Var.removeSelfFromStack();
                if (!z) {
                    hf8Var.b0(hashMap, arrayList, z2, i);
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
