package defpackage;

import org.telegram.messenger.a;
public final class oqb implements ly7, ny7 {
    public final qqb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void k(py7 py7Var, int i) {
        qqb qqbVar = this.a;
        qqbVar.b();
        hoa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", hoa.n1).apply();
        qqbVar.invalidate();
        try {
            py7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
