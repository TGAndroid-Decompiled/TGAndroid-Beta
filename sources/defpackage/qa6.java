package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class qa6 implements je0 {
    public final wd9 a;
    public final int b;

    public qa6(int i, wd9 wd9Var) {
        this.b = i;
        this.a = wd9Var;
    }

    public static qa6 b(int i, h48 h48Var) {
        String str;
        int i2;
        je0 ifbVar;
        String str2;
        int i3 = 4;
        knh.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = h48Var.c;
        int i5 = -2;
        int i6 = 0;
        while (h48Var.a() > 8) {
            int o = h48Var.o();
            int o2 = h48Var.b + h48Var.o();
            h48Var.M(o2);
            if (o == 1414744396) {
                ifbVar = b(h48Var.o(), h48Var);
            } else {
                oe0 oe0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            h48Var.O(i3);
                            int o3 = h48Var.o();
                            int o4 = h48Var.o();
                            h48Var.O(i3);
                            int o5 = h48Var.o();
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
                                qp8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                ifbVar = oe0Var;
                                break;
                            } else {
                                pq4 pq4Var = new pq4();
                                pq4Var.z = o3;
                                pq4Var.A = o4;
                                pq4Var.s = rj7.n(str2);
                                ifbVar = new ifb(new qq4(pq4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = h48Var.t();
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
                                    qp8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = h48Var.t();
                                    int o6 = h48Var.o();
                                    h48Var.O(6);
                                    int t3 = h48Var.t();
                                    String str3 = pjf.a;
                                    int H = pjf.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (h48Var.a() > 0) {
                                        i2 = h48Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    pq4 pq4Var2 = new pq4();
                                    pq4Var2.s = rj7.n(str);
                                    pq4Var2.M = t2;
                                    pq4Var2.O = o6;
                                    if (str.equals("audio/raw") && H != 0) {
                                        pq4Var2.P = H;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        h48Var.k(0, i2, bArr);
                                        pq4Var2.v = vr5.u(bArr);
                                    }
                                    ifbVar = new ifb(new qq4(pq4Var2));
                                    break;
                                }
                            } else {
                                log.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(pjf.M(i5)));
                            }
                            ifbVar = oe0Var;
                        }
                    case 1751742049:
                        int o7 = h48Var.o();
                        h48Var.O(8);
                        int o8 = h48Var.o();
                        int o9 = h48Var.o();
                        h48Var.O(i3);
                        h48Var.o();
                        h48Var.O(12);
                        ifbVar = new ne0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = h48Var.o();
                        h48Var.O(12);
                        h48Var.o();
                        int o11 = h48Var.o();
                        int o12 = h48Var.o();
                        h48Var.O(i3);
                        int o13 = h48Var.o();
                        int o14 = h48Var.o();
                        h48Var.O(i3);
                        oe0Var = new oe0(o10, o11, o12, o13, o14, h48Var.o());
                        ifbVar = oe0Var;
                        break;
                    case 1852994675:
                        ifbVar = new kfb(h48Var.y(h48Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        ifbVar = oe0Var;
                        break;
                }
            }
            if (ifbVar != null) {
                if (ifbVar.getType() == 1752331379) {
                    i5 = ((oe0) ifbVar).a();
                }
                int i7 = i6 + 1;
                int b = qr5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = ifbVar;
                i6 = i7;
            }
            h48Var.N(o2);
            h48Var.M(i4);
            i3 = 4;
        }
        return new qa6(i, vr5.o(i6, objArr));
    }

    public final je0 a(Class cls) {
        mp4 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            je0 je0Var = (je0) listIterator.next();
            if (je0Var.getClass() == cls) {
                return je0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
