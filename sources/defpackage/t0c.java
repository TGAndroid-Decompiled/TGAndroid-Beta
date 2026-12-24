package defpackage;

import org.telegram.messenger.a;
public final class t0c implements d68, f68 {
    public final v0c a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void g(h68 h68Var, int i) {
        v0c v0cVar = this.a;
        v0cVar.b();
        yxa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", yxa.n1).apply();
        v0cVar.invalidate();
        try {
            h68Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
