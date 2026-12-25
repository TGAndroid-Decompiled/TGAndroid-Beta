package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class iq0 implements Comparator {
    public final byte a;
    public final Collator b;

    public iq0(Collator collator, byte b) {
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
                e03 e03Var = (e03) obj;
                e03 e03Var2 = (e03) obj2;
                String str4 = e03Var.i;
                if (str4.length() == 0) {
                    str4 = e03Var.j;
                }
                String str5 = e03Var2.i;
                if (str5.length() == 0) {
                    str5 = e03Var2.j;
                }
                return collator.compare(str4, str5);
            case 3:
                String str6 = "";
                if (obj instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) obj;
                    str = h03.m(0, user.first_name, user.last_name);
                } else if (!(obj instanceof e03)) {
                    str = "";
                } else {
                    e03 e03Var3 = (e03) obj;
                    TLRPC.User user2 = e03Var3.m;
                    if (user2 != null) {
                        str = h03.m(0, user2.first_name, user2.last_name);
                    } else {
                        str = h03.m(0, e03Var3.i, e03Var3.j);
                    }
                }
                if (obj2 instanceof TLRPC.User) {
                    TLRPC.User user3 = (TLRPC.User) obj2;
                    str6 = h03.m(0, user3.first_name, user3.last_name);
                } else if (obj2 instanceof e03) {
                    e03 e03Var4 = (e03) obj2;
                    TLRPC.User user4 = e03Var4.m;
                    if (user4 != null) {
                        m = h03.m(0, user4.first_name, user4.last_name);
                    } else {
                        m = h03.m(0, e03Var4.i, e03Var4.j);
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
