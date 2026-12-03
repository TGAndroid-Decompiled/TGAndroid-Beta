package defpackage;

import java.util.ArrayList;
public final class rv9 implements uw9 {
    public final tv9 a;

    public rv9(tv9 tv9Var) {
        this.a = tv9Var;
    }

    @Override
    public final void onRejoinRequested() {
        ol.d3(new ta9(this, (byte) 24));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        ol.d3(new zo9(this, arrayList, (byte) 15));
    }
}
