package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class j1e extends qs4 implements z86 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final qm8 l0 = new qm8();

    @Override
    public final void A() {
        this.V = true;
        qm8 qm8Var = this.l0;
        qm8Var.a = (byte) 5;
        for (v86 v86Var : ((Map) qm8Var.b).values()) {
            v86Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        qm8 qm8Var = this.l0;
        qm8Var.a = (byte) 3;
        for (v86 v86Var : ((Map) qm8Var.b).values()) {
            v86Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        qm8 qm8Var = this.l0;
        qm8Var.a = (byte) 2;
        for (v86 v86Var : ((Map) qm8Var.b).values()) {
            v86Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        qm8 qm8Var = this.l0;
        qm8Var.a = (byte) 4;
        for (v86 v86Var : ((Map) qm8Var.b).values()) {
            v86Var.onStop();
        }
    }

    @Override
    public final void a(String str, v86 v86Var) {
        this.l0.a(str, v86Var);
    }

    @Override
    public final v86 b(Class cls, String str) {
        return (v86) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (v86 v86Var : ((Map) this.l0.b).values()) {
            v86Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (v86 v86Var : ((Map) this.l0.b).values()) {
            v86Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
