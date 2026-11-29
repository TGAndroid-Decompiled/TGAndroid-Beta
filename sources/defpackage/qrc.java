package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class qrc {
    public static final gq5 a = new gq5(new int[]{0, 2, 1}, 3);
    public static final gq5 b = new gq5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final gq5 c = new gq5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final gq5 d = gq5.c(2, 1, 6, 5, 3, 4);
    public static final gq5 e = gq5.c(2, 1, 7, 5, 6, 3, 4);

    public static yh7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = ifc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                rid.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(bg8.d(new n08(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    rid.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new nrc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new yh7(arrayList);
    }
}
