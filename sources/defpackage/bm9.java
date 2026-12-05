package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class bm9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public bm9(int i, String str, String... strArr) {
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
            arrayList3.add(new bm9(2131231565, ag6.M0(2131754015, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new bm9(2131231566, ag6.M0(2131754014, null), "##", "/h2"));
            d.add(new bm9(2131231567, ag6.M0(2131754013, null), "###", "/h3"));
            d.add(new bm9(2131231568, ag6.M0(2131754012, null), "####", "/h4"));
            d.add(new bm9(2131231569, ag6.M0(2131754011, null), "#####", "/h5"));
            d.add(new bm9(2131231570, ag6.M0(2131754010, null), "######", "/h6"));
            d.add(new bm9(2131231587, ag6.M0(2131753981, null), "|", "/quote"));
            d.add(new bm9(2131231586, ag6.M0(2131753982, null), "/pullquote"));
            d.add(new bm9(2131231558, ag6.M0(2131754040, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new bm9(2131231561, ag6.M0(2131754017, null), "/footer"));
            d.add(new bm9(2131231571, ag6.M0(2131754036, null), "-", "/list"));
            d.add(new bm9(2131231583, ag6.M0(2131754033, null), "1."));
            d.add(new bm9(2131231604, ag6.M0(2131753989, null), "[]", "/todo", "/checklist"));
            d.add(new bm9(2131231559, ag6.M0(2131754031, null), ">", "/toggle", "/details"));
            d.add(new bm9(2131231555, ag6.M0(2131745682, null), "/button"));
            d.add(new bm9(2131231591, ag6.M0(2131754032, null), "/table"));
            d.add(new bm9(2131231576, ag6.M0(2131754034, null), "/math", "/latex", "/expression"));
            d.add(new bm9(2131231560, ag6.M0(2131754038, null), "---"));
            d.add(new bm9(2131231577, ag6.M0(2131754037, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new bm9(2131231577, ag6.M0(2131754030, null), "/video", "/vid", "/media"));
            d.add(new bm9(2131231553, ag6.M0(2131754039, null), "/audio", "/music", "/media"));
            d.add(new bm9(2131231575, ag6.M0(2131754035, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            bm9 bm9Var = (bm9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = bm9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        if (split[i2].startsWith(lowerCase)) {
                            break;
                        }
                        i2++;
                    } else {
                        for (String str2 : bm9Var.c) {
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
            arrayList.add(bm9Var);
        }
        return arrayList;
    }
}
