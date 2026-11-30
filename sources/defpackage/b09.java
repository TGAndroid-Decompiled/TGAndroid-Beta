package defpackage;

import java.util.LinkedHashMap;
public abstract class b09 {
    public static final LinkedHashMap a;

    static {
        oz7[] oz7VarArr = {new oz7(z44.UNKNOWN_ERR, new i1((byte) 26)), new oz7(z44.ABORT_ERR, new i1((byte) 0)), new oz7(z44.ATTESTATION_NOT_PRIVATE_ERR, new i1((byte) 16)), new oz7(z44.CONSTRAINT_ERR, new i1((byte) 1)), new oz7(z44.DATA_ERR, new i1((byte) 3)), new oz7(z44.INVALID_STATE_ERR, new i1((byte) 10)), new oz7(z44.ENCODING_ERR, new i1((byte) 4)), new oz7(z44.NETWORK_ERR, new i1((byte) 12)), new oz7(z44.NOT_ALLOWED_ERR, new i1((byte) 14)), new oz7(z44.NOT_SUPPORTED_ERR, new i1((byte) 17)), new oz7(z44.SECURITY_ERR, new i1((byte) 22)), new oz7(z44.TIMEOUT_ERR, new i1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(zl6.b(12));
        zl6.d(linkedHashMap, oz7VarArr);
        a = linkedHashMap;
    }
}
