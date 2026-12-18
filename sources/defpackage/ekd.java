package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class ekd {
    public final m5b a;
    public final mg9 b;
    public final zpa c;
    public final pp4 d;
    public final rt8 e;
    public final rt8 f;
    public su6 h;
    public jkd i;
    public bl9 j;
    public bpd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public ikd s;
    public ikd t;
    public cm8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public ekd(boolean z, String str, String str2, String str3, m5b m5bVar) {
        this.a = m5bVar;
        mg9 mg9Var = new mg9((byte) 6);
        mg9Var.c = 1;
        mg9Var.b = 1;
        this.b = mg9Var;
        this.c = new zpa(str, str2, str3, z);
        ?? obj = new Object();
        obj.c = new ArrayList();
        obj.a = true;
        obj.b = this;
        this.d = obj;
        this.e = new b63(this, "PingSender", new jsf((byte) 16));
        this.f = new b63(this, "PongSender", new jsf((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            pp4 pp4Var = this.d;
            ArrayList arrayList = (ArrayList) pp4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        cm.f3(new zj7(oe5Var, (ekd) pp4Var.b, oe5Var.a, oe5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        oe5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        m5b m5bVar;
        synchronized (this.b) {
            mg9 mg9Var = this.b;
            if (mg9Var.b == 1) {
                mg9Var.b = 2;
            } else {
                throw new fkd(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.e();
        try {
            m5b m5bVar2 = this.a;
            try {
                m5bVar2.a();
                h(m5bVar2.g);
                ArrayList arrayList = this.l;
                cm8 cm8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        gkd gkdVar = (gkd) obj;
                        if (gkdVar instanceof cm8) {
                            cm8Var = (cm8) gkdVar;
                            break;
                        }
                    }
                }
                this.u = cm8Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (fkd e) {
                Socket socket = m5bVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (fkd e2) {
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
            int F = wz8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                mg9 mg9Var = this.b;
                mg9Var.b = 4;
                if (mg9Var.c == 1) {
                    mg9Var.c = 3;
                }
                g(ikd.a(1000, null));
                this.d.e();
                j();
                return;
            }
            mw2 mw2Var = new mw2("FinishThread", this, 4, (byte) 1);
            pp4 pp4Var = mw2Var.a.d;
            if (pp4Var != null) {
                ArrayList arrayList = (ArrayList) pp4Var.r();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    oe5 oe5Var = (oe5) obj;
                    try {
                        try {
                            oe5Var.getClass();
                        } catch (Throwable unused) {
                            oe5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            mw2Var.start();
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
        pp4 pp4Var = this.d;
        ikd ikdVar = this.s;
        ikd ikdVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) pp4Var.r();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oe5 oe5Var = (oe5) obj;
            try {
                try {
                    oe5Var.a((ekd) pp4Var.b, ikdVar, ikdVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                oe5Var.getClass();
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
        rt8 rt8Var = this.e;
        synchronized (rt8Var) {
        }
        rt8Var.e();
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

    public final void g(ikd ikdVar) {
        if (ikdVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                bpd bpdVar = this.k;
                if (bpdVar == null) {
                    return;
                }
                bpdVar.e(ikdVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ekd.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        bl9 bl9Var = new bl9(this);
        bpd bpdVar = new bpd(this);
        synchronized (this.g) {
            this.j = bl9Var;
            this.k = bpdVar;
        }
        pp4 pp4Var = bl9Var.a.d;
        int i = 0;
        if (pp4Var != null) {
            ArrayList arrayList = (ArrayList) pp4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        oe5Var.getClass();
                    } catch (Throwable unused) {
                        oe5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        pp4 pp4Var2 = bpdVar.a.d;
        if (pp4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) pp4Var2.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                oe5 oe5Var2 = (oe5) obj2;
                try {
                    try {
                        oe5Var2.getClass();
                    } catch (Throwable unused3) {
                        oe5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        bl9Var.start();
        bpdVar.start();
    }

    public final void j() {
        bl9 bl9Var;
        bpd bpdVar;
        synchronized (this.g) {
            bl9Var = this.j;
            bpdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (bl9Var != null) {
            bl9Var.h();
        }
        if (bpdVar != null) {
            bpdVar.f();
        }
    }
}
