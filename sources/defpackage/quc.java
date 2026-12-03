package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class quc {
    public static final gs5 a = new gs5(new int[]{0, 2, 1}, 3);
    public static final gs5 b = new gs5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final gs5 c = new gs5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final gs5 d = gs5.c(2, 1, 6, 5, 3, 4);
    public static final gs5 e = gs5.c(2, 1, 7, 5, 6, 3, 4);

    public static ak7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = hic.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                amd.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(ui8.d(new d38(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    amd.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new nuc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new ak7(arrayList);
    }
}
