package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class vlf {
    public static final uye a(jze jzeVar) {
        long j;
        try {
            mrc e = jzeVar.e();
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
                                                jzeVar.i((byte) 96);
                                                String str = new String(jzeVar.k(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new jye(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        jzeVar.i((byte) 64);
                                        byte[] k = jzeVar.k();
                                        int length = k.length;
                                        b(b, length);
                                        return new fxe(ste.o(length, k));
                                    }
                                    long b3 = jzeVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new wxe(b3);
                                }
                                return new exe(jzeVar.f());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long d = jzeVar.d();
                        if (d <= 1000) {
                            b(b, d);
                            int i2 = (int) d;
                            zob[] zobVarArr = new zob[i2];
                            uye uyeVar = null;
                            int i3 = 0;
                            while (i3 < d) {
                                uye a = a(jzeVar);
                                if (uyeVar != null && a.compareTo(uyeVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + uyeVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                zobVarArr[i3] = new zob(a, a(jzeVar), false, (byte) 19);
                                i3++;
                                uyeVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                zob zobVar = zobVarArr[i];
                                if (!treeMap.containsKey((uye) zobVar.b)) {
                                    treeMap.put((uye) zobVar.b, (uye) zobVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new fye(t2e.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = jzeVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        uye[] uyeVarArr = new uye[(int) a2];
                        while (i < a2) {
                            uyeVarArr[i] = a(jzeVar);
                            i++;
                        }
                        return new zwe(d1e.B(uyeVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e2) {
                    throw new rxe(e2);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e3) {
            throw new rxe(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(vu8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(vu8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(vu8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(vu8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
