package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class fv9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public fv9(int i, String str, String... strArr) {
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
            arrayList3.add(new fv9(2131231567, on6.M0(2131754015, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new fv9(2131231568, on6.M0(2131754014, null), "##", "/h2"));
            d.add(new fv9(2131231569, on6.M0(2131754013, null), "###", "/h3"));
            d.add(new fv9(2131231570, on6.M0(2131754012, null), "####", "/h4"));
            d.add(new fv9(2131231571, on6.M0(2131754011, null), "#####", "/h5"));
            d.add(new fv9(2131231572, on6.M0(2131754010, null), "######", "/h6"));
            d.add(new fv9(2131231589, on6.M0(2131753981, null), "|", "/quote"));
            d.add(new fv9(2131231588, on6.M0(2131753982, null), "/pullquote"));
            d.add(new fv9(2131231560, on6.M0(2131754040, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new fv9(2131231563, on6.M0(2131754017, null), "/footer"));
            d.add(new fv9(2131231573, on6.M0(2131754036, null), "-", "/list"));
            d.add(new fv9(2131231585, on6.M0(2131754033, null), "1."));
            d.add(new fv9(2131231606, on6.M0(2131753989, null), "[]", "/todo", "/checklist"));
            d.add(new fv9(2131231561, on6.M0(2131754031, null), ">", "/toggle", "/details"));
            d.add(new fv9(2131231557, on6.M0(2131745614, null), "/button"));
            d.add(new fv9(2131231593, on6.M0(2131754032, null), "/table"));
            d.add(new fv9(2131231578, on6.M0(2131754034, null), "/math", "/latex", "/expression"));
            d.add(new fv9(2131231562, on6.M0(2131754038, null), "---"));
            d.add(new fv9(2131231579, on6.M0(2131754037, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new fv9(2131231579, on6.M0(2131754030, null), "/video", "/vid", "/media"));
            d.add(new fv9(2131231555, on6.M0(2131754039, null), "/audio", "/music", "/media"));
            d.add(new fv9(2131231577, on6.M0(2131754035, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            fv9 fv9Var = (fv9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = fv9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        if (split[i2].startsWith(lowerCase)) {
                            break;
                        }
                        i2++;
                    } else {
                        for (String str2 : fv9Var.c) {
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
            arrayList.add(fv9Var);
        }
        return arrayList;
    }
}
