package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class a1h extends mr4 implements u66 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final yj8 o0 = new yj8();

    @Override
    public final void A() {
        this.Y = true;
        yj8 yj8Var = this.o0;
        yj8Var.a = (byte) 5;
        for (q66 q66Var : ((Map) yj8Var.b).values()) {
            q66Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.Y = true;
        yj8 yj8Var = this.o0;
        yj8Var.a = (byte) 3;
        for (q66 q66Var : ((Map) yj8Var.b).values()) {
            q66Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override
    public final void H() {
        this.Y = true;
        yj8 yj8Var = this.o0;
        yj8Var.a = (byte) 2;
        for (q66 q66Var : ((Map) yj8Var.b).values()) {
            q66Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.Y = true;
        yj8 yj8Var = this.o0;
        yj8Var.a = (byte) 4;
        for (q66 q66Var : ((Map) yj8Var.b).values()) {
            q66Var.onStop();
        }
    }

    @Override
    public final void a(String str, q66 q66Var) {
        this.o0.a(str, q66Var);
    }

    @Override
    public final q66 b(Class cls, String str) {
        return (q66) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (q66 q66Var : ((Map) this.o0.b).values()) {
            q66Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (q66 q66Var : ((Map) this.o0.b).values()) {
            q66Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
