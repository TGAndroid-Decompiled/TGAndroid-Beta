package defpackage;

import android.view.View;
import java.util.HashMap;
public abstract class qt2 {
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

    public final void q(eu2 eu2Var, tt2 tt2Var) {
        String str = (String) this.c;
        if (str != null && !str.isEmpty()) {
            tt2Var.b = (String) this.c;
        }
        HashMap hashMap = eu2Var.a;
        String str2 = tt2Var.a;
        if (!hashMap.containsKey(str2)) {
            if (eu2Var.b.add(tt2Var.e())) {
                hashMap.put(str2, tt2Var);
                return;
            } else {
                u95.o(tt2Var.e(), "Config storage key used twice: ");
                return;
            }
        }
        jnb.g(z00.i("Config key registered twice: ", str2));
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
        jnb.g("Config key without a name");
        return null;
    }

    public final void t(String str) {
        this.c = str;
    }
}
