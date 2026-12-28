package defpackage;

import java.util.LinkedHashMap;
public abstract class j69 {
    public static final LinkedHashMap a;

    static {
        m68[] m68VarArr = {new m68(w74.UNKNOWN_ERR, new h1((byte) 26)), new m68(w74.ABORT_ERR, new h1((byte) 0)), new m68(w74.ATTESTATION_NOT_PRIVATE_ERR, new h1((byte) 16)), new m68(w74.CONSTRAINT_ERR, new h1((byte) 1)), new m68(w74.DATA_ERR, new h1((byte) 3)), new m68(w74.INVALID_STATE_ERR, new h1((byte) 10)), new m68(w74.ENCODING_ERR, new h1((byte) 4)), new m68(w74.NETWORK_ERR, new h1((byte) 12)), new m68(w74.NOT_ALLOWED_ERR, new h1((byte) 14)), new m68(w74.NOT_SUPPORTED_ERR, new h1((byte) 17)), new m68(w74.SECURITY_ERR, new h1((byte) 22)), new m68(w74.TIMEOUT_ERR, new h1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(pr6.b(12));
        pr6.d(linkedHashMap, m68VarArr);
        a = linkedHashMap;
    }
}
