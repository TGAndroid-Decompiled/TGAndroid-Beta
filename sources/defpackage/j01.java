package defpackage;

import android.support.v4.media.session.MediaSessionCompat$Token;
public final class j01 {
    public final boolean a;
    public final int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public final Object g;

    public j01(etb etbVar, int i, j01 j01Var, yg3 yg3Var, boolean z) {
        this.c = true;
        this.d = false;
        this.e = etbVar;
        this.b = i;
        this.a = z;
        this.f = j01Var;
        this.g = yg3Var;
    }

    public j01(boolean z, int i, String str, String str2, MediaSessionCompat$Token mediaSessionCompat$Token, boolean z2, boolean z3) {
        this.a = z;
        this.b = i;
        this.f = str;
        this.g = str2;
        this.e = mediaSessionCompat$Token;
        this.c = z2;
        this.d = z3;
    }
}
