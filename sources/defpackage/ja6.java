package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ja6 implements zc0 {
    public final ce9 a;
    public final int b;

    public ja6(int i, ce9 ce9Var) {
        this.b = i;
        this.a = ce9Var;
    }

    public static ja6 b(int i, m28 m28Var) {
        String str;
        int i2;
        zc0 thbVar;
        String str2;
        int i3 = 4;
        e2e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = m28Var.c;
        int i5 = -2;
        int i6 = 0;
        while (m28Var.a() > 8) {
            int o = m28Var.o();
            int o2 = m28Var.b + m28Var.o();
            m28Var.M(o2);
            if (o == 1414744396) {
                thbVar = b(m28Var.o(), m28Var);
            } else {
                ed0 ed0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            m28Var.O(i3);
                            int o3 = m28Var.o();
                            int o4 = m28Var.o();
                            m28Var.O(i3);
                            int o5 = m28Var.o();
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
                                thbVar = ed0Var;
                                break;
                            } else {
                                jq4 jq4Var = new jq4();
                                jq4Var.z = o3;
                                jq4Var.A = o4;
                                jq4Var.s = pj7.n(str2);
                                thbVar = new thb(new kq4(jq4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = m28Var.t();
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
                                    int t2 = m28Var.t();
                                    int o6 = m28Var.o();
                                    m28Var.O(6);
                                    int t3 = m28Var.t();
                                    String str3 = jhc.a;
                                    int F = jhc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (m28Var.a() > 0) {
                                        i2 = m28Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    jq4 jq4Var2 = new jq4();
                                    jq4Var2.s = pj7.n(str);
                                    jq4Var2.M = t2;
                                    jq4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        jq4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        m28Var.k(0, i2, bArr);
                                        jq4Var2.v = pr5.u(bArr);
                                    }
                                    thbVar = new thb(new kq4(jq4Var2));
                                    break;
                                }
                            } else {
                                ald.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(jhc.K(i5)));
                            }
                            thbVar = ed0Var;
                        }
                    case 1751742049:
                        int o7 = m28Var.o();
                        m28Var.O(8);
                        int o8 = m28Var.o();
                        int o9 = m28Var.o();
                        m28Var.O(i3);
                        m28Var.o();
                        m28Var.O(12);
                        thbVar = new dd0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = m28Var.o();
                        m28Var.O(12);
                        m28Var.o();
                        int o11 = m28Var.o();
                        int o12 = m28Var.o();
                        m28Var.O(i3);
                        int o13 = m28Var.o();
                        int o14 = m28Var.o();
                        m28Var.O(i3);
                        ed0Var = new ed0(o10, o11, o12, o13, o14, m28Var.o());
                        thbVar = ed0Var;
                        break;
                    case 1852994675:
                        thbVar = new vhb(m28Var.y(m28Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        thbVar = ed0Var;
                        break;
                }
            }
            if (thbVar != null) {
                if (thbVar.getType() == 1752331379) {
                    i5 = ((ed0) thbVar).a();
                }
                int i7 = i6 + 1;
                int b = ir5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = thbVar;
                i6 = i7;
            }
            m28Var.N(o2);
            m28Var.M(i4);
            i3 = 4;
        }
        return new ja6(i, pr5.o(i6, objArr));
    }

    public final zc0 a(Class cls) {
        nr5 listIterator = this.a.listIterator(0);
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
