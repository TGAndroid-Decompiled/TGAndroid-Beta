package defpackage;

import java.util.LinkedHashMap;
public abstract class t29 {
    public static final LinkedHashMap a;

    static {
        u38[] u38VarArr = {new u38(w54.UNKNOWN_ERR, new h1((byte) 26)), new u38(w54.ABORT_ERR, new h1((byte) 0)), new u38(w54.ATTESTATION_NOT_PRIVATE_ERR, new h1((byte) 16)), new u38(w54.CONSTRAINT_ERR, new h1((byte) 1)), new u38(w54.DATA_ERR, new h1((byte) 3)), new u38(w54.INVALID_STATE_ERR, new h1((byte) 10)), new u38(w54.ENCODING_ERR, new h1((byte) 4)), new u38(w54.NETWORK_ERR, new h1((byte) 12)), new u38(w54.NOT_ALLOWED_ERR, new h1((byte) 14)), new u38(w54.NOT_SUPPORTED_ERR, new h1((byte) 17)), new u38(w54.SECURITY_ERR, new h1((byte) 22)), new u38(w54.TIMEOUT_ERR, new h1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(bp6.b(12));
        bp6.d(linkedHashMap, u38VarArr);
        a = linkedHashMap;
    }
}
