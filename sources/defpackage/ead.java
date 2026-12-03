package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class ead extends n5d {
    public final LinkedList b;
    public final sb8 c;
    public boolean d;
    public l5d e;
    public boolean f;

    public ead(h5d h5dVar) {
        super("WritingThread", h5dVar, 2);
        this.b = new LinkedList();
        this.c = h5dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            i5d i5dVar = new i5d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            pk4 pk4Var = this.a.d;
            pk4Var.f(i5dVar);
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
                    }
                } catch (Throwable unused2) {
                    k75Var.getClass();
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
            i5d i5dVar = new i5d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            pk4 pk4Var = this.a.d;
            pk4Var.f(i5dVar);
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
            throw i5dVar;
        }
    }

    public final void c() {
        boolean z;
        h5d h5dVar = this.a;
        synchronized (h5dVar.g) {
            h5dVar.p = true;
            z = h5dVar.o;
        }
        h5dVar.a();
        if (z) {
            h5dVar.f();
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
                    } catch (i5d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (i5d unused3) {
                return;
            }
        }
    }

    public final void d() {
        h5d h5dVar = this.a;
        l5d l5dVar = this.e;
        synchronized (h5dVar.g) {
            h5dVar.r = true;
            h5dVar.t = l5dVar;
            if (!h5dVar.q) {
                return;
            }
            h5dVar.d();
        }
    }

    public final void e(l5d l5dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = l5dVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = l5dVar.e;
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
                    int i4 = ((l5d) it.next()).e;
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
                linkedList.add(i3, l5dVar);
            } else {
                this.b.addLast(l5dVar);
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

    public final void g(l5d l5dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        sb8 sb8Var = this.c;
        boolean z = true;
        if (sb8Var != null && (((i = l5dVar.e) == 1 || i == 2) && l5dVar.a && !l5dVar.b && (bArr = l5dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = sb8Var.b(bArr);
            } catch (i5d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                l5dVar.c(bArr2);
                l5dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            k75 k75Var = (k75) obj;
            try {
                try {
                    k75Var.getClass();
                } catch (Throwable unused2) {
                    k75Var.getClass();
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
                k75 k75Var2 = (k75) obj2;
                try {
                    try {
                        k75Var2.getClass();
                    } catch (Throwable unused4) {
                        k75Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = l5dVar.e;
        if (i4 == 8) {
            this.e = l5dVar;
        }
        if (i4 == 8) {
            v59 v59Var = this.a.b;
            synchronized (v59Var) {
                int i5 = v59Var.b;
                if (i5 != 4 && i5 != 5) {
                    v59Var.b = 4;
                    if (v59Var.c == 1) {
                        v59Var.c = 3;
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
            this.a.i.a(l5dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                k75 k75Var3 = (k75) obj3;
                try {
                    try {
                        k75Var3.getClass();
                    } catch (Throwable unused6) {
                        k75Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            i5d i5dVar = new i5d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            pk4 pk4Var = this.a.d;
            pk4Var.f(i5dVar);
            ArrayList arrayList4 = (ArrayList) pk4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                k75 k75Var4 = (k75) obj4;
                try {
                    try {
                        k75Var4.getClass();
                    } catch (Throwable unused8) {
                        k75Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw i5dVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ead.h(boolean):void");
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
