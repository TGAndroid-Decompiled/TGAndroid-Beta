package defpackage;

import org.telegram.messenger.a;
public final class llb implements ku7, mu7 {
    public final nlb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void e(ou7 ou7Var, int i) {
        nlb nlbVar = this.a;
        nlbVar.b();
        vja.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", vja.n1).apply();
        nlbVar.invalidate();
        try {
            ou7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
