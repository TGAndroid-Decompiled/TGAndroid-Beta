package defpackage;

import android.text.Layout;
import android.view.View;
public final class h2a implements nw7 {
    public final i2a a;
    public final d3c b;

    public h2a(i2a i2aVar, d3c d3cVar) {
        this.a = i2aVar;
        this.b = d3cVar;
    }

    @Override
    public final Layout a() {
        c3c c3cVar = this.b.b;
        if (c3cVar == null) {
            return null;
        }
        return c3cVar.a();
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
