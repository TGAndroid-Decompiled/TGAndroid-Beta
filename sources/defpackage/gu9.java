package defpackage;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class gu9 {
    public static final Pattern c = Pattern.compile("[0-9]+");
    public int a;
    public ArrayList b;

    public final String a(String str, String str2, String str3, boolean z) {
        int i;
        int length = str.length();
        int i2 = this.a;
        if (length >= i2) {
            int i3 = 0;
            Matcher matcher = c.matcher(str.substring(0, i2));
            if (matcher.find()) {
                i = Integer.parseInt(matcher.group(0));
            } else {
                i = 0;
            }
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                e98 e98Var = (e98) obj;
                if (i >= e98Var.a && i <= e98Var.b && str.length() <= e98Var.c) {
                    if (z) {
                        int i5 = e98Var.d;
                        if (((i5 & 3) == 0 && str3 == null && str2 == null) || ((str3 != null && (i5 & 1) != 0) || (str2 != null && (i5 & 2) != 0))) {
                            return e98Var.a(str, str2, str3);
                        }
                    } else if (str3 == null) {
                        if (str2 == null) {
                            return e98Var.a(str, str2, str3);
                        }
                        if (str2 == null && (e98Var.d & 2) != 0) {
                            return e98Var.a(str, str2, str3);
                        }
                    } else {
                        if ((e98Var.d & 1) != 0) {
                            return e98Var.a(str, str2, str3);
                        }
                        if (str2 == null) {
                            continue;
                        } else {
                            return e98Var.a(str, str2, str3);
                        }
                    }
                }
            }
            if (!z) {
                if (str2 != null) {
                    ArrayList arrayList2 = this.b;
                    int size2 = arrayList2.size();
                    while (i3 < size2) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        e98 e98Var2 = (e98) obj2;
                        if (i >= e98Var2.a && i <= e98Var2.b && str.length() <= e98Var2.c && (str3 == null || (e98Var2.d & 1) != 0)) {
                            return e98Var2.a(str, str2, str3);
                        }
                    }
                    return null;
                } else if (str3 != null) {
                    ArrayList arrayList3 = this.b;
                    int size3 = arrayList3.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        e98 e98Var3 = (e98) obj3;
                        if (i >= e98Var3.a && i <= e98Var3.b && str.length() <= e98Var3.c && (str2 == null || (e98Var3.d & 2) != 0)) {
                            return e98Var3.a(str, str2, str3);
                        }
                    }
                    return null;
                } else {
                    return null;
                }
            }
            return null;
        }
        return null;
    }
}
