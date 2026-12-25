package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class lld {
    public final j6b a;
    public final gh9 b;
    public final qqa c;
    public final tq4 d;
    public final du8 e;
    public final du8 f;
    public zv6 h;
    public qld i;
    public vl9 j;
    public hqd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public pld s;
    public pld t;
    public om8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public lld(boolean z, String str, String str2, String str3, j6b j6bVar) {
        this.a = j6bVar;
        gh9 gh9Var = new gh9((byte) 6);
        gh9Var.c = 1;
        gh9Var.b = 1;
        this.b = gh9Var;
        this.c = new qqa(str, str2, str3, z);
        ?? obj = new Object();
        obj.c = new ArrayList();
        obj.a = true;
        obj.b = this;
        this.d = obj;
        this.e = new d73(this, "PingSender", new ntf((byte) 16));
        this.f = new d73(this, "PongSender", new ntf((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            tq4 tq4Var = this.d;
            ArrayList arrayList = (ArrayList) tq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        cn.g3(new vk7(uf5Var, (lld) tq4Var.b, uf5Var.a, uf5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        uf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        j6b j6bVar;
        synchronized (this.b) {
            gh9 gh9Var = this.b;
            if (gh9Var.b == 1) {
                gh9Var.b = 2;
            } else {
                throw new mld(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.e();
        try {
            j6b j6bVar2 = this.a;
            try {
                j6bVar2.a();
                h(j6bVar2.g);
                ArrayList arrayList = this.l;
                om8 om8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        nld nldVar = (nld) obj;
                        if (nldVar instanceof om8) {
                            om8Var = (om8) nldVar;
                            break;
                        }
                    }
                }
                this.u = om8Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (mld e) {
                Socket socket = j6bVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (mld e2) {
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
            int F = k09.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                gh9 gh9Var = this.b;
                gh9Var.b = 4;
                if (gh9Var.c == 1) {
                    gh9Var.c = 3;
                }
                g(pld.a(1000, null));
                this.d.e();
                j();
                return;
            }
            nx2 nx2Var = new nx2("FinishThread", this, 4, (byte) 1);
            tq4 tq4Var = nx2Var.a.d;
            if (tq4Var != null) {
                ArrayList arrayList = (ArrayList) tq4Var.r();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    uf5 uf5Var = (uf5) obj;
                    try {
                        try {
                            uf5Var.getClass();
                        } catch (Throwable unused) {
                            uf5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            nx2Var.start();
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
        tq4 tq4Var = this.d;
        pld pldVar = this.s;
        pld pldVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) tq4Var.r();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uf5 uf5Var = (uf5) obj;
            try {
                try {
                    uf5Var.a((lld) tq4Var.b, pldVar, pldVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                uf5Var.getClass();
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
        du8 du8Var = this.e;
        synchronized (du8Var) {
        }
        du8Var.e();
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

    public final void g(pld pldVar) {
        if (pldVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                hqd hqdVar = this.k;
                if (hqdVar == null) {
                    return;
                }
                hqdVar.e(pldVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lld.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        vl9 vl9Var = new vl9(this);
        hqd hqdVar = new hqd(this);
        synchronized (this.g) {
            this.j = vl9Var;
            this.k = hqdVar;
        }
        tq4 tq4Var = vl9Var.a.d;
        int i = 0;
        if (tq4Var != null) {
            ArrayList arrayList = (ArrayList) tq4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        uf5Var.getClass();
                    } catch (Throwable unused) {
                        uf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        tq4 tq4Var2 = hqdVar.a.d;
        if (tq4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) tq4Var2.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                uf5 uf5Var2 = (uf5) obj2;
                try {
                    try {
                        uf5Var2.getClass();
                    } catch (Throwable unused3) {
                        uf5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        vl9Var.start();
        hqdVar.start();
    }

    public final void j() {
        vl9 vl9Var;
        hqd hqdVar;
        synchronized (this.g) {
            vl9Var = this.j;
            hqdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (vl9Var != null) {
            vl9Var.h();
        }
        if (hqdVar != null) {
            hqdVar.f();
        }
    }
}
