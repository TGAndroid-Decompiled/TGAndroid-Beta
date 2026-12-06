package defpackage;

import java.util.Arrays;
public enum lod {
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
    
    public static final uvd c;
    public final int a;

    static {
        lod[] values;
        cq cqVar = new cq((byte) 19, false);
        cqVar.c = new Object[8];
        cqVar.b = 0;
        for (lod lodVar : values()) {
            Integer valueOf = Integer.valueOf(lodVar.a);
            Object[] objArr = (Object[]) cqVar.c;
            int length = objArr.length;
            int i = (cqVar.b + 1) << 1;
            if (i > length) {
                if (i > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i ? Integer.highestOneBit(i - 1) << 1 : length;
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                cqVar.c = objArr;
            }
            int i2 = cqVar.b;
            int i3 = i2 << 1;
            objArr[i3] = valueOf;
            objArr[i3 + 1] = lodVar;
            cqVar.b = i2 + 1;
        }
        nsd nsdVar = (nsd) cqVar.d;
        if (nsdVar == null) {
            uvd c2 = uvd.c(cqVar.b, (Object[]) cqVar.c, cqVar);
            nsd nsdVar2 = (nsd) cqVar.d;
            if (nsdVar2 == null) {
                c = c2;
                return;
            }
            throw nsdVar2.a();
        }
        throw nsdVar.a();
    }

    lod(int i) {
        this.a = i;
    }
}
