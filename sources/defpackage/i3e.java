package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class i3e extends et4 implements y96 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final mn8 l0 = new mn8();

    @Override
    public final void A() {
        this.V = true;
        mn8 mn8Var = this.l0;
        mn8Var.a = (byte) 5;
        for (u96 u96Var : ((Map) mn8Var.b).values()) {
            u96Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        mn8 mn8Var = this.l0;
        mn8Var.a = (byte) 3;
        for (u96 u96Var : ((Map) mn8Var.b).values()) {
            u96Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        mn8 mn8Var = this.l0;
        mn8Var.a = (byte) 2;
        for (u96 u96Var : ((Map) mn8Var.b).values()) {
            u96Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        mn8 mn8Var = this.l0;
        mn8Var.a = (byte) 4;
        for (u96 u96Var : ((Map) mn8Var.b).values()) {
            u96Var.onStop();
        }
    }

    @Override
    public final void a(String str, u96 u96Var) {
        this.l0.a(str, u96Var);
    }

    @Override
    public final u96 b(Class cls, String str) {
        return (u96) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (u96 u96Var : ((Map) this.l0.b).values()) {
            u96Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (u96 u96Var : ((Map) this.l0.b).values()) {
            u96Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
