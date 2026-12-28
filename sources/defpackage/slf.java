package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class slf {
    public static final av5 a = new av5(new int[]{0, 2, 1}, 3);
    public static final av5 b = new av5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final av5 c = new av5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final av5 d = av5.c(2, 1, 6, 5, 3, 4);
    public static final av5 e = av5.c(2, 1, 7, 5, 6, 3, 4);

    public static jm7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = t7f.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                cdg.g("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(bm8.d(new z68(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    cdg.h("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new olf(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new jm7(arrayList);
    }
}
