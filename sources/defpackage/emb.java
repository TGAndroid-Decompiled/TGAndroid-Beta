package defpackage;

import org.telegram.messenger.a;
public final class emb implements av7, cv7 {
    public final gmb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void e(ev7 ev7Var, int i) {
        gmb gmbVar = this.a;
        gmbVar.b();
        lka.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", lka.m1).apply();
        gmbVar.invalidate();
        try {
            ev7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
