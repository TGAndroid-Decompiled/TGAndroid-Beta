package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class m7b implements ywb {
    public static final Pattern h = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public final boolean a;
    public final vx3 b;
    public LinkedHashMap d;
    public float e = -3.4028235E38f;
    public float f = -3.4028235E38f;
    public final jd8 c = new jd8();

    public m7b(List list) {
        if (list != null && !list.isEmpty()) {
            this.a = true;
            String t = ovc.t((byte[]) list.get(0));
            nif.f(t.startsWith("Format:"));
            vx3 a = vx3.a(t);
            a.getClass();
            this.b = a;
            b(new jd8((byte[]) list.get(1)), StandardCharsets.UTF_8);
            return;
        }
        this.a = false;
        this.b = null;
    }

    public static int a(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        ArrayList arrayList3;
        int size = arrayList.size() - 1;
        while (true) {
            if (size >= 0) {
                if (((Long) arrayList.get(size)).longValue() == j) {
                    return size;
                }
                if (((Long) arrayList.get(size)).longValue() < j) {
                    i = size + 1;
                    break;
                }
                size--;
            } else {
                i = 0;
                break;
            }
        }
        arrayList.add(i, Long.valueOf(j));
        if (i == 0) {
            arrayList3 = new ArrayList();
        } else {
            arrayList3 = new ArrayList((Collection) arrayList2.get(i - 1));
        }
        arrayList2.add(i, arrayList3);
        return i;
    }

    public static long c(String str) {
        Matcher matcher = h.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        String str2 = ovc.a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(group) * 3600000000L);
    }

    public final void b(defpackage.jd8 r39, java.nio.charset.Charset r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m7b.b(jd8, java.nio.charset.Charset):void");
    }

    @Override
    public final owb k(int i, int i2, byte[] bArr) {
        return le9.a(this, bArr, i2);
    }

    @Override
    public final void q(byte[] r44, int r45, int r46, defpackage.xwb r47, defpackage.kx2 r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m7b.q(byte[], int, int, xwb, kx2):void");
    }

    @Override
    public final int r() {
        return 1;
    }

    @Override
    public final void reset() {
    }
}
