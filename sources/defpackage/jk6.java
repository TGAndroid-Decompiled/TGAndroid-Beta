package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class jk6 implements jf0 {
    public final zp9 a;
    public final int b;

    public jk6(int i, zp9 zp9Var) {
        this.b = i;
        this.a = zp9Var;
    }

    public static jk6 b(int i, yd8 yd8Var) {
        String str;
        int i2;
        jf0 tvbVar;
        String str2;
        int i3 = 4;
        fle.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = yd8Var.c;
        int i5 = -2;
        int i6 = 0;
        while (yd8Var.a() > 8) {
            int o = yd8Var.o();
            int o2 = yd8Var.b + yd8Var.o();
            yd8Var.M(o2);
            if (o == 1414744396) {
                tvbVar = b(yd8Var.o(), yd8Var);
            } else {
                of0 of0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            yd8Var.O(i3);
                            int o3 = yd8Var.o();
                            int o4 = yd8Var.o();
                            yd8Var.O(i3);
                            int o5 = yd8Var.o();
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
                                k09.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                tvbVar = of0Var;
                                break;
                            } else {
                                fx4 fx4Var = new fx4();
                                fx4Var.z = o3;
                                fx4Var.A = o4;
                                fx4Var.s = lt7.n(str2);
                                tvbVar = new tvb(new gx4(fx4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = yd8Var.t();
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
                                    k09.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = yd8Var.t();
                                    int o6 = yd8Var.o();
                                    yd8Var.O(6);
                                    int t3 = yd8Var.t();
                                    String str3 = swc.a;
                                    int H = swc.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (yd8Var.a() > 0) {
                                        i2 = yd8Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    fx4 fx4Var2 = new fx4();
                                    fx4Var2.s = lt7.n(str);
                                    fx4Var2.M = t2;
                                    fx4Var2.O = o6;
                                    if (str.equals("audio/raw") && H != 0) {
                                        fx4Var2.P = H;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        yd8Var.k(0, i2, bArr);
                                        fx4Var2.v = x06.u(bArr);
                                    }
                                    tvbVar = new tvb(new gx4(fx4Var2));
                                    break;
                                }
                            } else {
                                b2e.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(swc.M(i5)));
                            }
                            tvbVar = of0Var;
                        }
                    case 1751742049:
                        int o7 = yd8Var.o();
                        yd8Var.O(8);
                        int o8 = yd8Var.o();
                        int o9 = yd8Var.o();
                        yd8Var.O(i3);
                        yd8Var.o();
                        yd8Var.O(12);
                        tvbVar = new nf0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = yd8Var.o();
                        yd8Var.O(12);
                        yd8Var.o();
                        int o11 = yd8Var.o();
                        int o12 = yd8Var.o();
                        yd8Var.O(i3);
                        int o13 = yd8Var.o();
                        int o14 = yd8Var.o();
                        yd8Var.O(i3);
                        of0Var = new of0(o10, o11, o12, o13, o14, yd8Var.o());
                        tvbVar = of0Var;
                        break;
                    case 1852994675:
                        tvbVar = new vvb(yd8Var.y(yd8Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        tvbVar = of0Var;
                        break;
                }
            }
            if (tvbVar != null) {
                if (tvbVar.getType() == 1752331379) {
                    i5 = ((of0) tvbVar).a();
                }
                int i7 = i6 + 1;
                int b = r06.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = tvbVar;
                i6 = i7;
            }
            yd8Var.N(o2);
            yd8Var.M(i4);
            i3 = 4;
        }
        return new jk6(i, x06.o(i6, objArr));
    }

    public final jf0 a(Class cls) {
        zv4 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            jf0 jf0Var = (jf0) listIterator.next();
            if (jf0Var.getClass() == cls) {
                return jf0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
