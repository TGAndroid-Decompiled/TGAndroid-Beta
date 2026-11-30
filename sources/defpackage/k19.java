package defpackage;

import java.util.LinkedHashMap;
public abstract class k19 {
    public static final LinkedHashMap a;

    static {
        v08[] v08VarArr = {new v08(c54.UNKNOWN_ERR, new i1((byte) 26)), new v08(c54.ABORT_ERR, new i1((byte) 0)), new v08(c54.ATTESTATION_NOT_PRIVATE_ERR, new i1((byte) 16)), new v08(c54.CONSTRAINT_ERR, new i1((byte) 1)), new v08(c54.DATA_ERR, new i1((byte) 3)), new v08(c54.INVALID_STATE_ERR, new i1((byte) 10)), new v08(c54.ENCODING_ERR, new i1((byte) 4)), new v08(c54.NETWORK_ERR, new i1((byte) 12)), new v08(c54.NOT_ALLOWED_ERR, new i1((byte) 14)), new v08(c54.NOT_SUPPORTED_ERR, new i1((byte) 17)), new v08(c54.SECURITY_ERR, new i1((byte) 22)), new v08(c54.TIMEOUT_ERR, new i1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(dn6.b(12));
        dn6.d(linkedHashMap, v08VarArr);
        a = linkedHashMap;
    }
}
