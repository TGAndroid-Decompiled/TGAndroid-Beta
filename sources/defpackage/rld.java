package defpackage;

import java.util.Arrays;
public enum rld {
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
    
    public static final btd c;
    public final int a;

    static {
        rld[] values;
        jp jpVar = new jp((byte) 20, false);
        jpVar.c = new Object[8];
        jpVar.b = 0;
        for (rld rldVar : values()) {
            Integer valueOf = Integer.valueOf(rldVar.a);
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
            objArr[i3 + 1] = rldVar;
            jpVar.b = i2 + 1;
        }
        tpd tpdVar = (tpd) jpVar.d;
        if (tpdVar == null) {
            btd c2 = btd.c(jpVar.b, (Object[]) jpVar.c, jpVar);
            tpd tpdVar2 = (tpd) jpVar.d;
            if (tpdVar2 == null) {
                c = c2;
                return;
            }
            throw tpdVar2.a();
        }
        throw tpdVar.a();
    }

    rld(int i) {
        this.a = i;
    }
}
