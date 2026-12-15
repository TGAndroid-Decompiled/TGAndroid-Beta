package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class sif {
    public static final ive a(xve xveVar) {
        long j;
        try {
            eoc d = xveVar.d();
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
                                                xveVar.h((byte) 96);
                                                String str = new String(xveVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new xue(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        xveVar.h((byte) 64);
                                        byte[] j2 = xveVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new tte(gqe.o(length, j2));
                                    }
                                    long b3 = xveVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new kue(b3);
                                }
                                return new ste(xveVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = xveVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            qgc[] qgcVarArr = new qgc[i2];
                            ive iveVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                ive a = a(xveVar);
                                if (iveVar != null && a.compareTo(iveVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + iveVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                qgcVarArr[i3] = new qgc(a, a(xveVar), false, (byte) 17);
                                i3++;
                                iveVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                qgc qgcVar = qgcVarArr[i];
                                if (!treeMap.containsKey((ive) qgcVar.b)) {
                                    treeMap.put((ive) qgcVar.b, (ive) qgcVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new tue(fzd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = xveVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        ive[] iveVarArr = new ive[(int) a2];
                        while (i < a2) {
                            iveVarArr[i] = a(xveVar);
                            i++;
                        }
                        return new nte(oxd.B(iveVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new fue(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new fue(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(ct8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(ct8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(ct8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(ct8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
