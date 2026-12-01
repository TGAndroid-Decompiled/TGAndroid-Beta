package defpackage;

import java.util.Arrays;
public enum nld {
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
    
    public static final xsd c;
    public final int a;

    static {
        nld[] values;
        jp jpVar = new jp((byte) 20, false);
        jpVar.c = new Object[8];
        jpVar.b = 0;
        for (nld nldVar : values()) {
            Integer valueOf = Integer.valueOf(nldVar.a);
            Object[] objArr = (Object[]) jpVar.c;
            int length = objArr.length;
            int i = (jpVar.b + 1) << 1;
            if (i > length) {
                if (i > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i ? Integer.highestOneBit(i - 1) << 1 : length;
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                jpVar.c = objArr;
            }
            int i2 = jpVar.b;
            int i3 = i2 << 1;
            objArr[i3] = valueOf;
            objArr[i3 + 1] = nldVar;
            jpVar.b = i2 + 1;
        }
        ppd ppdVar = (ppd) jpVar.d;
        if (ppdVar == null) {
            xsd c2 = xsd.c(jpVar.b, (Object[]) jpVar.c, jpVar);
            ppd ppdVar2 = (ppd) jpVar.d;
            if (ppdVar2 == null) {
                c = c2;
                return;
            }
            throw ppdVar2.a();
        }
        throw ppdVar.a();
    }

    nld(int i) {
        this.a = i;
    }
}
