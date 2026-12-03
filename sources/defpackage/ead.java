package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class ead extends o5d {
    public final LinkedList b;
    public final tb8 c;
    public boolean d;
    public m5d e;
    public boolean f;

    public ead(i5d i5dVar) {
        super("WritingThread", i5dVar, 2);
        this.b = new LinkedList();
        this.c = i5dVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            j5d j5dVar = new j5d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            qk4 qk4Var = this.a.d;
            qk4Var.f(j5dVar);
            ArrayList arrayList = (ArrayList) qk4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m75 m75Var = (m75) obj;
                try {
                    try {
                        m75Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    m75Var.getClass();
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
            j5d j5dVar = new j5d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            qk4 qk4Var = this.a.d;
            qk4Var.f(j5dVar);
            ArrayList arrayList = (ArrayList) qk4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m75 m75Var = (m75) obj;
                try {
                    try {
                        m75Var.getClass();
                    } catch (Throwable unused) {
                        m75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw j5dVar;
        }
    }

    public final void c() {
        boolean z;
        i5d i5dVar = this.a;
        synchronized (i5dVar.g) {
            i5dVar.p = true;
            z = i5dVar.o;
        }
        i5dVar.a();
        if (z) {
            i5dVar.f();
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
                    } catch (j5d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (j5d unused3) {
                return;
            }
        }
    }

    public final void d() {
        i5d i5dVar = this.a;
        m5d m5dVar = this.e;
        synchronized (i5dVar.g) {
            i5dVar.r = true;
            i5dVar.t = m5dVar;
            if (!i5dVar.q) {
                return;
            }
            i5dVar.d();
        }
    }

    public final void e(m5d m5dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = m5dVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = m5dVar.e;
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
                    int i4 = ((m5d) it.next()).e;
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
                linkedList.add(i3, m5dVar);
            } else {
                this.b.addLast(m5dVar);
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

    public final void g(m5d m5dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        tb8 tb8Var = this.c;
        boolean z = true;
        if (tb8Var != null && (((i = m5dVar.e) == 1 || i == 2) && m5dVar.a && !m5dVar.b && (bArr = m5dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = tb8Var.b(bArr);
            } catch (j5d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                m5dVar.c(bArr2);
                m5dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            m75 m75Var = (m75) obj;
            try {
                try {
                    m75Var.getClass();
                } catch (Throwable unused2) {
                    m75Var.getClass();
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
                m75 m75Var2 = (m75) obj2;
                try {
                    try {
                        m75Var2.getClass();
                    } catch (Throwable unused4) {
                        m75Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = m5dVar.e;
        if (i4 == 8) {
            this.e = m5dVar;
        }
        if (i4 == 8) {
            w59 w59Var = this.a.b;
            synchronized (w59Var) {
                int i5 = w59Var.b;
                if (i5 != 4 && i5 != 5) {
                    w59Var.b = 4;
                    if (w59Var.c == 1) {
                        w59Var.c = 3;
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
            this.a.i.a(m5dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                m75 m75Var3 = (m75) obj3;
                try {
                    try {
                        m75Var3.getClass();
                    } catch (Throwable unused6) {
                        m75Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            j5d j5dVar = new j5d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            qk4 qk4Var = this.a.d;
            qk4Var.f(j5dVar);
            ArrayList arrayList4 = (ArrayList) qk4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                m75 m75Var4 = (m75) obj4;
                try {
                    try {
                        m75Var4.getClass();
                    } catch (Throwable unused8) {
                        m75Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw j5dVar;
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
