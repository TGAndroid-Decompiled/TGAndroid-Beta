package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class aaf {
    public static final gne a(vne vneVar) {
        long j;
        try {
            ngc d = vneVar.d();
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
                                                vneVar.h((byte) 96);
                                                String str = new String(vneVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new vme(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        vneVar.h((byte) 64);
                                        byte[] j2 = vneVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new rle(die.o(length, j2));
                                    }
                                    long b3 = vneVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new ime(b3);
                                }
                                return new qle(vneVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = vneVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            qkc[] qkcVarArr = new qkc[i2];
                            gne gneVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                gne a = a(vneVar);
                                if (gneVar != null && a.compareTo(gneVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + gneVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                qkcVarArr[i3] = new qkc(a, a(vneVar), false, (byte) 15);
                                i3++;
                                gneVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                qkc qkcVar = qkcVarArr[i];
                                if (!treeMap.containsKey((gne) qkcVar.b)) {
                                    treeMap.put((gne) qkcVar.b, (gne) qkcVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new rme(brd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = vneVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        gne[] gneVarArr = new gne[(int) a2];
                        while (i < a2) {
                            gneVarArr[i] = a(vneVar);
                            i++;
                        }
                        return new lle(lpd.B(gneVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new dme(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new dme(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(km8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(km8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(km8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(km8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
