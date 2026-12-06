package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class q0e extends ks4 implements s76 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final jl8 l0 = new jl8();

    @Override
    public final void A() {
        this.V = true;
        jl8 jl8Var = this.l0;
        jl8Var.a = (byte) 5;
        for (o76 o76Var : ((Map) jl8Var.b).values()) {
            o76Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        jl8 jl8Var = this.l0;
        jl8Var.a = (byte) 3;
        for (o76 o76Var : ((Map) jl8Var.b).values()) {
            o76Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        jl8 jl8Var = this.l0;
        jl8Var.a = (byte) 2;
        for (o76 o76Var : ((Map) jl8Var.b).values()) {
            o76Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        jl8 jl8Var = this.l0;
        jl8Var.a = (byte) 4;
        for (o76 o76Var : ((Map) jl8Var.b).values()) {
            o76Var.onStop();
        }
    }

    @Override
    public final void a(String str, o76 o76Var) {
        this.l0.a(str, o76Var);
    }

    @Override
    public final o76 b(Class cls, String str) {
        return (o76) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (o76 o76Var : ((Map) this.l0.b).values()) {
            o76Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (o76 o76Var : ((Map) this.l0.b).values()) {
            o76Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
