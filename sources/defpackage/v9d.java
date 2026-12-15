package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class v9d {
    public final oxa a;
    public final p99 b;
    public final aia c;
    public final wl4 d;
    public final zm8 e;
    public final zm8 f;
    public kp6 h;
    public aad i;
    public ee9 j;
    public oed k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public z9d s;
    public z9d t;
    public kf8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public v9d(boolean z, String str, String str2, String str3, oxa oxaVar) {
        this.a = oxaVar;
        p99 p99Var = new p99((byte) 6);
        p99Var.c = 1;
        p99Var.b = 1;
        this.b = p99Var;
        this.c = new aia(str, str2, str3, z);
        ?? obj = new Object();
        obj.c = new ArrayList();
        obj.a = true;
        obj.b = this;
        this.d = obj;
        this.e = new x43(this, "PingSender", new am5((byte) 16));
        this.f = new x43(this, "PongSender", new am5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            wl4 wl4Var = this.d;
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y95 y95Var = (y95) obj;
                try {
                    try {
                        bm.f3(new he7(y95Var, (v9d) wl4Var.b, y95Var.a, y95Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        y95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        oxa oxaVar;
        synchronized (this.b) {
            p99 p99Var = this.b;
            if (p99Var.b == 1) {
                p99Var.b = 2;
            } else {
                throw new w9d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.f();
        try {
            oxa oxaVar2 = this.a;
            try {
                oxaVar2.a();
                h(oxaVar2.g);
                ArrayList arrayList = this.l;
                kf8 kf8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        x9d x9dVar = (x9d) obj;
                        if (x9dVar instanceof kf8) {
                            kf8Var = (kf8) x9dVar;
                            break;
                        }
                    }
                }
                this.u = kf8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (w9d e) {
                Socket socket = oxaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (w9d e2) {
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
            int F = dt8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                p99 p99Var = this.b;
                p99Var.b = 4;
                if (p99Var.c == 1) {
                    p99Var.c = 3;
                }
                g(z9d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            gv2 gv2Var = new gv2("FinishThread", this, 4, (byte) 1);
            wl4 wl4Var = gv2Var.a.d;
            if (wl4Var != null) {
                ArrayList arrayList = (ArrayList) wl4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    y95 y95Var = (y95) obj;
                    try {
                        try {
                            y95Var.getClass();
                        } catch (Throwable unused) {
                            y95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            gv2Var.start();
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
        wl4 wl4Var = this.d;
        z9d z9dVar = this.s;
        z9d z9dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) wl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y95 y95Var = (y95) obj;
            try {
                try {
                    y95Var.a((v9d) wl4Var.b, z9dVar, z9dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                y95Var.getClass();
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
        zm8 zm8Var = this.e;
        synchronized (zm8Var) {
        }
        zm8Var.e();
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

    public final void g(z9d z9dVar) {
        if (z9dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                oed oedVar = this.k;
                if (oedVar == null) {
                    return;
                }
                oedVar.e(z9dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v9d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        ee9 ee9Var = new ee9(this);
        oed oedVar = new oed(this);
        synchronized (this.g) {
            this.j = ee9Var;
            this.k = oedVar;
        }
        wl4 wl4Var = ee9Var.a.d;
        int i = 0;
        if (wl4Var != null) {
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                y95 y95Var = (y95) obj;
                try {
                    try {
                        y95Var.getClass();
                    } catch (Throwable unused) {
                        y95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        wl4 wl4Var2 = oedVar.a.d;
        if (wl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) wl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                y95 y95Var2 = (y95) obj2;
                try {
                    try {
                        y95Var2.getClass();
                    } catch (Throwable unused3) {
                        y95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        ee9Var.start();
        oedVar.start();
    }

    public final void j() {
        ee9 ee9Var;
        oed oedVar;
        synchronized (this.g) {
            ee9Var = this.j;
            oedVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (ee9Var != null) {
            ee9Var.h();
        }
        if (oedVar != null) {
            oedVar.f();
        }
    }
}
