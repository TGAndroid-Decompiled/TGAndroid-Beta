package defpackage;

import java.util.Arrays;
public enum vid {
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
    
    public static final eqd c;
    public final int a;

    static {
        vid[] values;
        kp kpVar = new kp((byte) 20, false);
        kpVar.c = new Object[8];
        kpVar.b = 0;
        for (vid vidVar : values()) {
            Integer valueOf = Integer.valueOf(vidVar.a);
            Object[] objArr = (Object[]) kpVar.c;
            int length = objArr.length;
            int i = (kpVar.b + 1) << 1;
            if (i > length) {
                if (i > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i ? Integer.highestOneBit(i - 1) << 1 : length;
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                kpVar.c = objArr;
            }
            int i2 = kpVar.b;
            int i3 = i2 << 1;
            objArr[i3] = valueOf;
            objArr[i3 + 1] = vidVar;
            kpVar.b = i2 + 1;
        }
        wmd wmdVar = (wmd) kpVar.d;
        if (wmdVar == null) {
            eqd c2 = eqd.c(kpVar.b, (Object[]) kpVar.c, kpVar);
            wmd wmdVar2 = (wmd) kpVar.d;
            if (wmdVar2 == null) {
                c = c2;
                return;
            }
            throw wmdVar2.a();
        }
        throw wmdVar.a();
    }

    vid(int i) {
        this.a = i;
    }
}
