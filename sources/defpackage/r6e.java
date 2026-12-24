package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class r6e extends et4 implements ka6 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final cp8 l0 = new cp8();

    @Override
    public final void A() {
        this.V = true;
        cp8 cp8Var = this.l0;
        cp8Var.a = (byte) 5;
        for (ga6 ga6Var : ((Map) cp8Var.b).values()) {
            ga6Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        cp8 cp8Var = this.l0;
        cp8Var.a = (byte) 3;
        for (ga6 ga6Var : ((Map) cp8Var.b).values()) {
            ga6Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        cp8 cp8Var = this.l0;
        cp8Var.a = (byte) 2;
        for (ga6 ga6Var : ((Map) cp8Var.b).values()) {
            ga6Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        cp8 cp8Var = this.l0;
        cp8Var.a = (byte) 4;
        for (ga6 ga6Var : ((Map) cp8Var.b).values()) {
            ga6Var.onStop();
        }
    }

    @Override
    public final void a(String str, ga6 ga6Var) {
        this.l0.a(str, ga6Var);
    }

    @Override
    public final ga6 b(Class cls, String str) {
        return (ga6) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (ga6 ga6Var : ((Map) this.l0.b).values()) {
            ga6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (ga6 ga6Var : ((Map) this.l0.b).values()) {
            ga6Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
