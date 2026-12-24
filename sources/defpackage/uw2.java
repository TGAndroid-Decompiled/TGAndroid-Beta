package defpackage;

import android.view.View;
import java.util.HashMap;
public abstract class uw2 {
    public int a = 1;
    public Object b;
    public Object c;

    public abstract int a(View view);

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l(View view);

    public abstract int m(View view);

    public final void n() {
        this.a = 2;
    }

    public final void o(String str) {
        this.b = str;
    }

    public abstract void p(int i);

    public final void q(ix2 ix2Var, xw2 xw2Var) {
        String str = (String) this.c;
        if (str != null && !str.isEmpty()) {
            xw2Var.b = (String) this.c;
        }
        HashMap hashMap = ix2Var.a;
        String str2 = xw2Var.a;
        if (!hashMap.containsKey(str2)) {
            if (ix2Var.b.add(xw2Var.e())) {
                hashMap.put(str2, xw2Var);
                return;
            } else {
                ff5.p(xw2Var.e(), "Config storage key used twice: ");
                return;
            }
        }
        w5c.h(y50.i("Config key registered twice: ", str2));
    }

    public final void r(boolean z, Number number) {
        if (z) {
            return;
        }
        String s = s();
        throw new IllegalStateException("Config key " + s + ": default " + number + " is outside its range");
    }

    public final String s() {
        String str = (String) this.b;
        if (str != null && !str.isEmpty()) {
            return (String) this.b;
        }
        w5c.h("Config key without a name");
        return null;
    }

    public final void t(String str) {
        this.c = str;
    }
}
