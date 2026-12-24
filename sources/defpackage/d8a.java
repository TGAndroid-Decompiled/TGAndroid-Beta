package defpackage;

import java.util.ArrayList;
public final class d8a implements m9a {
    public final e8a a;

    public d8a(e8a e8aVar) {
        this.a = e8aVar;
    }

    @Override
    public final void onRejoinRequested() {
        cn.g3(new hy9(this, (byte) 12));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        cn.g3(new hw9(this, arrayList, (byte) 19));
    }
}
