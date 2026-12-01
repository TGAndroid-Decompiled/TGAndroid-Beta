package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class i3d {
    public final int a;
    public boolean b;
    public boolean c;
    public String d;
    public float e;
    public boolean f;
    public boolean g;
    public TLRPC.WebPage h;
    public boolean i;
    public TLRPC.TL_webPage j;
    public int k;
    public cn1 l;
    public final ArrayList m = new ArrayList();

    public i3d(int i) {
        this.a = i;
    }

    public final void a() {
        cn1 cn1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (cn1Var = this.l) != null) {
                cn1Var.run();
            }
        }
    }

    public final TLRPC.WebPage b() {
        TLRPC.WebPage webPage;
        if (!wja.t0 && (webPage = this.h) != null) {
            return webPage;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            return tL_webPage;
        }
        return null;
    }

    public final void c() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }

    public final void d(yv0 yv0Var) {
        if (this.c) {
            return;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            k3d.o(tL_webPage);
            this.j = null;
        }
        this.i = false;
        this.d = yv0Var.getUrl();
        this.e = yv0Var.getProgress();
        this.f = yv0Var.b;
        cn1 cn1Var = this.l;
        if (cn1Var != null) {
            cn1Var.run();
        }
        this.l = k3d.e(yv0Var, new h3d(this, (byte) 1));
    }
}
