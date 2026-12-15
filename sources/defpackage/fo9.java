package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class fo9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public fo9(int i, String str, String... strArr) {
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
            arrayList3.add(new fo9(2131231565, hi6.M0(2131754015, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new fo9(2131231566, hi6.M0(2131754014, null), "##", "/h2"));
            d.add(new fo9(2131231567, hi6.M0(2131754013, null), "###", "/h3"));
            d.add(new fo9(2131231568, hi6.M0(2131754012, null), "####", "/h4"));
            d.add(new fo9(2131231569, hi6.M0(2131754011, null), "#####", "/h5"));
            d.add(new fo9(2131231570, hi6.M0(2131754010, null), "######", "/h6"));
            d.add(new fo9(2131231587, hi6.M0(2131753981, null), "|", "/quote"));
            d.add(new fo9(2131231586, hi6.M0(2131753982, null), "/pullquote"));
            d.add(new fo9(2131231558, hi6.M0(2131754040, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new fo9(2131231561, hi6.M0(2131754017, null), "/footer"));
            d.add(new fo9(2131231571, hi6.M0(2131754036, null), "-", "/list"));
            d.add(new fo9(2131231583, hi6.M0(2131754033, null), "1."));
            d.add(new fo9(2131231604, hi6.M0(2131753989, null), "[]", "/todo", "/checklist"));
            d.add(new fo9(2131231559, hi6.M0(2131754031, null), ">", "/toggle", "/details"));
            d.add(new fo9(2131231555, hi6.M0(2131745650, null), "/button"));
            d.add(new fo9(2131231591, hi6.M0(2131754032, null), "/table"));
            d.add(new fo9(2131231576, hi6.M0(2131754034, null), "/math", "/latex", "/expression"));
            d.add(new fo9(2131231560, hi6.M0(2131754038, null), "---"));
            d.add(new fo9(2131231577, hi6.M0(2131754037, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new fo9(2131231577, hi6.M0(2131754030, null), "/video", "/vid", "/media"));
            d.add(new fo9(2131231553, hi6.M0(2131754039, null), "/audio", "/music", "/media"));
            d.add(new fo9(2131231575, hi6.M0(2131754035, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            fo9 fo9Var = (fo9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = fo9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        if (split[i2].startsWith(lowerCase)) {
                            break;
                        }
                        i2++;
                    } else {
                        for (String str2 : fo9Var.c) {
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
            arrayList.add(fo9Var);
        }
        return arrayList;
    }
}
