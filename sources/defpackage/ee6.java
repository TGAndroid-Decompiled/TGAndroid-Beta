package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ee6 implements oe0 {
    public final gj9 a;
    public final int b;

    public ee6(int i, gj9 gj9Var) {
        this.b = i;
        this.a = gj9Var;
    }

    public static ee6 b(int i, r88 r88Var) {
        String str;
        int i2;
        oe0 rmbVar;
        String str2;
        int i3 = 4;
        seh.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = r88Var.c;
        int i5 = -2;
        int i6 = 0;
        while (r88Var.a() > 8) {
            int o = r88Var.o();
            int o2 = r88Var.b + r88Var.o();
            r88Var.M(o2);
            if (o == 1414744396) {
                rmbVar = b(r88Var.o(), r88Var);
            } else {
                te0 te0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            r88Var.O(i3);
                            int o3 = r88Var.o();
                            int o4 = r88Var.o();
                            r88Var.O(i3);
                            int o5 = r88Var.o();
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
                                nu8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                rmbVar = te0Var;
                                break;
                            } else {
                                dt4 dt4Var = new dt4();
                                dt4Var.z = o3;
                                dt4Var.A = o4;
                                dt4Var.s = xn7.n(str2);
                                rmbVar = new rmb(new et4(dt4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = r88Var.t();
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
                                    nu8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = r88Var.t();
                                    int o6 = r88Var.o();
                                    r88Var.O(6);
                                    int t3 = r88Var.t();
                                    String str3 = lbf.a;
                                    int H = lbf.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (r88Var.a() > 0) {
                                        i2 = r88Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    dt4 dt4Var2 = new dt4();
                                    dt4Var2.s = xn7.n(str);
                                    dt4Var2.M = t2;
                                    dt4Var2.O = o6;
                                    if (str.equals("audio/raw") && H != 0) {
                                        dt4Var2.P = H;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        r88Var.k(0, i2, bArr);
                                        dt4Var2.v = fv5.u(bArr);
                                    }
                                    rmbVar = new rmb(new et4(dt4Var2));
                                    break;
                                }
                            } else {
                                tgg.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(lbf.M(i5)));
                            }
                            rmbVar = te0Var;
                        }
                    case 1751742049:
                        int o7 = r88Var.o();
                        r88Var.O(8);
                        int o8 = r88Var.o();
                        int o9 = r88Var.o();
                        r88Var.O(i3);
                        r88Var.o();
                        r88Var.O(12);
                        rmbVar = new se0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = r88Var.o();
                        r88Var.O(12);
                        r88Var.o();
                        int o11 = r88Var.o();
                        int o12 = r88Var.o();
                        r88Var.O(i3);
                        int o13 = r88Var.o();
                        int o14 = r88Var.o();
                        r88Var.O(i3);
                        te0Var = new te0(o10, o11, o12, o13, o14, r88Var.o());
                        rmbVar = te0Var;
                        break;
                    case 1852994675:
                        rmbVar = new tmb(r88Var.y(r88Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        rmbVar = te0Var;
                        break;
                }
            }
            if (rmbVar != null) {
                if (rmbVar.getType() == 1752331379) {
                    i5 = ((te0) rmbVar).a();
                }
                int i7 = i6 + 1;
                int b = zu5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = rmbVar;
                i6 = i7;
            }
            r88Var.N(o2);
            r88Var.M(i4);
            i3 = 4;
        }
        return new ee6(i, fv5.o(i6, objArr));
    }

    public final oe0 a(Class cls) {
        yr4 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            oe0 oe0Var = (oe0) listIterator.next();
            if (oe0Var.getClass() == cls) {
                return oe0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
