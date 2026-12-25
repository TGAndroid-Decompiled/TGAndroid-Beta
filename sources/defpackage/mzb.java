package defpackage;

import org.telegram.messenger.a;
public final class mzb implements p58, r58 {
    public final ozb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void g(t58 t58Var, int i) {
        ozb ozbVar = this.a;
        ozbVar.b();
        xwa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", xwa.n1).apply();
        ozbVar.invalidate();
        try {
            t58Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
