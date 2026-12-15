package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class e3e extends dt4 implements v96 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final jn8 l0 = new jn8();

    @Override
    public final void A() {
        this.V = true;
        jn8 jn8Var = this.l0;
        jn8Var.a = (byte) 5;
        for (r96 r96Var : ((Map) jn8Var.b).values()) {
            r96Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        jn8 jn8Var = this.l0;
        jn8Var.a = (byte) 3;
        for (r96 r96Var : ((Map) jn8Var.b).values()) {
            r96Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        jn8 jn8Var = this.l0;
        jn8Var.a = (byte) 2;
        for (r96 r96Var : ((Map) jn8Var.b).values()) {
            r96Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        jn8 jn8Var = this.l0;
        jn8Var.a = (byte) 4;
        for (r96 r96Var : ((Map) jn8Var.b).values()) {
            r96Var.onStop();
        }
    }

    @Override
    public final void a(String str, r96 r96Var) {
        this.l0.a(str, r96Var);
    }

    @Override
    public final r96 b(Class cls, String str) {
        return (r96) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (r96 r96Var : ((Map) this.l0.b).values()) {
            r96Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (r96 r96Var : ((Map) this.l0.b).values()) {
            r96Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
