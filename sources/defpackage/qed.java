package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class qed extends dad {
    public final LinkedList b;
    public final mf8 c;
    public boolean d;
    public bad e;
    public boolean f;

    public qed(x9d x9dVar) {
        super("WritingThread", x9dVar, 2);
        this.b = new LinkedList();
        this.c = x9dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            y9d y9dVar = new y9d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            wl4 wl4Var = this.a.d;
            wl4Var.d(y9dVar);
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        aa5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    aa5Var.getClass();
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
            y9d y9dVar = new y9d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            wl4 wl4Var = this.a.d;
            wl4Var.d(y9dVar);
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        aa5Var.getClass();
                    } catch (Throwable unused) {
                        aa5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw y9dVar;
        }
    }

    public final void c() {
        boolean z;
        x9d x9dVar = this.a;
        synchronized (x9dVar.g) {
            x9dVar.p = true;
            z = x9dVar.o;
        }
        x9dVar.a();
        if (z) {
            x9dVar.f();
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
                    } catch (y9d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (y9d unused3) {
                return;
            }
        }
    }

    public final void d() {
        x9d x9dVar = this.a;
        bad badVar = this.e;
        synchronized (x9dVar.g) {
            x9dVar.r = true;
            x9dVar.t = badVar;
            if (!x9dVar.q) {
                return;
            }
            x9dVar.d();
        }
    }

    public final void e(bad badVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = badVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = badVar.e;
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
                    int i4 = ((bad) it.next()).e;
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
                linkedList.add(i3, badVar);
            } else {
                this.b.addLast(badVar);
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

    public final void g(bad badVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        mf8 mf8Var = this.c;
        boolean z = true;
        if (mf8Var != null && (((i = badVar.e) == 1 || i == 2) && badVar.a && !badVar.b && (bArr = badVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = mf8Var.b(bArr);
            } catch (y9d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                badVar.c(bArr2);
                badVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            aa5 aa5Var = (aa5) obj;
            try {
                try {
                    aa5Var.getClass();
                } catch (Throwable unused2) {
                    aa5Var.getClass();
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
                aa5 aa5Var2 = (aa5) obj2;
                try {
                    try {
                        aa5Var2.getClass();
                    } catch (Throwable unused4) {
                        aa5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = badVar.e;
        if (i4 == 8) {
            this.e = badVar;
        }
        if (i4 == 8) {
            r99 r99Var = this.a.b;
            synchronized (r99Var) {
                int i5 = r99Var.b;
                if (i5 != 4 && i5 != 5) {
                    r99Var.b = 4;
                    if (r99Var.c == 1) {
                        r99Var.c = 3;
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
            this.a.i.a(badVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                aa5 aa5Var3 = (aa5) obj3;
                try {
                    try {
                        aa5Var3.getClass();
                    } catch (Throwable unused6) {
                        aa5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            y9d y9dVar = new y9d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            wl4 wl4Var = this.a.d;
            wl4Var.d(y9dVar);
            ArrayList arrayList4 = (ArrayList) wl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                aa5 aa5Var4 = (aa5) obj4;
                try {
                    try {
                        aa5Var4.getClass();
                    } catch (Throwable unused8) {
                        aa5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw y9dVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qed.h(boolean):void");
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
