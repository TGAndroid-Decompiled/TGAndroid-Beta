package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class t9d {
    public final nxa a;
    public final o99 b;
    public final zha c;
    public final vl4 d;
    public final ym8 e;
    public final ym8 f;
    public jp6 h;
    public y9d i;
    public de9 j;
    public med k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public x9d s;
    public x9d t;
    public jf8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public t9d(boolean z, String str, String str2, String str3, nxa nxaVar) {
        this.a = nxaVar;
        o99 o99Var = new o99((byte) 6);
        o99Var.c = 1;
        o99Var.b = 1;
        this.b = o99Var;
        this.c = new zha(str, str2, str3, z);
        ?? obj = new Object();
        obj.c = new ArrayList();
        obj.a = true;
        obj.b = this;
        this.d = obj;
        this.e = new x43(this, "PingSender", new zl5((byte) 16));
        this.f = new x43(this, "PongSender", new zl5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            vl4 vl4Var = this.d;
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        bm.f3(new ge7(x95Var, (t9d) vl4Var.b, x95Var.a, x95Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        x95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        nxa nxaVar;
        synchronized (this.b) {
            o99 o99Var = this.b;
            if (o99Var.b == 1) {
                o99Var.b = 2;
            } else {
                throw new u9d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.f();
        try {
            nxa nxaVar2 = this.a;
            try {
                nxaVar2.a();
                h(nxaVar2.g);
                ArrayList arrayList = this.l;
                jf8 jf8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        v9d v9dVar = (v9d) obj;
                        if (v9dVar instanceof jf8) {
                            jf8Var = (jf8) v9dVar;
                            break;
                        }
                    }
                }
                this.u = jf8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (u9d e) {
                Socket socket = nxaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (u9d e2) {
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
            int F = ct8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                o99 o99Var = this.b;
                o99Var.b = 4;
                if (o99Var.c == 1) {
                    o99Var.c = 3;
                }
                g(x9d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            gv2 gv2Var = new gv2("FinishThread", this, 4, (byte) 1);
            vl4 vl4Var = gv2Var.a.d;
            if (vl4Var != null) {
                ArrayList arrayList = (ArrayList) vl4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    x95 x95Var = (x95) obj;
                    try {
                        try {
                            x95Var.getClass();
                        } catch (Throwable unused) {
                            x95Var.getClass();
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
        vl4 vl4Var = this.d;
        x9d x9dVar = this.s;
        x9d x9dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) vl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x95 x95Var = (x95) obj;
            try {
                try {
                    x95Var.a((t9d) vl4Var.b, x9dVar, x9dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                x95Var.getClass();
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
        ym8 ym8Var = this.e;
        synchronized (ym8Var) {
        }
        ym8Var.e();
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

    public final void g(x9d x9dVar) {
        if (x9dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                med medVar = this.k;
                if (medVar == null) {
                    return;
                }
                medVar.e(x9dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t9d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        de9 de9Var = new de9(this);
        med medVar = new med(this);
        synchronized (this.g) {
            this.j = de9Var;
            this.k = medVar;
        }
        vl4 vl4Var = de9Var.a.d;
        int i = 0;
        if (vl4Var != null) {
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.getClass();
                    } catch (Throwable unused) {
                        x95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        vl4 vl4Var2 = medVar.a.d;
        if (vl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) vl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                x95 x95Var2 = (x95) obj2;
                try {
                    try {
                        x95Var2.getClass();
                    } catch (Throwable unused3) {
                        x95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        de9Var.start();
        medVar.start();
    }

    public final void j() {
        de9 de9Var;
        med medVar;
        synchronized (this.g) {
            de9Var = this.j;
            medVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (de9Var != null) {
            de9Var.h();
        }
        if (medVar != null) {
            medVar.f();
        }
    }
}
