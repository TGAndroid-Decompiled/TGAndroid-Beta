package defpackage;

import java.util.Arrays;
public enum ihg {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);
    
    public static final qog c;
    public final int a;

    static {
        ihg[] values;
        wq wqVar = new wq((byte) 21, false);
        wqVar.c = new Object[8];
        wqVar.b = 0;
        for (ihg ihgVar : values()) {
            Integer valueOf = Integer.valueOf(ihgVar.a);
            Object[] objArr = (Object[]) wqVar.c;
            int length = objArr.length;
            int i = (wqVar.b + 1) << 1;
            if (i > length) {
                if (i > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i ? Integer.highestOneBit(i - 1) << 1 : length;
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                wqVar.c = objArr;
            }
            int i2 = wqVar.b;
            int i3 = i2 << 1;
            objArr[i3] = valueOf;
            objArr[i3 + 1] = ihgVar;
            wqVar.b = i2 + 1;
        }
        ilg ilgVar = (ilg) wqVar.d;
        if (ilgVar == null) {
            qog c2 = qog.c(wqVar.b, (Object[]) wqVar.c, wqVar);
            ilg ilgVar2 = (ilg) wqVar.d;
            if (ilgVar2 == null) {
                c = c2;
                return;
            }
            throw ilgVar2.a();
        }
        throw ilgVar.a();
    }

    ihg(int i) {
        this.a = i;
    }
}
