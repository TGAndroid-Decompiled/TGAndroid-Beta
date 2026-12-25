package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class oad {
    public static final u06 a = new u06(new int[]{0, 2, 1}, 3);
    public static final u06 b = new u06(new int[]{0, 2, 1, 3, 4}, 5);
    public static final u06 c = new u06(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final u06 d = u06.c(2, 1, 6, 5, 3, 4);
    public static final u06 e = u06.c(2, 1, 7, 5, 6, 3, 4);

    public static ct7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = swc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                b2e.g("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(pt8.d(new yd8(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    b2e.h("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new lad(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new ct7(arrayList);
    }
}
