package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class vk9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public vk9(int i, String str, String... strArr) {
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
            arrayList3.add(new vk9(2131231565, pf6.M0(2131754015, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new vk9(2131231566, pf6.M0(2131754014, null), "##", "/h2"));
            d.add(new vk9(2131231567, pf6.M0(2131754013, null), "###", "/h3"));
            d.add(new vk9(2131231568, pf6.M0(2131754012, null), "####", "/h4"));
            d.add(new vk9(2131231569, pf6.M0(2131754011, null), "#####", "/h5"));
            d.add(new vk9(2131231570, pf6.M0(2131754010, null), "######", "/h6"));
            d.add(new vk9(2131231587, pf6.M0(2131753981, null), "|", "/quote"));
            d.add(new vk9(2131231586, pf6.M0(2131753982, null), "/pullquote"));
            d.add(new vk9(2131231558, pf6.M0(2131754040, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new vk9(2131231561, pf6.M0(2131754017, null), "/footer"));
            d.add(new vk9(2131231571, pf6.M0(2131754036, null), "-", "/list"));
            d.add(new vk9(2131231583, pf6.M0(2131754033, null), "1."));
            d.add(new vk9(2131231604, pf6.M0(2131753989, null), "[]", "/todo", "/checklist"));
            d.add(new vk9(2131231559, pf6.M0(2131754031, null), ">", "/toggle", "/details"));
            d.add(new vk9(2131231555, pf6.M0(2131745725, null), "/button"));
            d.add(new vk9(2131231591, pf6.M0(2131754032, null), "/table"));
            d.add(new vk9(2131231576, pf6.M0(2131754034, null), "/math", "/latex", "/expression"));
            d.add(new vk9(2131231560, pf6.M0(2131754038, null), "---"));
            d.add(new vk9(2131231577, pf6.M0(2131754037, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new vk9(2131231577, pf6.M0(2131754030, null), "/video", "/vid", "/media"));
            d.add(new vk9(2131231553, pf6.M0(2131754039, null), "/audio", "/music", "/media"));
            d.add(new vk9(2131231575, pf6.M0(2131754035, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            vk9 vk9Var = (vk9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = vk9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        if (split[i2].startsWith(lowerCase)) {
                            break;
                        }
                        i2++;
                    } else {
                        for (String str2 : vk9Var.c) {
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
            arrayList.add(vk9Var);
        }
        return arrayList;
    }
}
