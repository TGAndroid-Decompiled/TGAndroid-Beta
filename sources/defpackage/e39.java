package defpackage;

import java.util.LinkedHashMap;
public abstract class e39 {
    public static final LinkedHashMap a;

    static {
        p28[] p28VarArr = {new p28(s64.UNKNOWN_ERR, new i1((byte) 26)), new p28(s64.ABORT_ERR, new i1((byte) 0)), new p28(s64.ATTESTATION_NOT_PRIVATE_ERR, new i1((byte) 16)), new p28(s64.CONSTRAINT_ERR, new i1((byte) 1)), new p28(s64.DATA_ERR, new i1((byte) 3)), new p28(s64.INVALID_STATE_ERR, new i1((byte) 10)), new p28(s64.ENCODING_ERR, new i1((byte) 4)), new p28(s64.NETWORK_ERR, new i1((byte) 12)), new p28(s64.NOT_ALLOWED_ERR, new i1((byte) 14)), new p28(s64.NOT_SUPPORTED_ERR, new i1((byte) 17)), new p28(s64.SECURITY_ERR, new i1((byte) 22)), new p28(s64.TIMEOUT_ERR, new i1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(to6.b(12));
        to6.d(linkedHashMap, p28VarArr);
        a = linkedHashMap;
    }
}
