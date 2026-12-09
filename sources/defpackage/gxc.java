package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class gxc {
    public static final yt5 a = new yt5(new int[]{0, 2, 1}, 3);
    public static final yt5 b = new yt5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final yt5 c = new yt5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final yt5 d = yt5.c(2, 1, 6, 5, 3, 4);
    public static final yt5 e = yt5.c(2, 1, 7, 5, 6, 3, 4);

    public static xl7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = wkc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                ood.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(ql8.d(new z58(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    ood.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new dxc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new xl7(arrayList);
    }
}
