package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
public final class k4d {
    public final xsa a;
    public final e59 b;
    public final sda c;
    public final wj4 d;
    public final ti8 e;
    public final ti8 f;
    public vl6 h;
    public p4d i;
    public u99 j;
    public g9d k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public o4d s;
    public o4d t;
    public db8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public k4d(boolean z, String str, String str2, String str3, xsa xsaVar) {
        String str4;
        this.a = xsaVar;
        e59 e59Var = new e59((byte) 6);
        e59Var.c = 1;
        e59Var.b = 1;
        this.b = e59Var;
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
                        gl.d3(new bb7(q65Var, (k4d) wj4Var.b, q65Var.a, q65Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        q65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        xsa xsaVar;
        synchronized (this.b) {
            e59 e59Var = this.b;
            if (e59Var.b == 1) {
                e59Var.b = 2;
            } else {
                throw new l4d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.g();
        try {
            xsa xsaVar2 = this.a;
            try {
                xsaVar2.a();
                h(xsaVar2.g);
                ArrayList arrayList = this.l;
                db8 db8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        m4d m4dVar = (m4d) obj;
                        if (m4dVar instanceof db8) {
                            db8Var = (db8) m4dVar;
                            break;
                        }
                    }
                }
                this.u = db8Var;
                this.b.b = 3;
                this.d.g();
                i();
            } catch (l4d e) {
                Socket socket = xsaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (l4d e2) {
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
            int F = zo8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                e59 e59Var = this.b;
                e59Var.b = 4;
                if (e59Var.c == 1) {
                    e59Var.c = 3;
                }
                g(o4d.a(1000, null));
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
        o4d o4dVar = this.s;
        o4d o4dVar2 = this.t;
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
                    q65Var.a((k4d) wj4Var.b, o4dVar, o4dVar2, z);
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
        ti8 ti8Var = this.e;
        synchronized (ti8Var) {
        }
        ti8Var.e();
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

    public final void g(o4d o4dVar) {
        if (o4dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                g9d g9dVar = this.k;
                if (g9dVar == null) {
                    return;
                }
                g9dVar.e(o4dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        u99 u99Var = new u99(this);
        g9d g9dVar = new g9d(this);
        synchronized (this.g) {
            this.j = u99Var;
            this.k = g9dVar;
        }
        wj4 wj4Var = u99Var.a.d;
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
        wj4 wj4Var2 = g9dVar.a.d;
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
        u99Var.start();
        g9dVar.start();
    }

    public final void j() {
        u99 u99Var;
        g9d g9dVar;
        synchronized (this.g) {
            u99Var = this.j;
            g9dVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (u99Var != null) {
            u99Var.h();
        }
        if (g9dVar != null) {
            g9dVar.f();
        }
    }
}
