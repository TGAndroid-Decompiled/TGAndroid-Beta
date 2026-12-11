package defpackage;

import java.util.ArrayList;
public final class sx9 implements az9 {
    public final tx9 a;

    public sx9(tx9 tx9Var) {
        this.a = tx9Var;
    }

    @Override
    public final void onRejoinRequested() {
        am.f3(new mw9(this, (byte) 2));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        am.f3(new nx9(this, arrayList, (byte) 1));
    }
}
