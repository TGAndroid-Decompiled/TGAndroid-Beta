package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class k2d {
    public static final hv5 a = new hv5(new int[]{0, 2, 1}, 3);
    public static final hv5 b = new hv5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final hv5 c = new hv5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final hv5 d = hv5.c(2, 1, 6, 5, 3, 4);
    public static final hv5 e = hv5.c(2, 1, 7, 5, 6, 3, 4);

    public static pn7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = spc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                rtd.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(do8.d(new m88(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    rtd.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new h2d(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new pn7(arrayList);
    }
}
