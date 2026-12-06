package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class d6d {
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
    public vn1 l;
    public final ArrayList m = new ArrayList();

    public d6d(int i) {
        this.a = i;
    }

    public final void a() {
        vn1 vn1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (vn1Var = this.l) != null) {
                vn1Var.run();
            }
        }
    }

    public final TLRPC.WebPage b() {
        TLRPC.WebPage webPage;
        if (!fma.s0 && (webPage = this.h) != null) {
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

    public final void d(qw0 qw0Var) {
        if (this.c) {
            return;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            f6d.o(tL_webPage);
            this.j = null;
        }
        this.i = false;
        this.d = qw0Var.getUrl();
        this.e = qw0Var.getProgress();
        this.f = qw0Var.b;
        vn1 vn1Var = this.l;
        if (vn1Var != null) {
            vn1Var.run();
        }
        this.l = f6d.e(qw0Var, new c6d(this, (byte) 1));
    }
}
