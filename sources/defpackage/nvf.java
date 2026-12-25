package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class nvf {
    public static final x6f a(m7f m7fVar) {
        long j;
        try {
            jyc e = m7fVar.e();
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
                                                m7fVar.l((byte) 96);
                                                String str = new String(m7fVar.n(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new m6f(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        m7fVar.l((byte) 64);
                                        byte[] n = m7fVar.n();
                                        int length = n.length;
                                        b(b, length);
                                        return new i5f(v1f.o(length, n));
                                    }
                                    long b3 = m7fVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new z5f(b3);
                                }
                                return new h5f(m7fVar.f());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long d = m7fVar.d();
                        if (d <= 1000) {
                            b(b, d);
                            int i2 = (int) d;
                            t7b[] t7bVarArr = new t7b[i2];
                            x6f x6fVar = null;
                            int i3 = 0;
                            while (i3 < d) {
                                x6f a = a(m7fVar);
                                if (x6fVar != null && a.compareTo(x6fVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + x6fVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                t7bVarArr[i3] = new t7b(a, a(m7fVar), (byte) 22);
                                i3++;
                                x6fVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                t7b t7bVar = t7bVarArr[i];
                                if (!treeMap.containsKey((x6f) t7bVar.b)) {
                                    treeMap.put((x6f) t7bVar.b, (x6f) t7bVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new i6f(wae.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = m7fVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        x6f[] x6fVarArr = new x6f[(int) a2];
                        while (i < a2) {
                            x6fVarArr[i] = a(m7fVar);
                            i++;
                        }
                        return new c5f(f9e.B(x6fVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e2) {
                    throw new u5f(e2);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e3) {
            throw new u5f(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(k09.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(k09.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(k09.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(k09.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
