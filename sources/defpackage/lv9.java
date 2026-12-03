package defpackage;

import java.util.ArrayList;
public final class lv9 implements uw9 {
    public final mv9 a;

    public lv9(mv9 mv9Var) {
        this.a = mv9Var;
    }

    @Override
    public final void onRejoinRequested() {
        ol.d3(new ta9(this, (byte) 23));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        ol.d3(new zo9(this, arrayList, (byte) 13));
    }
}
