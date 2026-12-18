package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class huf {
    public static final t5f a(i6f i6fVar) {
        long j;
        try {
            ixc d = i6fVar.d();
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
                                                i6fVar.k((byte) 96);
                                                String str = new String(i6fVar.m(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new i5f(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        i6fVar.k((byte) 64);
                                        byte[] m = i6fVar.m();
                                        int length = m.length;
                                        b(b, length);
                                        return new e4f(q0f.o(length, m));
                                    }
                                    long b3 = i6fVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new v4f(b3);
                                }
                                return new d4f(i6fVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = i6fVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            iga[] igaVarArr = new iga[i2];
                            t5f t5fVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                t5f a = a(i6fVar);
                                if (t5fVar != null && a.compareTo(t5fVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + t5fVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                igaVarArr[i3] = new iga(a, a(i6fVar), (byte) 25);
                                i3++;
                                t5fVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                iga igaVar = igaVarArr[i];
                                if (!treeMap.containsKey((t5f) igaVar.b)) {
                                    treeMap.put((t5f) igaVar.b, (t5f) igaVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new e5f(p9e.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = i6fVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        t5f[] t5fVarArr = new t5f[(int) a2];
                        while (i < a2) {
                            t5fVarArr[i] = a(i6fVar);
                            i++;
                        }
                        return new y3f(z7e.B(t5fVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new q4f(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new q4f(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(wz8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(wz8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(wz8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(wz8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
