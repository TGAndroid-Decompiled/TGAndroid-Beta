package defpackage;

import org.telegram.messenger.a;
public final class dqb implements hy7, jy7 {
    public final fqb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void k(ly7 ly7Var, int i) {
        fqb fqbVar = this.a;
        fqbVar.b();
        doa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", doa.n1).apply();
        fqbVar.invalidate();
        try {
            ly7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
