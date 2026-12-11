package defpackage;

import org.telegram.messenger.a;
public final class sob implements kx7, mx7 {
    public final uob a;

    @Override
    public final String d(int i) {
        return this.a.n[i];
    }

    @Override
    public final void i(ox7 ox7Var, int i) {
        uob uobVar = this.a;
        uobVar.b();
        uma.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", uma.m1).apply();
        uobVar.invalidate();
        try {
            ox7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
