package defpackage;

import android.os.SystemClock;
import android.text.StaticLayout;
import android.view.View;
import java.util.ArrayList;
public final class p92 {
    public final View a;
    public final String b;
    public wjb c;
    public ArrayList d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public float i;
    public String j;
    public float k;
    public StaticLayout l;
    public float m;
    public long n;

    public p92(View view, String str) {
        this.a = view;
        this.b = str;
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h = uptimeMillis;
        this.n = uptimeMillis;
    }

    public final void a() {
        wjb wjbVar = this.c;
        if (wjbVar != null) {
            wjbVar.e();
            this.c = null;
        }
        this.d = null;
        this.e = false;
        this.l = null;
        this.j = null;
    }
}
