package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class aid extends idd {
    public final LinkedList b;
    public final ah8 c;
    public boolean d;
    public gdd e;
    public boolean f;

    public aid(cdd cddVar) {
        super("WritingThread", cddVar, 2);
        this.b = new LinkedList();
        this.c = cddVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            ddd dddVar = new ddd(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            sl4 sl4Var = this.a.d;
            sl4Var.e(dddVar);
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    ha5Var.getClass();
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
            ddd dddVar = new ddd(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            sl4 sl4Var = this.a.d;
            sl4Var.e(dddVar);
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.getClass();
                    } catch (Throwable unused) {
                        ha5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw dddVar;
        }
    }

    public final void c() {
        boolean z;
        cdd cddVar = this.a;
        synchronized (cddVar.g) {
            cddVar.p = true;
            z = cddVar.o;
        }
        cddVar.a();
        if (z) {
            cddVar.f();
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
                    } catch (ddd unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (ddd unused3) {
                return;
            }
        }
    }

    public final void d() {
        cdd cddVar = this.a;
        gdd gddVar = this.e;
        synchronized (cddVar.g) {
            cddVar.r = true;
            cddVar.t = gddVar;
            if (!cddVar.q) {
                return;
            }
            cddVar.d();
        }
    }

    public final void e(gdd gddVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = gddVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = gddVar.e;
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
                    int i4 = ((gdd) it.next()).e;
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
                linkedList.add(i3, gddVar);
            } else {
                this.b.addLast(gddVar);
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

    public final void g(gdd gddVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        ah8 ah8Var = this.c;
        boolean z = true;
        if (ah8Var != null && (((i = gddVar.e) == 1 || i == 2) && gddVar.a && !gddVar.b && (bArr = gddVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = ah8Var.b(bArr);
            } catch (ddd unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                gddVar.c(bArr2);
                gddVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ha5 ha5Var = (ha5) obj;
            try {
                try {
                    ha5Var.getClass();
                } catch (Throwable unused2) {
                    ha5Var.getClass();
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
                ha5 ha5Var2 = (ha5) obj2;
                try {
                    try {
                        ha5Var2.getClass();
                    } catch (Throwable unused4) {
                        ha5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = gddVar.e;
        if (i4 == 8) {
            this.e = gddVar;
        }
        if (i4 == 8) {
            mb9 mb9Var = this.a.b;
            synchronized (mb9Var) {
                int i5 = mb9Var.b;
                if (i5 != 4 && i5 != 5) {
                    mb9Var.b = 4;
                    if (mb9Var.c == 1) {
                        mb9Var.c = 3;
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
            this.a.i.a(gddVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                ha5 ha5Var3 = (ha5) obj3;
                try {
                    try {
                        ha5Var3.getClass();
                    } catch (Throwable unused6) {
                        ha5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            ddd dddVar = new ddd(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            sl4 sl4Var = this.a.d;
            sl4Var.e(dddVar);
            ArrayList arrayList4 = (ArrayList) sl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                ha5 ha5Var4 = (ha5) obj4;
                try {
                    try {
                        ha5Var4.getClass();
                    } catch (Throwable unused8) {
                        ha5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw dddVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aid.h(boolean):void");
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
