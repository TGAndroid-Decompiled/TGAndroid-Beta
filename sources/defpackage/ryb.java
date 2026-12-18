package defpackage;

import org.telegram.messenger.a;
public final class ryb implements o48, q48 {
    public final tyb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void h(s48 s48Var, int i) {
        tyb tybVar = this.a;
        tybVar.b();
        hwa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", hwa.n1).apply();
        tybVar.invalidate();
        try {
            s48Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
