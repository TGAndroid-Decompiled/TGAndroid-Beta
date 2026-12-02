package defpackage;

import java.util.Arrays;
public enum rmd {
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
    
    public static final aud c;
    public final int a;

    static {
        rmd[] values;
        wp wpVar = new wp((byte) 19, false);
        wpVar.c = new Object[8];
        wpVar.b = 0;
        for (rmd rmdVar : values()) {
            Integer valueOf = Integer.valueOf(rmdVar.a);
            Object[] objArr = (Object[]) wpVar.c;
            int length = objArr.length;
            int i = (wpVar.b + 1) << 1;
            if (i > length) {
                if (i > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i ? Integer.highestOneBit(i - 1) << 1 : length;
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                wpVar.c = objArr;
            }
            int i2 = wpVar.b;
            int i3 = i2 << 1;
            objArr[i3] = valueOf;
            objArr[i3 + 1] = rmdVar;
            wpVar.b = i2 + 1;
        }
        tqd tqdVar = (tqd) wpVar.d;
        if (tqdVar == null) {
            aud c2 = aud.c(wpVar.b, (Object[]) wpVar.c, wpVar);
            tqd tqdVar2 = (tqd) wpVar.d;
            if (tqdVar2 == null) {
                c = c2;
                return;
            }
            throw tqdVar2.a();
        }
        throw tqdVar.a();
    }

    rmd(int i) {
        this.a = i;
    }
}
