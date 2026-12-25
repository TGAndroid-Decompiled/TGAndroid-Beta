package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class hkd {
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
    public np1 l;
    public final ArrayList m = new ArrayList();

    public hkd(int i) {
        this.a = i;
    }

    public final void a() {
        np1 np1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (np1Var = this.l) != null) {
                np1Var.run();
            }
        }
    }

    public final TLRPC.WebPage b() {
        TLRPC.WebPage webPage;
        if (!xwa.r0 && (webPage = this.h) != null) {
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

    public final void d(gy0 gy0Var) {
        if (this.c) {
            return;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            jkd.o(tL_webPage);
            this.j = null;
        }
        this.i = false;
        this.d = gy0Var.getUrl();
        this.e = gy0Var.getProgress();
        this.f = gy0Var.b;
        np1 np1Var = this.l;
        if (np1Var != null) {
            np1Var.run();
        }
        this.l = jkd.e(gy0Var, new gkd(this, (byte) 1));
    }
}
