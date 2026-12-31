package defpackage;

import org.telegram.messenger.a;
public final class ljb implements rv7, tv7 {
    public final njb a;

    @Override
    public final String b(int i) {
        return this.a.n[i];
    }

    @Override
    public final void f(vv7 vv7Var, int i) {
        njb njbVar = this.a;
        njbVar.b();
        oia.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", oia.n1).apply();
        njbVar.invalidate();
        try {
            vv7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
