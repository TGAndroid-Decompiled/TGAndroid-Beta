package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ae6 implements oe0 {
    public final oh9 a;
    public final int b;

    public ae6(int i, oh9 oh9Var) {
        this.b = i;
        this.a = oh9Var;
    }

    public static ae6 b(int i, z68 z68Var) {
        String str;
        int i2;
        oe0 wkbVar;
        String str2;
        int i3 = 4;
        ebh.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = z68Var.c;
        int i5 = -2;
        int i6 = 0;
        while (z68Var.a() > 8) {
            int o = z68Var.o();
            int o2 = z68Var.b + z68Var.o();
            z68Var.M(o2);
            if (o == 1414744396) {
                wkbVar = b(z68Var.o(), z68Var);
            } else {
                te0 te0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            z68Var.O(i3);
                            int o3 = z68Var.o();
                            int o4 = z68Var.o();
                            z68Var.O(i3);
                            int o5 = z68Var.o();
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
                                vs8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                wkbVar = te0Var;
                                break;
                            } else {
                                ct4 ct4Var = new ct4();
                                ct4Var.z = o3;
                                ct4Var.A = o4;
                                ct4Var.s = sm7.n(str2);
                                wkbVar = new wkb(new dt4(ct4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = z68Var.t();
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
                                    vs8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = z68Var.t();
                                    int o6 = z68Var.o();
                                    z68Var.O(6);
                                    int t3 = z68Var.t();
                                    String str3 = t7f.a;
                                    int H = t7f.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (z68Var.a() > 0) {
                                        i2 = z68Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    ct4 ct4Var2 = new ct4();
                                    ct4Var2.s = sm7.n(str);
                                    ct4Var2.M = t2;
                                    ct4Var2.O = o6;
                                    if (str.equals("audio/raw") && H != 0) {
                                        ct4Var2.P = H;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        z68Var.k(0, i2, bArr);
                                        ct4Var2.v = dv5.u(bArr);
                                    }
                                    wkbVar = new wkb(new dt4(ct4Var2));
                                    break;
                                }
                            } else {
                                cdg.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(t7f.M(i5)));
                            }
                            wkbVar = te0Var;
                        }
                    case 1751742049:
                        int o7 = z68Var.o();
                        z68Var.O(8);
                        int o8 = z68Var.o();
                        int o9 = z68Var.o();
                        z68Var.O(i3);
                        z68Var.o();
                        z68Var.O(12);
                        wkbVar = new se0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = z68Var.o();
                        z68Var.O(12);
                        z68Var.o();
                        int o11 = z68Var.o();
                        int o12 = z68Var.o();
                        z68Var.O(i3);
                        int o13 = z68Var.o();
                        int o14 = z68Var.o();
                        z68Var.O(i3);
                        te0Var = new te0(o10, o11, o12, o13, o14, z68Var.o());
                        wkbVar = te0Var;
                        break;
                    case 1852994675:
                        wkbVar = new ykb(z68Var.y(z68Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        wkbVar = te0Var;
                        break;
                }
            }
            if (wkbVar != null) {
                if (wkbVar.getType() == 1752331379) {
                    i5 = ((te0) wkbVar).a();
                }
                int i7 = i6 + 1;
                int b = xu5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = wkbVar;
                i6 = i7;
            }
            z68Var.N(o2);
            z68Var.M(i4);
            i3 = 4;
        }
        return new ae6(i, dv5.o(i6, objArr));
    }

    public final oe0 a(Class cls) {
        xr4 listIterator = this.a.listIterator(0);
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
