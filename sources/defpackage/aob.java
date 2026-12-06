package defpackage;

import org.telegram.messenger.a;
public final class aob implements sw7, uw7 {
    public final cob a;

    @Override
    public final String d(int i) {
        return this.a.n[i];
    }

    @Override
    public final void h(ww7 ww7Var, int i) {
        cob cobVar = this.a;
        cobVar.b();
        fma.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", fma.m1).apply();
        cobVar.invalidate();
        try {
            ww7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
