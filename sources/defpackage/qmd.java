package defpackage;

import java.util.Arrays;
public enum qmd {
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
    
    public static final ztd c;
    public final int a;

    static {
        qmd[] values;
        xp xpVar = new xp((byte) 19, false);
        xpVar.c = new Object[8];
        xpVar.b = 0;
        for (qmd qmdVar : values()) {
            Integer valueOf = Integer.valueOf(qmdVar.a);
            Object[] objArr = (Object[]) xpVar.c;
            int length = objArr.length;
            int i = (xpVar.b + 1) << 1;
            if (i > length) {
                if (i > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i ? Integer.highestOneBit(i - 1) << 1 : length;
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                xpVar.c = objArr;
            }
            int i2 = xpVar.b;
            int i3 = i2 << 1;
            objArr[i3] = valueOf;
            objArr[i3 + 1] = qmdVar;
            xpVar.b = i2 + 1;
        }
        sqd sqdVar = (sqd) xpVar.d;
        if (sqdVar == null) {
            ztd c2 = ztd.c(xpVar.b, (Object[]) xpVar.c, xpVar);
            sqd sqdVar2 = (sqd) xpVar.d;
            if (sqdVar2 == null) {
                c = c2;
                return;
            }
            throw sqdVar2.a();
        }
        throw sqdVar.a();
    }

    qmd(int i) {
        this.a = i;
    }
}
