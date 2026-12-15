package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class dzc {
    public static final xu5 a = new xu5(new int[]{0, 2, 1}, 3);
    public static final xu5 b = new xu5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final xu5 c = new xu5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final xu5 d = xu5.c(2, 1, 6, 5, 3, 4);
    public static final xu5 e = xu5.c(2, 1, 7, 5, 6, 3, 4);

    public static nm7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = smc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                nqd.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(nm8.d(new v68(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    nqd.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new azc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new nm7(arrayList);
    }
}
