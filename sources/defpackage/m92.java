package defpackage;

import android.os.SystemClock;
import android.text.StaticLayout;
import android.view.View;
import java.util.ArrayList;
public final class m92 {
    public final View a;
    public final String b;
    public uhb c;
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
    public StaticLayout o;
    public long p;
    public long q;
    public long r;
    public boolean s;

    public m92(View view, String str) {
        this.a = view;
        this.b = str;
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h = uptimeMillis;
        this.n = uptimeMillis;
    }

    public final void a() {
        uhb uhbVar = this.c;
        if (uhbVar != null) {
            uhbVar.f();
            this.c = null;
        }
        this.d = null;
        this.e = false;
        this.l = null;
        this.j = null;
        this.o = null;
    }
}
