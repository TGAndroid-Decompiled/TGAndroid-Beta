package defpackage;

import java.util.Arrays;
import java.util.List;
public final class g11 extends h11 {
    public static final List c = Arrays.asList(new g11((byte) 2), new g11((byte) 3), new g11((byte) 4), new g11((byte) 1), new g11((byte) 0));
    public final byte b;

    public g11(byte b) {
        this.b = b;
    }

    public static g11 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (g11) list.get(i);
        }
        a95.i("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override
    public final float a() {
        return 1.0f;
    }

    @Override
    public final int d() {
        switch (this.b) {
            case 0:
                return 2131232539;
            case 1:
                return 2131232261;
            case 2:
                return 2131232540;
            case 3:
                return 2131232545;
            default:
                return 2131232547;
        }
    }

    @Override
    public final String h(int i) {
        if (i != 0 && i != 1) {
            if (i != 2) {
                return null;
            }
            return "brush";
        }
        return "shape";
    }

    public final int l() {
        switch (this.b) {
            case 0:
                return 2131232539;
            case 1:
                return 2131232262;
            case 2:
                return 2131232541;
            case 3:
                return 2131232546;
            default:
                return 2131232548;
        }
    }

    public final String m() {
        switch (this.b) {
            case 0:
                return ue6.M0(2131747390, null);
            case 1:
                return ue6.M0(2131747388, null);
            case 2:
                return ue6.M0(2131747387, null);
            case 3:
                return ue6.M0(2131747376, null);
            default:
                return ue6.M0(2131747375, null);
        }
    }

    public final int n() {
        switch (this.b) {
            case 0:
                return 4;
            case 1:
                return 3;
            case 2:
                return 0;
            case 3:
                return 1;
            default:
                return 2;
        }
    }
}
