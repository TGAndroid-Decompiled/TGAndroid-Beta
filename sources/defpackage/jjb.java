package defpackage;

import org.telegram.messenger.a;
public final class jjb implements js7, ls7 {
    public final ljb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void e(ns7 ns7Var, int i) {
        ljb ljbVar = this.a;
        ljbVar.b();
        rha.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", rha.n1).apply();
        ljbVar.invalidate();
        try {
            ns7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
