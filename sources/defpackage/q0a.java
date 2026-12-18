package defpackage;

import android.text.Layout;
import android.view.View;
public final class q0a implements cv7 {
    public final r0a a;
    public final c1c b;

    public q0a(r0a r0aVar, c1c c1cVar) {
        this.a = r0aVar;
        this.b = c1cVar;
    }

    @Override
    public final Layout a() {
        b1c b1cVar = this.b.b;
        if (b1cVar == null) {
            return null;
        }
        return b1cVar.a();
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
