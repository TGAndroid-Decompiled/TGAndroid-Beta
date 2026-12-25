package defpackage;

import android.text.Layout;
import android.view.View;
public final class g1a implements zv7 {
    public final h1a a;
    public final x1c b;

    public g1a(h1a h1aVar, x1c x1cVar) {
        this.a = h1aVar;
        this.b = x1cVar;
    }

    @Override
    public final Layout a() {
        w1c w1cVar = this.b.b;
        if (w1cVar == null) {
            return null;
        }
        return w1cVar.a();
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
