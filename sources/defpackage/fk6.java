package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class fk6 implements hf0 {
    public final tq9 a;
    public final int b;

    public fk6(int i, tq9 tq9Var) {
        this.b = i;
        this.a = tq9Var;
    }

    public static fk6 b(int i, te8 te8Var) {
        String str;
        int i2;
        hf0 kwbVar;
        String str2;
        int i3 = 4;
        u5g.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = te8Var.c;
        int i5 = -2;
        int i6 = 0;
        while (te8Var.a() > 8) {
            int o = te8Var.o();
            int o2 = te8Var.b + te8Var.o();
            te8Var.M(o2);
            if (o == 1414744396) {
                kwbVar = b(te8Var.o(), te8Var);
            } else {
                mf0 mf0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            te8Var.O(i3);
                            int o3 = te8Var.o();
                            int o4 = te8Var.o();
                            te8Var.O(i3);
                            int o5 = te8Var.o();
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
                                g19.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                kwbVar = mf0Var;
                                break;
                            } else {
                                bx4 bx4Var = new bx4();
                                bx4Var.z = o3;
                                bx4Var.A = o4;
                                bx4Var.s = vt7.n(str2);
                                kwbVar = new kwb(new cx4(bx4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = te8Var.t();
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
                                    g19.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = te8Var.t();
                                    int o6 = te8Var.o();
                                    te8Var.O(6);
                                    int t3 = te8Var.t();
                                    String str3 = ghe.a;
                                    int H = ghe.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (te8Var.a() > 0) {
                                        i2 = te8Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    bx4 bx4Var2 = new bx4();
                                    bx4Var2.s = vt7.n(str);
                                    bx4Var2.M = t2;
                                    bx4Var2.O = o6;
                                    if (str.equals("audio/raw") && H != 0) {
                                        bx4Var2.P = H;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        te8Var.k(0, i2, bArr);
                                        bx4Var2.v = t06.u(bArr);
                                    }
                                    kwbVar = new kwb(new cx4(bx4Var2));
                                    break;
                                }
                            } else {
                                rmf.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(ghe.M(i5)));
                            }
                            kwbVar = mf0Var;
                        }
                    case 1751742049:
                        int o7 = te8Var.o();
                        te8Var.O(8);
                        int o8 = te8Var.o();
                        int o9 = te8Var.o();
                        te8Var.O(i3);
                        te8Var.o();
                        te8Var.O(12);
                        kwbVar = new lf0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = te8Var.o();
                        te8Var.O(12);
                        te8Var.o();
                        int o11 = te8Var.o();
                        int o12 = te8Var.o();
                        te8Var.O(i3);
                        int o13 = te8Var.o();
                        int o14 = te8Var.o();
                        te8Var.O(i3);
                        mf0Var = new mf0(o10, o11, o12, o13, o14, te8Var.o());
                        kwbVar = mf0Var;
                        break;
                    case 1852994675:
                        kwbVar = new mwb(te8Var.y(te8Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        kwbVar = mf0Var;
                        break;
                }
            }
            if (kwbVar != null) {
                if (kwbVar.getType() == 1752331379) {
                    i5 = ((mf0) kwbVar).a();
                }
                int i7 = i6 + 1;
                int b = n06.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = kwbVar;
                i6 = i7;
            }
            te8Var.N(o2);
            te8Var.M(i4);
            i3 = 4;
        }
        return new fk6(i, t06.o(i6, objArr));
    }

    public final hf0 a(Class cls) {
        vv4 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            hf0 hf0Var = (hf0) listIterator.next();
            if (hf0Var.getClass() == cls) {
                return hf0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
