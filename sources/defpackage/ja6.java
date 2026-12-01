package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ja6 implements zc0 {
    public final zd9 a;
    public final int b;

    public ja6(int i, zd9 zd9Var) {
        this.b = i;
        this.a = zd9Var;
    }

    public static ja6 b(int i, j28 j28Var) {
        String str;
        int i2;
        zc0 qhbVar;
        String str2;
        int i3 = 4;
        b2e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = j28Var.c;
        int i5 = -2;
        int i6 = 0;
        while (j28Var.a() > 8) {
            int o = j28Var.o();
            int o2 = j28Var.b + j28Var.o();
            j28Var.M(o2);
            if (o == 1414744396) {
                qhbVar = b(j28Var.o(), j28Var);
            } else {
                ed0 ed0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            j28Var.O(i3);
                            int o3 = j28Var.o();
                            int o4 = j28Var.o();
                            j28Var.O(i3);
                            int o5 = j28Var.o();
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
                                m00.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                qhbVar = ed0Var;
                                break;
                            } else {
                                iq4 iq4Var = new iq4();
                                iq4Var.z = o3;
                                iq4Var.A = o4;
                                iq4Var.s = oj7.n(str2);
                                qhbVar = new qhb(new jq4(iq4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = j28Var.t();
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
                                    m00.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = j28Var.t();
                                    int o6 = j28Var.o();
                                    j28Var.O(6);
                                    int t3 = j28Var.t();
                                    String str3 = ghc.a;
                                    int F = ghc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (j28Var.a() > 0) {
                                        i2 = j28Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    iq4 iq4Var2 = new iq4();
                                    iq4Var2.s = oj7.n(str);
                                    iq4Var2.M = t2;
                                    iq4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        iq4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        j28Var.k(0, i2, bArr);
                                        iq4Var2.v = or5.u(bArr);
                                    }
                                    qhbVar = new qhb(new jq4(iq4Var2));
                                    break;
                                }
                            } else {
                                xkd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(ghc.K(i5)));
                            }
                            qhbVar = ed0Var;
                        }
                    case 1751742049:
                        int o7 = j28Var.o();
                        j28Var.O(8);
                        int o8 = j28Var.o();
                        int o9 = j28Var.o();
                        j28Var.O(i3);
                        j28Var.o();
                        j28Var.O(12);
                        qhbVar = new dd0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = j28Var.o();
                        j28Var.O(12);
                        j28Var.o();
                        int o11 = j28Var.o();
                        int o12 = j28Var.o();
                        j28Var.O(i3);
                        int o13 = j28Var.o();
                        int o14 = j28Var.o();
                        j28Var.O(i3);
                        ed0Var = new ed0(o10, o11, o12, o13, o14, j28Var.o());
                        qhbVar = ed0Var;
                        break;
                    case 1852994675:
                        qhbVar = new shb(j28Var.y(j28Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        qhbVar = ed0Var;
                        break;
                }
            }
            if (qhbVar != null) {
                if (qhbVar.getType() == 1752331379) {
                    i5 = ((ed0) qhbVar).a();
                }
                int i7 = i6 + 1;
                int b = hr5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = qhbVar;
                i6 = i7;
            }
            j28Var.N(o2);
            j28Var.M(i4);
            i3 = 4;
        }
        return new ja6(i, or5.o(i6, objArr));
    }

    public final zc0 a(Class cls) {
        mr5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            zc0 zc0Var = (zc0) listIterator.next();
            if (zc0Var.getClass() == cls) {
                return zc0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
