package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class cj6 implements je0 {
    public final hp9 a;
    public final int b;

    public cj6(int i, hp9 hp9Var) {
        this.b = i;
        this.a = hp9Var;
    }

    public static cj6 b(int i, jd8 jd8Var) {
        String str;
        int i2;
        je0 qubVar;
        String str2;
        int i3 = 4;
        sje.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = jd8Var.c;
        int i5 = -2;
        int i6 = 0;
        while (jd8Var.a() > 8) {
            int o = jd8Var.o();
            int o2 = jd8Var.b + jd8Var.o();
            jd8Var.M(o2);
            if (o == 1414744396) {
                qubVar = b(jd8Var.o(), jd8Var);
            } else {
                oe0 oe0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            jd8Var.O(i3);
                            int o3 = jd8Var.o();
                            int o4 = jd8Var.o();
                            jd8Var.O(i3);
                            int o5 = jd8Var.o();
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
                                wz8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                qubVar = oe0Var;
                                break;
                            } else {
                                dw4 dw4Var = new dw4();
                                dw4Var.z = o3;
                                dw4Var.A = o4;
                                dw4Var.s = ns7.n(str2);
                                qubVar = new qub(new ew4(dw4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = jd8Var.t();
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
                                    wz8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = jd8Var.t();
                                    int o6 = jd8Var.o();
                                    jd8Var.O(6);
                                    int t3 = jd8Var.t();
                                    String str3 = ovc.a;
                                    int H = ovc.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (jd8Var.a() > 0) {
                                        i2 = jd8Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    dw4 dw4Var2 = new dw4();
                                    dw4Var2.s = ns7.n(str);
                                    dw4Var2.M = t2;
                                    dw4Var2.O = o6;
                                    if (str.equals("audio/raw") && H != 0) {
                                        dw4Var2.P = H;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        jd8Var.k(0, i2, bArr);
                                        dw4Var2.v = uz5.u(bArr);
                                    }
                                    qubVar = new qub(new ew4(dw4Var2));
                                    break;
                                }
                            } else {
                                v0e.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(ovc.M(i5)));
                            }
                            qubVar = oe0Var;
                        }
                    case 1751742049:
                        int o7 = jd8Var.o();
                        jd8Var.O(8);
                        int o8 = jd8Var.o();
                        int o9 = jd8Var.o();
                        jd8Var.O(i3);
                        jd8Var.o();
                        jd8Var.O(12);
                        qubVar = new ne0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = jd8Var.o();
                        jd8Var.O(12);
                        jd8Var.o();
                        int o11 = jd8Var.o();
                        int o12 = jd8Var.o();
                        jd8Var.O(i3);
                        int o13 = jd8Var.o();
                        int o14 = jd8Var.o();
                        jd8Var.O(i3);
                        oe0Var = new oe0(o10, o11, o12, o13, o14, jd8Var.o());
                        qubVar = oe0Var;
                        break;
                    case 1852994675:
                        qubVar = new sub(jd8Var.y(jd8Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        qubVar = oe0Var;
                        break;
                }
            }
            if (qubVar != null) {
                if (qubVar.getType() == 1752331379) {
                    i5 = ((oe0) qubVar).a();
                }
                int i7 = i6 + 1;
                int b = oz5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = qubVar;
                i6 = i7;
            }
            jd8Var.N(o2);
            jd8Var.M(i4);
            i3 = 4;
        }
        return new cj6(i, uz5.o(i6, objArr));
    }

    public final je0 a(Class cls) {
        xu4 listIterator = this.a.listIterator(0);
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
