package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
public final class h5d {
    public final pta a;
    public final v59 b;
    public final gea c;
    public final pk4 d;
    public final ij8 e;
    public final ij8 f;
    public pm6 h;
    public m5d i;
    public ka9 j;
    public ead k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public l5d s;
    public l5d t;
    public sb8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public h5d(boolean z, String str, String str2, String str3, pta ptaVar) {
        String str4;
        this.a = ptaVar;
        v59 v59Var = new v59((byte) 6);
        v59Var.c = 1;
        v59Var.b = 1;
        this.b = v59Var;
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
        this.e = new b43(this, "PingSender", new jj5((byte) 16));
        this.f = new b43(this, "PongSender", new jj5((byte) 16));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            pk4 pk4Var = this.d;
            ArrayList arrayList = (ArrayList) pk4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        ol.d3(new tb7(k75Var, (h5d) pk4Var.b, k75Var.a, k75Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        k75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        pta ptaVar;
        synchronized (this.b) {
            v59 v59Var = this.b;
            if (v59Var.b == 1) {
                v59Var.b = 2;
            } else {
                throw new i5d(1, "The current state of the WebSocket is not CREATED.");
            }
        }
        this.d.g();
        try {
            pta ptaVar2 = this.a;
            try {
                ptaVar2.a();
                h(ptaVar2.g);
                ArrayList arrayList = this.l;
                sb8 sb8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        j5d j5dVar = (j5d) obj;
                        if (j5dVar instanceof sb8) {
                            sb8Var = (sb8) j5dVar;
                            break;
                        }
                    }
                }
                this.u = sb8Var;
                this.b.b = 3;
                this.d.g();
                i();
            } catch (i5d e) {
                Socket socket = ptaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (i5d e2) {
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
            int F = np8.F(this.b.b);
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                v59 v59Var = this.b;
                v59Var.b = 4;
                if (v59Var.c == 1) {
                    v59Var.c = 3;
                }
                g(l5d.a(1000, null));
                this.d.g();
                j();
                return;
            }
            lu2 lu2Var = new lu2("FinishThread", this, 4, (byte) 1);
            pk4 pk4Var = lu2Var.a.d;
            if (pk4Var != null) {
                ArrayList arrayList = (ArrayList) pk4Var.u();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    k75 k75Var = (k75) obj;
                    try {
                        try {
                            k75Var.getClass();
                        } catch (Throwable unused) {
                            k75Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            lu2Var.start();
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
        pk4 pk4Var = this.d;
        l5d l5dVar = this.s;
        l5d l5dVar2 = this.t;
        int i = 0;
        if (this.b.c == 2) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = (ArrayList) pk4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k75 k75Var = (k75) obj;
            try {
                try {
                    k75Var.a((h5d) pk4Var.b, l5dVar, l5dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                k75Var.getClass();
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
        ij8 ij8Var = this.e;
        synchronized (ij8Var) {
        }
        ij8Var.e();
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

    public final void g(l5d l5dVar) {
        if (l5dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i != 3 && i != 4) {
                    return;
                }
                ead eadVar = this.k;
                if (eadVar == null) {
                    return;
                }
                eadVar.e(l5dVar);
            }
        }
    }

    public final java.util.TreeMap h(java.net.Socket r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h5d.h(java.net.Socket):java.util.TreeMap");
    }

    public final void i() {
        ka9 ka9Var = new ka9(this);
        ead eadVar = new ead(this);
        synchronized (this.g) {
            this.j = ka9Var;
            this.k = eadVar;
        }
        pk4 pk4Var = ka9Var.a.d;
        int i = 0;
        if (pk4Var != null) {
            ArrayList arrayList = (ArrayList) pk4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        k75Var.getClass();
                    } catch (Throwable unused) {
                        k75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        pk4 pk4Var2 = eadVar.a.d;
        if (pk4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) pk4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                k75 k75Var2 = (k75) obj2;
                try {
                    try {
                        k75Var2.getClass();
                    } catch (Throwable unused3) {
                        k75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        ka9Var.start();
        eadVar.start();
    }

    public final void j() {
        ka9 ka9Var;
        ead eadVar;
        synchronized (this.g) {
            ka9Var = this.j;
            eadVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (ka9Var != null) {
            ka9Var.h();
        }
        if (eadVar != null) {
            eadVar.f();
        }
    }
}
