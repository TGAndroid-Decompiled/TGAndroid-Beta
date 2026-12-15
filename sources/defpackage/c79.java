package defpackage;

import java.util.LinkedHashMap;
public abstract class c79 {
    public static final LinkedHashMap a;

    static {
        i68[] i68VarArr = {new i68(q74.UNKNOWN_ERR, new i1((byte) 26)), new i68(q74.ABORT_ERR, new i1((byte) 0)), new i68(q74.ATTESTATION_NOT_PRIVATE_ERR, new i1((byte) 16)), new i68(q74.CONSTRAINT_ERR, new i1((byte) 1)), new i68(q74.DATA_ERR, new i1((byte) 3)), new i68(q74.INVALID_STATE_ERR, new i1((byte) 10)), new i68(q74.ENCODING_ERR, new i1((byte) 4)), new i68(q74.NETWORK_ERR, new i1((byte) 12)), new i68(q74.NOT_ALLOWED_ERR, new i1((byte) 14)), new i68(q74.NOT_SUPPORTED_ERR, new i1((byte) 17)), new i68(q74.SECURITY_ERR, new i1((byte) 22)), new i68(q74.TIMEOUT_ERR, new i1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(qr6.b(12));
        qr6.d(linkedHashMap, i68VarArr);
        a = linkedHashMap;
    }
}
