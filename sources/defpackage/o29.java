package defpackage;

import java.util.LinkedHashMap;
public abstract class o29 {
    public static final LinkedHashMap a;

    static {
        a28[] a28VarArr = {new a28(x54.UNKNOWN_ERR, new i1((byte) 26)), new a28(x54.ABORT_ERR, new i1((byte) 0)), new a28(x54.ATTESTATION_NOT_PRIVATE_ERR, new i1((byte) 16)), new a28(x54.CONSTRAINT_ERR, new i1((byte) 1)), new a28(x54.DATA_ERR, new i1((byte) 3)), new a28(x54.INVALID_STATE_ERR, new i1((byte) 10)), new a28(x54.ENCODING_ERR, new i1((byte) 4)), new a28(x54.NETWORK_ERR, new i1((byte) 12)), new a28(x54.NOT_ALLOWED_ERR, new i1((byte) 14)), new a28(x54.NOT_SUPPORTED_ERR, new i1((byte) 17)), new a28(x54.SECURITY_ERR, new i1((byte) 22)), new a28(x54.TIMEOUT_ERR, new i1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(ao6.b(12));
        ao6.d(linkedHashMap, a28VarArr);
        a = linkedHashMap;
    }
}
