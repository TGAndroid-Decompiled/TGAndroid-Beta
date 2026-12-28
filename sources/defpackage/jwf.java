package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
public final class jwf {
    public final zva a;
    public final b99 b;
    public final fha c;
    public final sm4 d;
    public final pm8 e;
    public final pm8 f;
    public np6 h;
    public owf i;
    public od9 j;
    public f1g k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public nwf s;
    public nwf t;
    public gf8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public jwf(boolean z, String str, String str2, String str3, zva zvaVar) {
        this.a = zvaVar;
        b99 b99Var = new b99((byte) 6);
        b99Var.c = 1;
        b99Var.b = 1;
        this.b = b99Var;
        this.c = new fha(str, str2, str3, z);
        this.d = new sm4(this);
        this.e = new z33(this, "PingSender", new egi((byte) 16));
        this.f = new z33(this, "PongSender", new egi((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            sm4 sm4Var = this.d;
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        nm.h3(new xd7(mb5Var, (jwf) sm4Var.c, mb5Var.a, mb5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        mb5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        zva zvaVar;
        synchronized (this.b) {
            b99 b99Var = this.b;
            if (b99Var.b == 1) {
                b99Var.b = 2;
            } else {
                throw new kwf(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.f();
        try {
            zva zvaVar2 = this.a;
            try {
                zvaVar2.a();
                h(zvaVar2.g);
                ArrayList arrayList = this.l;
                gf8 gf8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        lwf lwfVar = (lwf) obj;
                        if (lwfVar instanceof gf8) {
                            gf8Var = (gf8) lwfVar;
                            break;
                        }
                    }
                }
                this.u = gf8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (kwf e) {
                Socket socket = zvaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (kwf e2) {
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
            int F = vs8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                b99 b99Var = this.b;
                b99Var.b = 4;
                if (b99Var.c == 1) {
                    b99Var.c = 3;
                }
                g(nwf.a(1000, null));
                this.d.f();
                j();
                return;
            }
            pu2 pu2Var = new pu2("FinishThread", this, 4, (byte) 1);
            sm4 sm4Var = pu2Var.a.d;
            if (sm4Var != null) {
                ArrayList arrayList = (ArrayList) sm4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    mb5 mb5Var = (mb5) obj;
                    try {
                        try {
                            mb5Var.getClass();
                        } catch (Throwable unused) {
                            mb5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            pu2Var.start();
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
        sm4 sm4Var = this.d;
        nwf nwfVar = this.s;
        nwf nwfVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) sm4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mb5 mb5Var = (mb5) obj;
            try {
                try {
                    mb5Var.a((jwf) sm4Var.c, nwfVar, nwfVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                mb5Var.getClass();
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
        pm8 pm8Var = this.e;
        synchronized (pm8Var) {
        }
        pm8Var.e();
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

    public final void g(nwf nwfVar) {
        if (nwfVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                f1g f1gVar = this.k;
                if (f1gVar == null) {
                    return;
                }
                f1gVar.e(nwfVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jwf.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        od9 od9Var = new od9(this);
        f1g f1gVar = new f1g(this);
        synchronized (this.g) {
            this.j = od9Var;
            this.k = f1gVar;
        }
        sm4 sm4Var = od9Var.a.d;
        int i = 0;
        if (sm4Var != null) {
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.getClass();
                    } catch (Throwable unused) {
                        mb5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        sm4 sm4Var2 = f1gVar.a.d;
        if (sm4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) sm4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                mb5 mb5Var2 = (mb5) obj2;
                try {
                    try {
                        mb5Var2.getClass();
                    } catch (Throwable unused3) {
                        mb5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        od9Var.start();
        f1gVar.start();
    }

    public final void j() {
        od9 od9Var;
        f1g f1gVar;
        synchronized (this.g) {
            od9Var = this.j;
            f1gVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (od9Var != null) {
            od9Var.h();
        }
        if (f1gVar != null) {
            f1gVar.f();
        }
    }
}
