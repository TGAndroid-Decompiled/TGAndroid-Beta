package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class pff {
    public static final pse a(ete eteVar) {
        long j;
        try {
            mlc d = eteVar.d();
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
                                                eteVar.h((byte) 96);
                                                String str = new String(eteVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new ese(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        eteVar.h((byte) 64);
                                        byte[] j2 = eteVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new are(mne.o(length, j2));
                                    }
                                    long b3 = eteVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new rre(b3);
                                }
                                return new zqe(eteVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = eteVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            dkb[] dkbVarArr = new dkb[i2];
                            pse pseVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                pse a = a(eteVar);
                                if (pseVar != null && a.compareTo(pseVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + pseVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                dkbVarArr[i3] = new dkb(a, a(eteVar), false, (byte) 19);
                                i3++;
                                pseVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                dkb dkbVar = dkbVarArr[i];
                                if (!treeMap.containsKey((pse) dkbVar.b)) {
                                    treeMap.put((pse) dkbVar.b, (pse) dkbVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new ase(mwd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = eteVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        pse[] pseVarArr = new pse[(int) a2];
                        while (i < a2) {
                            pseVarArr[i] = a(eteVar);
                            i++;
                        }
                        return new uqe(wud.B(pseVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new mre(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new mre(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(xq8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(xq8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(xq8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(xq8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
