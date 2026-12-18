package defpackage;

import java.util.Arrays;
import java.util.List;
public final class u21 extends v21 {
    public static final List c = Arrays.asList(new u21((byte) 2), new u21((byte) 3), new u21((byte) 4), new u21((byte) 1), new u21((byte) 0));
    public final byte b;

    public u21(byte b) {
        this.b = b;
    }

    public static u21 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (u21) list.get(i);
        }
        wd5.k("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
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
                return 2131232549;
            case 1:
                return 2131232267;
            case 2:
                return 2131232550;
            case 3:
                return 2131232555;
            default:
                return 2131232557;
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
                return 2131232549;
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

    public final String m() {
        switch (this.b) {
            case 0:
                return on6.M0(2131747282, null);
            case 1:
                return on6.M0(2131747280, null);
            case 2:
                return on6.M0(2131747279, null);
            case 3:
                return on6.M0(2131747268, null);
            default:
                return on6.M0(2131747267, null);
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
