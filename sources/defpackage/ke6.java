package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ke6 implements yd0 {
    public final gk9 a;
    public final int b;

    public ke6(int i, gk9 gk9Var) {
        this.b = i;
        this.a = gk9Var;
    }

    public static ke6 b(int i, m88 m88Var) {
        String str;
        int i2;
        yd0 wobVar;
        String str2;
        int i3 = 4;
        uae.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = m88Var.c;
        int i5 = -2;
        int i6 = 0;
        while (m88Var.a() > 8) {
            int o = m88Var.o();
            int o2 = m88Var.b + m88Var.o();
            m88Var.M(o2);
            if (o == 1414744396) {
                wobVar = b(m88Var.o(), m88Var);
            } else {
                de0 de0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            m88Var.O(i3);
                            int o3 = m88Var.o();
                            int o4 = m88Var.o();
                            m88Var.O(i3);
                            int o5 = m88Var.o();
                            switch (o5) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 == null) {
                                vu8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                wobVar = de0Var;
                                break;
                            } else {
                                hs4 hs4Var = new hs4();
                                hs4Var.z = o3;
                                hs4Var.A = o4;
                                hs4Var.s = yn7.n(str2);
                                wobVar = new wob(new is4(hs4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = m88Var.t();
                                if (t == 1) {
                                    str = "audio/raw";
                                } else if (t != 85) {
                                    if (t == 255) {
                                        str = "audio/mp4a-latm";
                                    } else if (t != 8192) {
                                        if (t != 8193) {
                                            str = null;
                                        } else {
                                            str = "audio/vnd.dts";
                                        }
                                    } else {
                                        str = "audio/ac3";
                                    }
                                } else {
                                    str = "audio/mpeg";
                                }
                                if (str == null) {
                                    vu8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = m88Var.t();
                                    int o6 = m88Var.o();
                                    m88Var.O(6);
                                    int t3 = m88Var.t();
                                    String str3 = spc.a;
                                    int F = spc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (m88Var.a() > 0) {
                                        i2 = m88Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    hs4 hs4Var2 = new hs4();
                                    hs4Var2.s = yn7.n(str);
                                    hs4Var2.M = t2;
                                    hs4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        hs4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        m88Var.k(0, i2, bArr);
                                        hs4Var2.v = lv5.u(bArr);
                                    }
                                    wobVar = new wob(new is4(hs4Var2));
                                    break;
                                }
                            } else {
                                rtd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(spc.K(i5)));
                            }
                            wobVar = de0Var;
                        }
                    case 1751742049:
                        int o7 = m88Var.o();
                        m88Var.O(8);
                        int o8 = m88Var.o();
                        int o9 = m88Var.o();
                        m88Var.O(i3);
                        m88Var.o();
                        m88Var.O(12);
                        wobVar = new ce0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = m88Var.o();
                        m88Var.O(12);
                        m88Var.o();
                        int o11 = m88Var.o();
                        int o12 = m88Var.o();
                        m88Var.O(i3);
                        int o13 = m88Var.o();
                        int o14 = m88Var.o();
                        m88Var.O(i3);
                        de0Var = new de0(o10, o11, o12, o13, o14, m88Var.o());
                        wobVar = de0Var;
                        break;
                    case 1852994675:
                        wobVar = new yob(m88Var.y(m88Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        wobVar = de0Var;
                        break;
                }
            }
            if (wobVar != null) {
                if (wobVar.getType() == 1752331379) {
                    i5 = ((de0) wobVar).a();
                }
                int i7 = i6 + 1;
                int b = ev5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = wobVar;
                i6 = i7;
            }
            m88Var.N(o2);
            m88Var.M(i4);
            i3 = 4;
        }
        return new ke6(i, lv5.o(i6, objArr));
    }

    public final yd0 a(Class cls) {
        jv5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            yd0 yd0Var = (yd0) listIterator.next();
            if (yd0Var.getClass() == cls) {
                return yd0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
