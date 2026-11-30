package defpackage;

import org.telegram.messenger.a;
public final class gkb implements gt7, it7 {
    public final ikb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void e(kt7 kt7Var, int i) {
        ikb ikbVar = this.a;
        ikbVar.b();
        qia.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", qia.n1).apply();
        ikbVar.invalidate();
        try {
            kt7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
