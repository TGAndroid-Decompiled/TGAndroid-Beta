package defpackage;

import java.util.Arrays;
import java.util.List;
public final class a21 extends b21 {
    public static final List c = Arrays.asList(new a21((byte) 2), new a21((byte) 3), new a21((byte) 4), new a21((byte) 1), new a21((byte) 0));
    public final byte b;

    public a21(byte b) {
        this.b = b;
    }

    public static a21 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (a21) list.get(i);
        }
        ad5.j("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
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
                return wi6.M0(2131747269, null);
            case 1:
                return wi6.M0(2131747267, null);
            case 2:
                return wi6.M0(2131747266, null);
            case 3:
                return wi6.M0(2131747255, null);
            default:
                return wi6.M0(2131747254, null);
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
