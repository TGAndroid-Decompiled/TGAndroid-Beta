package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class qld {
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
    public pp1 l;
    public final ArrayList m = new ArrayList();

    public qld(int i) {
        this.a = i;
    }

    public final void a() {
        pp1 pp1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (pp1Var = this.l) != null) {
                pp1Var.run();
            }
        }
    }

    public final TLRPC.WebPage b() {
        TLRPC.WebPage webPage;
        if (!yxa.r0 && (webPage = this.h) != null) {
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

    public final void d(hy0 hy0Var) {
        if (this.c) {
            return;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            sld.o(tL_webPage);
            this.j = null;
        }
        this.i = false;
        this.d = hy0Var.getUrl();
        this.e = hy0Var.getProgress();
        this.f = hy0Var.b;
        pp1 pp1Var = this.l;
        if (pp1Var != null) {
            pp1Var.run();
        }
        this.l = sld.e(hy0Var, new pld(this, (byte) 1));
    }
}
