package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class kzf extends yx4 implements dg6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final kv8 o0 = new kv8();

    @Override
    public final void A() {
        this.Y = true;
        kv8 kv8Var = this.o0;
        kv8Var.a = (byte) 5;
        for (zf6 zf6Var : ((Map) kv8Var.b).values()) {
            zf6Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.Y = true;
        kv8 kv8Var = this.o0;
        kv8Var.a = (byte) 3;
        for (zf6 zf6Var : ((Map) kv8Var.b).values()) {
            zf6Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override
    public final void H() {
        this.Y = true;
        kv8 kv8Var = this.o0;
        kv8Var.a = (byte) 2;
        for (zf6 zf6Var : ((Map) kv8Var.b).values()) {
            zf6Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.Y = true;
        kv8 kv8Var = this.o0;
        kv8Var.a = (byte) 4;
        for (zf6 zf6Var : ((Map) kv8Var.b).values()) {
            zf6Var.onStop();
        }
    }

    @Override
    public final void a(String str, zf6 zf6Var) {
        this.o0.a(str, zf6Var);
    }

    @Override
    public final zf6 b(Class cls, String str) {
        return (zf6) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (zf6 zf6Var : ((Map) this.o0.b).values()) {
            zf6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (zf6 zf6Var : ((Map) this.o0.b).values()) {
            zf6Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
