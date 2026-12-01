package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
public final class f4d {
    public final tsa a;
    public final z49 b;
    public final oda c;
    public final wj4 d;
    public final pi8 e;
    public final pi8 f;
    public vl6 h;
    public k4d i;
    public q99 j;
    public c9d k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public j4d s;
    public j4d t;
    public za8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public f4d(boolean z, String str, String str2, String str3, tsa tsaVar) {
        String str4;
        this.a = tsaVar;
        z49 z49Var = new z49((byte) 6);
        z49Var.c = 1;
        z49Var.b = 1;
        this.b = z49Var;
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
        this.e = new i33(this, "PingSender", new pi5((byte) 16));
        this.f = new i33(this, "PongSender", new pi5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            wj4 wj4Var = this.d;
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        gl.d3(new bb7(q65Var, (f4d) wj4Var.b, q65Var.a, q65Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        q65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        tsa tsaVar;
        synchronized (this.b) {
            z49 z49Var = this.b;
            if (z49Var.b == 1) {
                z49Var.b = 2;
            } else {
                throw new g4d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.g();
        try {
            tsa tsaVar2 = this.a;
            try {
                tsaVar2.a();
                h(tsaVar2.g);
                ArrayList arrayList = this.l;
                za8 za8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        h4d h4dVar = (h4d) obj;
                        if (h4dVar instanceof za8) {
                            za8Var = (za8) h4dVar;
                            break;
                        }
                    }
                }
                this.u = za8Var;
                this.b.b = 3;
                this.d.g();
                i();
            } catch (g4d e) {
                Socket socket = tsaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (g4d e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.g();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = vo8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                z49 z49Var = this.b;
                z49Var.b = 4;
                if (z49Var.c == 1) {
                    z49Var.c = 3;
                }
                g(j4d.a(1000, null));
                this.d.g();
                j();
                return;
            }
            tt2 tt2Var = new tt2("FinishThread", this, 4, (byte) 1);
            wj4 wj4Var = tt2Var.a.d;
            if (wj4Var != null) {
                ArrayList arrayList = (ArrayList) wj4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    q65 q65Var = (q65) obj;
                    try {
                        try {
                            q65Var.getClass();
                        } catch (Throwable unused) {
                            q65Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            tt2Var.start();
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
        this.d.g();
        wj4 wj4Var = this.d;
        j4d j4dVar = this.s;
        j4d j4dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) wj4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            q65 q65Var = (q65) obj;
            try {
                try {
                    q65Var.a((f4d) wj4Var.b, j4dVar, j4dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                q65Var.getClass();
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
        pi8 pi8Var = this.e;
        synchronized (pi8Var) {
        }
        pi8Var.e();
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

    public final void g(j4d j4dVar) {
        if (j4dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                c9d c9dVar = this.k;
                if (c9dVar == null) {
                    return;
                }
                c9dVar.e(j4dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f4d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        q99 q99Var = new q99(this);
        c9d c9dVar = new c9d(this);
        synchronized (this.g) {
            this.j = q99Var;
            this.k = c9dVar;
        }
        wj4 wj4Var = q99Var.a.d;
        int i = 0;
        if (wj4Var != null) {
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.getClass();
                    } catch (Throwable unused) {
                        q65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        wj4 wj4Var2 = c9dVar.a.d;
        if (wj4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) wj4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                q65 q65Var2 = (q65) obj2;
                try {
                    try {
                        q65Var2.getClass();
                    } catch (Throwable unused3) {
                        q65Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        q99Var.start();
        c9dVar.start();
    }

    public final void j() {
        q99 q99Var;
        c9d c9dVar;
        synchronized (this.g) {
            q99Var = this.j;
            c9dVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (q99Var != null) {
            q99Var.h();
        }
        if (c9dVar != null) {
            c9dVar.f();
        }
    }
}
