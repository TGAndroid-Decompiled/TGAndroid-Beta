package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class uif {
    public static final kve a(zve zveVar) {
        long j;
        try {
            goc d = zveVar.d();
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
                                                zveVar.h((byte) 96);
                                                String str = new String(zveVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new zue(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        zveVar.h((byte) 64);
                                        byte[] j2 = zveVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new vte(iqe.o(length, j2));
                                    }
                                    long b3 = zveVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new mue(b3);
                                }
                                return new ute(zveVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = zveVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            sgc[] sgcVarArr = new sgc[i2];
                            kve kveVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                kve a = a(zveVar);
                                if (kveVar != null && a.compareTo(kveVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + kveVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                sgcVarArr[i3] = new sgc(a, a(zveVar), false, (byte) 17);
                                i3++;
                                kveVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                sgc sgcVar = sgcVarArr[i];
                                if (!treeMap.containsKey((kve) sgcVar.b)) {
                                    treeMap.put((kve) sgcVar.b, (kve) sgcVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new vue(hzd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = zveVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        kve[] kveVarArr = new kve[(int) a2];
                        while (i < a2) {
                            kveVarArr[i] = a(zveVar);
                            i++;
                        }
                        return new pte(qxd.B(kveVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new hue(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new hue(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(dt8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(dt8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(dt8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(dt8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
