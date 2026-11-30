package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class grc {
    public static final kp5 a = new kp5(new int[]{0, 2, 1}, 3);
    public static final kp5 b = new kp5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final kp5 c = new kp5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final kp5 d = kp5.c(2, 1, 6, 5, 3, 4);
    public static final kp5 e = kp5.c(2, 1, 7, 5, 6, 3, 4);

    public static ch7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = xec.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                bid.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(rf8.d(new b08(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    bid.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new drc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new ch7(arrayList);
    }
}
