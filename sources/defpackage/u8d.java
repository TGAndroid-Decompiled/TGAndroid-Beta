package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class u8d {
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
    public wn1 l;
    public final ArrayList m = new ArrayList();

    public u8d(int i) {
        this.a = i;
    }

    public final void a() {
        wn1 wn1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (wn1Var = this.l) != null) {
                wn1Var.run();
            }
        }
    }

    public final TLRPC.WebPage b() {
        TLRPC.WebPage webPage;
        if (!hoa.s0 && (webPage = this.h) != null) {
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

    public final void d(uw0 uw0Var) {
        if (this.c) {
            return;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            w8d.o(tL_webPage);
            this.j = null;
        }
        this.i = false;
        this.d = uw0Var.getUrl();
        this.e = uw0Var.getProgress();
        this.f = uw0Var.b;
        wn1 wn1Var = this.l;
        if (wn1Var != null) {
            wn1Var.run();
        }
        this.l = w8d.e(uw0Var, new t8d(this, (byte) 1));
    }
}
