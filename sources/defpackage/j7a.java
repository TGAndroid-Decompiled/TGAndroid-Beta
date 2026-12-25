package defpackage;

import java.util.ArrayList;
public final class j7a implements m8a {
    public final l7a a;

    public j7a(l7a l7aVar) {
        this.a = l7aVar;
    }

    @Override
    public final void onRejoinRequested() {
        cn.g3(new ov9(this, (byte) 15));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        cn.g3(new qy9(this, arrayList, (byte) 17));
    }
}
