package defpackage;

import java.util.ArrayList;
public final class v6a implements x7a {
    public final x6a a;

    public v6a(x6a x6aVar) {
        this.a = x6aVar;
    }

    @Override
    public final void onRejoinRequested() {
        cm.f3(new w0a(this, (byte) 8));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        cm.f3(new ay9(this, arrayList, (byte) 17));
    }
}
