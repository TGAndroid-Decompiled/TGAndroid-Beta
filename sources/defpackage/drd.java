package defpackage;

import java.util.Arrays;
public enum drd {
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
    
    public static final myd c;
    public final int a;

    static {
        drd[] values;
        kq kqVar = new kq((byte) 20, false);
        kqVar.c = new Object[8];
        kqVar.b = 0;
        for (drd drdVar : values()) {
            Integer valueOf = Integer.valueOf(drdVar.a);
            Object[] objArr = (Object[]) kqVar.c;
            int length = objArr.length;
            int i = (kqVar.b + 1) << 1;
            if (i > length) {
                if (i > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i ? Integer.highestOneBit(i - 1) << 1 : length;
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                kqVar.c = objArr;
            }
            int i2 = kqVar.b;
            int i3 = i2 << 1;
            objArr[i3] = valueOf;
            objArr[i3 + 1] = drdVar;
            kqVar.b = i2 + 1;
        }
        evd evdVar = (evd) kqVar.d;
        if (evdVar == null) {
            myd c2 = myd.c(kqVar.b, (Object[]) kqVar.c, kqVar);
            evd evdVar2 = (evd) kqVar.d;
            if (evdVar2 == null) {
                c = c2;
                return;
            }
            throw evdVar2.a();
        }
        throw evdVar.a();
    }

    drd(int i) {
        this.a = i;
    }
}
