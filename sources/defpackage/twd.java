package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class twd extends jq4 implements l56 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final zh8 l0 = new zh8();

    @Override
    public final void A() {
        this.V = true;
        zh8 zh8Var = this.l0;
        zh8Var.a = (byte) 5;
        for (h56 h56Var : ((Map) zh8Var.b).values()) {
            h56Var.onDestroy();
        }
    }

    @Override
    public final void F() {
        this.V = true;
        zh8 zh8Var = this.l0;
        zh8Var.a = (byte) 3;
        for (h56 h56Var : ((Map) zh8Var.b).values()) {
            h56Var.onResume();
        }
    }

    @Override
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override
    public final void H() {
        this.V = true;
        zh8 zh8Var = this.l0;
        zh8Var.a = (byte) 2;
        for (h56 h56Var : ((Map) zh8Var.b).values()) {
            h56Var.onStart();
        }
    }

    @Override
    public final void I() {
        this.V = true;
        zh8 zh8Var = this.l0;
        zh8Var.a = (byte) 4;
        for (h56 h56Var : ((Map) zh8Var.b).values()) {
            h56Var.onStop();
        }
    }

    @Override
    public final void a(String str, h56 h56Var) {
        this.l0.a(str, h56Var);
    }

    @Override
    public final h56 b(Class cls, String str) {
        return (h56) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        for (h56 h56Var : ((Map) this.l0.b).values()) {
            h56Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        for (h56 h56Var : ((Map) this.l0.b).values()) {
            h56Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
