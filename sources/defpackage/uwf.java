package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class uwf {
    public static final g8f a(v8f v8fVar) {
        long j;
        try {
            uzc e = v8fVar.e();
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
                                                v8fVar.l((byte) 96);
                                                String str = new String(v8fVar.n(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new v7f(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        v8fVar.l((byte) 64);
                                        byte[] n = v8fVar.n();
                                        int length = n.length;
                                        b(b, length);
                                        return new r6f(e3f.o(length, n));
                                    }
                                    long b3 = v8fVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new i7f(b3);
                                }
                                return new q6f(v8fVar.f());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long d = v8fVar.d();
                        if (d <= 1000) {
                            b(b, d);
                            int i2 = (int) d;
                            s8b[] s8bVarArr = new s8b[i2];
                            g8f g8fVar = null;
                            int i3 = 0;
                            while (i3 < d) {
                                g8f a = a(v8fVar);
                                if (g8fVar != null && a.compareTo(g8fVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + g8fVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                s8bVarArr[i3] = new s8b(a, a(v8fVar), (byte) 22);
                                i3++;
                                g8fVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                s8b s8bVar = s8bVarArr[i];
                                if (!treeMap.containsKey((g8f) s8bVar.b)) {
                                    treeMap.put((g8f) s8bVar.b, (g8f) s8bVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new r7f(ece.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = v8fVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        g8f[] g8fVarArr = new g8f[(int) a2];
                        while (i < a2) {
                            g8fVarArr[i] = a(v8fVar);
                            i++;
                        }
                        return new l6f(oae.B(g8fVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e2) {
                    throw new d7f(e2);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e3) {
            throw new d7f(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(j19.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(j19.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(j19.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(j19.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
