package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class scd extends e8d {
    public final LinkedList b;
    public final ne8 c;
    public boolean d;
    public c8d e;
    public boolean f;

    public scd(y7d y7dVar) {
        super("WritingThread", y7dVar, 2);
        this.b = new LinkedList();
        this.c = y7dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            z7d z7dVar = new z7d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            hl4 hl4Var = this.a.d;
            hl4Var.d(z7dVar);
            ArrayList arrayList = (ArrayList) hl4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        f95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    f95Var.getClass();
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
            z7d z7dVar = new z7d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            hl4 hl4Var = this.a.d;
            hl4Var.d(z7dVar);
            ArrayList arrayList = (ArrayList) hl4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        f95Var.getClass();
                    } catch (Throwable unused) {
                        f95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw z7dVar;
        }
    }

    public final void c() {
        boolean z;
        y7d y7dVar = this.a;
        synchronized (y7dVar.g) {
            y7dVar.p = true;
            z = y7dVar.o;
        }
        y7dVar.a();
        if (z) {
            y7dVar.f();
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
                    } catch (z7d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (z7d unused3) {
                return;
            }
        }
    }

    public final void d() {
        y7d y7dVar = this.a;
        c8d c8dVar = this.e;
        synchronized (y7dVar.g) {
            y7dVar.r = true;
            y7dVar.t = c8dVar;
            if (!y7dVar.q) {
                return;
            }
            y7dVar.d();
        }
    }

    public final void e(c8d c8dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = c8dVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = c8dVar.e;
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
                    int i4 = ((c8d) it.next()).e;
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
                linkedList.add(i3, c8dVar);
            } else {
                this.b.addLast(c8dVar);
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

    public final void g(c8d c8dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        ne8 ne8Var = this.c;
        boolean z = true;
        if (ne8Var != null && (((i = c8dVar.e) == 1 || i == 2) && c8dVar.a && !c8dVar.b && (bArr = c8dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = ne8Var.b(bArr);
            } catch (z7d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                c8dVar.c(bArr2);
                c8dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.s();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            f95 f95Var = (f95) obj;
            try {
                try {
                    f95Var.getClass();
                } catch (Throwable unused2) {
                    f95Var.getClass();
                }
            } catch (Throwable unused3) {
            }
        }
        if (this.e != null) {
            ArrayList arrayList2 = (ArrayList) this.a.d.s();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                f95 f95Var2 = (f95) obj2;
                try {
                    try {
                        f95Var2.getClass();
                    } catch (Throwable unused4) {
                        f95Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = c8dVar.e;
        if (i4 == 8) {
            this.e = c8dVar;
        }
        if (i4 == 8) {
            t89 t89Var = this.a.b;
            synchronized (t89Var) {
                int i5 = t89Var.b;
                if (i5 != 4 && i5 != 5) {
                    t89Var.b = 4;
                    if (t89Var.c == 1) {
                        t89Var.c = 3;
                    }
                } else {
                    z = false;
                }
            }
            if (z) {
                this.a.d.f();
            }
        }
        try {
            this.a.i.a(c8dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.s();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                f95 f95Var3 = (f95) obj3;
                try {
                    try {
                        f95Var3.getClass();
                    } catch (Throwable unused6) {
                        f95Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            z7d z7dVar = new z7d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            hl4 hl4Var = this.a.d;
            hl4Var.d(z7dVar);
            ArrayList arrayList4 = (ArrayList) hl4Var.s();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                f95 f95Var4 = (f95) obj4;
                try {
                    try {
                        f95Var4.getClass();
                    } catch (Throwable unused8) {
                        f95Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw z7dVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.scd.h(boolean):void");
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
