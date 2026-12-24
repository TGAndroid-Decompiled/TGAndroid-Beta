package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class cdd {
    public final oza a;
    public final mb9 b;
    public final yja c;
    public final sl4 d;
    public final ro8 e;
    public final ro8 f;
    public aq6 h;
    public hdd i;
    public bg9 j;
    public aid k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public gdd s;
    public gdd t;
    public ah8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public cdd(boolean z, String str, String str2, String str3, oza ozaVar) {
        this.a = ozaVar;
        mb9 mb9Var = new mb9((byte) 6);
        mb9Var.c = 1;
        mb9Var.b = 1;
        this.b = mb9Var;
        this.c = new yja(str, str2, str3, z);
        ?? obj = new Object();
        obj.c = new ArrayList();
        obj.a = true;
        obj.b = this;
        this.d = obj;
        this.e = new t43(this, "PingSender", new nm5((byte) 16));
        this.f = new t43(this, "PongSender", new nm5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            sl4 sl4Var = this.d;
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        bm.g3(new kf7(ha5Var, (cdd) sl4Var.b, ha5Var.a, ha5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        ha5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        oza ozaVar;
        synchronized (this.b) {
            mb9 mb9Var = this.b;
            if (mb9Var.b == 1) {
                mb9Var.b = 2;
            } else {
                throw new ddd(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.f();
        try {
            oza ozaVar2 = this.a;
            try {
                ozaVar2.a();
                h(ozaVar2.g);
                ArrayList arrayList = this.l;
                ah8 ah8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        edd eddVar = (edd) obj;
                        if (eddVar instanceof ah8) {
                            ah8Var = (ah8) eddVar;
                            break;
                        }
                    }
                }
                this.u = ah8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (ddd e) {
                Socket socket = ozaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (ddd e2) {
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
            int F = vu8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                mb9 mb9Var = this.b;
                mb9Var.b = 4;
                if (mb9Var.c == 1) {
                    mb9Var.c = 3;
                }
                g(gdd.a(1000, null));
                this.d.f();
                j();
                return;
            }
            ev2 ev2Var = new ev2("FinishThread", this, 4, (byte) 1);
            sl4 sl4Var = ev2Var.a.d;
            if (sl4Var != null) {
                ArrayList arrayList = (ArrayList) sl4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ha5 ha5Var = (ha5) obj;
                    try {
                        try {
                            ha5Var.getClass();
                        } catch (Throwable unused) {
                            ha5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            ev2Var.start();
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
        sl4 sl4Var = this.d;
        gdd gddVar = this.s;
        gdd gddVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) sl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ha5 ha5Var = (ha5) obj;
            try {
                try {
                    ha5Var.a((cdd) sl4Var.b, gddVar, gddVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                ha5Var.getClass();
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
        ro8 ro8Var = this.e;
        synchronized (ro8Var) {
        }
        ro8Var.e();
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

    public final void g(gdd gddVar) {
        if (gddVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                aid aidVar = this.k;
                if (aidVar == null) {
                    return;
                }
                aidVar.e(gddVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cdd.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        bg9 bg9Var = new bg9(this);
        aid aidVar = new aid(this);
        synchronized (this.g) {
            this.j = bg9Var;
            this.k = aidVar;
        }
        sl4 sl4Var = bg9Var.a.d;
        int i = 0;
        if (sl4Var != null) {
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.getClass();
                    } catch (Throwable unused) {
                        ha5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        sl4 sl4Var2 = aidVar.a.d;
        if (sl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) sl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ha5 ha5Var2 = (ha5) obj2;
                try {
                    try {
                        ha5Var2.getClass();
                    } catch (Throwable unused3) {
                        ha5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        bg9Var.start();
        aidVar.start();
    }

    public final void j() {
        bg9 bg9Var;
        aid aidVar;
        synchronized (this.g) {
            bg9Var = this.j;
            aidVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (bg9Var != null) {
            bg9Var.h();
        }
        if (aidVar != null) {
            aidVar.f();
        }
    }
}
