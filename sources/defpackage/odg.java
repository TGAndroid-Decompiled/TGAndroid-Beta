package defpackage;

import java.util.Arrays;
public enum odg {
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
    
    public static final wkg c;
    public final int a;

    static {
        odg[] values;
        wq wqVar = new wq((byte) 21, false);
        wqVar.c = new Object[8];
        wqVar.b = 0;
        for (odg odgVar : values()) {
            Integer valueOf = Integer.valueOf(odgVar.a);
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
            objArr[i3 + 1] = odgVar;
            wqVar.b = i2 + 1;
        }
        ohg ohgVar = (ohg) wqVar.d;
        if (ohgVar == null) {
            wkg c2 = wkg.c(wqVar.b, (Object[]) wqVar.c, wqVar);
            ohg ohgVar2 = (ohg) wqVar.d;
            if (ohgVar2 == null) {
                c = c2;
                return;
            }
            throw ohgVar2.a();
        }
        throw ohgVar.a();
    }

    odg(int i) {
        this.a = i;
    }
}
