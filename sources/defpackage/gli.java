package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class gli {
    public static final bth a(qth qthVar) {
        long j;
        try {
            hlf e = qthVar.e();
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
                                                qthVar.l((byte) 96);
                                                String str = new String(qthVar.n(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new qsh(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        qthVar.l((byte) 64);
                                        byte[] n = qthVar.n();
                                        int length = n.length;
                                        b(b, length);
                                        return new mrh(znh.o(length, n));
                                    }
                                    long b3 = qthVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new dsh(b3);
                                }
                                return new lrh(qthVar.f());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long d = qthVar.d();
                        if (d <= 1000) {
                            b(b, d);
                            int i2 = (int) d;
                            rpg[] rpgVarArr = new rpg[i2];
                            bth bthVar = null;
                            int i3 = 0;
                            while (i3 < d) {
                                bth a = a(qthVar);
                                if (bthVar != null && a.compareTo(bthVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + bthVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                rpgVarArr[i3] = new rpg(a, a(qthVar), (byte) 4);
                                i3++;
                                bthVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                rpg rpgVar = rpgVarArr[i];
                                if (!treeMap.containsKey((bth) rpgVar.b)) {
                                    treeMap.put((bth) rpgVar.b, (bth) rpgVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new msh(bxg.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = qthVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        bth[] bthVarArr = new bth[(int) a2];
                        while (i < a2) {
                            bthVarArr[i] = a(qthVar);
                            i++;
                        }
                        return new grh(mvg.B(bthVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e2) {
                    throw new yrh(e2);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e3) {
            throw new yrh(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(qp8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(qp8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(qp8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(qp8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
