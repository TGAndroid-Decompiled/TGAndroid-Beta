package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class nde extends ax4 implements cf6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final cu8 o0 = new cu8();

    @Override
    public final void A() {
        this.Y = true;
        cu8 cu8Var = this.o0;
        cu8Var.a = (byte) 5;
        for (ye6 ye6Var : ((Map) cu8Var.b).values()) {
            ye6Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.Y = true;
        cu8 cu8Var = this.o0;
        cu8Var.a = (byte) 3;
        for (ye6 ye6Var : ((Map) cu8Var.b).values()) {
            ye6Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override
    public final void H() {
        this.Y = true;
        cu8 cu8Var = this.o0;
        cu8Var.a = (byte) 2;
        for (ye6 ye6Var : ((Map) cu8Var.b).values()) {
            ye6Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.Y = true;
        cu8 cu8Var = this.o0;
        cu8Var.a = (byte) 4;
        for (ye6 ye6Var : ((Map) cu8Var.b).values()) {
            ye6Var.onStop();
        }
    }

    @Override
    public final void a(String str, ye6 ye6Var) {
        this.o0.a(str, ye6Var);
    }

    @Override
    public final ye6 b(Class cls, String str) {
        return (ye6) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (ye6 ye6Var : ((Map) this.o0.b).values()) {
            ye6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (ye6 ye6Var : ((Map) this.o0.b).values()) {
            ye6Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
