package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class dq9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public dq9(int i, String str, String... strArr) {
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
            arrayList3.add(new dq9(2131231567, wi6.M0(2131754015, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new dq9(2131231568, wi6.M0(2131754014, null), "##", "/h2"));
            d.add(new dq9(2131231569, wi6.M0(2131754013, null), "###", "/h3"));
            d.add(new dq9(2131231570, wi6.M0(2131754012, null), "####", "/h4"));
            d.add(new dq9(2131231571, wi6.M0(2131754011, null), "#####", "/h5"));
            d.add(new dq9(2131231572, wi6.M0(2131754010, null), "######", "/h6"));
            d.add(new dq9(2131231589, wi6.M0(2131753981, null), "|", "/quote"));
            d.add(new dq9(2131231588, wi6.M0(2131753982, null), "/pullquote"));
            d.add(new dq9(2131231560, wi6.M0(2131754040, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new dq9(2131231563, wi6.M0(2131754017, null), "/footer"));
            d.add(new dq9(2131231573, wi6.M0(2131754036, null), "-", "/list"));
            d.add(new dq9(2131231585, wi6.M0(2131754033, null), "1."));
            d.add(new dq9(2131231606, wi6.M0(2131753989, null), "[]", "/todo", "/checklist"));
            d.add(new dq9(2131231561, wi6.M0(2131754031, null), ">", "/toggle", "/details"));
            d.add(new dq9(2131231557, wi6.M0(2131745600, null), "/button"));
            d.add(new dq9(2131231593, wi6.M0(2131754032, null), "/table"));
            d.add(new dq9(2131231578, wi6.M0(2131754034, null), "/math", "/latex", "/expression"));
            d.add(new dq9(2131231562, wi6.M0(2131754038, null), "---"));
            d.add(new dq9(2131231579, wi6.M0(2131754037, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new dq9(2131231579, wi6.M0(2131754030, null), "/video", "/vid", "/media"));
            d.add(new dq9(2131231555, wi6.M0(2131754039, null), "/audio", "/music", "/media"));
            d.add(new dq9(2131231577, wi6.M0(2131754035, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            dq9 dq9Var = (dq9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = dq9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        if (split[i2].startsWith(lowerCase)) {
                            break;
                        }
                        i2++;
                    } else {
                        for (String str2 : dq9Var.c) {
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
            arrayList.add(dq9Var);
        }
        return arrayList;
    }
}
