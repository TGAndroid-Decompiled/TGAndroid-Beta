package defpackage;

import org.telegram.messenger.a;
public final class ilb implements hu7, ju7 {
    public final klb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void e(lu7 lu7Var, int i) {
        klb klbVar = this.a;
        klbVar.b();
        sja.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", sja.n1).apply();
        klbVar.invalidate();
        try {
            lu7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
