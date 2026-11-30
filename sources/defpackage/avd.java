package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class avd extends eq4 implements i46 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final rg8 l0 = new rg8();

    @Override
    public final void A() {
        this.V = true;
        rg8 rg8Var = this.l0;
        rg8Var.a = (byte) 5;
        for (e46 e46Var : ((Map) rg8Var.b).values()) {
            e46Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        rg8 rg8Var = this.l0;
        rg8Var.a = (byte) 3;
        for (e46 e46Var : ((Map) rg8Var.b).values()) {
            e46Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        rg8 rg8Var = this.l0;
        rg8Var.a = (byte) 2;
        for (e46 e46Var : ((Map) rg8Var.b).values()) {
            e46Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        rg8 rg8Var = this.l0;
        rg8Var.a = (byte) 4;
        for (e46 e46Var : ((Map) rg8Var.b).values()) {
            e46Var.onStop();
        }
    }

    @Override
    public final void a(String str, e46 e46Var) {
        this.l0.a(str, e46Var);
    }

    @Override
    public final e46 b(Class cls, String str) {
        return (e46) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (e46 e46Var : ((Map) this.l0.b).values()) {
            e46Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (e46 e46Var : ((Map) this.l0.b).values()) {
            e46Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
