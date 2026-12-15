package defpackage;

import org.telegram.messenger.a;
public final class kqb implements ky7, my7 {
    public final mqb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void k(oy7 oy7Var, int i) {
        mqb mqbVar = this.a;
        mqbVar.b();
        goa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", goa.n1).apply();
        mqbVar.invalidate();
        try {
            oy7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
