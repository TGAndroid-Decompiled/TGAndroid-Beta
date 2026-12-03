package defpackage;

import org.telegram.messenger.a;
public final class fmb implements bv7, dv7 {
    public final hmb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void e(fv7 fv7Var, int i) {
        hmb hmbVar = this.a;
        hmbVar.b();
        mka.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", mka.m1).apply();
        hmbVar.invalidate();
        try {
            fv7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
