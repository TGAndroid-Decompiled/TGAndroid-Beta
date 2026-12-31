package defpackage;

import android.os.Build;
public abstract class du4 implements pn7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        ?? pr5Var = new pr5(4);
        pr5Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            pr5Var.c("video/hevc");
        }
        if (i >= 33) {
            pr5Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            pr5Var.c("video/av01");
        }
        if (i >= 36) {
            pr5Var.c("video/apv");
        }
        pr5Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        q5i.a(3, objArr);
        vr5.o(3, objArr);
    }
}
