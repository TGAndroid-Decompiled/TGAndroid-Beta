package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class vd6 implements yd0 {
    public final ii9 a;
    public final int b;

    public vd6(int i, ii9 ii9Var) {
        this.b = i;
        this.a = ii9Var;
    }

    public static vd6 b(int i, s68 s68Var) {
        String str;
        int i2;
        yd0 tmbVar;
        String str2;
        int i3 = 4;
        s7e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = s68Var.c;
        int i5 = -2;
        int i6 = 0;
        while (s68Var.a() > 8) {
            int o = s68Var.o();
            int o2 = s68Var.b + s68Var.o();
            s68Var.M(o2);
            if (o == 1414744396) {
                tmbVar = b(s68Var.o(), s68Var);
            } else {
                de0 de0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            s68Var.O(i3);
                            int o3 = s68Var.o();
                            int o4 = s68Var.o();
                            s68Var.O(i3);
                            int o5 = s68Var.o();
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
                                ct8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                tmbVar = de0Var;
                                break;
                            } else {
                                gs4 gs4Var = new gs4();
                                gs4Var.z = o3;
                                gs4Var.A = o4;
                                gs4Var.s = tm7.n(str2);
                                tmbVar = new tmb(new hs4(gs4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = s68Var.t();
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
                                    ct8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = s68Var.t();
                                    int o6 = s68Var.o();
                                    s68Var.O(6);
                                    int t3 = s68Var.t();
                                    String str3 = nmc.a;
                                    int F = nmc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (s68Var.a() > 0) {
                                        i2 = s68Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    gs4 gs4Var2 = new gs4();
                                    gs4Var2.s = tm7.n(str);
                                    gs4Var2.M = t2;
                                    gs4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        gs4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        s68Var.k(0, i2, bArr);
                                        gs4Var2.v = yu5.u(bArr);
                                    }
                                    tmbVar = new tmb(new hs4(gs4Var2));
                                    break;
                                }
                            } else {
                                jqd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(nmc.K(i5)));
                            }
                            tmbVar = de0Var;
                        }
                    case 1751742049:
                        int o7 = s68Var.o();
                        s68Var.O(8);
                        int o8 = s68Var.o();
                        int o9 = s68Var.o();
                        s68Var.O(i3);
                        s68Var.o();
                        s68Var.O(12);
                        tmbVar = new ce0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = s68Var.o();
                        s68Var.O(12);
                        s68Var.o();
                        int o11 = s68Var.o();
                        int o12 = s68Var.o();
                        s68Var.O(i3);
                        int o13 = s68Var.o();
                        int o14 = s68Var.o();
                        s68Var.O(i3);
                        de0Var = new de0(o10, o11, o12, o13, o14, s68Var.o());
                        tmbVar = de0Var;
                        break;
                    case 1852994675:
                        tmbVar = new vmb(s68Var.y(s68Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        tmbVar = de0Var;
                        break;
                }
            }
            if (tmbVar != null) {
                if (tmbVar.getType() == 1752331379) {
                    i5 = ((de0) tmbVar).a();
                }
                int i7 = i6 + 1;
                int b = ru5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = tmbVar;
                i6 = i7;
            }
            s68Var.N(o2);
            s68Var.M(i4);
            i3 = 4;
        }
        return new vd6(i, yu5.o(i6, objArr));
    }

    public final yd0 a(Class cls) {
        wu5 listIterator = this.a.listIterator(0);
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
