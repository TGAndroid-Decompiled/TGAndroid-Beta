package defpackage;

import android.os.Build;
public abstract class s05 implements tx7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        ?? m06Var = new m06(4);
        m06Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            m06Var.c("video/hevc");
        }
        if (i >= 33) {
            m06Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            m06Var.c("video/av01");
        }
        if (i >= 36) {
            m06Var.c("video/apv");
        }
        m06Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        u2h.a(3, objArr);
        t06.o(3, objArr);
    }
}
