package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class g3e extends et4 implements w96 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final kn8 l0 = new kn8();

    @Override
    public final void A() {
        this.V = true;
        kn8 kn8Var = this.l0;
        kn8Var.a = (byte) 5;
        for (s96 s96Var : ((Map) kn8Var.b).values()) {
            s96Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        kn8 kn8Var = this.l0;
        kn8Var.a = (byte) 3;
        for (s96 s96Var : ((Map) kn8Var.b).values()) {
            s96Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        kn8 kn8Var = this.l0;
        kn8Var.a = (byte) 2;
        for (s96 s96Var : ((Map) kn8Var.b).values()) {
            s96Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        kn8 kn8Var = this.l0;
        kn8Var.a = (byte) 4;
        for (s96 s96Var : ((Map) kn8Var.b).values()) {
            s96Var.onStop();
        }
    }

    @Override
    public final void a(String str, s96 s96Var) {
        this.l0.a(str, s96Var);
    }

    @Override
    public final s96 b(Class cls, String str) {
        return (s96) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (s96 s96Var : ((Map) this.l0.b).values()) {
            s96Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (s96 s96Var : ((Map) this.l0.b).values()) {
            s96Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
