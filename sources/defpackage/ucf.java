package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class ucf {
    public static final xpe a(mqe mqeVar) {
        long j;
        try {
            xic d = mqeVar.d();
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
                                                mqeVar.h((byte) 96);
                                                String str = new String(mqeVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new mpe(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        mqeVar.h((byte) 64);
                                        byte[] j2 = mqeVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new ioe(vke.o(length, j2));
                                    }
                                    long b3 = mqeVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new zoe(b3);
                                }
                                return new hoe(mqeVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = mqeVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            mob[] mobVarArr = new mob[i2];
                            xpe xpeVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                xpe a = a(mqeVar);
                                if (xpeVar != null && a.compareTo(xpeVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + xpeVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                mobVarArr[i3] = new mob(a, a(mqeVar), false, (byte) 17);
                                i3++;
                                xpeVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                mob mobVar = mobVarArr[i];
                                if (!treeMap.containsKey((xpe) mobVar.b)) {
                                    treeMap.put((xpe) mobVar.b, (xpe) mobVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new ipe(utd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = mqeVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        xpe[] xpeVarArr = new xpe[(int) a2];
                        while (i < a2) {
                            xpeVarArr[i] = a(mqeVar);
                            i++;
                        }
                        return new coe(dsd.B(xpeVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new uoe(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new uoe(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(vo8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(vo8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(vo8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(vo8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
