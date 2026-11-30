package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class j6d extends u1d {
    public final LinkedList b;
    public final r88 c;
    public boolean d;
    public s1d e;
    public boolean f;

    public j6d(o1d o1dVar) {
        super("WritingThread", o1dVar, 2);
        this.b = new LinkedList();
        this.c = o1dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            p1d p1dVar = new p1d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            si4 si4Var = this.a.d;
            si4Var.d(p1dVar);
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    p45Var.getClass();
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
            p1d p1dVar = new p1d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            si4 si4Var = this.a.d;
            si4Var.d(p1dVar);
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.getClass();
                    } catch (Throwable unused) {
                        p45Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw p1dVar;
        }
    }

    public final void c() {
        boolean z;
        o1d o1dVar = this.a;
        synchronized (o1dVar.g) {
            o1dVar.p = true;
            z = o1dVar.o;
        }
        o1dVar.a();
        if (z) {
            o1dVar.f();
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
                    } catch (p1d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (p1d unused3) {
                return;
            }
        }
    }

    public final void d() {
        o1d o1dVar = this.a;
        s1d s1dVar = this.e;
        synchronized (o1dVar.g) {
            o1dVar.r = true;
            o1dVar.t = s1dVar;
            if (!o1dVar.q) {
                return;
            }
            o1dVar.d();
        }
    }

    public final void e(s1d s1dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = s1dVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = s1dVar.e;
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
                    int i4 = ((s1d) it.next()).e;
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
                linkedList.add(i3, s1dVar);
            } else {
                this.b.addLast(s1dVar);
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

    public final void g(s1d s1dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        r88 r88Var = this.c;
        boolean z = true;
        if (r88Var != null && (((i = s1dVar.e) == 1 || i == 2) && s1dVar.a && !s1dVar.b && (bArr = s1dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = r88Var.b(bArr);
            } catch (p1d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                s1dVar.c(bArr2);
                s1dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.s();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            p45 p45Var = (p45) obj;
            try {
                try {
                    p45Var.getClass();
                } catch (Throwable unused2) {
                    p45Var.getClass();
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
                p45 p45Var2 = (p45) obj2;
                try {
                    try {
                        p45Var2.getClass();
                    } catch (Throwable unused4) {
                        p45Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = s1dVar.e;
        if (i4 == 8) {
            this.e = s1dVar;
        }
        if (i4 == 8) {
            u29 u29Var = this.a.b;
            synchronized (u29Var) {
                int i5 = u29Var.b;
                if (i5 != 4 && i5 != 5) {
                    u29Var.b = 4;
                    if (u29Var.c == 1) {
                        u29Var.c = 3;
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
            this.a.i.a(s1dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.s();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                p45 p45Var3 = (p45) obj3;
                try {
                    try {
                        p45Var3.getClass();
                    } catch (Throwable unused6) {
                        p45Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            p1d p1dVar = new p1d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            si4 si4Var = this.a.d;
            si4Var.d(p1dVar);
            ArrayList arrayList4 = (ArrayList) si4Var.s();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                p45 p45Var4 = (p45) obj4;
                try {
                    try {
                        p45Var4.getClass();
                    } catch (Throwable unused8) {
                        p45Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw p1dVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j6d.h(boolean):void");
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
