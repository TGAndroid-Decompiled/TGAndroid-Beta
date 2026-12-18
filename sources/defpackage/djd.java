package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class djd {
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
    public ro1 l;
    public final ArrayList m = new ArrayList();

    public djd(int i) {
        this.a = i;
    }

    public final void a() {
        ro1 ro1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (ro1Var = this.l) != null) {
                ro1Var.run();
            }
        }
    }

    public final TLRPC.WebPage b() {
        TLRPC.WebPage webPage;
        if (!hwa.s0 && (webPage = this.h) != null) {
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

    public final void d(ix0 ix0Var) {
        if (this.c) {
            return;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            fjd.o(tL_webPage);
            this.j = null;
        }
        this.i = false;
        this.d = ix0Var.getUrl();
        this.e = ix0Var.getProgress();
        this.f = ix0Var.b;
        ro1 ro1Var = this.l;
        if (ro1Var != null) {
            ro1Var.run();
        }
        this.l = fjd.e(ix0Var, new bjd(this, (byte) 1));
    }
}
