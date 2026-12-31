package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class pxf {
    public static final sr5 a = new sr5(new int[]{0, 2, 1}, 3);
    public static final sr5 b = new sr5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final sr5 c = new sr5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final sr5 d = sr5.c(2, 1, 6, 5, 3, 4);
    public static final sr5 e = sr5.c(2, 1, 7, 5, 6, 3, 4);

    public static ij7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = pjf.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                log.g("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(zi8.d(new h48(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    log.h("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new lxf(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new ij7(arrayList);
    }
}
