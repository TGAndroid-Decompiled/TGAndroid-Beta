package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class m9d {
    public static final rz5 a = new rz5(new int[]{0, 2, 1}, 3);
    public static final rz5 b = new rz5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final rz5 c = new rz5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final rz5 d = rz5.c(2, 1, 6, 5, 3, 4);
    public static final rz5 e = rz5.c(2, 1, 7, 5, 6, 3, 4);

    public static es7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = ovc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                v0e.g("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(ct8.d(new jd8(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    v0e.h("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new j9d(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new es7(arrayList);
    }
}
