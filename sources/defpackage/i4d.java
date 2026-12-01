package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
public final class i4d {
    public final wsa a;
    public final c59 b;
    public final rda c;
    public final wj4 d;
    public final si8 e;
    public final si8 f;
    public wl6 h;
    public n4d i;
    public s99 j;
    public f9d k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public m4d s;
    public m4d t;
    public cb8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public i4d(boolean z, String str, String str2, String str3, wsa wsaVar) {
        String str4;
        this.a = wsaVar;
        c59 c59Var = new c59((byte) 6);
        c59Var.c = 1;
        c59Var.b = 1;
        this.b = c59Var;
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
        this.e = new i33(this, "PingSender", new qi5((byte) 16));
        this.f = new i33(this, "PongSender", new qi5((byte) 16));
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
                r65 r65Var = (r65) obj;
                try {
                    try {
                        gl.d3(new bb7(r65Var, (i4d) wj4Var.b, r65Var.a, r65Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        r65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        wsa wsaVar;
        synchronized (this.b) {
            c59 c59Var = this.b;
            if (c59Var.b == 1) {
                c59Var.b = 2;
            } else {
                throw new j4d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.g();
        try {
            wsa wsaVar2 = this.a;
            try {
                wsaVar2.a();
                h(wsaVar2.g);
                ArrayList arrayList = this.l;
                cb8 cb8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        k4d k4dVar = (k4d) obj;
                        if (k4dVar instanceof cb8) {
                            cb8Var = (cb8) k4dVar;
                            break;
                        }
                    }
                }
                this.u = cb8Var;
                this.b.b = 3;
                this.d.g();
                i();
            } catch (j4d e) {
                Socket socket = wsaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (j4d e2) {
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
            int F = yo8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                c59 c59Var = this.b;
                c59Var.b = 4;
                if (c59Var.c == 1) {
                    c59Var.c = 3;
                }
                g(m4d.a(1000, null));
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
                    r65 r65Var = (r65) obj;
                    try {
                        try {
                            r65Var.getClass();
                        } catch (Throwable unused) {
                            r65Var.getClass();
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
        m4d m4dVar = this.s;
        m4d m4dVar2 = this.t;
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
            r65 r65Var = (r65) obj;
            try {
                try {
                    r65Var.a((i4d) wj4Var.b, m4dVar, m4dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                r65Var.getClass();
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
        si8 si8Var = this.e;
        synchronized (si8Var) {
        }
        si8Var.e();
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

    public final void g(m4d m4dVar) {
        if (m4dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                f9d f9dVar = this.k;
                if (f9dVar == null) {
                    return;
                }
                f9dVar.e(m4dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i4d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        s99 s99Var = new s99(this);
        f9d f9dVar = new f9d(this);
        synchronized (this.g) {
            this.j = s99Var;
            this.k = f9dVar;
        }
        wj4 wj4Var = s99Var.a.d;
        int i = 0;
        if (wj4Var != null) {
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                r65 r65Var = (r65) obj;
                try {
                    try {
                        r65Var.getClass();
                    } catch (Throwable unused) {
                        r65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        wj4 wj4Var2 = f9dVar.a.d;
        if (wj4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) wj4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                r65 r65Var2 = (r65) obj2;
                try {
                    try {
                        r65Var2.getClass();
                    } catch (Throwable unused3) {
                        r65Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        s99Var.start();
        f9dVar.start();
    }

    public final void j() {
        s99 s99Var;
        f9d f9dVar;
        synchronized (this.g) {
            s99Var = this.j;
            f9dVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (s99Var != null) {
            s99Var.h();
        }
        if (f9dVar != null) {
            f9dVar.f();
        }
    }
}
