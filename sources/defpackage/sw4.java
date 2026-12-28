package defpackage;

import android.os.Build;
public abstract class sw4 implements pq7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        ?? wu5Var = new wu5(4);
        wu5Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            wu5Var.c("video/hevc");
        }
        if (i >= 33) {
            wu5Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            wu5Var.c("video/av01");
        }
        if (i >= 36) {
            wu5Var.c("video/apv");
        }
        wu5Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        oth.a(3, objArr);
        dv5.o(3, objArr);
    }
}
