package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class mtg extends au4 implements fa6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final so8 o0 = new so8();

    @Override
    public final void A() {
        this.Y = true;
        so8 so8Var = this.o0;
        so8Var.a = (byte) 5;
        for (ba6 ba6Var : ((Map) so8Var.b).values()) {
            ba6Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.Y = true;
        so8 so8Var = this.o0;
        so8Var.a = (byte) 3;
        for (ba6 ba6Var : ((Map) so8Var.b).values()) {
            ba6Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override
    public final void H() {
        this.Y = true;
        so8 so8Var = this.o0;
        so8Var.a = (byte) 2;
        for (ba6 ba6Var : ((Map) so8Var.b).values()) {
            ba6Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.Y = true;
        so8 so8Var = this.o0;
        so8Var.a = (byte) 4;
        for (ba6 ba6Var : ((Map) so8Var.b).values()) {
            ba6Var.onStop();
        }
    }

    @Override
    public final void a(String str, ba6 ba6Var) {
        this.o0.a(str, ba6Var);
    }

    @Override
    public final ba6 b(Class cls, String str) {
        return (ba6) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (ba6 ba6Var : ((Map) this.o0.b).values()) {
            ba6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (ba6 ba6Var : ((Map) this.o0.b).values()) {
            ba6Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
