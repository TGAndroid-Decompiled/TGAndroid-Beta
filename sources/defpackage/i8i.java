package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class i8i {
    public static final thh a(iih iihVar) {
        long j;
        try {
            k9f e = iihVar.e();
            if (e != null) {
                try {
                    byte b = e.b;
                    byte b2 = e.a;
                    int i = 0;
                    if (b2 != Byte.MIN_VALUE) {
                        if (b2 != -96) {
                            if (b2 != -64) {
                                if (b2 != -32) {
                                    if (b2 != 0 && b2 != 32) {
                                        if (b2 != 64) {
                                            if (b2 == 96) {
                                                iihVar.l((byte) 96);
                                                String str = new String(iihVar.n(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new ihh(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        iihVar.l((byte) 64);
                                        byte[] n = iihVar.n();
                                        int length = n.length;
                                        b(b, length);
                                        return new egh(rch.o(length, n));
                                    }
                                    long b3 = iihVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new vgh(b3);
                                }
                                return new dgh(iihVar.f());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long d = iihVar.d();
                        if (d <= 1000) {
                            b(b, d);
                            int i2 = (int) d;
                            cj9[] cj9VarArr = new cj9[i2];
                            thh thhVar = null;
                            int i3 = 0;
                            while (i3 < d) {
                                thh a = a(iihVar);
                                if (thhVar != null && a.compareTo(thhVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + thhVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                cj9VarArr[i3] = new cj9(a, a(iihVar), false, (byte) 28);
                                i3++;
                                thhVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                cj9 cj9Var = cj9VarArr[i];
                                if (!treeMap.containsKey((thh) cj9Var.b)) {
                                    treeMap.put((thh) cj9Var.b, (thh) cj9Var.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new ehh(tlg.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = iihVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        thh[] thhVarArr = new thh[(int) a2];
                        while (i < a2) {
                            thhVarArr[i] = a(iihVar);
                            i++;
                        }
                        return new yfh(dkg.B(thhVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e2) {
                    throw new qgh(e2);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e3) {
            throw new qgh(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(vs8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(vs8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(vs8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(vs8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
