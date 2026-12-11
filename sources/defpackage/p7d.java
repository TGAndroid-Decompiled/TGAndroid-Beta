package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class p7d {
    public final bwa a;
    public final k89 b;
    public final mga c;
    public final hl4 d;
    public final vl8 e;
    public final vl8 f;
    public lo6 h;
    public u7d i;
    public yc9 j;
    public kcd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public t7d s;
    public t7d t;
    public ee8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public p7d(boolean z, String str, String str2, String str3, bwa bwaVar) {
        this.a = bwaVar;
        k89 k89Var = new k89((byte) 6);
        k89Var.c = 1;
        k89Var.b = 1;
        this.b = k89Var;
        this.c = new mga(str, str2, str3, z);
        ?? obj = new Object();
        obj.c = new ArrayList();
        obj.a = true;
        obj.b = this;
        this.d = obj;
        this.e = new k43(this, "PingSender", new cl5((byte) 16));
        this.f = new k43(this, "PongSender", new cl5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            hl4 hl4Var = this.d;
            ArrayList arrayList = (ArrayList) hl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        am.f3(new gd7(e95Var, (p7d) hl4Var.b, e95Var.a, e95Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        e95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        bwa bwaVar;
        synchronized (this.b) {
            k89 k89Var = this.b;
            if (k89Var.b == 1) {
                k89Var.b = 2;
            } else {
                throw new q7d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.f();
        try {
            bwa bwaVar2 = this.a;
            try {
                bwaVar2.a();
                h(bwaVar2.g);
                ArrayList arrayList = this.l;
                ee8 ee8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        r7d r7dVar = (r7d) obj;
                        if (r7dVar instanceof ee8) {
                            ee8Var = (ee8) r7dVar;
                            break;
                        }
                    }
                }
                this.u = ee8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (q7d e) {
                Socket socket = bwaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (q7d e2) {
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
            int F = zr8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                k89 k89Var = this.b;
                k89Var.b = 4;
                if (k89Var.c == 1) {
                    k89Var.c = 3;
                }
                g(t7d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            uu2 uu2Var = new uu2("FinishThread", this, 4, (byte) 1);
            hl4 hl4Var = uu2Var.a.d;
            if (hl4Var != null) {
                ArrayList arrayList = (ArrayList) hl4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    e95 e95Var = (e95) obj;
                    try {
                        try {
                            e95Var.getClass();
                        } catch (Throwable unused) {
                            e95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            uu2Var.start();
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
        hl4 hl4Var = this.d;
        t7d t7dVar = this.s;
        t7d t7dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) hl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e95 e95Var = (e95) obj;
            try {
                try {
                    e95Var.a((p7d) hl4Var.b, t7dVar, t7dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                e95Var.getClass();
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
        vl8 vl8Var = this.e;
        synchronized (vl8Var) {
        }
        vl8Var.e();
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

    public final void g(t7d t7dVar) {
        if (t7dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                kcd kcdVar = this.k;
                if (kcdVar == null) {
                    return;
                }
                kcdVar.e(t7dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        yc9 yc9Var = new yc9(this);
        kcd kcdVar = new kcd(this);
        synchronized (this.g) {
            this.j = yc9Var;
            this.k = kcdVar;
        }
        hl4 hl4Var = yc9Var.a.d;
        int i = 0;
        if (hl4Var != null) {
            ArrayList arrayList = (ArrayList) hl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        e95Var.getClass();
                    } catch (Throwable unused) {
                        e95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        hl4 hl4Var2 = kcdVar.a.d;
        if (hl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) hl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                e95 e95Var2 = (e95) obj2;
                try {
                    try {
                        e95Var2.getClass();
                    } catch (Throwable unused3) {
                        e95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        yc9Var.start();
        kcdVar.start();
    }

    public final void j() {
        yc9 yc9Var;
        kcd kcdVar;
        synchronized (this.g) {
            yc9Var = this.j;
            kcdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (yc9Var != null) {
            yc9Var.h();
        }
        if (kcdVar != null) {
            kcdVar.f();
        }
    }
}
