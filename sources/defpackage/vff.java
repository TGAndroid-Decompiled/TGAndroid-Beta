package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class vff {
    public static final use a(jte jteVar) {
        long j;
        try {
            tlc d = jteVar.d();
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
                                                jteVar.h((byte) 96);
                                                String str = new String(jteVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new jse(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        jteVar.h((byte) 64);
                                        byte[] j2 = jteVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new fre(sne.o(length, j2));
                                    }
                                    long b3 = jteVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new wre(b3);
                                }
                                return new ere(jteVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = jteVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            bec[] becVarArr = new bec[i2];
                            use useVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                use a = a(jteVar);
                                if (useVar != null && a.compareTo(useVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + useVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                becVarArr[i3] = new bec(a, a(jteVar), false, (byte) 17);
                                i3++;
                                useVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                bec becVar = becVarArr[i];
                                if (!treeMap.containsKey((use) becVar.b)) {
                                    treeMap.put((use) becVar.b, (use) becVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new fse(rwd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = jteVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        use[] useVarArr = new use[(int) a2];
                        while (i < a2) {
                            useVarArr[i] = a(jteVar);
                            i++;
                        }
                        return new zqe(bvd.B(useVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new rre(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new rre(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(er8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(er8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(er8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(er8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
