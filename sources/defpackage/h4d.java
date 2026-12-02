package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class h4d {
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
    public pn1 l;
    public final ArrayList m = new ArrayList();

    public h4d(int i) {
        this.a = i;
    }

    public final void a() {
        pn1 pn1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (pn1Var = this.l) != null) {
                pn1Var.run();
            }
        }
    }

    public final TLRPC.WebPage b() {
        TLRPC.WebPage webPage;
        if (!mka.s0 && (webPage = this.h) != null) {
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

    public final void d(kw0 kw0Var) {
        if (this.c) {
            return;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            j4d.o(tL_webPage);
            this.j = null;
        }
        this.i = false;
        this.d = kw0Var.getUrl();
        this.e = kw0Var.getProgress();
        this.f = kw0Var.b;
        pn1 pn1Var = this.l;
        if (pn1Var != null) {
            pn1Var.run();
        }
        this.l = j4d.e(kw0Var, new g4d(this, (byte) 1));
    }
}
