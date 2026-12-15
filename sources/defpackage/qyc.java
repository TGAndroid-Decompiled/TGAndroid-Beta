package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class qyc {
    public static final su5 a = new su5(new int[]{0, 2, 1}, 3);
    public static final su5 b = new su5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final su5 c = new su5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final su5 d = su5.c(2, 1, 6, 5, 3, 4);
    public static final su5 e = su5.c(2, 1, 7, 5, 6, 3, 4);

    public static hm7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = gmc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                zpd.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(hm8.d(new p68(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    zpd.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new nyc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new hm7(arrayList);
    }
}
