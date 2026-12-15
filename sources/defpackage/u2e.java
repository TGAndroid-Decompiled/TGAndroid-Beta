package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class u2e extends bt4 implements t96 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final gn8 l0 = new gn8();

    @Override
    public final void A() {
        this.V = true;
        gn8 gn8Var = this.l0;
        gn8Var.a = (byte) 5;
        for (p96 p96Var : ((Map) gn8Var.b).values()) {
            p96Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        gn8 gn8Var = this.l0;
        gn8Var.a = (byte) 3;
        for (p96 p96Var : ((Map) gn8Var.b).values()) {
            p96Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        gn8 gn8Var = this.l0;
        gn8Var.a = (byte) 2;
        for (p96 p96Var : ((Map) gn8Var.b).values()) {
            p96Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        gn8 gn8Var = this.l0;
        gn8Var.a = (byte) 4;
        for (p96 p96Var : ((Map) gn8Var.b).values()) {
            p96Var.onStop();
        }
    }

    @Override
    public final void a(String str, p96 p96Var) {
        this.l0.a(str, p96Var);
    }

    @Override
    public final p96 b(Class cls, String str) {
        return (p96) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (p96 p96Var : ((Map) this.l0.b).values()) {
            p96Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (p96 p96Var : ((Map) this.l0.b).values()) {
            p96Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
