package defpackage;

import java.util.ArrayList;
public final class j8a implements m9a {
    public final l8a a;

    public j8a(l8a l8aVar) {
        this.a = l8aVar;
    }

    @Override
    public final void onRejoinRequested() {
        cn.g3(new hy9(this, (byte) 13));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        cn.g3(new hw9(this, arrayList, (byte) 21));
    }
}
