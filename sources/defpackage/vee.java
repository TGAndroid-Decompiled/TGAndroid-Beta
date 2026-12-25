package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class vee extends cy4 implements ig6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final ou8 o0 = new ou8();

    @Override
    public final void A() {
        this.Y = true;
        ou8 ou8Var = this.o0;
        ou8Var.a = (byte) 5;
        for (eg6 eg6Var : ((Map) ou8Var.b).values()) {
            eg6Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.Y = true;
        ou8 ou8Var = this.o0;
        ou8Var.a = (byte) 3;
        for (eg6 eg6Var : ((Map) ou8Var.b).values()) {
            eg6Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override
    public final void H() {
        this.Y = true;
        ou8 ou8Var = this.o0;
        ou8Var.a = (byte) 2;
        for (eg6 eg6Var : ((Map) ou8Var.b).values()) {
            eg6Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.Y = true;
        ou8 ou8Var = this.o0;
        ou8Var.a = (byte) 4;
        for (eg6 eg6Var : ((Map) ou8Var.b).values()) {
            eg6Var.onStop();
        }
    }

    @Override
    public final void a(String str, eg6 eg6Var) {
        this.o0.a(str, eg6Var);
    }

    @Override
    public final eg6 b(Class cls, String str) {
        return (eg6) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (eg6 eg6Var : ((Map) this.o0.b).values()) {
            eg6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (eg6 eg6Var : ((Map) this.o0.b).values()) {
            eg6Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
