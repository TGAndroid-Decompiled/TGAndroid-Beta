package defpackage;

import java.util.LinkedHashMap;
public abstract class a79 {
    public static final LinkedHashMap a;

    static {
        g68[] g68VarArr = {new g68(q74.UNKNOWN_ERR, new i1((byte) 26)), new g68(q74.ABORT_ERR, new i1((byte) 0)), new g68(q74.ATTESTATION_NOT_PRIVATE_ERR, new i1((byte) 16)), new g68(q74.CONSTRAINT_ERR, new i1((byte) 1)), new g68(q74.DATA_ERR, new i1((byte) 3)), new g68(q74.INVALID_STATE_ERR, new i1((byte) 10)), new g68(q74.ENCODING_ERR, new i1((byte) 4)), new g68(q74.NETWORK_ERR, new i1((byte) 12)), new g68(q74.NOT_ALLOWED_ERR, new i1((byte) 14)), new g68(q74.NOT_SUPPORTED_ERR, new i1((byte) 17)), new g68(q74.SECURITY_ERR, new i1((byte) 22)), new g68(q74.TIMEOUT_ERR, new i1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(or6.b(12));
        or6.d(linkedHashMap, g68VarArr);
        a = linkedHashMap;
    }
}
