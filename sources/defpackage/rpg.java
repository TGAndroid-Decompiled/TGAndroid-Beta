package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class rpg extends zt4 implements ba6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final an8 o0 = new an8();

    @Override
    public final void A() {
        this.Y = true;
        an8 an8Var = this.o0;
        an8Var.a = (byte) 5;
        for (x96 x96Var : ((Map) an8Var.b).values()) {
            x96Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.Y = true;
        an8 an8Var = this.o0;
        an8Var.a = (byte) 3;
        for (x96 x96Var : ((Map) an8Var.b).values()) {
            x96Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override
    public final void H() {
        this.Y = true;
        an8 an8Var = this.o0;
        an8Var.a = (byte) 2;
        for (x96 x96Var : ((Map) an8Var.b).values()) {
            x96Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.Y = true;
        an8 an8Var = this.o0;
        an8Var.a = (byte) 4;
        for (x96 x96Var : ((Map) an8Var.b).values()) {
            x96Var.onStop();
        }
    }

    @Override
    public final void a(String str, x96 x96Var) {
        this.o0.a(str, x96Var);
    }

    @Override
    public final x96 b(Class cls, String str) {
        return (x96) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (x96 x96Var : ((Map) this.o0.b).values()) {
            x96Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (x96 x96Var : ((Map) this.o0.b).values()) {
            x96Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
