package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ob6 implements nd0 {
    public final yf9 a;
    public final int b;

    public ob6(int i, yf9 yf9Var) {
        this.b = i;
        this.a = yf9Var;
    }

    public static ob6 b(int i, l48 l48Var) {
        String str;
        int i2;
        nd0 akbVar;
        String str2;
        int i3 = 4;
        u4e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = l48Var.c;
        int i5 = -2;
        int i6 = 0;
        while (l48Var.a() > 8) {
            int o = l48Var.o();
            int o2 = l48Var.b + l48Var.o();
            l48Var.M(o2);
            if (o == 1414744396) {
                akbVar = b(l48Var.o(), l48Var);
            } else {
                sd0 sd0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            l48Var.O(i3);
                            int o3 = l48Var.o();
                            int o4 = l48Var.o();
                            l48Var.O(i3);
                            int o5 = l48Var.o();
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
                                a10.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                akbVar = sd0Var;
                                break;
                            } else {
                                lr4 lr4Var = new lr4();
                                lr4Var.z = o3;
                                lr4Var.A = o4;
                                lr4Var.s = uk7.n(str2);
                                akbVar = new akb(new mr4(lr4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = l48Var.t();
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
                                    a10.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = l48Var.t();
                                    int o6 = l48Var.o();
                                    l48Var.O(6);
                                    int t3 = l48Var.t();
                                    String str3 = wjc.a;
                                    int F = wjc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (l48Var.a() > 0) {
                                        i2 = l48Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    lr4 lr4Var2 = new lr4();
                                    lr4Var2.s = uk7.n(str);
                                    lr4Var2.M = t2;
                                    lr4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        lr4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        l48Var.k(0, i2, bArr);
                                        lr4Var2.v = rs5.u(bArr);
                                    }
                                    akbVar = new akb(new mr4(lr4Var2));
                                    break;
                                }
                            } else {
                                qnd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(wjc.K(i5)));
                            }
                            akbVar = sd0Var;
                        }
                    case 1751742049:
                        int o7 = l48Var.o();
                        l48Var.O(8);
                        int o8 = l48Var.o();
                        int o9 = l48Var.o();
                        l48Var.O(i3);
                        l48Var.o();
                        l48Var.O(12);
                        akbVar = new rd0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = l48Var.o();
                        l48Var.O(12);
                        l48Var.o();
                        int o11 = l48Var.o();
                        int o12 = l48Var.o();
                        l48Var.O(i3);
                        int o13 = l48Var.o();
                        int o14 = l48Var.o();
                        l48Var.O(i3);
                        sd0Var = new sd0(o10, o11, o12, o13, o14, l48Var.o());
                        akbVar = sd0Var;
                        break;
                    case 1852994675:
                        akbVar = new ckb(l48Var.y(l48Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        akbVar = sd0Var;
                        break;
                }
            }
            if (akbVar != null) {
                if (akbVar.getType() == 1752331379) {
                    i5 = ((sd0) akbVar).a();
                }
                int i7 = i6 + 1;
                int b = ks5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = akbVar;
                i6 = i7;
            }
            l48Var.N(o2);
            l48Var.M(i4);
            i3 = 4;
        }
        return new ob6(i, rs5.o(i6, objArr));
    }

    public final nd0 a(Class cls) {
        ps5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            nd0 nd0Var = (nd0) listIterator.next();
            if (nd0Var.getClass() == cls) {
                return nd0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
