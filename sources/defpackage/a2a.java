package defpackage;

import android.text.Layout;
import android.view.View;
public final class a2a implements jw7 {
    public final b2a a;
    public final imd b;

    public a2a(b2a b2aVar, imd imdVar) {
        this.a = b2aVar;
        this.b = imdVar;
    }

    @Override
    public final Layout a() {
        hmd hmdVar = this.b.b;
        if (hmdVar == null) {
            return null;
        }
        return hmdVar.a();
    }

    @Override
    public final boolean e() {
        return this.a.Q;
    }

    @Override
    public final View f() {
        return null;
    }

    @Override
    public final String g() {
        return this.a.P;
    }
}
