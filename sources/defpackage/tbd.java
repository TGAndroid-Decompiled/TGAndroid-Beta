package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class tbd extends d7d {
    public final LinkedList b;
    public final bd8 c;
    public boolean d;
    public b7d e;
    public boolean f;

    public tbd(x6d x6dVar) {
        super("WritingThread", x6dVar, 2);
        this.b = new LinkedList();
        this.c = x6dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            y6d y6dVar = new y6d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            bl4 bl4Var = this.a.d;
            bl4Var.e(y6dVar);
            ArrayList arrayList = (ArrayList) bl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        u75Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    u75Var.getClass();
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
            y6d y6dVar = new y6d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            bl4 bl4Var = this.a.d;
            bl4Var.e(y6dVar);
            ArrayList arrayList = (ArrayList) bl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        u75Var.getClass();
                    } catch (Throwable unused) {
                        u75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw y6dVar;
        }
    }

    public final void c() {
        boolean z;
        x6d x6dVar = this.a;
        synchronized (x6dVar.g) {
            x6dVar.p = true;
            z = x6dVar.o;
        }
        x6dVar.a();
        if (z) {
            x6dVar.f();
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
                    } catch (y6d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (y6d unused3) {
                return;
            }
        }
    }

    public final void d() {
        x6d x6dVar = this.a;
        b7d b7dVar = this.e;
        synchronized (x6dVar.g) {
            x6dVar.r = true;
            x6dVar.t = b7dVar;
            if (!x6dVar.q) {
                return;
            }
            x6dVar.d();
        }
    }

    public final void e(b7d b7dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = b7dVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = b7dVar.e;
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
                    int i4 = ((b7d) it.next()).e;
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
                linkedList.add(i3, b7dVar);
            } else {
                this.b.addLast(b7dVar);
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

    public final void g(b7d b7dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        bd8 bd8Var = this.c;
        boolean z = true;
        if (bd8Var != null && (((i = b7dVar.e) == 1 || i == 2) && b7dVar.a && !b7dVar.b && (bArr = b7dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = bd8Var.b(bArr);
            } catch (y6d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                b7dVar.c(bArr2);
                b7dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            u75 u75Var = (u75) obj;
            try {
                try {
                    u75Var.getClass();
                } catch (Throwable unused2) {
                    u75Var.getClass();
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
                u75 u75Var2 = (u75) obj2;
                try {
                    try {
                        u75Var2.getClass();
                    } catch (Throwable unused4) {
                        u75Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = b7dVar.e;
        if (i4 == 8) {
            this.e = b7dVar;
        }
        if (i4 == 8) {
            e79 e79Var = this.a.b;
            synchronized (e79Var) {
                int i5 = e79Var.b;
                if (i5 != 4 && i5 != 5) {
                    e79Var.b = 4;
                    if (e79Var.c == 1) {
                        e79Var.c = 3;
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
            this.a.i.a(b7dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                u75 u75Var3 = (u75) obj3;
                try {
                    try {
                        u75Var3.getClass();
                    } catch (Throwable unused6) {
                        u75Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            y6d y6dVar = new y6d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            bl4 bl4Var = this.a.d;
            bl4Var.e(y6dVar);
            ArrayList arrayList4 = (ArrayList) bl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                u75 u75Var4 = (u75) obj4;
                try {
                    try {
                        u75Var4.getClass();
                    } catch (Throwable unused8) {
                        u75Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw y6dVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tbd.h(boolean):void");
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
