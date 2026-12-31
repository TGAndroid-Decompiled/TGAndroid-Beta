package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class v6g {
    public final int a;
    public boolean b;
    public boolean c;
    public String d;
    public float e;
    public boolean f;
    public boolean g;
    public tcd h;
    public boolean i;
    public edd j;
    public int k;
    public an1 l;
    public final ArrayList m = new ArrayList();

    public v6g(int i) {
        this.a = i;
    }

    public final void a() {
        an1 an1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (an1Var = this.l) != null) {
                an1Var.run();
            }
        }
    }

    public final tcd b() {
        tcd tcdVar;
        if (!oia.r0 && (tcdVar = this.h) != null) {
            return tcdVar;
        }
        edd eddVar = this.j;
        if (eddVar != null) {
            return eddVar;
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

    public final void d(sw0 sw0Var) {
        if (this.c) {
            return;
        }
        edd eddVar = this.j;
        if (eddVar != null) {
            x6g.o(eddVar);
            this.j = null;
        }
        this.i = false;
        this.d = sw0Var.getUrl();
        this.e = sw0Var.getProgress();
        this.f = sw0Var.b;
        an1 an1Var = this.l;
        if (an1Var != null) {
            an1Var.run();
        }
        this.l = x6g.e(sw0Var, new u6g(this, (byte) 1));
    }
}
