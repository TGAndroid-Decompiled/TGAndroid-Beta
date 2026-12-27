package defpackage;

import java.util.ArrayList;
public final class c8a implements e9a {
    public final e8a a;

    public c8a(e8a e8aVar) {
        this.a = e8aVar;
    }

    @Override
    public final void onRejoinRequested() {
        an.h3(new ay9(this, (byte) 13));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        an.h3(new wy9(this, arrayList, (byte) 19));
    }
}
