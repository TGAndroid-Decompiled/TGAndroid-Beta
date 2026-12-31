package defpackage;

import android.util.Pair;
import j$.util.Objects;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
public abstract class g01 {
    public static final Pair a = new Pair(0, 10);

    static {
        vr5.w((byte) -66, (byte) 122, (byte) -49, (byte) -53, (byte) -105, (byte) -87, (byte) 66, (byte) -24, (byte) -100, (byte) 113, (byte) -103, (byte) -108, (byte) -111, (byte) -29, (byte) -81, (byte) -84);
    }

    public static ByteBuffer a(qq4 qq4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        List list = qq4Var.w;
        if (list.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        a7i.e("csd-0 and/or csd-1 not found in the format for avcC box.", z);
        byte[] bArr = (byte[]) list.get(0);
        if (bArr.length > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        a7i.e("csd-0 is empty for avcC box.", z2);
        byte[] bArr2 = (byte[]) list.get(1);
        if (bArr2.length > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        a7i.e("csd-1 is empty for avcC box.", z3);
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        ByteBuffer wrap2 = ByteBuffer.wrap(bArr2);
        ByteBuffer allocate = ByteBuffer.allocate(wrap2.limit() + wrap.limit() + 200);
        allocate.put((byte) 1);
        wd9 a2 = f0h.a(wrap);
        a7i.e("SPS data not found in csd0 for avcC box.", !a2.isEmpty());
        ByteBuffer byteBuffer = (ByteBuffer) a2.get(0);
        int remaining = byteBuffer.remaining();
        byte[] bArr3 = new byte[remaining];
        byteBuffer.get(bArr3);
        byteBuffer.rewind();
        co7 k = jpg.k(0, remaining, bArr3);
        allocate.put((byte) k.a);
        allocate.put((byte) k.b);
        allocate.put((byte) k.c);
        allocate.put((byte) -1);
        allocate.put((byte) -31);
        allocate.putShort((short) byteBuffer.remaining());
        allocate.put(byteBuffer);
        byteBuffer.rewind();
        wd9 a3 = f0h.a(wrap2);
        a7i.p("PPS data not found in csd1 for avcC box.", !a3.isEmpty());
        allocate.put((byte) 1);
        ByteBuffer byteBuffer2 = (ByteBuffer) a3.get(0);
        allocate.putShort((short) byteBuffer2.remaining());
        allocate.put(byteBuffer2);
        byteBuffer2.rewind();
        allocate.flip();
        return f4h.c("avcC", allocate);
    }

    public static ByteBuffer b(qq4 qq4Var) {
        char c;
        ByteBuffer a2;
        int i;
        int i2;
        ByteBuffer c2;
        boolean z;
        boolean z2;
        int i3;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i4;
        char c3;
        String str = qq4Var.t;
        String str2 = qq4Var.l;
        List list = qq4Var.w;
        str.getClass();
        int i5 = 6;
        byte b = 8;
        boolean z7 = true;
        char c4 = 1;
        r14 = true;
        boolean z8 = true;
        int i6 = 0;
        switch (str.hashCode()) {
            case -1851077871:
                if (str.equals("video/dolby-vision")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1662735862:
                if (str.equals("video/av01")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1606874997:
                if (str.equals("audio/amr-wb")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1003765268:
                if (str.equals("audio/vorbis")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1331836563:
                if (str.equals("video/apv")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 1503095341:
                if (str.equals("audio/3gpp")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 1504698186:
                if (str.equals("audio/iamf")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                Pair h = h(qq4Var);
                a7i.l(h, "Can't identify Dolby vision profile");
                if (((Integer) h.first).intValue() <= 8) {
                    a2 = k(qq4Var);
                } else {
                    a2 = a(qq4Var);
                }
                int intValue = ((Integer) h.first).intValue();
                int intValue2 = ((Integer) h.second).intValue();
                byte[] bArr = zk2.a;
                byte[] bArr2 = new byte[24];
                if (intValue == 8) {
                    i = 4;
                    i2 = 0;
                } else if (intValue == 9) {
                    i = 2;
                    i2 = 1;
                } else {
                    i = 0;
                    i2 = 0;
                }
                bArr2[0] = 1;
                bArr2[1] = 0;
                byte b2 = (byte) ((intValue & 127) << 1);
                bArr2[2] = b2;
                bArr2[2] = (byte) ((b2 | ((intValue2 >> 5) & 1)) & 255);
                byte b3 = (byte) ((intValue2 & 31) << 3);
                bArr2[3] = b3;
                byte b4 = (byte) (b3 | 4);
                bArr2[3] = b4;
                byte b5 = b4;
                bArr2[3] = b5;
                bArr2[3] = (byte) (b5 | 1);
                byte b6 = (byte) (i << 4);
                bArr2[4] = b6;
                bArr2[4] = (byte) (b6 | (i2 << 2));
                int intValue3 = ((Integer) h.first).intValue();
                if (intValue3 == 5) {
                    c2 = f4h.c("dvcC", ByteBuffer.wrap(bArr2));
                } else if (intValue3 != 8 && intValue3 != 9) {
                    qf6.j(loa.k(intValue3, "Unsupported Dolby Vision profile "));
                    return null;
                } else {
                    c2 = f4h.c("dvvC", ByteBuffer.wrap(bArr2));
                }
                return f4h.a(a2, c2);
            case 1:
                ByteBuffer allocate = ByteBuffer.allocate(7);
                allocate.put("    ".getBytes(StandardCharsets.UTF_8));
                allocate.put((byte) 0);
                Pair pair = a;
                if (str2 != null) {
                    List p0 = k49.L('.').p0(str2);
                    if (p0.size() >= 3) {
                        try {
                            pair = new Pair(Integer.valueOf(Integer.parseInt((String) p0.get(1))), Integer.valueOf(Integer.parseInt((String) p0.get(2))));
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                allocate.put(((Integer) pair.second).byteValue());
                allocate.put(((Integer) pair.first).byteValue());
                allocate.flip();
                return f4h.c("d263", allocate);
            case 2:
                return f4h.c("av1C", ByteBuffer.wrap((byte[]) list.get(0)));
            case 3:
                return k(qq4Var);
            case 4:
                return d((short) -31745);
            case 5:
            case 6:
                return f(qq4Var);
            case 7:
                return ByteBuffer.allocate(0);
            case '\b':
                return f(qq4Var);
            case '\t':
                a7i.e("csd-0 is not found in the format for apvC box", !list.isEmpty());
                byte[] bArr3 = (byte[]) list.get(0);
                if (bArr3.length <= 0) {
                    z7 = false;
                }
                a7i.e("csd-0 is empty for apvC box.", z7);
                ByteBuffer allocate2 = ByteBuffer.allocate(bArr3.length + 4);
                allocate2.putInt(0);
                allocate2.put(bArr3);
                allocate2.flip();
                return f4h.c("apvC", allocate2);
            case '\n':
                return a(qq4Var);
            case 11:
                return d((short) -32257);
            case '\f':
                if (list.size() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                a7i.c(list.size(), "Expected only 1 byte array of initialization data for IAMF codec, but found %s.", z);
                ByteBuffer wrap = ByteBuffer.wrap((byte[]) list.get(0));
                int remaining = wrap.remaining();
                if (remaining >= 0) {
                    int i7 = remaining;
                    int i8 = 0;
                    while (true) {
                        int i9 = i8 + 1;
                        i7 >>>= 7;
                        if (i7 == 0) {
                            byte[] bArr4 = new byte[i9];
                            int i10 = remaining;
                            while (true) {
                                byte b7 = (byte) (i10 & 127);
                                i10 >>>= 7;
                                if (i10 != 0) {
                                    b7 = (byte) (b7 | 128);
                                }
                                int i11 = i6 + 1;
                                bArr4[i6] = b7;
                                if (i10 == 0) {
                                    ByteBuffer allocate3 = ByteBuffer.allocate(i8 + 2 + remaining);
                                    allocate3.put((byte) 1);
                                    allocate3.put(bArr4);
                                    allocate3.put(wrap);
                                    allocate3.flip();
                                    return f4h.c("iacb", allocate3);
                                }
                                i6 = i11;
                            }
                        } else {
                            i8 = i9;
                        }
                    }
                } else {
                    qf6.j("Value must be non-negative.");
                    return null;
                }
            case '\r':
                a7i.e("csd-0 not found in the format for dOps box.", !list.isEmpty());
                byte[] bArr5 = zk2.a;
                a7i.e("csd-0 must be present for Opus.", !list.isEmpty());
                byte[] bArr6 = (byte[]) list.get(0);
                if (bArr6.length >= 8) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a7i.f(z2);
                h48 h48Var = new h48(bArr6);
                int length = bArr6.length;
                String y = h48Var.y(8, StandardCharsets.UTF_8);
                if (y.equals("AOPUSHDR")) {
                    if (bArr6.length >= 24) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    a7i.f(z4);
                    long p = h48Var.p();
                    if (16 + p <= bArr6.length) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    a7i.f(z5);
                    length = (int) p;
                    i3 = 16;
                } else {
                    a7i.f(y.equals("OpusHead"));
                    i3 = 0;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr6, i3, length + i3);
                if (copyOfRange.length >= 8) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a7i.f(z3);
                ByteBuffer allocate4 = ByteBuffer.allocate(copyOfRange.length);
                allocate4.put(copyOfRange, 8, copyOfRange.length - 8);
                if (allocate4.get(0) != 0 && allocate4.get(0) != 1) {
                    z8 = false;
                }
                a7i.q(z8);
                allocate4.put(0, (byte) 0);
                allocate4.flip();
                return f4h.c("dOps", allocate4);
            case 14:
                jm2 jm2Var = qq4Var.L;
                a7i.e("csd-0 is not found in the format for vpcC box", !list.isEmpty());
                byte[] bArr7 = (byte[]) list.get(0);
                if (bArr7.length > 3) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                a7i.e("csd-0 for vp9 is invalid.", z6);
                if (h1i.c(bArr7) == 16777216) {
                    return f4h.c("vpcC", ByteBuffer.wrap(bArr7));
                }
                ByteBuffer allocate5 = ByteBuffer.allocate(200);
                allocate5.putInt(16777216);
                int i12 = (jm2Var == null || (i12 = jm2Var.b) == -1) ? 0 : 0;
                byte b8 = 0;
                byte b9 = 0;
                byte b10 = 10;
                for (int i13 = 0; i13 < bArr7.length; i13 += 3) {
                    byte b11 = bArr7[i13];
                    int i14 = i13 + 2;
                    if (b11 != 1) {
                        if (b11 != 2) {
                            if (b11 != 3) {
                                if (b11 == 4) {
                                    b9 = bArr7[i14];
                                }
                            } else {
                                b = bArr7[i14];
                            }
                        } else {
                            b10 = bArr7[i14];
                        }
                    } else {
                        b8 = bArr7[i14];
                    }
                }
                ByteBuffer allocate6 = ByteBuffer.allocate(3);
                allocate6.put(b8);
                allocate6.put(b10);
                allocate6.put((byte) ((b << 4) | (b9 << 1) | i12));
                allocate6.flip();
                allocate5.put(allocate6);
                if (jm2Var != null) {
                    int i15 = jm2Var.a;
                    if (i15 != 2) {
                        if (i15 != 6) {
                            c3 = 1;
                        } else {
                            c3 = '\t';
                        }
                    } else {
                        c3 = 5;
                    }
                    i4 = jm2.d(jm2Var.c);
                    if (i15 != 2) {
                        if (i15 != 6) {
                            i5 = 1;
                        } else {
                            i5 = 9;
                        }
                    }
                    c4 = c3;
                } else {
                    i4 = 1;
                    i5 = 1;
                }
                allocate5.put((byte) c4);
                allocate5.put((byte) i4);
                allocate5.put((byte) i5);
                allocate5.putShort((short) 0);
                allocate5.flip();
                return f4h.c("vpcC", allocate5);
            default:
                qf6.j("Unsupported format: ".concat(str));
                return null;
        }
    }

    public static String c(qq4 qq4Var) {
        String str = qq4Var.t;
        int i = qq4Var.Q;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1851077871:
                if (str.equals("video/dolby-vision")) {
                    c = 0;
                    break;
                }
                break;
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c = 1;
                    break;
                }
                break;
            case -1662735862:
                if (str.equals("video/av01")) {
                    c = 2;
                    break;
                }
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c = 3;
                    break;
                }
                break;
            case -1606874997:
                if (str.equals("audio/amr-wb")) {
                    c = 4;
                    break;
                }
                break;
            case -1003765268:
                if (str.equals("audio/vorbis")) {
                    c = 5;
                    break;
                }
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c = 6;
                    break;
                }
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    c = 7;
                    break;
                }
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c = '\b';
                    break;
                }
                break;
            case 1331836563:
                if (str.equals("video/apv")) {
                    c = '\t';
                    break;
                }
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = '\n';
                    break;
                }
                break;
            case 1503095341:
                if (str.equals("audio/3gpp")) {
                    c = 11;
                    break;
                }
                break;
            case 1504698186:
                if (str.equals("audio/iamf")) {
                    c = '\f';
                    break;
                }
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    c = '\r';
                    break;
                }
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c = 14;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                Pair h = h(qq4Var);
                a7i.l(h, "Dolby Vision profile and level is not found.");
                int intValue = ((Integer) h.first).intValue();
                if (intValue != 5) {
                    if (intValue != 8) {
                        if (intValue == 9) {
                            return "avc1";
                        }
                        throw new IllegalArgumentException("Unsupported profile " + h.first + " for format: " + str);
                    }
                    return "hvc1";
                }
                return "dvh1";
            case 1:
                return "s263";
            case 2:
                return "av01";
            case 3:
                return "hvc1";
            case 4:
                return "sawb";
            case 5:
            case 6:
                return "mp4a";
            case 7:
                if (i == 2) {
                    return "sowt";
                }
                if (i == 268435456) {
                    return "twos";
                }
                qf6.j(loa.k(i, "Unsupported PCM encoding: "));
                return null;
            case '\b':
                return "mp4v-es";
            case '\t':
                return "apv1";
            case '\n':
                return "avc1";
            case 11:
                return "samr";
            case '\f':
                return "iamf";
            case '\r':
                return "Opus";
            case 14:
                return "vp09";
            default:
                qf6.j("Unsupported format: ".concat(str));
                return null;
        }
    }

    public static ByteBuffer d(short s) {
        ByteBuffer allocate = ByteBuffer.allocate(200);
        allocate.put("    ".getBytes(StandardCharsets.UTF_8));
        allocate.put((byte) 0);
        allocate.putShort(s);
        allocate.put((byte) 0);
        allocate.put((byte) 1);
        allocate.flip();
        return f4h.c("damr", allocate);
    }

    public static ByteBuffer e(long j, long j2) {
        ByteBuffer allocate = ByteBuffer.allocate(20);
        allocate.putLong(j);
        allocate.putLong(j2);
        allocate.putShort((short) 1);
        allocate.putShort((short) 0);
        allocate.flip();
        return allocate;
    }

    public static ByteBuffer f(qq4 qq4Var) {
        boolean z;
        ByteBuffer wrap;
        byte b;
        boolean z2;
        Byte b2;
        int i;
        int i2;
        boolean z3;
        List list = qq4Var.w;
        a7i.e("csd-0 not found in the format for esds box.", !list.isEmpty());
        int i3 = 0;
        byte[] bArr = (byte[]) list.get(0);
        if (bArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.e("csd-0 is empty for esds box.", z);
        String str = qq4Var.t;
        str.getClass();
        if (str.equals("audio/vorbis")) {
            byte[] bArr2 = zk2.a;
            if (list.size() > 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            a7i.e("csd-0 and csd-1 must be present for Vorbis.", z3);
            byte[] bArr3 = (byte[]) list.get(0);
            byte[] bArr4 = (byte[]) list.get(1);
            int length = bArr3.length;
            int length2 = bArr4.length;
            int i4 = length / 255;
            byte[] bArr5 = new byte[i4 + 1];
            Arrays.fill(bArr5, (byte) -1);
            bArr5[i4] = (byte) (length % 255);
            Arrays.fill(r7, (byte) -1);
            byte[] bArr6 = {23};
            wrap = ByteBuffer.allocate(i4 + 3 + length + 23 + length2);
            wrap.put((byte) 2);
            wrap.put(bArr5);
            wrap.put(bArr6);
            wrap.put(bArr3);
            wrap.put(new byte[]{3, 118, 111, 114, 98, 105, 115, 7, 0, 0, 0, 97, 110, 100, 114, 111, 105, 100, 0, 0, 0, 0, 1});
            wrap.put(bArr4);
            wrap.flip();
        } else {
            wrap = ByteBuffer.wrap(bArr);
        }
        int i5 = qq4Var.j;
        int i6 = qq4Var.i;
        boolean m = rj7.m(str);
        int remaining = wrap.remaining();
        ByteBuffer i7 = i(remaining);
        ByteBuffer i8 = i(i7.remaining() + remaining + 14);
        ByteBuffer i9 = i(i8.remaining() + i7.remaining() + remaining + 21);
        ByteBuffer allocate = ByteBuffer.allocate(remaining + 200);
        allocate.putInt(0);
        allocate.put((byte) 3);
        allocate.put(i9);
        allocate.putShort((short) 0);
        if (m) {
            b = 31;
        } else {
            b = 0;
        }
        allocate.put(b);
        allocate.put((byte) 4);
        allocate.put(i8);
        switch (str.hashCode()) {
            case -1003765268:
                if (str.equals("audio/vorbis")) {
                    z2 = false;
                    break;
                }
                z2 = true;
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    z2 = true;
                    break;
                }
                z2 = true;
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    z2 = true;
                    break;
                }
                z2 = true;
                break;
            default:
                z2 = true;
                break;
        }
        switch (z2) {
            case false:
                b2 = (byte) -35;
                break;
            case true:
                b2 = (byte) 64;
                break;
            case true:
                b2 = (byte) 32;
                break;
            default:
                b2 = null;
                break;
        }
        b2.getClass();
        allocate.put(b2.byteValue());
        if (m) {
            i = 16;
        } else {
            i = 20;
        }
        allocate.put((byte) (i | 1));
        if (m) {
            i2 = 96000;
        } else {
            i2 = 768;
        }
        allocate.putShort((short) ((i2 >> 8) & 65535));
        allocate.put((byte) 0);
        if (i5 == -1) {
            i5 = 0;
        }
        allocate.putInt(i5);
        if (i6 != -1) {
            i3 = i6;
        }
        allocate.putInt(i3);
        allocate.put((byte) 5);
        allocate.put(i7);
        allocate.put(wrap);
        wrap.rewind();
        allocate.put((byte) 6);
        allocate.put((byte) 1);
        allocate.put((byte) 2);
        allocate.flip();
        return f4h.c("esds", allocate);
    }

    public static ByteBuffer g() {
        ArrayList arrayList = new ArrayList();
        String str = pjf.a;
        arrayList.add(ByteBuffer.wrap("isom".getBytes(StandardCharsets.UTF_8)));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt(131072);
        allocate.flip();
        arrayList.add(allocate);
        String[] strArr = {"isom", "iso2", "mp41"};
        for (int i = 0; i < 3; i++) {
            arrayList.add(ByteBuffer.wrap(strArr[i].getBytes(StandardCharsets.UTF_8)));
        }
        return f4h.b("ftyp", arrayList);
    }

    public static Pair h(qq4 qq4Var) {
        String str = qq4Var.l;
        a7i.l(str, "Codec string is null for Dolby Vision format.");
        List p0 = k49.L('.').p0(str);
        if (p0.size() < 3) {
            log.g("Boxes", "Invalid Dolby Vision codec string: ".concat(str));
            return null;
        }
        return Pair.create(Integer.valueOf(Integer.parseInt((String) p0.get(1))), Integer.valueOf(Integer.parseInt((String) p0.get(2))));
    }

    public static ByteBuffer i(int i) {
        ArrayDeque arrayDeque = new ArrayDeque();
        int i2 = 0;
        while (true) {
            arrayDeque.push(Byte.valueOf((byte) (i2 | (i & 127))));
            i >>= 7;
            if (i <= 0) {
                break;
            }
            i2 = 128;
        }
        ByteBuffer allocate = ByteBuffer.allocate(arrayDeque.size());
        while (!arrayDeque.isEmpty()) {
            allocate.put(((Byte) arrayDeque.removeFirst()).byteValue());
        }
        allocate.flip();
        return allocate;
    }

    public static ByteBuffer j(String str, String str2) {
        ByteBuffer allocate = ByteBuffer.allocate(200);
        allocate.putInt(0);
        allocate.putInt(0);
        String str3 = pjf.a;
        Charset charset = StandardCharsets.UTF_8;
        allocate.put(str.getBytes(charset));
        allocate.putInt(0);
        allocate.putInt(0);
        allocate.putInt(0);
        allocate.put(str2.getBytes(charset));
        allocate.put((byte) 0);
        allocate.flip();
        return f4h.c("hdlr", allocate);
    }

    public static ByteBuffer k(qq4 qq4Var) {
        boolean z;
        List list = qq4Var.w;
        a7i.e("csd-0 not found in the format for hvcC box.", !list.isEmpty());
        byte[] bArr = (byte[]) list.get(0);
        if (bArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.e("csd-0 is empty for hvcC box.", z);
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        ByteBuffer allocate = ByteBuffer.allocate(wrap.limit() + 200);
        wd9 a2 = f0h.a(wrap);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < a2.d; i++) {
            ByteBuffer byteBuffer = (ByteBuffer) a2.get(i);
            ByteBuffer allocate2 = ByteBuffer.allocate(byteBuffer.limit());
            int i2 = 0;
            for (int i3 = 0; i3 < byteBuffer.limit(); i3++) {
                if (byteBuffer.get(i3) != 3 || i2 < 2) {
                    allocate2.put(byteBuffer.get(i3));
                }
                if (byteBuffer.get(i3) == 0) {
                    i2++;
                } else {
                    i2 = 0;
                }
            }
            allocate2.flip();
            arrayList.add(allocate2);
        }
        allocate.put((byte) 1);
        ByteBuffer byteBuffer2 = (ByteBuffer) arrayList.get(0);
        if (byteBuffer2.get(byteBuffer2.position()) == 64) {
            allocate.put(byteBuffer2.get(6));
            allocate.putInt(byteBuffer2.getInt(7));
            allocate.putInt(byteBuffer2.getInt(11));
            allocate.putShort(byteBuffer2.getShort(15));
            allocate.put(byteBuffer2.get(17));
            allocate.putShort((short) -4096);
            allocate.put((byte) -4);
            int i4 = a2.d;
            ByteBuffer byteBuffer3 = (ByteBuffer) a2.get(1);
            int remaining = byteBuffer3.remaining();
            byte[] bArr2 = new byte[remaining];
            byteBuffer3.get(bArr2);
            byteBuffer3.rewind();
            zn7 i5 = jpg.i(bArr2, 0, remaining, null);
            allocate.put((byte) (i5.c | 252));
            allocate.put((byte) (i5.d | 248));
            allocate.put((byte) (i5.e | 248));
            allocate.putShort((short) 0);
            allocate.put((byte) 15);
            allocate.put((byte) i4);
            for (int i6 = 0; i6 < i4; i6++) {
                ByteBuffer byteBuffer4 = (ByteBuffer) a2.get(i6);
                allocate.put((byte) ((byteBuffer4.get(0) >> 1) & 63));
                allocate.putShort((short) 1);
                allocate.putShort((short) byteBuffer4.limit());
                allocate.put(byteBuffer4);
            }
            allocate.flip();
            return f4h.c("hvcC", allocate);
        }
        qf6.j("First NALU in csd-0 is not the VPS.");
        return null;
    }

    public static ByteBuffer l(ArrayList arrayList, r7g r7gVar) {
        boolean z;
        ByteBuffer c;
        ByteBuffer b;
        long j;
        int i;
        String str;
        String str2;
        HashSet hashSet;
        int i2;
        HashMap hashMap;
        int i3;
        int i4;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        ByteBuffer byteBuffer;
        long j4;
        int i5;
        ByteBuffer allocate;
        int i6;
        int i7;
        ByteBuffer c2;
        char c3;
        ByteBuffer c4;
        ByteBuffer b2;
        String str3;
        String str4;
        boolean z4;
        String str5;
        ByteBuffer byteBuffer2;
        ByteBuffer b3;
        int i8;
        int i9;
        HashMap hashMap2;
        short s;
        byte[] k0;
        long j5;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        int i10;
        ByteBuffer allocate2;
        short s2;
        short s3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i11;
        int i12;
        short s4;
        short s5;
        ByteBuffer byteBuffer5;
        int i13;
        int i14;
        byte b4;
        ByteBuffer allocate3;
        boolean z5;
        ArrayList arrayList4 = arrayList;
        nl7 nl7Var = (nl7) r7gVar.d;
        HashSet hashSet2 = (HashSet) r7gVar.c;
        int i15 = (int) nl7Var.a;
        int i16 = (int) nl7Var.b;
        long j6 = Long.MAX_VALUE;
        for (int i17 = 0; i17 < arrayList4.size(); i17++) {
            d8f d8fVar = (d8f) arrayList4.get(i17);
            if (!d8fVar.c.isEmpty()) {
                j6 = Math.min(((e21) d8fVar.c.get(0)).a, j6);
            }
        }
        if (j6 == Long.MAX_VALUE) {
            j6 = -9223372036854775807L;
        }
        if (j6 == -9223372036854775807L) {
            return ByteBuffer.allocate(0);
        }
        HashMap hashMap3 = new HashMap();
        int i18 = 1;
        for (int i19 = 0; i19 < arrayList4.size(); i19++) {
            d8f d8fVar2 = (d8f) arrayList4.get(i19);
            if (!d8fVar2.c.isEmpty()) {
                hashMap3.put(Integer.valueOf(d8fVar2.a), Integer.valueOf(i18));
                i18++;
            }
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int i20 = 1;
        long j7 = 0;
        long j8 = 0;
        int i21 = 0;
        while (true) {
            int i22 = 4;
            if (i21 < arrayList4.size()) {
                d8f d8fVar3 = (d8f) arrayList4.get(i21);
                if (d8fVar3.c.isEmpty()) {
                    i9 = i16;
                    hashSet = hashSet2;
                    i8 = i15;
                    hashMap2 = hashMap3;
                    arrayList2 = arrayList5;
                    j = j6;
                    i = i21;
                    arrayList3 = arrayList6;
                } else {
                    qq4 qq4Var = d8fVar3.b;
                    ArrayList arrayList7 = d8fVar3.c;
                    j = j6;
                    if ((Objects.equals(qq4Var.t, "video/av01") || Objects.equals(d8fVar3.b.t, "video/x-vnd.on2.vp9")) && qq4Var.w.isEmpty()) {
                        pq4 a2 = qq4Var.a();
                        byte[] bArr = d8fVar3.j;
                        bArr.getClass();
                        a2.v = vr5.u(bArr);
                        qq4Var = new qq4(a2);
                    }
                    String str6 = qq4Var.d;
                    int i23 = qq4Var.B;
                    int i24 = qq4Var.A;
                    String str7 = str6;
                    String str8 = qq4Var.t;
                    if (str7 == null) {
                        i = i21;
                        str2 = "meta";
                        str = null;
                    } else {
                        Locale forLanguageTag = Locale.forLanguageTag(str7);
                        if (!forLanguageTag.getISO3Language().isEmpty()) {
                            str7 = forLanguageTag.getISO3Language();
                        }
                        i = i21;
                        str = str7;
                        str2 = "meta";
                    }
                    int a3 = d8fVar3.a();
                    String str9 = str;
                    int i25 = i20;
                    long j9 = d8fVar3.k;
                    hashSet = hashSet2;
                    ArrayList arrayList8 = arrayList6;
                    ArrayList arrayList9 = new ArrayList(arrayList7.size());
                    ArrayList arrayList10 = arrayList5;
                    ArrayList arrayList11 = new ArrayList(arrayList7.size());
                    int i26 = i16;
                    if (arrayList7.isEmpty()) {
                        i2 = i15;
                        hashMap = hashMap3;
                        i3 = i23;
                        i4 = i24;
                    } else {
                        long j10 = j8;
                        boolean z6 = false;
                        int i27 = 0;
                        while (i27 < arrayList7.size()) {
                            boolean z7 = z6;
                            long j11 = ((e21) arrayList7.get(i27)).a;
                            arrayList9.add(Long.valueOf(j11));
                            if (j11 < j10) {
                                z6 = true;
                            } else {
                                z6 = z7;
                            }
                            i27++;
                            j10 = j11;
                        }
                        if (z6) {
                            Collections.sort(arrayList9);
                        }
                        long longValue = ((Long) arrayList9.get(0)).longValue();
                        i2 = i15;
                        int i28 = 1;
                        while (true) {
                            hashMap = hashMap3;
                            if (i28 >= arrayList9.size()) {
                                break;
                            }
                            ArrayList arrayList12 = arrayList9;
                            long longValue2 = ((Long) arrayList9.get(i28)).longValue();
                            int i29 = i23;
                            int i30 = i24;
                            long j12 = a3;
                            long n = n(longValue2, j12) - n(longValue, j12);
                            if (n <= 2147483647L) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            a7i.p("Only 32-bit sample duration is allowed", z3);
                            i28 = zo6.h((int) n, i28, 1, arrayList11);
                            longValue = longValue2;
                            hashMap3 = hashMap;
                            arrayList9 = arrayList12;
                            i23 = i29;
                            i24 = i30;
                        }
                        i3 = i23;
                        i4 = i24;
                        if (j9 != -9223372036854775807L) {
                            long j13 = a3;
                            j2 = n(j9, j13) - n(longValue, j13);
                            if (j2 <= 2147483647L) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            a7i.p("Only 32-bit sample duration is allowed", z2);
                        } else {
                            j2 = -1;
                        }
                        int i31 = (int) j2;
                        if (i31 == -1) {
                            if (arrayList11.size() < 2) {
                                i31 = 0;
                            } else {
                                i31 = ((Integer) m1i.c(arrayList11)).intValue();
                            }
                        }
                        arrayList11.add(Integer.valueOf(i31));
                    }
                    long j14 = j8;
                    for (int i32 = 0; i32 < arrayList11.size(); i32++) {
                        j14 += ((Integer) arrayList11.get(i32)).intValue();
                    }
                    if (arrayList7.isEmpty()) {
                        j3 = j8;
                    } else {
                        j3 = ((e21) arrayList7.get(0)).a;
                    }
                    long g0 = pjf.g0(j14, 1000000L, d8fVar3.a(), RoundingMode.HALF_UP);
                    long j15 = j14;
                    if (j3 < j8) {
                        g0 -= Math.abs(j3);
                    }
                    int h = rj7.h(str8);
                    ByteBuffer allocate4 = ByteBuffer.allocate((arrayList11.size() << 3) + 200);
                    allocate4.putInt(0);
                    int position = allocate4.position();
                    allocate4.putInt(0);
                    long j16 = j3;
                    int i33 = -1;
                    int i34 = 0;
                    int i35 = 0;
                    long j17 = -1;
                    while (i34 < arrayList11.size()) {
                        int intValue = ((Integer) arrayList11.get(i34)).intValue();
                        long j18 = j15;
                        long j19 = intValue;
                        if (j17 != j19) {
                            i33 = allocate4.position();
                            allocate4.putInt(1);
                            allocate4.putInt(intValue);
                            i35++;
                            j17 = j19;
                        } else {
                            allocate4.putInt(i33, allocate4.getInt(i33) + 1);
                        }
                        i34++;
                        j15 = j18;
                    }
                    long j20 = j15;
                    allocate4.putInt(position, i35);
                    allocate4.flip();
                    ByteBuffer c5 = f4h.c("stts", allocate4);
                    if (rj7.m(str8)) {
                        int a4 = d8fVar3.a();
                        ArrayList arrayList13 = new ArrayList(arrayList7.size());
                        if (arrayList7.isEmpty()) {
                            byteBuffer = c5;
                            j4 = g0;
                        } else {
                            long j21 = ((e21) arrayList7.get(0)).a;
                            long j22 = j8;
                            long j23 = j22;
                            boolean z8 = false;
                            int i36 = 0;
                            while (i36 < arrayList7.size()) {
                                long j24 = j21;
                                long j25 = ((e21) arrayList7.get(i36)).a - j24;
                                long j26 = g0;
                                long n2 = n(j25, a4) - j22;
                                if (n2 <= 2147483647L) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                ByteBuffer byteBuffer6 = c5;
                                a7i.p("Only 32-bit composition offset is allowed", z5);
                                int i37 = a4;
                                j22 += ((Integer) arrayList11.get(i36)).intValue();
                                arrayList13.add(Integer.valueOf((int) n2));
                                if (j25 < j23) {
                                    z8 = true;
                                }
                                i36++;
                                a4 = i37;
                                j23 = j25;
                                j21 = j24;
                                g0 = j26;
                                c5 = byteBuffer6;
                            }
                            byteBuffer = c5;
                            j4 = g0;
                            if (!z8) {
                                arrayList13.clear();
                            }
                        }
                        if (arrayList13.isEmpty()) {
                            allocate = ByteBuffer.allocate(0);
                        } else {
                            ByteBuffer allocate5 = ByteBuffer.allocate((arrayList13.size() << 3) + 8);
                            allocate5.putInt(16777216);
                            int position2 = allocate5.position();
                            allocate5.putInt(0);
                            int i38 = 0;
                            int i39 = -1;
                            int i40 = -1;
                            for (int i41 = 0; i41 < arrayList13.size(); i41++) {
                                int intValue2 = ((Integer) arrayList13.get(i41)).intValue();
                                if (i39 != intValue2) {
                                    int position3 = allocate5.position();
                                    allocate5.putInt(1);
                                    allocate5.putInt(intValue2);
                                    i38++;
                                    i40 = position3;
                                    i39 = intValue2;
                                } else {
                                    allocate5.putInt(i40, allocate5.getInt(i40) + 1);
                                }
                            }
                            allocate5.putInt(position2, i38);
                            allocate5.flip();
                            allocate = f4h.c("ctts", allocate5);
                        }
                        i5 = 0;
                    } else {
                        byteBuffer = c5;
                        j4 = g0;
                        i5 = 0;
                        allocate = ByteBuffer.allocate(0);
                    }
                    ByteBuffer allocate6 = ByteBuffer.allocate((arrayList7.size() << 2) + 200);
                    allocate6.putInt(i5);
                    allocate6.putInt(i5);
                    allocate6.putInt(arrayList7.size());
                    for (int i42 = 0; i42 < arrayList7.size(); i42++) {
                        allocate6.putInt(((e21) arrayList7.get(i42)).b);
                    }
                    allocate6.flip();
                    ByteBuffer c6 = f4h.c("stsz", allocate6);
                    ArrayList arrayList14 = d8fVar3.e;
                    ByteBuffer allocate7 = ByteBuffer.allocate((arrayList14.size() * 12) + 200);
                    allocate7.putInt(0);
                    int position4 = allocate7.position();
                    allocate7.putInt(0);
                    int i43 = 1;
                    int i44 = 0;
                    int i45 = -1;
                    for (int i46 = 0; i46 < arrayList14.size(); i46++) {
                        int intValue3 = ((Integer) arrayList14.get(i46)).intValue();
                        if (intValue3 != i45) {
                            allocate7.putInt(i43);
                            allocate7.putInt(intValue3);
                            allocate7.putInt(1);
                            i44++;
                            i45 = intValue3;
                        }
                        i43++;
                    }
                    allocate7.putInt(position4, i44);
                    allocate7.flip();
                    ByteBuffer c7 = f4h.c("stsc", allocate7);
                    ArrayList arrayList15 = d8fVar3.d;
                    ByteBuffer allocate8 = ByteBuffer.allocate((arrayList15.size() << 3) + 8);
                    allocate8.putInt(0);
                    allocate8.putInt(arrayList15.size());
                    for (int i47 = 0; i47 < arrayList15.size(); i47++) {
                        allocate8.putLong(((Long) arrayList15.get(i47)).longValue());
                    }
                    allocate8.flip();
                    ByteBuffer c8 = f4h.c("co64", allocate8);
                    if (h != -1 && h != 5) {
                        if (h != 1) {
                            if (h == 2) {
                                ByteBuffer allocate9 = ByteBuffer.allocate(200);
                                allocate9.putInt(0);
                                allocate9.putShort((short) 0);
                                allocate9.putShort((short) 0);
                                allocate9.putShort((short) 0);
                                allocate9.putShort((short) 0);
                                allocate9.flip();
                                c2 = f4h.c("vmhd", allocate9);
                                ByteBuffer b5 = b(qq4Var);
                                jm2 jm2Var = qq4Var.L;
                                String c9 = c(qq4Var);
                                ByteBuffer allocate10 = ByteBuffer.allocate(b5.limit() + 200);
                                allocate10.putInt(0);
                                allocate10.putShort((short) 0);
                                allocate10.putShort((short) 1);
                                allocate10.putShort((short) 0);
                                allocate10.putShort((short) 0);
                                allocate10.putInt(0);
                                allocate10.putInt(0);
                                allocate10.putInt(0);
                                i7 = i4;
                                if (i7 != -1) {
                                    s4 = (short) i7;
                                } else {
                                    s4 = 0;
                                }
                                allocate10.putShort(s4);
                                i6 = i3;
                                if (i6 != -1) {
                                    s5 = (short) i6;
                                } else {
                                    s5 = 0;
                                }
                                allocate10.putShort(s5);
                                allocate10.putInt(4718592);
                                allocate10.putInt(4718592);
                                allocate10.putInt(0);
                                allocate10.putShort((short) 1);
                                ByteBuffer byteBuffer7 = allocate;
                                long j27 = j8;
                                allocate10.putLong(j27);
                                allocate10.putLong(j27);
                                allocate10.putLong(j27);
                                allocate10.putLong(j27);
                                allocate10.putShort((short) 24);
                                allocate10.putShort((short) -1);
                                allocate10.put(b5);
                                if (jm2Var != null && c9.equals("vp09")) {
                                    byte[] bArr2 = jm2Var.d;
                                    if (bArr2 != null) {
                                        ByteBuffer allocate11 = ByteBuffer.allocate(200);
                                        allocate11.putInt(0);
                                        allocate11.put(bArr2);
                                        allocate11.flip();
                                        allocate3 = f4h.c("SmDm", allocate11);
                                    } else {
                                        allocate3 = ByteBuffer.allocate(0);
                                    }
                                    allocate10.put(allocate3);
                                }
                                ByteBuffer allocate12 = ByteBuffer.allocate(8);
                                allocate12.putInt(65536);
                                allocate12.putInt(65536);
                                allocate12.rewind();
                                allocate10.put(f4h.c("pasp", allocate12));
                                if (jm2Var != null) {
                                    int i48 = jm2Var.a;
                                    ByteBuffer allocate13 = ByteBuffer.allocate(20);
                                    allocate13.put((byte) 110);
                                    allocate13.put((byte) 99);
                                    allocate13.put((byte) 108);
                                    allocate13.put((byte) 120);
                                    if (i48 != 2) {
                                        if (i48 != 6) {
                                            i13 = 1;
                                        } else {
                                            i13 = 9;
                                        }
                                    } else {
                                        i13 = 5;
                                    }
                                    short s6 = (short) i13;
                                    short d = (short) jm2.d(jm2Var.c);
                                    byteBuffer5 = c7;
                                    if (i48 != 2) {
                                        if (i48 != 6) {
                                            i14 = 1;
                                        } else {
                                            i14 = 9;
                                        }
                                    } else {
                                        i14 = 6;
                                    }
                                    short s7 = (short) i14;
                                    if (jm2Var.b == 1) {
                                        b4 = Byte.MIN_VALUE;
                                    } else {
                                        b4 = 0;
                                    }
                                    allocate13.putShort(s6);
                                    allocate13.putShort(d);
                                    allocate13.putShort(s7);
                                    allocate13.put(b4);
                                    allocate13.flip();
                                    allocate10.put(f4h.c("colr", allocate13));
                                } else {
                                    byteBuffer5 = c7;
                                }
                                allocate10.flip();
                                ByteBuffer m = m(f4h.c(c9, allocate10));
                                ByteBuffer allocate14 = ByteBuffer.allocate((arrayList7.size() << 2) + 200);
                                allocate14.putInt(0);
                                int position5 = allocate14.position();
                                allocate14.putInt(arrayList7.size());
                                int i49 = 1;
                                int i50 = 0;
                                for (int i51 = 0; i51 < arrayList7.size(); i51++) {
                                    if ((((e21) arrayList7.get(i51)).c & 1) > 0) {
                                        allocate14.putInt(i49);
                                        i50++;
                                    }
                                    i49++;
                                }
                                allocate14.putInt(position5, i50);
                                allocate14.flip();
                                b2 = f4h.b("stbl", Arrays.asList(m, byteBuffer, byteBuffer7, c6, byteBuffer5, c8, f4h.c("stss", allocate14)));
                                str4 = "vide";
                                str3 = "VideoHandle";
                            } else {
                                qf6.j("Unsupported track type");
                                return null;
                            }
                        } else {
                            i6 = i3;
                            i7 = i4;
                            ByteBuffer allocate15 = ByteBuffer.allocate(200);
                            allocate15.putInt(0);
                            allocate15.putShort((short) 0);
                            allocate15.putShort((short) 0);
                            allocate15.flip();
                            c2 = f4h.c("smhd", allocate15);
                            String c10 = c(qq4Var);
                            ByteBuffer b6 = b(qq4Var);
                            ByteBuffer allocate16 = ByteBuffer.allocate(b6.remaining() + 200);
                            allocate16.putInt(0);
                            allocate16.putShort((short) 0);
                            allocate16.putShort((short) 1);
                            allocate16.putInt(0);
                            allocate16.putInt(0);
                            boolean equals = Objects.equals(str8, "audio/iamf");
                            if (equals) {
                                i11 = 0;
                            } else {
                                i11 = qq4Var.N;
                            }
                            allocate16.putShort((short) i11);
                            allocate16.putShort((short) 16);
                            allocate16.putShort((short) 0);
                            allocate16.putShort((short) 0);
                            if (equals) {
                                i12 = 0;
                            } else {
                                i12 = qq4Var.P;
                            }
                            allocate16.putInt(i12 << 16);
                            allocate16.put(b6);
                            allocate16.flip();
                            b2 = f4h.b("stbl", Arrays.asList(m(f4h.c(c10, allocate16)), byteBuffer, c6, c7, c8));
                            str4 = "soun";
                            str3 = "SoundHandle";
                        }
                    } else {
                        i6 = i3;
                        i7 = i4;
                        ByteBuffer allocate17 = ByteBuffer.allocate(200);
                        allocate17.putInt(0);
                        allocate17.flip();
                        c2 = f4h.c("nmhd", allocate17);
                        if ("application/x-itut-t35".equals(str8)) {
                            List list = qq4Var.w;
                            if (list.size() == 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            a7i.f(z4);
                            ByteBuffer allocate18 = ByteBuffer.allocate(200);
                            allocate18.putInt(0);
                            allocate18.putShort((short) 0);
                            allocate18.putShort((short) 1);
                            if (((byte[]) list.get(0)).length <= 255) {
                                allocate18.put((byte) ((byte[]) list.get(0)).length);
                                allocate18.put((byte[]) list.get(0));
                                allocate18.flip();
                                c4 = f4h.c("it35", allocate18);
                                c3 = 0;
                            } else {
                                qf6.j("t35_identifier cannot be longer than 255 bytes.");
                                return null;
                            }
                        } else {
                            ByteBuffer allocate19 = ByteBuffer.allocate(200);
                            str8.getClass();
                            String str10 = pjf.a;
                            byte[] bytes = str8.getBytes(StandardCharsets.UTF_8);
                            c3 = 0;
                            allocate19.putInt(0);
                            allocate19.putShort((short) 0);
                            allocate19.putShort((short) 1);
                            allocate19.put(bytes);
                            allocate19.put((byte) 0);
                            allocate19.put(bytes);
                            allocate19.put((byte) 0);
                            allocate19.flip();
                            c4 = f4h.c("mett", allocate19);
                        }
                        ByteBuffer[] byteBufferArr = new ByteBuffer[5];
                        byteBufferArr[c3] = m(c4);
                        byteBufferArr[1] = byteBuffer;
                        byteBufferArr[2] = c6;
                        byteBufferArr[3] = c7;
                        byteBufferArr[4] = c8;
                        b2 = f4h.b("stbl", Arrays.asList(byteBufferArr));
                        str3 = "MetaHandle";
                        str4 = str2;
                    }
                    HashMap hashMap4 = new HashMap();
                    for (Map.Entry entry : d8fVar3.h.entrySet()) {
                        ArrayList arrayList16 = new ArrayList();
                        for (Integer num : (List) entry.getValue()) {
                            HashMap hashMap5 = hashMap;
                            if (hashMap5.containsKey(num)) {
                                arrayList16.add((Integer) hashMap5.get(num));
                            }
                            hashMap = hashMap5;
                        }
                        HashMap hashMap6 = hashMap;
                        if (!arrayList16.isEmpty()) {
                            hashMap4.put((Integer) entry.getKey(), arrayList16);
                        }
                        hashMap = hashMap6;
                    }
                    HashMap hashMap7 = hashMap;
                    if (hashMap4.isEmpty()) {
                        b3 = ByteBuffer.allocate(0);
                        str5 = str8;
                        byteBuffer2 = b2;
                    } else {
                        ArrayList arrayList17 = new ArrayList();
                        for (Map.Entry entry2 : hashMap4.entrySet()) {
                            int intValue4 = ((Integer) entry2.getKey()).intValue();
                            List list2 = (List) entry2.getValue();
                            ByteBuffer allocate20 = ByteBuffer.allocate(list2.size() << 2);
                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                allocate20.putInt(((Integer) list2.get(i52)).intValue());
                            }
                            allocate20.flip();
                            ByteBuffer byteBuffer8 = b2;
                            byte[] bArr3 = new byte[i22];
                            bArr3[0] = (byte) (intValue4 >> 24);
                            bArr3[1] = (byte) (intValue4 >> 16);
                            bArr3[2] = (byte) (intValue4 >> 8);
                            bArr3[3] = (byte) intValue4;
                            arrayList17.add(f4h.d(bArr3, allocate20));
                            str8 = str8;
                            b2 = byteBuffer8;
                            i22 = 4;
                        }
                        str5 = str8;
                        byteBuffer2 = b2;
                        b3 = f4h.b("tref", arrayList17);
                    }
                    int i53 = ((ml7) r7gVar.a).a;
                    ByteBuffer allocate21 = ByteBuffer.allocate(200);
                    allocate21.putInt(7);
                    i8 = i2;
                    allocate21.putInt(i8);
                    i9 = i26;
                    allocate21.putInt(i9);
                    allocate21.putInt(i25);
                    allocate21.putInt(0);
                    String str11 = str3;
                    int i54 = i7;
                    hashMap2 = hashMap7;
                    long j28 = j4;
                    allocate21.putInt((int) n(j28, 10000L));
                    allocate21.putInt(0);
                    allocate21.putInt(0);
                    allocate21.putInt(0);
                    if (rj7.i(str5)) {
                        s = 256;
                    } else {
                        s = 0;
                    }
                    allocate21.putShort(s);
                    allocate21.putShort((short) 0);
                    if (i53 != 0) {
                        if (i53 != 90) {
                            if (i53 != 180) {
                                if (i53 == 270) {
                                    k0 = pjf.k0(0, -65536, 0, 65536, 0, 0, 0, 0, 1073741824);
                                } else {
                                    qf6.j(loa.k(i53, "invalid orientation "));
                                    return null;
                                }
                            } else {
                                k0 = pjf.k0(-65536, 0, 0, 0, -65536, 0, 0, 0, 1073741824);
                            }
                        } else {
                            k0 = pjf.k0(0, 65536, 0, -65536, 0, 0, 0, 0, 1073741824);
                        }
                    } else {
                        k0 = pjf.k0(65536, 0, 0, 0, 65536, 0, 0, 0, 1073741824);
                    }
                    allocate21.put(k0);
                    int i55 = i54;
                    if (i55 == -1) {
                        i55 = 0;
                    }
                    if (i6 == -1) {
                        i6 = 0;
                    }
                    allocate21.putInt(i55 << 16);
                    allocate21.putInt(i6 << 16);
                    allocate21.flip();
                    ByteBuffer c11 = f4h.c("tkhd", allocate21);
                    long a5 = d8fVar3.a();
                    if (j > 0) {
                        j8 = 0;
                        j5 = j16 - j;
                    } else {
                        j8 = 0;
                        j5 = j16;
                    }
                    int i56 = (j5 > j8 ? 1 : (j5 == j8 ? 0 : -1));
                    if (i56 != 0) {
                        ByteBuffer allocate22 = ByteBuffer.allocate(50);
                        byteBuffer3 = c11;
                        allocate22.putInt(16777216);
                        if (i56 > 0) {
                            allocate22.putInt(2);
                            allocate22.put(e(n(j5, 10000L), -1L));
                            allocate22.put(e(n(j28, 10000L), j8));
                            byteBuffer4 = b3;
                        } else {
                            byteBuffer4 = b3;
                            allocate22.putInt(1);
                            allocate22.put(e(n(j28, 10000L), n(Math.abs(j5), a5)));
                        }
                        allocate22.flip();
                        allocate2 = f4h.c("edts", f4h.c("elst", allocate22));
                        i10 = 0;
                    } else {
                        byteBuffer3 = c11;
                        byteBuffer4 = b3;
                        i10 = 0;
                        allocate2 = ByteBuffer.allocate(0);
                    }
                    int a6 = d8fVar3.a();
                    ByteBuffer allocate23 = ByteBuffer.allocate(200);
                    allocate23.putInt(i10);
                    allocate23.putInt(i8);
                    allocate23.putInt(i9);
                    allocate23.putInt(a6);
                    allocate23.putInt((int) j20);
                    if (str9 != null) {
                        byte[] bytes2 = str9.getBytes(StandardCharsets.UTF_8);
                        if (bytes2.length == 3) {
                            s3 = 0;
                            s2 = (short) (((bytes2[2] & 31) + ((bytes2[1] & 31) << 5) + ((bytes2[0] & 31) << 10)) & 32767);
                            allocate23.putShort(s2);
                            allocate23.putShort(s3);
                            allocate23.flip();
                            ByteBuffer c12 = f4h.c("mdhd", allocate23);
                            ByteBuffer j29 = j(str4, str11);
                            ByteBuffer allocate24 = ByteBuffer.allocate(4);
                            allocate24.putInt(1);
                            allocate24.flip();
                            ByteBuffer[] byteBufferArr2 = new ByteBuffer[1];
                            byteBufferArr2[s3] = f4h.c("url ", allocate24);
                            ByteBuffer allocate25 = ByteBuffer.allocate(8);
                            allocate25.putInt(s3);
                            allocate25.putInt(1);
                            allocate25.flip();
                            ArrayList arrayList18 = new ArrayList();
                            arrayList18.add(allocate25);
                            Collections.addAll(arrayList18, byteBufferArr2);
                            arrayList2 = arrayList10;
                            arrayList2.add(f4h.b("trak", Arrays.asList(byteBuffer3, byteBuffer4, allocate2, f4h.b("mdia", Arrays.asList(c12, j29, f4h.b("minf", Arrays.asList(c2, f4h.c("dinf", f4h.b("dref", arrayList18)), byteBuffer2)))))));
                            j7 = Math.max(j7, j28);
                            ByteBuffer allocate26 = ByteBuffer.allocate(24);
                            allocate26.putInt(0);
                            allocate26.putInt(i25);
                            allocate26.putInt(1);
                            allocate26.putInt(0);
                            allocate26.putInt(0);
                            allocate26.putInt(0);
                            allocate26.flip();
                            arrayList3 = arrayList8;
                            arrayList3.add(f4h.c("trex", allocate26));
                            i20 = i25 + 1;
                        }
                    }
                    s2 = 0;
                    s3 = 0;
                    allocate23.putShort(s2);
                    allocate23.putShort(s3);
                    allocate23.flip();
                    ByteBuffer c122 = f4h.c("mdhd", allocate23);
                    ByteBuffer j292 = j(str4, str11);
                    ByteBuffer allocate242 = ByteBuffer.allocate(4);
                    allocate242.putInt(1);
                    allocate242.flip();
                    ByteBuffer[] byteBufferArr22 = new ByteBuffer[1];
                    byteBufferArr22[s3] = f4h.c("url ", allocate242);
                    ByteBuffer allocate252 = ByteBuffer.allocate(8);
                    allocate252.putInt(s3);
                    allocate252.putInt(1);
                    allocate252.flip();
                    ArrayList arrayList182 = new ArrayList();
                    arrayList182.add(allocate252);
                    Collections.addAll(arrayList182, byteBufferArr22);
                    arrayList2 = arrayList10;
                    arrayList2.add(f4h.b("trak", Arrays.asList(byteBuffer3, byteBuffer4, allocate2, f4h.b("mdia", Arrays.asList(c122, j292, f4h.b("minf", Arrays.asList(c2, f4h.c("dinf", f4h.b("dref", arrayList182)), byteBuffer2)))))));
                    j7 = Math.max(j7, j28);
                    ByteBuffer allocate262 = ByteBuffer.allocate(24);
                    allocate262.putInt(0);
                    allocate262.putInt(i25);
                    allocate262.putInt(1);
                    allocate262.putInt(0);
                    allocate262.putInt(0);
                    allocate262.putInt(0);
                    allocate262.flip();
                    arrayList3 = arrayList8;
                    arrayList3.add(f4h.c("trex", allocate262));
                    i20 = i25 + 1;
                }
                i21 = i + 1;
                arrayList4 = arrayList;
                arrayList5 = arrayList2;
                arrayList6 = arrayList3;
                i15 = i8;
                i16 = i9;
                j6 = j;
                hashSet2 = hashSet;
                hashMap3 = hashMap2;
            } else {
                HashSet hashSet3 = hashSet2;
                ArrayList arrayList19 = arrayList5;
                int i57 = i20;
                ByteBuffer allocate27 = ByteBuffer.allocate(200);
                allocate27.putInt(0);
                allocate27.putInt(i15);
                allocate27.putInt(i16);
                allocate27.putInt(10000);
                allocate27.putInt((int) n(j7, 10000L));
                allocate27.putInt(65536);
                allocate27.putShort((short) 256);
                allocate27.putShort((short) 0);
                allocate27.putInt(0);
                allocate27.putInt(0);
                int[] iArr = {65536, 0, 0, 0, 65536, 0, 0, 0, 1073741824};
                for (int i58 = 0; i58 < 9; i58++) {
                    allocate27.putInt(iArr[i58]);
                }
                for (int i59 = 0; i59 < 6; i59++) {
                    allocate27.putInt(0);
                }
                allocate27.putInt(i57);
                allocate27.flip();
                ByteBuffer c13 = f4h.c("mvhd", allocate27);
                kl7 kl7Var = (kl7) r7gVar.b;
                if (kl7Var == null) {
                    c = ByteBuffer.allocate(0);
                } else {
                    Object[] objArr = {Float.valueOf(kl7Var.a), Float.valueOf(kl7Var.b)};
                    String str12 = pjf.a;
                    String format = String.format(Locale.US, "%+.4f%+.4f/", objArr);
                    ByteBuffer allocate28 = ByteBuffer.allocate(format.length() + 4);
                    allocate28.putShort((short) (allocate28.capacity() - 4));
                    allocate28.putShort((short) 5575);
                    allocate28.put(format.getBytes(StandardCharsets.UTF_8));
                    if (allocate28.limit() == allocate28.capacity()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a7i.q(z);
                    allocate28.flip();
                    c = f4h.c("udta", f4h.d(new byte[]{-87, 120, 121, 122}, allocate28));
                }
                if (hashSet3.isEmpty()) {
                    b = ByteBuffer.allocate(0);
                } else {
                    ByteBuffer j30 = j("mdta", "");
                    ArrayList arrayList20 = new ArrayList(hashSet3);
                    int i60 = 0;
                    for (int i61 = 0; i61 < arrayList20.size(); i61++) {
                        i60 += ((eq6) arrayList20.get(i61)).a.length() + 8;
                    }
                    ByteBuffer allocate29 = ByteBuffer.allocate(i60 + 8);
                    allocate29.putInt(0);
                    allocate29.putInt(arrayList20.size());
                    for (int i62 = 0; i62 < arrayList20.size(); i62++) {
                        String str13 = ((eq6) arrayList20.get(i62)).a;
                        String str14 = pjf.a;
                        allocate29.put(f4h.c("mdta", ByteBuffer.wrap(str13.getBytes(StandardCharsets.UTF_8))));
                    }
                    allocate29.flip();
                    ByteBuffer c14 = f4h.c("keys", allocate29);
                    ArrayList arrayList21 = new ArrayList(hashSet3);
                    int i63 = 0;
                    for (int i64 = 0; i64 < arrayList21.size(); i64++) {
                        i63 += ((eq6) arrayList21.get(i64)).b.length + 24;
                    }
                    ByteBuffer allocate30 = ByteBuffer.allocate(i63);
                    int i65 = 0;
                    while (i65 < arrayList21.size()) {
                        int i66 = i65 + 1;
                        eq6 eq6Var = (eq6) arrayList21.get(i65);
                        ByteBuffer allocate31 = ByteBuffer.allocate(eq6Var.b.length + 8);
                        allocate31.putInt(eq6Var.d);
                        allocate31.putInt(eq6Var.c);
                        allocate31.put(eq6Var.b);
                        allocate31.flip();
                        ByteBuffer c15 = f4h.c("data", allocate31);
                        allocate30.putInt(c15.remaining() + 8);
                        allocate30.putInt(i66);
                        allocate30.put(c15);
                        i65 = i66;
                    }
                    allocate30.flip();
                    b = f4h.b("meta", Arrays.asList(j30, c14, f4h.c("ilst", allocate30)));
                }
                ArrayList arrayList22 = new ArrayList();
                arrayList22.add(c13);
                arrayList22.add(c);
                arrayList22.add(b);
                arrayList22.addAll(arrayList19);
                return f4h.b("moov", arrayList22);
            }
        }
    }

    public static ByteBuffer m(ByteBuffer byteBuffer) {
        ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.limit() + 200);
        allocate.putInt(0);
        allocate.putInt(1);
        allocate.put(byteBuffer);
        allocate.flip();
        return f4h.c("stsd", allocate);
    }

    public static long n(long j, long j2) {
        return pjf.g0(j, j2, 1000000L, RoundingMode.HALF_UP);
    }
}
