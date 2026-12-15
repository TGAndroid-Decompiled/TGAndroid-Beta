package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class k9d {
    public final kxa a;
    public final l99 b;
    public final wha c;
    public final tl4 d;
    public final vm8 e;
    public final vm8 f;
    public hp6 h;
    public p9d i;
    public ae9 j;
    public ded k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public o9d s;
    public o9d t;
    public gf8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public k9d(boolean z, String str, String str2, String str3, kxa kxaVar) {
        this.a = kxaVar;
        l99 l99Var = new l99((byte) 6);
        l99Var.c = 1;
        l99Var.b = 1;
        this.b = l99Var;
        this.c = new wha(str, str2, str3, z);
        ?? obj = new Object();
        obj.c = new ArrayList();
        obj.a = true;
        obj.b = this;
        this.d = obj;
        this.e = new x43(this, "PingSender", new xl5((byte) 16));
        this.f = new x43(this, "PongSender", new xl5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            tl4 tl4Var = this.d;
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        bm.f3(new de7(v95Var, (k9d) tl4Var.b, v95Var.a, v95Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        v95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        kxa kxaVar;
        synchronized (this.b) {
            l99 l99Var = this.b;
            if (l99Var.b == 1) {
                l99Var.b = 2;
            } else {
                throw new l9d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.f();
        try {
            kxa kxaVar2 = this.a;
            try {
                kxaVar2.a();
                h(kxaVar2.g);
                ArrayList arrayList = this.l;
                gf8 gf8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        m9d m9dVar = (m9d) obj;
                        if (m9dVar instanceof gf8) {
                            gf8Var = (gf8) m9dVar;
                            break;
                        }
                    }
                }
                this.u = gf8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (l9d e) {
                Socket socket = kxaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (l9d e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.f();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = zs8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                l99 l99Var = this.b;
                l99Var.b = 4;
                if (l99Var.c == 1) {
                    l99Var.c = 3;
                }
                g(o9d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            gv2 gv2Var = new gv2("FinishThread", this, 4, (byte) 1);
            tl4 tl4Var = gv2Var.a.d;
            if (tl4Var != null) {
                ArrayList arrayList = (ArrayList) tl4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    v95 v95Var = (v95) obj;
                    try {
                        try {
                            v95Var.getClass();
                        } catch (Throwable unused) {
                            v95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            gv2Var.start();
        }
    }

    public final void d() {
        boolean z;
        this.e.g();
        this.f.g();
        Socket socket = this.a.g;
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
        synchronized (this.b) {
            this.b.b = 5;
        }
        this.d.f();
        tl4 tl4Var = this.d;
        o9d o9dVar = this.s;
        o9d o9dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) tl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v95 v95Var = (v95) obj;
            try {
                try {
                    v95Var.a((k9d) tl4Var.b, o9dVar, o9dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                v95Var.getClass();
            }
        }
    }

    public final void e() {
        boolean z;
        synchronized (this.g) {
            this.o = true;
            z = this.p;
        }
        a();
        if (z) {
            f();
        }
    }

    public final void f() {
        vm8 vm8Var = this.e;
        synchronized (vm8Var) {
        }
        vm8Var.e();
        this.f.f();
    }

    public final void finalize() {
        boolean z;
        synchronized (this.b) {
            z = true;
            if (this.b.b != 1) {
                z = false;
            }
        }
        if (z) {
            d();
        }
        super.finalize();
    }

    public final void g(o9d o9dVar) {
        if (o9dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                ded dedVar = this.k;
                if (dedVar == null) {
                    return;
                }
                dedVar.e(o9dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        ae9 ae9Var = new ae9(this);
        ded dedVar = new ded(this);
        synchronized (this.g) {
            this.j = ae9Var;
            this.k = dedVar;
        }
        tl4 tl4Var = ae9Var.a.d;
        int i = 0;
        if (tl4Var != null) {
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.getClass();
                    } catch (Throwable unused) {
                        v95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        tl4 tl4Var2 = dedVar.a.d;
        if (tl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) tl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                v95 v95Var2 = (v95) obj2;
                try {
                    try {
                        v95Var2.getClass();
                    } catch (Throwable unused3) {
                        v95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        ae9Var.start();
        dedVar.start();
    }

    public final void j() {
        ae9 ae9Var;
        ded dedVar;
        synchronized (this.g) {
            ae9Var = this.j;
            dedVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (ae9Var != null) {
            ae9Var.h();
        }
        if (dedVar != null) {
            dedVar.f();
        }
    }
}
