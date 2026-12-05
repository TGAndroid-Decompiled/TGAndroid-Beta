package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class m0e extends is4 implements n76 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final cl8 l0 = new cl8();

    @Override
    public final void A() {
        this.V = true;
        cl8 cl8Var = this.l0;
        cl8Var.a = (byte) 5;
        for (j76 j76Var : ((Map) cl8Var.b).values()) {
            j76Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        cl8 cl8Var = this.l0;
        cl8Var.a = (byte) 3;
        for (j76 j76Var : ((Map) cl8Var.b).values()) {
            j76Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        cl8 cl8Var = this.l0;
        cl8Var.a = (byte) 2;
        for (j76 j76Var : ((Map) cl8Var.b).values()) {
            j76Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        cl8 cl8Var = this.l0;
        cl8Var.a = (byte) 4;
        for (j76 j76Var : ((Map) cl8Var.b).values()) {
            j76Var.onStop();
        }
    }

    @Override
    public final void a(String str, j76 j76Var) {
        this.l0.a(str, j76Var);
    }

    @Override
    public final j76 b(Class cls, String str) {
        return (j76) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (j76 j76Var : ((Map) this.l0.b).values()) {
            j76Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (j76 j76Var : ((Map) this.l0.b).values()) {
            j76Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
