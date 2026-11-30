package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class qsc {
    public static final oq5 a = new oq5(new int[]{0, 2, 1}, 3);
    public static final oq5 b = new oq5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final oq5 c = new oq5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final oq5 d = oq5.c(2, 1, 6, 5, 3, 4);
    public static final oq5 e = oq5.c(2, 1, 7, 5, 6, 3, 4);

    public static fi7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = egc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                xjd.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(zg8.d(new i18(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    xjd.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new nsc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new fi7(arrayList);
    }
}
