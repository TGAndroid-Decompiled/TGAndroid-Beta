package defpackage;

import org.telegram.messenger.voip.Instance;
public final class c8a implements Instance.OnStateUpdatedListener {
    public final e8a a;

    public c8a(e8a e8aVar) {
        this.a = e8aVar;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        tk4.b("[LivePlayer] connectionState = " + i);
        e8a e8aVar = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (e8aVar.J == z2) {
            return;
        }
        e8aVar.J = z2;
        cn.g3(new dn6(e8aVar, (byte) 3));
    }
}
