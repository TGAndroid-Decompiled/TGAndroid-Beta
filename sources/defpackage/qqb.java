package defpackage;

import org.telegram.messenger.a;
public final class qqb implements ny7, py7 {
    public final sqb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void k(ry7 ry7Var, int i) {
        sqb sqbVar = this.a;
        sqbVar.b();
        joa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", joa.n1).apply();
        sqbVar.invalidate();
        try {
            ry7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
