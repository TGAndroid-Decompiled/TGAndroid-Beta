package defpackage;

import java.util.ArrayList;
public final class c1a implements e2a {
    public final e1a a;

    public c1a(e1a e1aVar) {
        this.a = e1aVar;
    }

    @Override
    public final void onRejoinRequested() {
        bm.g3(new gx9(this, (byte) 6));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.g3(new ay9(this, arrayList, (byte) 9));
    }
}
