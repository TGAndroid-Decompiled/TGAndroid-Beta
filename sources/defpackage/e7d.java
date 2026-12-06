package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
public final class e7d {
    public final lva a;
    public final n79 b;
    public final zfa c;
    public final dl4 d;
    public final yk8 e;
    public final yk8 f;
    public gn6 h;
    public j7d i;
    public cc9 j;
    public zbd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public i7d s;
    public i7d t;
    public id8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public e7d(boolean z, String str, String str2, String str3, lva lvaVar) {
        String str4;
        this.a = lvaVar;
        n79 n79Var = new n79((byte) 6);
        n79Var.c = 1;
        n79Var.b = 1;
        this.b = n79Var;
        ?? obj = new Object();
        obj.a = str;
        obj.b = str2;
        obj.c = str3;
        if (z) {
            str4 = "wss";
        } else {
            str4 = "ws";
        }
        URI.create(str4 + "://" + str2 + str3);
        this.c = obj;
        ?? obj2 = new Object();
        obj2.c = new ArrayList();
        obj2.a = true;
        obj2.b = this;
        this.d = obj2;
        this.e = new g43(this, "PingSender", new zj5((byte) 16));
        this.f = new g43(this, "PongSender", new zj5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            dl4 dl4Var = this.d;
            ArrayList arrayList = (ArrayList) dl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        ul.e3(new nc7(a85Var, (e7d) dl4Var.b, a85Var.a, a85Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        a85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        lva lvaVar;
        synchronized (this.b) {
            n79 n79Var = this.b;
            if (n79Var.b == 1) {
                n79Var.b = 2;
            } else {
                throw new f7d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.f();
        try {
            lva lvaVar2 = this.a;
            try {
                lvaVar2.a();
                h(lvaVar2.g);
                ArrayList arrayList = this.l;
                id8 id8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        g7d g7dVar = (g7d) obj;
                        if (g7dVar instanceof id8) {
                            id8Var = (id8) g7dVar;
                            break;
                        }
                    }
                }
                this.u = id8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (f7d e) {
                Socket socket = lvaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (f7d e2) {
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
            int F = er8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                n79 n79Var = this.b;
                n79Var.b = 4;
                if (n79Var.c == 1) {
                    n79Var.c = 3;
                }
                g(i7d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            qu2 qu2Var = new qu2("FinishThread", this, 4, (byte) 1);
            dl4 dl4Var = qu2Var.a.d;
            if (dl4Var != null) {
                ArrayList arrayList = (ArrayList) dl4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    a85 a85Var = (a85) obj;
                    try {
                        try {
                            a85Var.getClass();
                        } catch (Throwable unused) {
                            a85Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            qu2Var.start();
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
        dl4 dl4Var = this.d;
        i7d i7dVar = this.s;
        i7d i7dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) dl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a85 a85Var = (a85) obj;
            try {
                try {
                    a85Var.a((e7d) dl4Var.b, i7dVar, i7dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                a85Var.getClass();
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
        yk8 yk8Var = this.e;
        synchronized (yk8Var) {
        }
        yk8Var.e();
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

    public final void g(i7d i7dVar) {
        if (i7dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                zbd zbdVar = this.k;
                if (zbdVar == null) {
                    return;
                }
                zbdVar.e(i7dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e7d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        cc9 cc9Var = new cc9(this);
        zbd zbdVar = new zbd(this);
        synchronized (this.g) {
            this.j = cc9Var;
            this.k = zbdVar;
        }
        dl4 dl4Var = cc9Var.a.d;
        int i = 0;
        if (dl4Var != null) {
            ArrayList arrayList = (ArrayList) dl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        a85Var.getClass();
                    } catch (Throwable unused) {
                        a85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        dl4 dl4Var2 = zbdVar.a.d;
        if (dl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) dl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                a85 a85Var2 = (a85) obj2;
                try {
                    try {
                        a85Var2.getClass();
                    } catch (Throwable unused3) {
                        a85Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        cc9Var.start();
        zbdVar.start();
    }

    public final void j() {
        cc9 cc9Var;
        zbd zbdVar;
        synchronized (this.g) {
            cc9Var = this.j;
            zbdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (cc9Var != null) {
            cc9Var.h();
        }
        if (zbdVar != null) {
            zbdVar.f();
        }
    }
}
