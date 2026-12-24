package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class ege extends ey4 implements lg6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final ov8 o0 = new ov8();

    @Override
    public final void A() {
        this.Y = true;
        ov8 ov8Var = this.o0;
        ov8Var.a = (byte) 5;
        for (hg6 hg6Var : ((Map) ov8Var.b).values()) {
            hg6Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.Y = true;
        ov8 ov8Var = this.o0;
        ov8Var.a = (byte) 3;
        for (hg6 hg6Var : ((Map) ov8Var.b).values()) {
            hg6Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override
    public final void H() {
        this.Y = true;
        ov8 ov8Var = this.o0;
        ov8Var.a = (byte) 2;
        for (hg6 hg6Var : ((Map) ov8Var.b).values()) {
            hg6Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.Y = true;
        ov8 ov8Var = this.o0;
        ov8Var.a = (byte) 4;
        for (hg6 hg6Var : ((Map) ov8Var.b).values()) {
            hg6Var.onStop();
        }
    }

    @Override
    public final void a(String str, hg6 hg6Var) {
        this.o0.a(str, hg6Var);
    }

    @Override
    public final hg6 b(Class cls, String str) {
        return (hg6) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (hg6 hg6Var : ((Map) this.o0.b).values()) {
            hg6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (hg6 hg6Var : ((Map) this.o0.b).values()) {
            hg6Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
