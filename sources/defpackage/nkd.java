package defpackage;

import java.util.Arrays;
public enum nkd {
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
    
    public static final wrd c;
    public final int a;

    static {
        nkd[] values;
        kp kpVar = new kp((byte) 20, false);
        kpVar.c = new Object[8];
        kpVar.b = 0;
        for (nkd nkdVar : values()) {
            Integer valueOf = Integer.valueOf(nkdVar.a);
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
            objArr[i3 + 1] = nkdVar;
            kpVar.b = i2 + 1;
        }
        ood oodVar = (ood) kpVar.d;
        if (oodVar == null) {
            wrd c2 = wrd.c(kpVar.b, (Object[]) kpVar.c, kpVar);
            ood oodVar2 = (ood) kpVar.d;
            if (oodVar2 == null) {
                c = c2;
                return;
            }
            throw oodVar2.a();
        }
        throw oodVar.a();
    }

    nkd(int i) {
        this.a = i;
    }
}
