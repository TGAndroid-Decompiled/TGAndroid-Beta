package defpackage;

import java.util.Arrays;
import java.util.List;
public final class b21 extends c21 {
    public static final List c = Arrays.asList(new b21((byte) 2), new b21((byte) 3), new b21((byte) 4), new b21((byte) 1), new b21((byte) 0));
    public final byte b;

    public b21(byte b) {
        this.b = b;
    }

    public static b21 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (b21) list.get(i);
        }
        c85.l("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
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
                return rf6.M0(2131747208, null);
            case 1:
                return rf6.M0(2131747206, null);
            case 2:
                return rf6.M0(2131747205, null);
            case 3:
                return rf6.M0(2131747194, null);
            default:
                return rf6.M0(2131747193, null);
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
