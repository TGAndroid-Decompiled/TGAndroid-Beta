package defpackage;

import java.util.ArrayList;
public final class us9 implements eu9 {
    public final vs9 a;

    public us9(vs9 vs9Var) {
        this.a = vs9Var;
    }

    @Override
    public final void onRejoinRequested() {
        hm.c3(new j89(this, (byte) 21));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        hm.c3(new op9(this, arrayList, (byte) 9));
    }
}
