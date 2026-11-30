package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
public final class f3d {
    public final sra a;
    public final a49 b;
    public final nca c;
    public final zi4 d;
    public final oh8 e;
    public final oh8 f;
    public yk6 h;
    public k3d i;
    public q89 j;
    public c8d k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public j3d s;
    public j3d t;
    public y98 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public f3d(boolean z, String str, String str2, String str3, sra sraVar) {
        String str4;
        this.a = sraVar;
        a49 a49Var = new a49((byte) 6);
        a49Var.c = 1;
        a49Var.b = 1;
        this.b = a49Var;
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
        this.e = new o23(this, "PingSender", new sh5((byte) 16));
        this.f = new o23(this, "PongSender", new sh5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            zi4 zi4Var = this.d;
            ArrayList arrayList = (ArrayList) zi4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        hl.d3(new aa7(t55Var, (f3d) zi4Var.b, t55Var.a, t55Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        t55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        sra sraVar;
        synchronized (this.b) {
            a49 a49Var = this.b;
            if (a49Var.b == 1) {
                a49Var.b = 2;
            } else {
                throw new g3d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.e();
        try {
            sra sraVar2 = this.a;
            try {
                sraVar2.a();
                h(sraVar2.g);
                ArrayList arrayList = this.l;
                y98 y98Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        h3d h3dVar = (h3d) obj;
                        if (h3dVar instanceof y98) {
                            y98Var = (y98) h3dVar;
                            break;
                        }
                    }
                }
                this.u = y98Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (g3d e) {
                Socket socket = sraVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (g3d e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.e();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = tn8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                a49 a49Var = this.b;
                a49Var.b = 4;
                if (a49Var.c == 1) {
                    a49Var.c = 3;
                }
                g(j3d.a(1000, null));
                this.d.e();
                j();
                return;
            }
            at2 at2Var = new at2("FinishThread", this, 4, (byte) 1);
            zi4 zi4Var = at2Var.a.d;
            if (zi4Var != null) {
                ArrayList arrayList = (ArrayList) zi4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    t55 t55Var = (t55) obj;
                    try {
                        try {
                            t55Var.getClass();
                        } catch (Throwable unused) {
                            t55Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            at2Var.start();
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
        this.d.e();
        zi4 zi4Var = this.d;
        j3d j3dVar = this.s;
        j3d j3dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) zi4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t55 t55Var = (t55) obj;
            try {
                try {
                    t55Var.a((f3d) zi4Var.b, j3dVar, j3dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                t55Var.getClass();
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
        oh8 oh8Var = this.e;
        synchronized (oh8Var) {
        }
        oh8Var.e();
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

    public final void g(j3d j3dVar) {
        if (j3dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                c8d c8dVar = this.k;
                if (c8dVar == null) {
                    return;
                }
                c8dVar.e(j3dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f3d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        q89 q89Var = new q89(this);
        c8d c8dVar = new c8d(this);
        synchronized (this.g) {
            this.j = q89Var;
            this.k = c8dVar;
        }
        zi4 zi4Var = q89Var.a.d;
        int i = 0;
        if (zi4Var != null) {
            ArrayList arrayList = (ArrayList) zi4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        t55Var.getClass();
                    } catch (Throwable unused) {
                        t55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        zi4 zi4Var2 = c8dVar.a.d;
        if (zi4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) zi4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                t55 t55Var2 = (t55) obj2;
                try {
                    try {
                        t55Var2.getClass();
                    } catch (Throwable unused3) {
                        t55Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        q89Var.start();
        c8dVar.start();
    }

    public final void j() {
        q89 q89Var;
        c8d c8dVar;
        synchronized (this.g) {
            q89Var = this.j;
            c8dVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (q89Var != null) {
            q89Var.h();
        }
        if (c8dVar != null) {
            c8dVar.f();
        }
    }
}
