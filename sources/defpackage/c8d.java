package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class c8d extends l3d {
    public final LinkedList b;
    public final y98 c;
    public boolean d;
    public j3d e;
    public boolean f;

    public c8d(f3d f3dVar) {
        super("WritingThread", f3dVar, 2);
        this.b = new LinkedList();
        this.c = f3dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            g3d g3dVar = new g3d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            zi4 zi4Var = this.a.d;
            zi4Var.d(g3dVar);
            ArrayList arrayList = (ArrayList) zi4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        t55Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    t55Var.getClass();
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
            g3d g3dVar = new g3d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            zi4 zi4Var = this.a.d;
            zi4Var.d(g3dVar);
            ArrayList arrayList = (ArrayList) zi4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        t55Var.getClass();
                    } catch (Throwable unused) {
                        t55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw g3dVar;
        }
    }

    public final void c() {
        boolean z;
        f3d f3dVar = this.a;
        synchronized (f3dVar.g) {
            f3dVar.p = true;
            z = f3dVar.o;
        }
        f3dVar.a();
        if (z) {
            f3dVar.f();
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
                    } catch (g3d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (g3d unused3) {
                return;
            }
        }
    }

    public final void d() {
        f3d f3dVar = this.a;
        j3d j3dVar = this.e;
        synchronized (f3dVar.g) {
            f3dVar.r = true;
            f3dVar.t = j3dVar;
            if (!f3dVar.q) {
                return;
            }
            f3dVar.d();
        }
    }

    public final void e(j3d j3dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = j3dVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = j3dVar.e;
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
                    int i4 = ((j3d) it.next()).e;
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
                linkedList.add(i3, j3dVar);
            } else {
                this.b.addLast(j3dVar);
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

    public final void g(j3d j3dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        y98 y98Var = this.c;
        boolean z = true;
        if (y98Var != null && (((i = j3dVar.e) == 1 || i == 2) && j3dVar.a && !j3dVar.b && (bArr = j3dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = y98Var.b(bArr);
            } catch (g3d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                j3dVar.c(bArr2);
                j3dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            t55 t55Var = (t55) obj;
            try {
                try {
                    t55Var.getClass();
                } catch (Throwable unused2) {
                    t55Var.getClass();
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
                t55 t55Var2 = (t55) obj2;
                try {
                    try {
                        t55Var2.getClass();
                    } catch (Throwable unused4) {
                        t55Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = j3dVar.e;
        if (i4 == 8) {
            this.e = j3dVar;
        }
        if (i4 == 8) {
            a49 a49Var = this.a.b;
            synchronized (a49Var) {
                int i5 = a49Var.b;
                if (i5 != 4 && i5 != 5) {
                    a49Var.b = 4;
                    if (a49Var.c == 1) {
                        a49Var.c = 3;
                    }
                } else {
                    z = false;
                }
            }
            if (z) {
                this.a.d.e();
            }
        }
        try {
            this.a.i.a(j3dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                t55 t55Var3 = (t55) obj3;
                try {
                    try {
                        t55Var3.getClass();
                    } catch (Throwable unused6) {
                        t55Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            g3d g3dVar = new g3d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            zi4 zi4Var = this.a.d;
            zi4Var.d(g3dVar);
            ArrayList arrayList4 = (ArrayList) zi4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                t55 t55Var4 = (t55) obj4;
                try {
                    try {
                        t55Var4.getClass();
                    } catch (Throwable unused8) {
                        t55Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw g3dVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c8d.h(boolean):void");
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
