package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class l96 implements pc0 {
    public final yc9 a;
    public final int b;

    public l96(int i, yc9 yc9Var) {
        this.b = i;
        this.a = yc9Var;
    }

    public static l96 b(int i, i18 i18Var) {
        String str;
        int i2;
        pc0 pgbVar;
        String str2;
        int i3 = 4;
        x0e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = i18Var.c;
        int i5 = -2;
        int i6 = 0;
        while (i18Var.a() > 8) {
            int o = i18Var.o();
            int o2 = i18Var.b + i18Var.o();
            i18Var.M(o2);
            if (o == 1414744396) {
                pgbVar = b(i18Var.o(), i18Var);
            } else {
                uc0 uc0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            i18Var.O(i3);
                            int o3 = i18Var.o();
                            int o4 = i18Var.o();
                            i18Var.O(i3);
                            int o5 = i18Var.o();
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
                                b00.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                pgbVar = uc0Var;
                                break;
                            } else {
                                mp4 mp4Var = new mp4();
                                mp4Var.z = o3;
                                mp4Var.A = o4;
                                mp4Var.s = oi7.n(str2);
                                pgbVar = new pgb(new np4(mp4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = i18Var.t();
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
                                    b00.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = i18Var.t();
                                    int o6 = i18Var.o();
                                    i18Var.O(6);
                                    int t3 = i18Var.t();
                                    String str3 = egc.a;
                                    int F = egc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (i18Var.a() > 0) {
                                        i2 = i18Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    mp4 mp4Var2 = new mp4();
                                    mp4Var2.s = oi7.n(str);
                                    mp4Var2.M = t2;
                                    mp4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        mp4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        i18Var.k(0, i2, bArr);
                                        mp4Var2.v = sq5.u(bArr);
                                    }
                                    pgbVar = new pgb(new np4(mp4Var2));
                                    break;
                                }
                            } else {
                                xjd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(egc.K(i5)));
                            }
                            pgbVar = uc0Var;
                        }
                    case 1751742049:
                        int o7 = i18Var.o();
                        i18Var.O(8);
                        int o8 = i18Var.o();
                        int o9 = i18Var.o();
                        i18Var.O(i3);
                        i18Var.o();
                        i18Var.O(12);
                        pgbVar = new tc0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = i18Var.o();
                        i18Var.O(12);
                        i18Var.o();
                        int o11 = i18Var.o();
                        int o12 = i18Var.o();
                        i18Var.O(i3);
                        int o13 = i18Var.o();
                        int o14 = i18Var.o();
                        i18Var.O(i3);
                        uc0Var = new uc0(o10, o11, o12, o13, o14, i18Var.o());
                        pgbVar = uc0Var;
                        break;
                    case 1852994675:
                        pgbVar = new rgb(i18Var.y(i18Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        pgbVar = uc0Var;
                        break;
                }
            }
            if (pgbVar != null) {
                if (pgbVar.getType() == 1752331379) {
                    i5 = ((uc0) pgbVar).a();
                }
                int i7 = i6 + 1;
                int b = lq5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = pgbVar;
                i6 = i7;
            }
            i18Var.N(o2);
            i18Var.M(i4);
            i3 = 4;
        }
        return new l96(i, sq5.o(i6, objArr));
    }

    public final pc0 a(Class cls) {
        qq5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            pc0 pc0Var = (pc0) listIterator.next();
            if (pc0Var.getClass() == cls) {
                return pc0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
