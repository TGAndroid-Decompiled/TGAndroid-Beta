package defpackage;

import org.telegram.messenger.voip.Instance;
public final class v7a implements Instance.OnStateUpdatedListener {
    public final x7a a;

    public v7a(x7a x7aVar) {
        this.a = x7aVar;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        mk4.b("[LivePlayer] connectionState = " + i);
        x7a x7aVar = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (x7aVar.J == z2) {
            return;
        }
        x7aVar.J = z2;
        an.h3(new wm6(x7aVar, (byte) 3));
    }
}
