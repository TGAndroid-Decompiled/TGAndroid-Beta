package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class eb6 implements nd0 {
    public final te9 a;
    public final int b;

    public eb6(int i, te9 te9Var) {
        this.b = i;
        this.a = te9Var;
    }

    public static eb6 b(int i, d38 d38Var) {
        String str;
        int i2;
        nd0 nibVar;
        String str2;
        int i3 = 4;
        e3e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = d38Var.c;
        int i5 = -2;
        int i6 = 0;
        while (d38Var.a() > 8) {
            int o = d38Var.o();
            int o2 = d38Var.b + d38Var.o();
            d38Var.M(o2);
            if (o == 1414744396) {
                nibVar = b(d38Var.o(), d38Var);
            } else {
                sd0 sd0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            d38Var.O(i3);
                            int o3 = d38Var.o();
                            int o4 = d38Var.o();
                            d38Var.O(i3);
                            int o5 = d38Var.o();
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
                                nibVar = sd0Var;
                                break;
                            } else {
                                dr4 dr4Var = new dr4();
                                dr4Var.z = o3;
                                dr4Var.A = o4;
                                dr4Var.s = jk7.n(str2);
                                nibVar = new nib(new er4(dr4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = d38Var.t();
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
                                    int t2 = d38Var.t();
                                    int o6 = d38Var.o();
                                    d38Var.O(6);
                                    int t3 = d38Var.t();
                                    String str3 = hic.a;
                                    int F = hic.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (d38Var.a() > 0) {
                                        i2 = d38Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    dr4 dr4Var2 = new dr4();
                                    dr4Var2.s = jk7.n(str);
                                    dr4Var2.M = t2;
                                    dr4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        dr4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        d38Var.k(0, i2, bArr);
                                        dr4Var2.v = ks5.u(bArr);
                                    }
                                    nibVar = new nib(new er4(dr4Var2));
                                    break;
                                }
                            } else {
                                amd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(hic.K(i5)));
                            }
                            nibVar = sd0Var;
                        }
                    case 1751742049:
                        int o7 = d38Var.o();
                        d38Var.O(8);
                        int o8 = d38Var.o();
                        int o9 = d38Var.o();
                        d38Var.O(i3);
                        d38Var.o();
                        d38Var.O(12);
                        nibVar = new rd0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = d38Var.o();
                        d38Var.O(12);
                        d38Var.o();
                        int o11 = d38Var.o();
                        int o12 = d38Var.o();
                        d38Var.O(i3);
                        int o13 = d38Var.o();
                        int o14 = d38Var.o();
                        d38Var.O(i3);
                        sd0Var = new sd0(o10, o11, o12, o13, o14, d38Var.o());
                        nibVar = sd0Var;
                        break;
                    case 1852994675:
                        nibVar = new pib(d38Var.y(d38Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        nibVar = sd0Var;
                        break;
                }
            }
            if (nibVar != null) {
                if (nibVar.getType() == 1752331379) {
                    i5 = ((sd0) nibVar).a();
                }
                int i7 = i6 + 1;
                int b = ds5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = nibVar;
                i6 = i7;
            }
            d38Var.N(o2);
            d38Var.M(i4);
            i3 = 4;
        }
        return new eb6(i, ks5.o(i6, objArr));
    }

    public final nd0 a(Class cls) {
        is5 listIterator = this.a.listIterator(0);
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
