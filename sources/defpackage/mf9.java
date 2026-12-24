package defpackage;

import java.util.LinkedHashMap;
public abstract class mf9 {
    public static final LinkedHashMap a;

    static {
        le8[] le8VarArr = {new le8(sb4.UNKNOWN_ERR, new h1((byte) 26)), new le8(sb4.ABORT_ERR, new h1((byte) 0)), new le8(sb4.ATTESTATION_NOT_PRIVATE_ERR, new h1((byte) 16)), new le8(sb4.CONSTRAINT_ERR, new h1((byte) 1)), new le8(sb4.DATA_ERR, new h1((byte) 3)), new le8(sb4.INVALID_STATE_ERR, new h1((byte) 10)), new le8(sb4.ENCODING_ERR, new h1((byte) 4)), new le8(sb4.NETWORK_ERR, new h1((byte) 12)), new le8(sb4.NOT_ALLOWED_ERR, new h1((byte) 14)), new le8(sb4.NOT_SUPPORTED_ERR, new h1((byte) 17)), new le8(sb4.SECURITY_ERR, new h1((byte) 22)), new le8(sb4.TIMEOUT_ERR, new h1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(uy6.b(12));
        uy6.d(linkedHashMap, le8VarArr);
        a = linkedHashMap;
    }
}
