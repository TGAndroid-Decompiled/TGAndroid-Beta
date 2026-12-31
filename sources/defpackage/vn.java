package defpackage;

import java.util.Map;
import java.util.function.ToIntFunction;
public final class vn implements ToIntFunction {
    public final byte a;

    public vn(byte b) {
        this.a = b;
    }

    @Override
    public final int applyAsInt(Object obj) {
        switch (this.a) {
            case 0:
                return ((wn) obj).d;
            case 1:
                return ((wn) obj).e;
            case 2:
                return ((yl0) obj).a;
            case 3:
                return ((z77) obj).j1();
            case 4:
                return -((fyb) obj).top_message;
            case 5:
                return ((ny4) obj).e.bid_date;
            case 6:
                return ((String) ((Map.Entry) obj).getKey()).hashCode();
            case 7:
                ul5 ul5Var = (ul5) obj;
                return ul5Var.d - ul5Var.b;
            case 8:
                return Integer.parseInt((String) obj);
            case 9:
                return ((fac) obj).id;
            case 10:
                return ((fac) obj).id;
            case 11:
                rgc rgcVar = (rgc) obj;
                int i = rgcVar.date;
                if (i <= 0 || rgcVar.reaction != null) {
                    return Integer.MIN_VALUE;
                }
                return -i;
            case 12:
                rgc rgcVar2 = (rgc) obj;
                int i2 = rgcVar2.date;
                if (i2 <= 0 || rgcVar2.reaction != null) {
                    return Integer.MIN_VALUE;
                }
                return -i2;
            case 13:
                return -((s0d) obj).date;
            case 14:
                return ((fwc) obj).sold_out ? 1 : 0;
            case 15:
                if (!((fwc) obj).birthday) {
                    return 0;
                }
                return -1;
            case 16:
                return ((fwc) obj).sold_out ? 1 : 0;
            case 17:
                return ((fwc) obj).sold_out ? 1 : 0;
            case 18:
                if (!((fwc) obj).birthday) {
                    return 0;
                }
                return -1;
            case 19:
                return ((fwc) obj).sold_out ? 1 : 0;
            case 20:
                return ((e0d) obj).date;
            case 21:
                return -((e0d) c50.g(1, ((qnc) obj).stories)).date;
            default:
                return ((Integer) ((Object[]) obj)[1]).intValue();
        }
    }
}
