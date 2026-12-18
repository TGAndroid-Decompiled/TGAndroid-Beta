package defpackage;

import java.util.ArrayList;
public final class p6a implements x7a {
    public final q6a a;

    public p6a(q6a q6aVar) {
        this.a = q6aVar;
    }

    @Override
    public final void onRejoinRequested() {
        cm.f3(new w0a(this, (byte) 7));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        cm.f3(new ay9(this, arrayList, (byte) 15));
    }
}
