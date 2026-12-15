package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class ded extends q9d {
    public final LinkedList b;
    public final gf8 c;
    public boolean d;
    public o9d e;
    public boolean f;

    public ded(k9d k9dVar) {
        super("WritingThread", k9dVar, 2);
        this.b = new LinkedList();
        this.c = k9dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            l9d l9dVar = new l9d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            tl4 tl4Var = this.a.d;
            tl4Var.d(l9dVar);
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    v95Var.getClass();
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
            l9d l9dVar = new l9d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            tl4 tl4Var = this.a.d;
            tl4Var.d(l9dVar);
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.getClass();
                    } catch (Throwable unused) {
                        v95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw l9dVar;
        }
    }

    public final void c() {
        boolean z;
        k9d k9dVar = this.a;
        synchronized (k9dVar.g) {
            k9dVar.p = true;
            z = k9dVar.o;
        }
        k9dVar.a();
        if (z) {
            k9dVar.f();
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
                    } catch (l9d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (l9d unused3) {
                return;
            }
        }
    }

    public final void d() {
        k9d k9dVar = this.a;
        o9d o9dVar = this.e;
        synchronized (k9dVar.g) {
            k9dVar.r = true;
            k9dVar.t = o9dVar;
            if (!k9dVar.q) {
                return;
            }
            k9dVar.d();
        }
    }

    public final void e(o9d o9dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = o9dVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = o9dVar.e;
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
                    int i4 = ((o9d) it.next()).e;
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
                linkedList.add(i3, o9dVar);
            } else {
                this.b.addLast(o9dVar);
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

    public final void g(o9d o9dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        gf8 gf8Var = this.c;
        boolean z = true;
        if (gf8Var != null && (((i = o9dVar.e) == 1 || i == 2) && o9dVar.a && !o9dVar.b && (bArr = o9dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = gf8Var.b(bArr);
            } catch (l9d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                o9dVar.c(bArr2);
                o9dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            v95 v95Var = (v95) obj;
            try {
                try {
                    v95Var.getClass();
                } catch (Throwable unused2) {
                    v95Var.getClass();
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
                v95 v95Var2 = (v95) obj2;
                try {
                    try {
                        v95Var2.getClass();
                    } catch (Throwable unused4) {
                        v95Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = o9dVar.e;
        if (i4 == 8) {
            this.e = o9dVar;
        }
        if (i4 == 8) {
            l99 l99Var = this.a.b;
            synchronized (l99Var) {
                int i5 = l99Var.b;
                if (i5 != 4 && i5 != 5) {
                    l99Var.b = 4;
                    if (l99Var.c == 1) {
                        l99Var.c = 3;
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
            this.a.i.a(o9dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                v95 v95Var3 = (v95) obj3;
                try {
                    try {
                        v95Var3.getClass();
                    } catch (Throwable unused6) {
                        v95Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            l9d l9dVar = new l9d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            tl4 tl4Var = this.a.d;
            tl4Var.d(l9dVar);
            ArrayList arrayList4 = (ArrayList) tl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                v95 v95Var4 = (v95) obj4;
                try {
                    try {
                        v95Var4.getClass();
                    } catch (Throwable unused8) {
                        v95Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw l9dVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ded.h(boolean):void");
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
