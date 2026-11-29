package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class maf {
    public static final sne a(hoe hoeVar) {
        long j;
        try {
            ygc d = hoeVar.d();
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
                                                hoeVar.h((byte) 96);
                                                String str = new String(hoeVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new hne(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        hoeVar.h((byte) 64);
                                        byte[] j2 = hoeVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new dme(qie.o(length, j2));
                                    }
                                    long b3 = hoeVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new ume(b3);
                                }
                                return new cme(hoeVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = hoeVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            nmb[] nmbVarArr = new nmb[i2];
                            sne sneVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                sne a = a(hoeVar);
                                if (sneVar != null && a.compareTo(sneVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + sneVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                nmbVarArr[i3] = new nmb(a, a(hoeVar), false, (byte) 17);
                                i3++;
                                sneVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                nmb nmbVar = nmbVarArr[i];
                                if (!treeMap.containsKey((sne) nmbVar.b)) {
                                    treeMap.put((sne) nmbVar.b, (sne) nmbVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new dne(nrd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = hoeVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        sne[] sneVarArr = new sne[(int) a2];
                        while (i < a2) {
                            sneVarArr[i] = a(hoeVar);
                            i++;
                        }
                        return new xle(xpd.B(sneVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new pme(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new pme(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(um8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(um8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(um8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(um8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
