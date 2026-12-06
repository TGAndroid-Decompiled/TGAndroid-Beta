package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class mwc {
    public static final us5 a = new us5(new int[]{0, 2, 1}, 3);
    public static final us5 b = new us5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final us5 c = new us5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final us5 d = us5.c(2, 1, 6, 5, 3, 4);
    public static final us5 e = us5.c(2, 1, 7, 5, 6, 3, 4);

    public static rk7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = dkc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                vnd.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(kk8.d(new r48(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    vnd.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new jwc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new rk7(arrayList);
    }
}
