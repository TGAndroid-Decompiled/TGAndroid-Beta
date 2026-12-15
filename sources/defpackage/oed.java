package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class oed extends bad {
    public final LinkedList b;
    public final kf8 c;
    public boolean d;
    public z9d e;
    public boolean f;

    public oed(v9d v9dVar) {
        super("WritingThread", v9dVar, 2);
        this.b = new LinkedList();
        this.c = v9dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            w9d w9dVar = new w9d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            wl4 wl4Var = this.a.d;
            wl4Var.d(w9dVar);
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
                    }
                } catch (Throwable unused2) {
                    y95Var.getClass();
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
            w9d w9dVar = new w9d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            wl4 wl4Var = this.a.d;
            wl4Var.d(w9dVar);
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
            throw w9dVar;
        }
    }

    public final void c() {
        boolean z;
        v9d v9dVar = this.a;
        synchronized (v9dVar.g) {
            v9dVar.p = true;
            z = v9dVar.o;
        }
        v9dVar.a();
        if (z) {
            v9dVar.f();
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
                    } catch (w9d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (w9d unused3) {
                return;
            }
        }
    }

    public final void d() {
        v9d v9dVar = this.a;
        z9d z9dVar = this.e;
        synchronized (v9dVar.g) {
            v9dVar.r = true;
            v9dVar.t = z9dVar;
            if (!v9dVar.q) {
                return;
            }
            v9dVar.d();
        }
    }

    public final void e(z9d z9dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = z9dVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = z9dVar.e;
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
                    int i4 = ((z9d) it.next()).e;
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
                linkedList.add(i3, z9dVar);
            } else {
                this.b.addLast(z9dVar);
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

    public final void g(z9d z9dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        kf8 kf8Var = this.c;
        boolean z = true;
        if (kf8Var != null && (((i = z9dVar.e) == 1 || i == 2) && z9dVar.a && !z9dVar.b && (bArr = z9dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = kf8Var.b(bArr);
            } catch (w9d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                z9dVar.c(bArr2);
                z9dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            y95 y95Var = (y95) obj;
            try {
                try {
                    y95Var.getClass();
                } catch (Throwable unused2) {
                    y95Var.getClass();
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
                y95 y95Var2 = (y95) obj2;
                try {
                    try {
                        y95Var2.getClass();
                    } catch (Throwable unused4) {
                        y95Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = z9dVar.e;
        if (i4 == 8) {
            this.e = z9dVar;
        }
        if (i4 == 8) {
            p99 p99Var = this.a.b;
            synchronized (p99Var) {
                int i5 = p99Var.b;
                if (i5 != 4 && i5 != 5) {
                    p99Var.b = 4;
                    if (p99Var.c == 1) {
                        p99Var.c = 3;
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
            this.a.i.a(z9dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                y95 y95Var3 = (y95) obj3;
                try {
                    try {
                        y95Var3.getClass();
                    } catch (Throwable unused6) {
                        y95Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            w9d w9dVar = new w9d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            wl4 wl4Var = this.a.d;
            wl4Var.d(w9dVar);
            ArrayList arrayList4 = (ArrayList) wl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                y95 y95Var4 = (y95) obj4;
                try {
                    try {
                        y95Var4.getClass();
                    } catch (Throwable unused8) {
                        y95Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw w9dVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oed.h(boolean):void");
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
