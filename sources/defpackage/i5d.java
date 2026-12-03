package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
public final class i5d {
    public final qta a;
    public final w59 b;
    public final hea c;
    public final qk4 d;
    public final jj8 e;
    public final jj8 f;
    public rm6 h;
    public n5d i;
    public ma9 j;
    public ead k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public m5d s;
    public m5d t;
    public tb8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public i5d(boolean z, String str, String str2, String str3, qta qtaVar) {
        String str4;
        this.a = qtaVar;
        w59 w59Var = new w59((byte) 6);
        w59Var.c = 1;
        w59Var.b = 1;
        this.b = w59Var;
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
        this.e = new c43(this, "PingSender", new lj5((byte) 16));
        this.f = new c43(this, "PongSender", new lj5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            qk4 qk4Var = this.d;
            ArrayList arrayList = (ArrayList) qk4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m75 m75Var = (m75) obj;
                try {
                    try {
                        pl.e3(new ub7(m75Var, (i5d) qk4Var.b, m75Var.a, m75Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        m75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        qta qtaVar;
        synchronized (this.b) {
            w59 w59Var = this.b;
            if (w59Var.b == 1) {
                w59Var.b = 2;
            } else {
                throw new j5d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.g();
        try {
            qta qtaVar2 = this.a;
            try {
                qtaVar2.a();
                h(qtaVar2.g);
                ArrayList arrayList = this.l;
                tb8 tb8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        k5d k5dVar = (k5d) obj;
                        if (k5dVar instanceof tb8) {
                            tb8Var = (tb8) k5dVar;
                            break;
                        }
                    }
                }
                this.u = tb8Var;
                this.b.b = 3;
                this.d.g();
                i();
            } catch (j5d e) {
                Socket socket = qtaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (j5d e2) {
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
            int F = op8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                w59 w59Var = this.b;
                w59Var.b = 4;
                if (w59Var.c == 1) {
                    w59Var.c = 3;
                }
                g(m5d.a(1000, null));
                this.d.g();
                j();
                return;
            }
            mu2 mu2Var = new mu2("FinishThread", this, 4, (byte) 1);
            qk4 qk4Var = mu2Var.a.d;
            if (qk4Var != null) {
                ArrayList arrayList = (ArrayList) qk4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    m75 m75Var = (m75) obj;
                    try {
                        try {
                            m75Var.getClass();
                        } catch (Throwable unused) {
                            m75Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            mu2Var.start();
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
        qk4 qk4Var = this.d;
        m5d m5dVar = this.s;
        m5d m5dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) qk4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m75 m75Var = (m75) obj;
            try {
                try {
                    m75Var.a((i5d) qk4Var.b, m5dVar, m5dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                m75Var.getClass();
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
        jj8 jj8Var = this.e;
        synchronized (jj8Var) {
        }
        jj8Var.e();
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

    public final void g(m5d m5dVar) {
        if (m5dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                ead eadVar = this.k;
                if (eadVar == null) {
                    return;
                }
                eadVar.e(m5dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        ma9 ma9Var = new ma9(this);
        ead eadVar = new ead(this);
        synchronized (this.g) {
            this.j = ma9Var;
            this.k = eadVar;
        }
        qk4 qk4Var = ma9Var.a.d;
        int i = 0;
        if (qk4Var != null) {
            ArrayList arrayList = (ArrayList) qk4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                m75 m75Var = (m75) obj;
                try {
                    try {
                        m75Var.getClass();
                    } catch (Throwable unused) {
                        m75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        qk4 qk4Var2 = eadVar.a.d;
        if (qk4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) qk4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                m75 m75Var2 = (m75) obj2;
                try {
                    try {
                        m75Var2.getClass();
                    } catch (Throwable unused3) {
                        m75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        ma9Var.start();
        eadVar.start();
    }

    public final void j() {
        ma9 ma9Var;
        ead eadVar;
        synchronized (this.g) {
            ma9Var = this.j;
            eadVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (ma9Var != null) {
            ma9Var.h();
        }
        if (eadVar != null) {
            eadVar.f();
        }
    }
}
