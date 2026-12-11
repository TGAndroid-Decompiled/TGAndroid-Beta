package defpackage;

import java.util.Arrays;
import java.util.List;
public final class d21 extends e21 {
    public static final List c = Arrays.asList(new d21((byte) 2), new d21((byte) 3), new d21((byte) 4), new d21((byte) 1), new d21((byte) 0));
    public final byte b;

    public d21(byte b) {
        this.b = b;
    }

    public static d21 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (d21) list.get(i);
        }
        pb5.k("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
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
                return 2131232545;
            case 1:
                return 2131232263;
            case 2:
                return 2131232546;
            case 3:
                return 2131232551;
            default:
                return 2131232553;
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
                return 2131232545;
            case 1:
                return 2131232264;
            case 2:
                return 2131232547;
            case 3:
                return 2131232552;
            default:
                return 2131232554;
        }
    }

    public final String m() {
        switch (this.b) {
            case 0:
                return jh6.M0(2131747334, null);
            case 1:
                return jh6.M0(2131747332, null);
            case 2:
                return jh6.M0(2131747331, null);
            case 3:
                return jh6.M0(2131747320, null);
            default:
                return jh6.M0(2131747319, null);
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
