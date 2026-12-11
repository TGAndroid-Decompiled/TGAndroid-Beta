package defpackage;

import java.util.LinkedHashMap;
public abstract class v59 {
    public static final LinkedHashMap a;

    static {
        b58[] b58VarArr = {new b58(z64.UNKNOWN_ERR, new i1((byte) 26)), new b58(z64.ABORT_ERR, new i1((byte) 0)), new b58(z64.ATTESTATION_NOT_PRIVATE_ERR, new i1((byte) 16)), new b58(z64.CONSTRAINT_ERR, new i1((byte) 1)), new b58(z64.DATA_ERR, new i1((byte) 3)), new b58(z64.INVALID_STATE_ERR, new i1((byte) 10)), new b58(z64.ENCODING_ERR, new i1((byte) 4)), new b58(z64.NETWORK_ERR, new i1((byte) 12)), new b58(z64.NOT_ALLOWED_ERR, new i1((byte) 14)), new b58(z64.NOT_SUPPORTED_ERR, new i1((byte) 17)), new b58(z64.SECURITY_ERR, new i1((byte) 22)), new b58(z64.TIMEOUT_ERR, new i1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(rq6.b(12));
        rq6.d(linkedHashMap, b58VarArr);
        a = linkedHashMap;
    }
}
