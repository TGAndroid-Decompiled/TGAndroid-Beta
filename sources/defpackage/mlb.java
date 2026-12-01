package defpackage;

import org.telegram.messenger.a;
public final class mlb implements lu7, nu7 {
    public final olb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void e(pu7 pu7Var, int i) {
        olb olbVar = this.a;
        olbVar.b();
        wja.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", wja.n1).apply();
        olbVar.invalidate();
        try {
            pu7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
