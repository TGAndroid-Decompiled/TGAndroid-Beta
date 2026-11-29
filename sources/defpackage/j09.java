package defpackage;

import java.util.LinkedHashMap;
public abstract class j09 {
    public static final LinkedHashMap a;

    static {
        a08[] a08VarArr = {new a08(v54.UNKNOWN_ERR, new i1((byte) 26)), new a08(v54.ABORT_ERR, new i1((byte) 0)), new a08(v54.ATTESTATION_NOT_PRIVATE_ERR, new i1((byte) 16)), new a08(v54.CONSTRAINT_ERR, new i1((byte) 1)), new a08(v54.DATA_ERR, new i1((byte) 3)), new a08(v54.INVALID_STATE_ERR, new i1((byte) 10)), new a08(v54.ENCODING_ERR, new i1((byte) 4)), new a08(v54.NETWORK_ERR, new i1((byte) 12)), new a08(v54.NOT_ALLOWED_ERR, new i1((byte) 14)), new a08(v54.NOT_SUPPORTED_ERR, new i1((byte) 17)), new a08(v54.SECURITY_ERR, new i1((byte) 22)), new a08(v54.TIMEOUT_ERR, new i1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(um6.b(12));
        um6.d(linkedHashMap, a08VarArr);
        a = linkedHashMap;
    }
}
