package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class c9d extends l4d {
    public final LinkedList b;
    public final za8 c;
    public boolean d;
    public j4d e;
    public boolean f;

    public c9d(f4d f4dVar) {
        super("WritingThread", f4dVar, 2);
        this.b = new LinkedList();
        this.c = f4dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            g4d g4dVar = new g4d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            wj4 wj4Var = this.a.d;
            wj4Var.f(g4dVar);
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    q65Var.getClass();
                }
            }
        }
        synchronized (this) {
            this.f = true;
            notifyAll();
        }
        d();
    }

    public final void b() {
        try {
            this.a.i.flush();
            synchronized (this) {
            }
        } catch (IOException e) {
            g4d g4dVar = new g4d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            wj4 wj4Var = this.a.d;
            wj4Var.f(g4dVar);
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.getClass();
                    } catch (Throwable unused) {
                        q65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw g4dVar;
        }
    }

    public final void c() {
        boolean z;
        f4d f4dVar = this.a;
        synchronized (f4dVar.g) {
            f4dVar.p = true;
            z = f4dVar.o;
        }
        f4dVar.a();
        if (z) {
            f4dVar.f();
        }
        while (true) {
            int i = i();
            if (i != 1) {
                if (i == 3) {
                    try {
                        this.a.i.flush();
                    } catch (IOException unused) {
                    }
                } else if (i != 2) {
                    try {
                        h(false);
                    } catch (g4d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (g4d unused3) {
                return;
            }
        }
    }

    public final void d() {
        f4d f4dVar = this.a;
        j4d j4dVar = this.e;
        synchronized (f4dVar.g) {
            f4dVar.r = true;
            f4dVar.t = j4dVar;
            if (!f4dVar.q) {
                return;
            }
            f4dVar.d();
        }
    }

    public final void e(j4d j4dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = j4dVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = j4dVar.e;
            if (i2 == 9 || i2 == 10) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((j4d) it.next()).e;
                    if (i4 == 9 || i4 == 10) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        break;
                    }
                    i3++;
                }
                linkedList.add(i3, j4dVar);
            } else {
                this.b.addLast(j4dVar);
            }
            notifyAll();
        }
    }

    public final void f() {
        synchronized (this) {
            this.d = true;
            notifyAll();
        }
    }

    public final void g(j4d j4dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        za8 za8Var = this.c;
        boolean z = true;
        if (za8Var != null && (((i = j4dVar.e) == 1 || i == 2) && j4dVar.a && !j4dVar.b && (bArr = j4dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = za8Var.b(bArr);
            } catch (g4d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                j4dVar.c(bArr2);
                j4dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            q65 q65Var = (q65) obj;
            try {
                try {
                    q65Var.getClass();
                } catch (Throwable unused2) {
                    q65Var.getClass();
                }
            } catch (Throwable unused3) {
            }
        }
        if (this.e != null) {
            ArrayList arrayList2 = (ArrayList) this.a.d.u();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                q65 q65Var2 = (q65) obj2;
                try {
                    try {
                        q65Var2.getClass();
                    } catch (Throwable unused4) {
                        q65Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = j4dVar.e;
        if (i4 == 8) {
            this.e = j4dVar;
        }
        if (i4 == 8) {
            z49 z49Var = this.a.b;
            synchronized (z49Var) {
                int i5 = z49Var.b;
                if (i5 != 4 && i5 != 5) {
                    z49Var.b = 4;
                    if (z49Var.c == 1) {
                        z49Var.c = 3;
                    }
                } else {
                    z = false;
                }
            }
            if (z) {
                this.a.d.g();
            }
        }
        try {
            this.a.i.a(j4dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                q65 q65Var3 = (q65) obj3;
                try {
                    try {
                        q65Var3.getClass();
                    } catch (Throwable unused6) {
                        q65Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            g4d g4dVar = new g4d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            wj4 wj4Var = this.a.d;
            wj4Var.f(g4dVar);
            ArrayList arrayList4 = (ArrayList) wj4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                q65 q65Var4 = (q65) obj4;
                try {
                    try {
                        q65Var4.getClass();
                    } catch (Throwable unused8) {
                        q65Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw g4dVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c9d.h(boolean):void");
    }

    public final int i() {
        synchronized (this) {
            if (this.d) {
                return 1;
            }
            if (this.e != null) {
                return 1;
            }
            if (this.b.size() == 0) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.d) {
                return 1;
            }
            if (this.b.size() == 0) {
                return 2;
            }
            return 0;
        }
    }
}
