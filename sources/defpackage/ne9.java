package defpackage;

import java.util.LinkedHashMap;
public abstract class ne9 {
    public static final LinkedHashMap a;

    static {
        ld8[] ld8VarArr = {new ld8(qb4.UNKNOWN_ERR, new h1((byte) 26)), new ld8(qb4.ABORT_ERR, new h1((byte) 0)), new ld8(qb4.ATTESTATION_NOT_PRIVATE_ERR, new h1((byte) 16)), new ld8(qb4.CONSTRAINT_ERR, new h1((byte) 1)), new ld8(qb4.DATA_ERR, new h1((byte) 3)), new ld8(qb4.INVALID_STATE_ERR, new h1((byte) 10)), new ld8(qb4.ENCODING_ERR, new h1((byte) 4)), new ld8(qb4.NETWORK_ERR, new h1((byte) 12)), new ld8(qb4.NOT_ALLOWED_ERR, new h1((byte) 14)), new ld8(qb4.NOT_SUPPORTED_ERR, new h1((byte) 17)), new ld8(qb4.SECURITY_ERR, new h1((byte) 22)), new ld8(qb4.TIMEOUT_ERR, new h1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(fy6.b(12));
        fy6.d(linkedHashMap, ld8VarArr);
        a = linkedHashMap;
    }
}
