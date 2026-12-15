package defpackage;

import android.text.Layout;
import android.view.View;
public final class qt9 implements ep7 {
    public final rt9 a;
    public final vsb b;

    public qt9(rt9 rt9Var, vsb vsbVar) {
        this.a = rt9Var;
        this.b = vsbVar;
    }

    @Override
    public final Layout a() {
        usb usbVar = this.b.b;
        if (usbVar == null) {
            return null;
        }
        return usbVar.a();
    }

    @Override
    public final boolean e() {
        return this.a.N;
    }

    @Override
    public final View f() {
        return null;
    }

    @Override
    public final String g() {
        return this.a.M;
    }
}
