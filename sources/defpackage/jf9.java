package defpackage;

import java.util.LinkedHashMap;
public abstract class jf9 {
    public static final LinkedHashMap a;

    static {
        ge8[] ge8VarArr = {new ge8(mb4.UNKNOWN_ERR, new h1((byte) 26)), new ge8(mb4.ABORT_ERR, new h1((byte) 0)), new ge8(mb4.ATTESTATION_NOT_PRIVATE_ERR, new h1((byte) 16)), new ge8(mb4.CONSTRAINT_ERR, new h1((byte) 1)), new ge8(mb4.DATA_ERR, new h1((byte) 3)), new ge8(mb4.INVALID_STATE_ERR, new h1((byte) 10)), new ge8(mb4.ENCODING_ERR, new h1((byte) 4)), new ge8(mb4.NETWORK_ERR, new h1((byte) 12)), new ge8(mb4.NOT_ALLOWED_ERR, new h1((byte) 14)), new ge8(mb4.NOT_SUPPORTED_ERR, new h1((byte) 17)), new ge8(mb4.SECURITY_ERR, new h1((byte) 22)), new ge8(mb4.TIMEOUT_ERR, new h1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(ny6.b(12));
        ny6.d(linkedHashMap, ge8VarArr);
        a = linkedHashMap;
    }
}
