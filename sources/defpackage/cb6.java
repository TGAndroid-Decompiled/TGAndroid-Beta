package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class cb6 implements md0 {
    public final se9 a;
    public final int b;

    public cb6(int i, se9 se9Var) {
        this.b = i;
        this.a = se9Var;
    }

    public static cb6 b(int i, c38 c38Var) {
        String str;
        int i2;
        md0 mibVar;
        String str2;
        int i3 = 4;
        e3e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = c38Var.c;
        int i5 = -2;
        int i6 = 0;
        while (c38Var.a() > 8) {
            int o = c38Var.o();
            int o2 = c38Var.b + c38Var.o();
            c38Var.M(o2);
            if (o == 1414744396) {
                mibVar = b(c38Var.o(), c38Var);
            } else {
                rd0 rd0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            c38Var.O(i3);
                            int o3 = c38Var.o();
                            int o4 = c38Var.o();
                            c38Var.O(i3);
                            int o5 = c38Var.o();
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
                                z00.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                mibVar = rd0Var;
                                break;
                            } else {
                                br4 br4Var = new br4();
                                br4Var.z = o3;
                                br4Var.A = o4;
                                br4Var.s = ik7.n(str2);
                                mibVar = new mib(new cr4(br4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = c38Var.t();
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
                                    z00.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = c38Var.t();
                                    int o6 = c38Var.o();
                                    c38Var.O(6);
                                    int t3 = c38Var.t();
                                    String str3 = gic.a;
                                    int F = gic.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (c38Var.a() > 0) {
                                        i2 = c38Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    br4 br4Var2 = new br4();
                                    br4Var2.s = ik7.n(str);
                                    br4Var2.M = t2;
                                    br4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        br4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        c38Var.k(0, i2, bArr);
                                        br4Var2.v = is5.u(bArr);
                                    }
                                    mibVar = new mib(new cr4(br4Var2));
                                    break;
                                }
                            } else {
                                amd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(gic.K(i5)));
                            }
                            mibVar = rd0Var;
                        }
                    case 1751742049:
                        int o7 = c38Var.o();
                        c38Var.O(8);
                        int o8 = c38Var.o();
                        int o9 = c38Var.o();
                        c38Var.O(i3);
                        c38Var.o();
                        c38Var.O(12);
                        mibVar = new qd0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = c38Var.o();
                        c38Var.O(12);
                        c38Var.o();
                        int o11 = c38Var.o();
                        int o12 = c38Var.o();
                        c38Var.O(i3);
                        int o13 = c38Var.o();
                        int o14 = c38Var.o();
                        c38Var.O(i3);
                        rd0Var = new rd0(o10, o11, o12, o13, o14, c38Var.o());
                        mibVar = rd0Var;
                        break;
                    case 1852994675:
                        mibVar = new oib(c38Var.y(c38Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        mibVar = rd0Var;
                        break;
                }
            }
            if (mibVar != null) {
                if (mibVar.getType() == 1752331379) {
                    i5 = ((rd0) mibVar).a();
                }
                int i7 = i6 + 1;
                int b = bs5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = mibVar;
                i6 = i7;
            }
            c38Var.N(o2);
            c38Var.M(i4);
            i3 = 4;
        }
        return new cb6(i, is5.o(i6, objArr));
    }

    public final md0 a(Class cls) {
        gs5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            md0 md0Var = (md0) listIterator.next();
            if (md0Var.getClass() == cls) {
                return md0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
