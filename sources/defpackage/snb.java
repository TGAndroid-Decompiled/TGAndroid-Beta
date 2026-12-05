package defpackage;

import org.telegram.messenger.a;
public final class snb implements lw7, nw7 {
    public final unb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void i(pw7 pw7Var, int i) {
        unb unbVar = this.a;
        unbVar.b();
        tla.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", tla.m1).apply();
        unbVar.invalidate();
        try {
            pw7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
