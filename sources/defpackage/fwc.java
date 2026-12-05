package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class fwc {
    public static final ns5 a = new ns5(new int[]{0, 2, 1}, 3);
    public static final ns5 b = new ns5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final ns5 c = new ns5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final ns5 d = ns5.c(2, 1, 6, 5, 3, 4);
    public static final ns5 e = ns5.c(2, 1, 7, 5, 6, 3, 4);

    public static lk7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = wjc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                qnd.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(ck8.d(new l48(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    qnd.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new cwc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new lk7(arrayList);
    }
}
