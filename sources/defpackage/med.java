package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class med extends z9d {
    public final LinkedList b;
    public final jf8 c;
    public boolean d;
    public x9d e;
    public boolean f;

    public med(t9d t9dVar) {
        super("WritingThread", t9dVar, 2);
        this.b = new LinkedList();
        this.c = t9dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            u9d u9dVar = new u9d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            vl4 vl4Var = this.a.d;
            vl4Var.d(u9dVar);
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    x95Var.getClass();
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
            u9d u9dVar = new u9d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            vl4 vl4Var = this.a.d;
            vl4Var.d(u9dVar);
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.getClass();
                    } catch (Throwable unused) {
                        x95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw u9dVar;
        }
    }

    public final void c() {
        boolean z;
        t9d t9dVar = this.a;
        synchronized (t9dVar.g) {
            t9dVar.p = true;
            z = t9dVar.o;
        }
        t9dVar.a();
        if (z) {
            t9dVar.f();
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
                    } catch (u9d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (u9d unused3) {
                return;
            }
        }
    }

    public final void d() {
        t9d t9dVar = this.a;
        x9d x9dVar = this.e;
        synchronized (t9dVar.g) {
            t9dVar.r = true;
            t9dVar.t = x9dVar;
            if (!t9dVar.q) {
                return;
            }
            t9dVar.d();
        }
    }

    public final void e(x9d x9dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = x9dVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = x9dVar.e;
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
                    int i4 = ((x9d) it.next()).e;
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
                linkedList.add(i3, x9dVar);
            } else {
                this.b.addLast(x9dVar);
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

    public final void g(x9d x9dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        jf8 jf8Var = this.c;
        boolean z = true;
        if (jf8Var != null && (((i = x9dVar.e) == 1 || i == 2) && x9dVar.a && !x9dVar.b && (bArr = x9dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = jf8Var.b(bArr);
            } catch (u9d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                x9dVar.c(bArr2);
                x9dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            x95 x95Var = (x95) obj;
            try {
                try {
                    x95Var.getClass();
                } catch (Throwable unused2) {
                    x95Var.getClass();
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
                x95 x95Var2 = (x95) obj2;
                try {
                    try {
                        x95Var2.getClass();
                    } catch (Throwable unused4) {
                        x95Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = x9dVar.e;
        if (i4 == 8) {
            this.e = x9dVar;
        }
        if (i4 == 8) {
            o99 o99Var = this.a.b;
            synchronized (o99Var) {
                int i5 = o99Var.b;
                if (i5 != 4 && i5 != 5) {
                    o99Var.b = 4;
                    if (o99Var.c == 1) {
                        o99Var.c = 3;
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
            this.a.i.a(x9dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                x95 x95Var3 = (x95) obj3;
                try {
                    try {
                        x95Var3.getClass();
                    } catch (Throwable unused6) {
                        x95Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            u9d u9dVar = new u9d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            vl4 vl4Var = this.a.d;
            vl4Var.d(u9dVar);
            ArrayList arrayList4 = (ArrayList) vl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                x95 x95Var4 = (x95) obj4;
                try {
                    try {
                        x95Var4.getClass();
                    } catch (Throwable unused8) {
                        x95Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw u9dVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.med.h(boolean):void");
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
