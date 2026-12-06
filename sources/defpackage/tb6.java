package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class tb6 implements sd0 {
    public final ig9 a;
    public final int b;

    public tb6(int i, ig9 ig9Var) {
        this.b = i;
        this.a = ig9Var;
    }

    public static tb6 b(int i, r48 r48Var) {
        String str;
        int i2;
        sd0 jkbVar;
        String str2;
        int i3 = 4;
        z4e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = r48Var.c;
        int i5 = -2;
        int i6 = 0;
        while (r48Var.a() > 8) {
            int o = r48Var.o();
            int o2 = r48Var.b + r48Var.o();
            r48Var.M(o2);
            if (o == 1414744396) {
                jkbVar = b(r48Var.o(), r48Var);
            } else {
                xd0 xd0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            r48Var.O(i3);
                            int o3 = r48Var.o();
                            int o4 = r48Var.o();
                            r48Var.O(i3);
                            int o5 = r48Var.o();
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
                                f10.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                jkbVar = xd0Var;
                                break;
                            } else {
                                nr4 nr4Var = new nr4();
                                nr4Var.z = o3;
                                nr4Var.A = o4;
                                nr4Var.s = al7.n(str2);
                                jkbVar = new jkb(new or4(nr4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = r48Var.t();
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
                                    f10.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = r48Var.t();
                                    int o6 = r48Var.o();
                                    r48Var.O(6);
                                    int t3 = r48Var.t();
                                    String str3 = dkc.a;
                                    int F = dkc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (r48Var.a() > 0) {
                                        i2 = r48Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    nr4 nr4Var2 = new nr4();
                                    nr4Var2.s = al7.n(str);
                                    nr4Var2.M = t2;
                                    nr4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        nr4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        r48Var.k(0, i2, bArr);
                                        nr4Var2.v = ys5.u(bArr);
                                    }
                                    jkbVar = new jkb(new or4(nr4Var2));
                                    break;
                                }
                            } else {
                                vnd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(dkc.K(i5)));
                            }
                            jkbVar = xd0Var;
                        }
                    case 1751742049:
                        int o7 = r48Var.o();
                        r48Var.O(8);
                        int o8 = r48Var.o();
                        int o9 = r48Var.o();
                        r48Var.O(i3);
                        r48Var.o();
                        r48Var.O(12);
                        jkbVar = new wd0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = r48Var.o();
                        r48Var.O(12);
                        r48Var.o();
                        int o11 = r48Var.o();
                        int o12 = r48Var.o();
                        r48Var.O(i3);
                        int o13 = r48Var.o();
                        int o14 = r48Var.o();
                        r48Var.O(i3);
                        xd0Var = new xd0(o10, o11, o12, o13, o14, r48Var.o());
                        jkbVar = xd0Var;
                        break;
                    case 1852994675:
                        jkbVar = new lkb(r48Var.y(r48Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        jkbVar = xd0Var;
                        break;
                }
            }
            if (jkbVar != null) {
                if (jkbVar.getType() == 1752331379) {
                    i5 = ((xd0) jkbVar).a();
                }
                int i7 = i6 + 1;
                int b = rs5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = jkbVar;
                i6 = i7;
            }
            r48Var.N(o2);
            r48Var.M(i4);
            i3 = 4;
        }
        return new tb6(i, ys5.o(i6, objArr));
    }

    public final sd0 a(Class cls) {
        ws5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            sd0 sd0Var = (sd0) listIterator.next();
            if (sd0Var.getClass() == cls) {
                return sd0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
