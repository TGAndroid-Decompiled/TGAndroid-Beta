package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
public final class o1d {
    public final kqa a;
    public final u29 b;
    public final hba c;
    public final si4 d;
    public final gg8 e;
    public final gg8 f;
    public uj6 h;
    public t1d i;
    public k79 j;
    public j6d k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public s1d s;
    public s1d t;
    public r88 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public o1d(boolean z, String str, String str2, String str3, kqa kqaVar) {
        String str4;
        this.a = kqaVar;
        u29 u29Var = new u29((byte) 6);
        u29Var.c = 1;
        u29Var.b = 1;
        this.b = u29Var;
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
        this.e = new n23(this, "PingSender", new og5((byte) 16));
        this.f = new n23(this, "PongSender", new og5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            si4 si4Var = this.d;
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        gl.d3(new y87(p45Var, (o1d) si4Var.b, p45Var.a, p45Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        p45Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        kqa kqaVar;
        synchronized (this.b) {
            u29 u29Var = this.b;
            if (u29Var.b == 1) {
                u29Var.b = 2;
            } else {
                throw new p1d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.e();
        try {
            kqa kqaVar2 = this.a;
            try {
                kqaVar2.a();
                h(kqaVar2.g);
                ArrayList arrayList = this.l;
                r88 r88Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        q1d q1dVar = (q1d) obj;
                        if (q1dVar instanceof r88) {
                            r88Var = (r88) q1dVar;
                            break;
                        }
                    }
                }
                this.u = r88Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (p1d e) {
                Socket socket = kqaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (p1d e2) {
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
            int F = km8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                u29 u29Var = this.b;
                u29Var.b = 4;
                if (u29Var.c == 1) {
                    u29Var.c = 3;
                }
                g(s1d.a(1000, null));
                this.d.e();
                j();
                return;
            }
            zs2 zs2Var = new zs2("FinishThread", this, 4, (byte) 1);
            si4 si4Var = zs2Var.a.d;
            if (si4Var != null) {
                ArrayList arrayList = (ArrayList) si4Var.s();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    p45 p45Var = (p45) obj;
                    try {
                        try {
                            p45Var.getClass();
                        } catch (Throwable unused) {
                            p45Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            zs2Var.start();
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
        si4 si4Var = this.d;
        s1d s1dVar = this.s;
        s1d s1dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) si4Var.s();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p45 p45Var = (p45) obj;
            try {
                try {
                    p45Var.a((o1d) si4Var.b, s1dVar, s1dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                p45Var.getClass();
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
        gg8 gg8Var = this.e;
        synchronized (gg8Var) {
        }
        gg8Var.e();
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

    public final void g(s1d s1dVar) {
        if (s1dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                j6d j6dVar = this.k;
                if (j6dVar == null) {
                    return;
                }
                j6dVar.e(s1dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        k79 k79Var = new k79(this);
        j6d j6dVar = new j6d(this);
        synchronized (this.g) {
            this.j = k79Var;
            this.k = j6dVar;
        }
        si4 si4Var = k79Var.a.d;
        int i = 0;
        if (si4Var != null) {
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.getClass();
                    } catch (Throwable unused) {
                        p45Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        si4 si4Var2 = j6dVar.a.d;
        if (si4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) si4Var2.s();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                p45 p45Var2 = (p45) obj2;
                try {
                    try {
                        p45Var2.getClass();
                    } catch (Throwable unused3) {
                        p45Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        k79Var.start();
        j6dVar.start();
    }

    public final void j() {
        k79 k79Var;
        j6d j6dVar;
        synchronized (this.g) {
            k79Var = this.j;
            j6dVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (k79Var != null) {
            k79Var.h();
        }
        if (j6dVar != null) {
            j6dVar.f();
        }
    }
}
