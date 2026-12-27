package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class igh {
    public static final mrg a(bsg bsgVar) {
        long j;
        try {
            aje e = bsgVar.e();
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
                                                bsgVar.l((byte) 96);
                                                String str = new String(bsgVar.n(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new brg(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        bsgVar.l((byte) 64);
                                        byte[] n = bsgVar.n();
                                        int length = n.length;
                                        b(b, length);
                                        return new xpg(kmg.o(length, n));
                                    }
                                    long b3 = bsgVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new oqg(b3);
                                }
                                return new wpg(bsgVar.f());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long d = bsgVar.d();
                        if (d <= 1000) {
                            b(b, d);
                            int i2 = (int) d;
                            l8b[] l8bVarArr = new l8b[i2];
                            mrg mrgVar = null;
                            int i3 = 0;
                            while (i3 < d) {
                                mrg a = a(bsgVar);
                                if (mrgVar != null && a.compareTo(mrgVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + mrgVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                l8bVarArr[i3] = new l8b(a, a(bsgVar), (byte) 22);
                                i3++;
                                mrgVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                l8b l8bVar = l8bVarArr[i];
                                if (!treeMap.containsKey((mrg) l8bVar.b)) {
                                    treeMap.put((mrg) l8bVar.b, (mrg) l8bVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new xqg(mvf.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = bsgVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        mrg[] mrgVarArr = new mrg[(int) a2];
                        while (i < a2) {
                            mrgVarArr[i] = a(bsgVar);
                            i++;
                        }
                        return new rpg(vtf.B(mrgVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e2) {
                    throw new jqg(e2);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e3) {
            throw new jqg(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(g19.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(g19.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(g19.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(g19.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
