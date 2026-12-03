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
    public qn1 l;
    public final ArrayList m = new ArrayList();

    public h4d(int i) {
        this.a = i;
    }

    public final void a() {
        qn1 qn1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (qn1Var = this.l) != null) {
                qn1Var.run();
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

    public final void d(lw0 lw0Var) {
        if (this.c) {
            return;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            j4d.o(tL_webPage);
            this.j = null;
        }
        this.i = false;
        this.d = lw0Var.getUrl();
        this.e = lw0Var.getProgress();
        this.f = lw0Var.b;
        qn1 qn1Var = this.l;
        if (qn1Var != null) {
            qn1Var.run();
        }
        this.l = j4d.e(lw0Var, new g4d(this, (byte) 1));
    }
}
