package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class ci9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public ci9(int i, String str, String... strArr) {
        this.a = i;
        this.b = str;
        this.c = Arrays.asList(strArr);
    }

    public static ArrayList a(String str) {
        String trim;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        if (trim.startsWith("/")) {
            trim = trim.substring(1);
        }
        String lowerCase = trim.toLowerCase();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = d;
        if (arrayList2 == null) {
            ArrayList arrayList3 = new ArrayList();
            d = arrayList3;
            arrayList3.add(new ci9(2131231563, nd6.M0(2131753991, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new ci9(2131231564, nd6.M0(2131753990, null), "##", "/h2"));
            d.add(new ci9(2131231565, nd6.M0(2131753989, null), "###", "/h3"));
            d.add(new ci9(2131231566, nd6.M0(2131753988, null), "####", "/h4"));
            d.add(new ci9(2131231567, nd6.M0(2131753987, null), "#####", "/h5"));
            d.add(new ci9(2131231568, nd6.M0(2131753986, null), "######", "/h6"));
            d.add(new ci9(2131231585, nd6.M0(2131753957, null), "|", "/quote"));
            d.add(new ci9(2131231584, nd6.M0(2131753958, null), "/pullquote"));
            d.add(new ci9(2131231556, nd6.M0(2131754016, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new ci9(2131231559, nd6.M0(2131753993, null), "/footer"));
            d.add(new ci9(2131231569, nd6.M0(2131754012, null), "-", "/list"));
            d.add(new ci9(2131231581, nd6.M0(2131754009, null), "1."));
            d.add(new ci9(2131231602, nd6.M0(2131753965, null), "[]", "/todo", "/checklist"));
            d.add(new ci9(2131231557, nd6.M0(2131754007, null), ">", "/toggle", "/details"));
            d.add(new ci9(2131231553, nd6.M0(2131745706, null), "/button"));
            d.add(new ci9(2131231589, nd6.M0(2131754008, null), "/table"));
            d.add(new ci9(2131231574, nd6.M0(2131754010, null), "/math", "/latex", "/expression"));
            d.add(new ci9(2131231558, nd6.M0(2131754014, null), "---"));
            d.add(new ci9(2131231575, nd6.M0(2131754013, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new ci9(2131231575, nd6.M0(2131754006, null), "/video", "/vid", "/media"));
            d.add(new ci9(2131231551, nd6.M0(2131754015, null), "/audio", "/music", "/media"));
            d.add(new ci9(2131231573, nd6.M0(2131754011, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ci9 ci9Var = (ci9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = ci9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        if (split[i2].startsWith(lowerCase)) {
                            break;
                        }
                        i2++;
                    } else {
                        for (String str2 : ci9Var.c) {
                            String lowerCase2 = str2.toLowerCase();
                            if (lowerCase2.startsWith("/")) {
                                lowerCase2 = lowerCase2.substring(1);
                            }
                            if (lowerCase2.startsWith(lowerCase)) {
                            }
                        }
                    }
                }
            }
            arrayList.add(ci9Var);
        }
        return arrayList;
    }
}
