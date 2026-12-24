package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class tmd {
    public final i7b a;
    public final gi9 b;
    public final qra c;
    public final vq4 d;
    public final dv8 e;
    public final dv8 f;
    public cw6 h;
    public ymd i;
    public vm9 j;
    public qrd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public xmd s;
    public xmd t;
    public on8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public tmd(boolean z, String str, String str2, String str3, i7b i7bVar) {
        this.a = i7bVar;
        gi9 gi9Var = new gi9((byte) 6);
        gi9Var.c = 1;
        gi9Var.b = 1;
        this.b = gi9Var;
        this.c = new qra(str, str2, str3, z);
        ?? obj = new Object();
        obj.c = new ArrayList();
        obj.a = true;
        obj.b = this;
        this.d = obj;
        this.e = new f73(this, "PingSender", new wuf((byte) 16));
        this.f = new f73(this, "PongSender", new wuf((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            vq4 vq4Var = this.d;
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        cn.g3(new ll7(yf5Var, (tmd) vq4Var.b, yf5Var.a, yf5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        yf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        i7b i7bVar;
        synchronized (this.b) {
            gi9 gi9Var = this.b;
            if (gi9Var.b == 1) {
                gi9Var.b = 2;
            } else {
                throw new umd(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.e();
        try {
            i7b i7bVar2 = this.a;
            try {
                i7bVar2.a();
                h(i7bVar2.g);
                ArrayList arrayList = this.l;
                on8 on8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        vmd vmdVar = (vmd) obj;
                        if (vmdVar instanceof on8) {
                            on8Var = (on8) vmdVar;
                            break;
                        }
                    }
                }
                this.u = on8Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (umd e) {
                Socket socket = i7bVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (umd e2) {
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
            int F = j19.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                gi9 gi9Var = this.b;
                gi9Var.b = 4;
                if (gi9Var.c == 1) {
                    gi9Var.c = 3;
                }
                g(xmd.a(1000, null));
                this.d.e();
                j();
                return;
            }
            px2 px2Var = new px2("FinishThread", this, 4, (byte) 1);
            vq4 vq4Var = px2Var.a.d;
            if (vq4Var != null) {
                ArrayList arrayList = (ArrayList) vq4Var.r();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    yf5 yf5Var = (yf5) obj;
                    try {
                        try {
                            yf5Var.getClass();
                        } catch (Throwable unused) {
                            yf5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            px2Var.start();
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
        vq4 vq4Var = this.d;
        xmd xmdVar = this.s;
        xmd xmdVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) vq4Var.r();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yf5 yf5Var = (yf5) obj;
            try {
                try {
                    yf5Var.a((tmd) vq4Var.b, xmdVar, xmdVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                yf5Var.getClass();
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
        dv8 dv8Var = this.e;
        synchronized (dv8Var) {
        }
        dv8Var.e();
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

    public final void g(xmd xmdVar) {
        if (xmdVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                qrd qrdVar = this.k;
                if (qrdVar == null) {
                    return;
                }
                qrdVar.e(xmdVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tmd.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        vm9 vm9Var = new vm9(this);
        qrd qrdVar = new qrd(this);
        synchronized (this.g) {
            this.j = vm9Var;
            this.k = qrdVar;
        }
        vq4 vq4Var = vm9Var.a.d;
        int i = 0;
        if (vq4Var != null) {
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.getClass();
                    } catch (Throwable unused) {
                        yf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        vq4 vq4Var2 = qrdVar.a.d;
        if (vq4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) vq4Var2.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                yf5 yf5Var2 = (yf5) obj2;
                try {
                    try {
                        yf5Var2.getClass();
                    } catch (Throwable unused3) {
                        yf5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        vm9Var.start();
        qrdVar.start();
    }

    public final void j() {
        vm9 vm9Var;
        qrd qrdVar;
        synchronized (this.g) {
            vm9Var = this.j;
            qrdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (vm9Var != null) {
            vm9Var.h();
        }
        if (qrdVar != null) {
            qrdVar.f();
        }
    }
}
