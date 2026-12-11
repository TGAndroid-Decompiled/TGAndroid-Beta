package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class ogf {
    public static final fte a(ute uteVar) {
        long j;
        try {
            emc d = uteVar.d();
            if (d != null) {
                try {
                    byte b = d.b;
                    byte b2 = d.a;
                    int i = 0;
                    if (b2 != Byte.MIN_VALUE) {
                        if (b2 != -96) {
                            if (b2 != -64) {
                                if (b2 != -32) {
                                    if (b2 != 0 && b2 != 32) {
                                        if (b2 != 64) {
                                            if (b2 == 96) {
                                                uteVar.h((byte) 96);
                                                String str = new String(uteVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new use(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        uteVar.h((byte) 64);
                                        byte[] j2 = uteVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new qre(doe.o(length, j2));
                                    }
                                    long b3 = uteVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new hse(b3);
                                }
                                return new pre(uteVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = uteVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            qec[] qecVarArr = new qec[i2];
                            fte fteVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                fte a = a(uteVar);
                                if (fteVar != null && a.compareTo(fteVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + fteVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                qecVarArr[i3] = new qec(a, a(uteVar), false, (byte) 17);
                                i3++;
                                fteVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                qec qecVar = qecVarArr[i];
                                if (!treeMap.containsKey((fte) qecVar.b)) {
                                    treeMap.put((fte) qecVar.b, (fte) qecVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new qse(dxd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = uteVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        fte[] fteVarArr = new fte[(int) a2];
                        while (i < a2) {
                            fteVarArr[i] = a(uteVar);
                            i++;
                        }
                        return new kre(nvd.B(fteVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new cse(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new cse(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(zr8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(zr8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(zr8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(zr8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
