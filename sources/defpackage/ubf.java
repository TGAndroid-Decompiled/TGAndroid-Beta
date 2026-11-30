package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class ubf {
    public static final yoe a(npe npeVar) {
        long j;
        try {
            vhc d = npeVar.d();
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
                                                npeVar.h((byte) 96);
                                                String str = new String(npeVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new noe(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        npeVar.h((byte) 64);
                                        byte[] j2 = npeVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new jne(wje.o(length, j2));
                                    }
                                    long b3 = npeVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new aoe(b3);
                                }
                                return new ine(npeVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = npeVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            ylc[] ylcVarArr = new ylc[i2];
                            yoe yoeVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                yoe a = a(npeVar);
                                if (yoeVar != null && a.compareTo(yoeVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + yoeVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                ylcVarArr[i3] = new ylc(a, a(npeVar), false, (byte) 15);
                                i3++;
                                yoeVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                ylc ylcVar = ylcVarArr[i];
                                if (!treeMap.containsKey((yoe) ylcVar.b)) {
                                    treeMap.put((yoe) ylcVar.b, (yoe) ylcVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new joe(tsd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = npeVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        yoe[] yoeVarArr = new yoe[(int) a2];
                        while (i < a2) {
                            yoeVarArr[i] = a(npeVar);
                            i++;
                        }
                        return new dne(drd.B(yoeVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new vne(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new vne(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(tn8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(tn8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(tn8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(tn8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
