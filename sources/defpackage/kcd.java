package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class kcd extends v7d {
    public final LinkedList b;
    public final ee8 c;
    public boolean d;
    public t7d e;
    public boolean f;

    public kcd(p7d p7dVar) {
        super("WritingThread", p7dVar, 2);
        this.b = new LinkedList();
        this.c = p7dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            q7d q7dVar = new q7d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            hl4 hl4Var = this.a.d;
            hl4Var.d(q7dVar);
            ArrayList arrayList = (ArrayList) hl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        e95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    e95Var.getClass();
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
            q7d q7dVar = new q7d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            hl4 hl4Var = this.a.d;
            hl4Var.d(q7dVar);
            ArrayList arrayList = (ArrayList) hl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        e95Var.getClass();
                    } catch (Throwable unused) {
                        e95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw q7dVar;
        }
    }

    public final void c() {
        boolean z;
        p7d p7dVar = this.a;
        synchronized (p7dVar.g) {
            p7dVar.p = true;
            z = p7dVar.o;
        }
        p7dVar.a();
        if (z) {
            p7dVar.f();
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
                    } catch (q7d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (q7d unused3) {
                return;
            }
        }
    }

    public final void d() {
        p7d p7dVar = this.a;
        t7d t7dVar = this.e;
        synchronized (p7dVar.g) {
            p7dVar.r = true;
            p7dVar.t = t7dVar;
            if (!p7dVar.q) {
                return;
            }
            p7dVar.d();
        }
    }

    public final void e(t7d t7dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = t7dVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = t7dVar.e;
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
                    int i4 = ((t7d) it.next()).e;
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
                linkedList.add(i3, t7dVar);
            } else {
                this.b.addLast(t7dVar);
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

    public final void g(t7d t7dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        ee8 ee8Var = this.c;
        boolean z = true;
        if (ee8Var != null && (((i = t7dVar.e) == 1 || i == 2) && t7dVar.a && !t7dVar.b && (bArr = t7dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = ee8Var.b(bArr);
            } catch (q7d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                t7dVar.c(bArr2);
                t7dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            e95 e95Var = (e95) obj;
            try {
                try {
                    e95Var.getClass();
                } catch (Throwable unused2) {
                    e95Var.getClass();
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
                e95 e95Var2 = (e95) obj2;
                try {
                    try {
                        e95Var2.getClass();
                    } catch (Throwable unused4) {
                        e95Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = t7dVar.e;
        if (i4 == 8) {
            this.e = t7dVar;
        }
        if (i4 == 8) {
            k89 k89Var = this.a.b;
            synchronized (k89Var) {
                int i5 = k89Var.b;
                if (i5 != 4 && i5 != 5) {
                    k89Var.b = 4;
                    if (k89Var.c == 1) {
                        k89Var.c = 3;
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
            this.a.i.a(t7dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                e95 e95Var3 = (e95) obj3;
                try {
                    try {
                        e95Var3.getClass();
                    } catch (Throwable unused6) {
                        e95Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            q7d q7dVar = new q7d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            hl4 hl4Var = this.a.d;
            hl4Var.d(q7dVar);
            ArrayList arrayList4 = (ArrayList) hl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                e95 e95Var4 = (e95) obj4;
                try {
                    try {
                        e95Var4.getClass();
                    } catch (Throwable unused8) {
                        e95Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw q7dVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kcd.h(boolean):void");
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
