package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class td6 implements yd0 {
    public final fi9 a;
    public final int b;

    public td6(int i, fi9 fi9Var) {
        this.b = i;
        this.a = fi9Var;
    }

    public static td6 b(int i, p68 p68Var) {
        String str;
        int i2;
        yd0 mmbVar;
        String str2;
        int i3 = 4;
        i7e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = p68Var.c;
        int i5 = -2;
        int i6 = 0;
        while (p68Var.a() > 8) {
            int o = p68Var.o();
            int o2 = p68Var.b + p68Var.o();
            p68Var.M(o2);
            if (o == 1414744396) {
                mmbVar = b(p68Var.o(), p68Var);
            } else {
                de0 de0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            p68Var.O(i3);
                            int o3 = p68Var.o();
                            int o4 = p68Var.o();
                            p68Var.O(i3);
                            int o5 = p68Var.o();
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
                                zs8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                mmbVar = de0Var;
                                break;
                            } else {
                                es4 es4Var = new es4();
                                es4Var.z = o3;
                                es4Var.A = o4;
                                es4Var.s = qm7.n(str2);
                                mmbVar = new mmb(new fs4(es4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = p68Var.t();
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
                                    zs8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = p68Var.t();
                                    int o6 = p68Var.o();
                                    p68Var.O(6);
                                    int t3 = p68Var.t();
                                    String str3 = gmc.a;
                                    int F = gmc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (p68Var.a() > 0) {
                                        i2 = p68Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    es4 es4Var2 = new es4();
                                    es4Var2.s = qm7.n(str);
                                    es4Var2.M = t2;
                                    es4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        es4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        p68Var.k(0, i2, bArr);
                                        es4Var2.v = wu5.u(bArr);
                                    }
                                    mmbVar = new mmb(new fs4(es4Var2));
                                    break;
                                }
                            } else {
                                zpd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(gmc.K(i5)));
                            }
                            mmbVar = de0Var;
                        }
                    case 1751742049:
                        int o7 = p68Var.o();
                        p68Var.O(8);
                        int o8 = p68Var.o();
                        int o9 = p68Var.o();
                        p68Var.O(i3);
                        p68Var.o();
                        p68Var.O(12);
                        mmbVar = new ce0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = p68Var.o();
                        p68Var.O(12);
                        p68Var.o();
                        int o11 = p68Var.o();
                        int o12 = p68Var.o();
                        p68Var.O(i3);
                        int o13 = p68Var.o();
                        int o14 = p68Var.o();
                        p68Var.O(i3);
                        de0Var = new de0(o10, o11, o12, o13, o14, p68Var.o());
                        mmbVar = de0Var;
                        break;
                    case 1852994675:
                        mmbVar = new omb(p68Var.y(p68Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        mmbVar = de0Var;
                        break;
                }
            }
            if (mmbVar != null) {
                if (mmbVar.getType() == 1752331379) {
                    i5 = ((de0) mmbVar).a();
                }
                int i7 = i6 + 1;
                int b = pu5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = mmbVar;
                i6 = i7;
            }
            p68Var.N(o2);
            p68Var.M(i4);
            i3 = 4;
        }
        return new td6(i, wu5.o(i6, objArr));
    }

    public final yd0 a(Class cls) {
        uu5 listIterator = this.a.listIterator(0);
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
