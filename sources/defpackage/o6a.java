package defpackage;

import org.telegram.messenger.voip.Instance;
public final class o6a implements Instance.OnStateUpdatedListener {
    public final q6a a;

    public o6a(q6a q6aVar) {
        this.a = q6aVar;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        pj4.b("[LivePlayer] connectionState = " + i);
        q6a q6aVar = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (q6aVar.J == z2) {
            return;
        }
        q6aVar.J = z2;
        cm.f3(new ul6(q6aVar, (byte) 3));
    }
}
