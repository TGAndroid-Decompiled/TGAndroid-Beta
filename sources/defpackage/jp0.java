package defpackage;

import java.text.Collator;
import java.util.Comparator;
public final class jp0 implements Comparator {
    public final byte a;
    public final Collator b;

    public jp0(Collator collator, byte b) {
        this.a = b;
        this.b = collator;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        String str;
        String m;
        byte b = this.a;
        Collator collator = this.b;
        switch (b) {
            case 0:
                return collator.compare((String) obj, (String) obj2);
            case 1:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                char charAt = str2.charAt(0);
                char charAt2 = str3.charAt(0);
                if (charAt == '#') {
                    return 1;
                }
                if (charAt2 == '#') {
                    return -1;
                }
                return collator.compare(str2, str3);
            case 2:
                ex2 ex2Var = (ex2) obj;
                ex2 ex2Var2 = (ex2) obj2;
                String str4 = ex2Var.i;
                if (str4.length() == 0) {
                    str4 = ex2Var.j;
                }
                String str5 = ex2Var2.i;
                if (str5.length() == 0) {
                    str5 = ex2Var2.j;
                }
                return collator.compare(str4, str5);
            case 3:
                String str6 = "";
                if (obj instanceof qzc) {
                    qzc qzcVar = (qzc) obj;
                    str = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                } else if (!(obj instanceof ex2)) {
                    str = "";
                } else {
                    ex2 ex2Var3 = (ex2) obj;
                    qzc qzcVar2 = ex2Var3.m;
                    if (qzcVar2 != null) {
                        str = hx2.m(0, qzcVar2.first_name, qzcVar2.last_name);
                    } else {
                        str = hx2.m(0, ex2Var3.i, ex2Var3.j);
                    }
                }
                if (obj2 instanceof qzc) {
                    qzc qzcVar3 = (qzc) obj2;
                    str6 = hx2.m(0, qzcVar3.first_name, qzcVar3.last_name);
                } else if (obj2 instanceof ex2) {
                    ex2 ex2Var4 = (ex2) obj2;
                    qzc qzcVar4 = ex2Var4.m;
                    if (qzcVar4 != null) {
                        m = hx2.m(0, qzcVar4.first_name, qzcVar4.last_name);
                    } else {
                        m = hx2.m(0, ex2Var4.i, ex2Var4.j);
                    }
                    str6 = m;
                }
                return collator.compare(str, str6);
            case 4:
                String str7 = (String) obj;
                String str8 = (String) obj2;
                char charAt3 = str7.charAt(0);
                char charAt4 = str8.charAt(0);
                if (charAt3 == '#') {
                    return 1;
                }
                if (charAt4 == '#') {
                    return -1;
                }
                return collator.compare(str7, str8);
            case 5:
                String str9 = (String) obj;
                String str10 = (String) obj2;
                char charAt5 = str9.charAt(0);
                char charAt6 = str10.charAt(0);
                if (charAt5 == '#') {
                    return 1;
                }
                if (charAt6 == '#') {
                    return -1;
                }
                return collator.compare(str9, str10);
            default:
                String str11 = (String) obj;
                String str12 = (String) obj2;
                char charAt7 = str11.charAt(0);
                char charAt8 = str12.charAt(0);
                if (charAt7 == '#') {
                    return 1;
                }
                if (charAt8 == '#') {
                    return -1;
                }
                return collator.compare(str11, str12);
        }
    }
}
