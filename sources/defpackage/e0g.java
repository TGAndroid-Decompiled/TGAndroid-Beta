package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class e0g {
    public final uxa a;
    public final ua9 b;
    public final zia c;
    public final tm4 d;
    public final ho8 e;
    public final ho8 f;
    public iq6 h;
    public j0g i;
    public gf9 j;
    public a5g k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public i0g s;
    public i0g t;
    public yg8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public e0g(boolean z, String str, String str2, String str3, uxa uxaVar) {
        this.a = uxaVar;
        ua9 ua9Var = new ua9((byte) 6);
        ua9Var.c = 1;
        ua9Var.b = 1;
        this.b = ua9Var;
        this.c = new zia(str, str2, str3, z);
        this.d = new tm4(this);
        this.e = new a43(this, "PingSender", new yji((byte) 16));
        this.f = new a43(this, "PongSender", new yji((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            tm4 tm4Var = this.d;
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        nm.h3(new ef7(ob5Var, (e0g) tm4Var.c, ob5Var.a, ob5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        ob5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        uxa uxaVar;
        synchronized (this.b) {
            ua9 ua9Var = this.b;
            if (ua9Var.b == 1) {
                ua9Var.b = 2;
            } else {
                throw new f0g(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.f();
        try {
            uxa uxaVar2 = this.a;
            try {
                uxaVar2.a();
                h(uxaVar2.g);
                ArrayList arrayList = this.l;
                yg8 yg8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        g0g g0gVar = (g0g) obj;
                        if (g0gVar instanceof yg8) {
                            yg8Var = (yg8) g0gVar;
                            break;
                        }
                    }
                }
                this.u = yg8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (f0g e) {
                Socket socket = uxaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (f0g e2) {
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
            int F = nu8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                ua9 ua9Var = this.b;
                ua9Var.b = 4;
                if (ua9Var.c == 1) {
                    ua9Var.c = 3;
                }
                g(i0g.a(1000, null));
                this.d.f();
                j();
                return;
            }
            qu2 qu2Var = new qu2("FinishThread", this, 4, (byte) 1);
            tm4 tm4Var = qu2Var.a.d;
            if (tm4Var != null) {
                ArrayList arrayList = (ArrayList) tm4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ob5 ob5Var = (ob5) obj;
                    try {
                        try {
                            ob5Var.getClass();
                        } catch (Throwable unused) {
                            ob5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            qu2Var.start();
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
        tm4 tm4Var = this.d;
        i0g i0gVar = this.s;
        i0g i0gVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) tm4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ob5 ob5Var = (ob5) obj;
            try {
                try {
                    ob5Var.a((e0g) tm4Var.c, i0gVar, i0gVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                ob5Var.getClass();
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
        ho8 ho8Var = this.e;
        synchronized (ho8Var) {
        }
        ho8Var.e();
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

    public final void g(i0g i0gVar) {
        if (i0gVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                a5g a5gVar = this.k;
                if (a5gVar == null) {
                    return;
                }
                a5gVar.e(i0gVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0g.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        gf9 gf9Var = new gf9(this);
        a5g a5gVar = new a5g(this);
        synchronized (this.g) {
            this.j = gf9Var;
            this.k = a5gVar;
        }
        tm4 tm4Var = gf9Var.a.d;
        int i = 0;
        if (tm4Var != null) {
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.getClass();
                    } catch (Throwable unused) {
                        ob5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        tm4 tm4Var2 = a5gVar.a.d;
        if (tm4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) tm4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ob5 ob5Var2 = (ob5) obj2;
                try {
                    try {
                        ob5Var2.getClass();
                    } catch (Throwable unused3) {
                        ob5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        gf9Var.start();
        a5gVar.start();
    }

    public final void j() {
        gf9 gf9Var;
        a5g a5gVar;
        synchronized (this.g) {
            gf9Var = this.j;
            a5gVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (gf9Var != null) {
            gf9Var.h();
        }
        if (a5gVar != null) {
            a5gVar.f();
        }
    }
}
