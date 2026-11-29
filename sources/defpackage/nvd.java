package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class nvd extends jq4 implements d56 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final ah8 l0 = new ah8();

    @Override
    public final void A() {
        this.V = true;
        ah8 ah8Var = this.l0;
        ah8Var.a = (byte) 5;
        for (z46 z46Var : ((Map) ah8Var.b).values()) {
            z46Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        ah8 ah8Var = this.l0;
        ah8Var.a = (byte) 3;
        for (z46 z46Var : ((Map) ah8Var.b).values()) {
            z46Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        ah8 ah8Var = this.l0;
        ah8Var.a = (byte) 2;
        for (z46 z46Var : ((Map) ah8Var.b).values()) {
            z46Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        ah8 ah8Var = this.l0;
        ah8Var.a = (byte) 4;
        for (z46 z46Var : ((Map) ah8Var.b).values()) {
            z46Var.onStop();
        }
    }

    @Override
    public final void a(String str, z46 z46Var) {
        this.l0.a(str, z46Var);
    }

    @Override
    public final z46 b(Class cls, String str) {
        return (z46) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (z46 z46Var : ((Map) this.l0.b).values()) {
            z46Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (z46 z46Var : ((Map) this.l0.b).values()) {
            z46Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
