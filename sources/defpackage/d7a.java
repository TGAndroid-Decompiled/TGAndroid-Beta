package defpackage;

import java.util.ArrayList;
public final class d7a implements m8a {
    public final e7a a;

    public d7a(e7a e7aVar) {
        this.a = e7aVar;
    }

    @Override
    public final void onRejoinRequested() {
        cn.g3(new ov9(this, (byte) 14));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        cn.g3(new qy9(this, arrayList, (byte) 15));
    }
}
