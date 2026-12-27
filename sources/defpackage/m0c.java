package defpackage;

import org.telegram.messenger.a;
public final class m0c implements y58, a68 {
    public final o0c a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void f(c68 c68Var, int i) {
        o0c o0cVar = this.a;
        o0cVar.b();
        pxa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", pxa.n1).apply();
        o0cVar.invalidate();
        try {
            c68Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
