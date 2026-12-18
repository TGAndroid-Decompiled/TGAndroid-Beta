package defpackage;

import java.util.Arrays;
public enum l1e {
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
    
    public static final s8e c;
    public final int a;

    static {
        l1e[] values;
        lq lqVar = new lq((byte) 21, false);
        lqVar.c = new Object[8];
        lqVar.b = 0;
        for (l1e l1eVar : values()) {
            Integer valueOf = Integer.valueOf(l1eVar.a);
            Object[] objArr = (Object[]) lqVar.c;
            int length = objArr.length;
            int i = (lqVar.b + 1) << 1;
            if (i > length) {
                if (i > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i ? Integer.highestOneBit(i - 1) << 1 : length;
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                lqVar.c = objArr;
            }
            int i2 = lqVar.b;
            int i3 = i2 << 1;
            objArr[i3] = valueOf;
            objArr[i3 + 1] = l1eVar;
            lqVar.b = i2 + 1;
        }
        k5e k5eVar = (k5e) lqVar.d;
        if (k5eVar == null) {
            s8e c2 = s8e.c(lqVar.b, (Object[]) lqVar.c, lqVar);
            k5e k5eVar2 = (k5e) lqVar.d;
            if (k5eVar2 == null) {
                c = c2;
                return;
            }
            throw k5eVar2.a();
        }
        throw k5eVar.a();
    }

    l1e(int i) {
        this.a = i;
    }
}
