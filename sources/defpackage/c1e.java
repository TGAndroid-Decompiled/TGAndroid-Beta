package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class c1e extends os4 implements x86 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final gm8 l0 = new gm8();

    @Override
    public final void A() {
        this.V = true;
        gm8 gm8Var = this.l0;
        gm8Var.a = (byte) 5;
        for (t86 t86Var : ((Map) gm8Var.b).values()) {
            t86Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        gm8 gm8Var = this.l0;
        gm8Var.a = (byte) 3;
        for (t86 t86Var : ((Map) gm8Var.b).values()) {
            t86Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        gm8 gm8Var = this.l0;
        gm8Var.a = (byte) 2;
        for (t86 t86Var : ((Map) gm8Var.b).values()) {
            t86Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        gm8 gm8Var = this.l0;
        gm8Var.a = (byte) 4;
        for (t86 t86Var : ((Map) gm8Var.b).values()) {
            t86Var.onStop();
        }
    }

    @Override
    public final void a(String str, t86 t86Var) {
        this.l0.a(str, t86Var);
    }

    @Override
    public final t86 b(Class cls, String str) {
        return (t86) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (t86 t86Var : ((Map) this.l0.b).values()) {
            t86Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (t86 t86Var : ((Map) this.l0.b).values()) {
            t86Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
