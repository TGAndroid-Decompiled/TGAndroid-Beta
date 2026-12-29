package defpackage;

import android.os.Build;
public abstract class tw4 implements ur7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        ?? yu5Var = new yu5(4);
        yu5Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            yu5Var.c("video/hevc");
        }
        if (i >= 33) {
            yu5Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            yu5Var.c("video/av01");
        }
        if (i >= 36) {
            yu5Var.c("video/apv");
        }
        yu5Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        fxh.a(3, objArr);
        fv5.o(3, objArr);
    }
}
