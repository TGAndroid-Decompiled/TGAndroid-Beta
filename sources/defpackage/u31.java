package defpackage;

import java.util.Arrays;
import java.util.List;
public final class u31 extends v31 {
    public static final List c = Arrays.asList(new u31((byte) 2), new u31((byte) 3), new u31((byte) 4), new u31((byte) 1), new u31((byte) 0));
    public final byte b;

    public u31(byte b) {
        this.b = b;
    }

    public static u31 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (u31) list.get(i);
        }
        ff5.k("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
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
                return 2131232550;
            case 1:
                return 2131232268;
            case 2:
                return 2131232551;
            case 3:
                return 2131232556;
            default:
                return 2131232558;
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
                return 2131232550;
            case 1:
                return 2131232269;
            case 2:
                return 2131232552;
            case 3:
                return 2131232557;
            default:
                return 2131232559;
        }
    }

    public final String m() {
        switch (this.b) {
            case 0:
                return xo6.M0(2131747238, null);
            case 1:
                return xo6.M0(2131747236, null);
            case 2:
                return xo6.M0(2131747235, null);
            case 3:
                return xo6.M0(2131747224, null);
            default:
                return xo6.M0(2131747223, null);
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
