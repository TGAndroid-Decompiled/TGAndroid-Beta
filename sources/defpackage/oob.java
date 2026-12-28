package defpackage;

import org.telegram.messenger.a;
public final class oob implements sy7, uy7 {
    public final qob a;

    @Override
    public final String b(int i) {
        return this.a.n[i];
    }

    @Override
    public final void f(wy7 wy7Var, int i) {
        qob qobVar = this.a;
        qobVar.b();
        fna.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", fna.n1).apply();
        qobVar.invalidate();
        try {
            wy7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
