package defpackage;

import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class uf2 {
    public StaticLayout A;
    public wn B;
    public int C;
    public int D;
    public final wf2 E;
    public int a;
    public int b;
    public int c;
    public int d;
    public float e;
    public int f;
    public float g;
    public float h;
    public boolean i;
    public int j;
    public boolean k;
    public boolean l;
    public float m;
    public float n;
    public boolean o;
    public StaticLayout p;
    public eod q;
    public wn r;
    public TLRPC.PollAnswer s;
    public q9c t;
    public boolean u;
    public int v;
    public e4a w;
    public gy8 x;
    public je0 y;
    public ImageReceiver z;

    public uf2(wf2 wf2Var) {
        this.E = wf2Var;
    }

    public final void a() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        gy8 gy8Var = this.x;
        if (gy8Var != null) {
            gy8Var.b.a();
            gy8Var.c.H();
            gy8Var.I.d();
        }
    }

    public final void b() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        gy8 gy8Var = this.x;
        if (gy8Var != null) {
            gy8Var.b.b();
            gy8Var.c.J();
            gy8Var.I.e();
        }
    }
}
