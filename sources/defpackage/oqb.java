package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class oqb extends wo5 {
    public final String b;
    public final or5 c;

    public oqb(String str, String str2, de9 de9Var) {
        super(str);
        y1f.f(!de9Var.isEmpty());
        this.b = str2;
        or5 q = or5.q(de9Var);
        this.c = q;
        String str3 = (String) q.get(0);
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            } else {
                if (str.length() >= 4) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                }
                return arrayList;
            }
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    @Override
    public final void b(ow6 ow6Var) {
        char c;
        String str = this.a;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 2581856:
                if (str.equals("TPOS")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 2584864:
                if (str.equals("TSST")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        Integer num = null;
        or5 or5Var = this.c;
        try {
            switch (c) {
                case 0:
                case '\n':
                    ow6Var.c = (CharSequence) or5Var.get(0);
                    return;
                case 1:
                case 11:
                    ow6Var.A = (CharSequence) or5Var.get(0);
                    return;
                case 2:
                case '\r':
                    String str2 = (String) or5Var.get(0);
                    int parseInt = Integer.parseInt(str2.substring(2, 4));
                    int parseInt2 = Integer.parseInt(str2.substring(0, 2));
                    ow6Var.u = Integer.valueOf(parseInt);
                    ow6Var.v = Integer.valueOf(parseInt2);
                    return;
                case 3:
                case 18:
                    ow6Var.b = (CharSequence) or5Var.get(0);
                    return;
                case 4:
                case 19:
                    ow6Var.d = (CharSequence) or5Var.get(0);
                    return;
                case 5:
                case 20:
                    ow6Var.B = (CharSequence) or5Var.get(0);
                    return;
                case 6:
                case 22:
                    String str3 = mhc.a;
                    String[] split = ((String) or5Var.get(0)).split("/", -1);
                    int parseInt3 = Integer.parseInt(split[0]);
                    if (split.length > 1) {
                        num = Integer.valueOf(Integer.parseInt(split[1]));
                    }
                    ow6Var.o = Integer.valueOf(parseInt3);
                    ow6Var.p = num;
                    return;
                case 7:
                case 17:
                    ow6Var.a = (CharSequence) or5Var.get(0);
                    return;
                case '\b':
                case 16:
                    ow6Var.z = (CharSequence) or5Var.get(0);
                    return;
                case '\t':
                case 24:
                    ow6Var.t = Integer.valueOf(Integer.parseInt((String) or5Var.get(0)));
                    return;
                case '\f':
                    Integer f = wve.f((String) or5Var.get(0));
                    if (f == null) {
                        ow6Var.F = (CharSequence) or5Var.get(0);
                        return;
                    }
                    String a = xo5.a(f.intValue());
                    if (a != null) {
                        ow6Var.F = a;
                        return;
                    }
                    return;
                case 14:
                    ArrayList d = d((String) or5Var.get(0));
                    int size = d.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                ow6Var.v = (Integer) d.get(2);
                            } else {
                                return;
                            }
                        }
                        ow6Var.u = (Integer) d.get(1);
                    }
                    ow6Var.t = (Integer) d.get(0);
                    return;
                case 15:
                    ArrayList d2 = d((String) or5Var.get(0));
                    int size2 = d2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                ow6Var.y = (Integer) d2.get(2);
                            } else {
                                return;
                            }
                        }
                        ow6Var.x = (Integer) d2.get(1);
                    }
                    ow6Var.w = (Integer) d2.get(0);
                    return;
                case 21:
                    String str4 = mhc.a;
                    String[] split2 = ((String) or5Var.get(0)).split("/", -1);
                    int parseInt4 = Integer.parseInt(split2[0]);
                    if (split2.length > 1) {
                        num = Integer.valueOf(Integer.parseInt(split2[1]));
                    }
                    ow6Var.D = Integer.valueOf(parseInt4);
                    ow6Var.E = num;
                    return;
                case 23:
                    ow6Var.C = (CharSequence) or5Var.get(0);
                    return;
                default:
                    return;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && oqb.class == obj.getClass()) {
                oqb oqbVar = (oqb) obj;
                if (this.a.equals(oqbVar.a) && Objects.equals(this.b, oqbVar.b) && this.c.equals(oqbVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int j = et2.j(527, 31, this.a);
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return this.c.hashCode() + ((j + i) * 31);
    }

    @Override
    public final String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.c;
    }
}
