package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class bpd extends kkd {
    public final LinkedList b;
    public final cm8 c;
    public boolean d;
    public ikd e;
    public boolean f;

    public bpd(ekd ekdVar) {
        super("WritingThread", ekdVar, 2);
        this.b = new LinkedList();
        this.c = ekdVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            fkd fkdVar = new fkd(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            pp4 pp4Var = this.a.d;
            pp4Var.d(fkdVar);
            ArrayList arrayList = (ArrayList) pp4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        oe5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    oe5Var.getClass();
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
            fkd fkdVar = new fkd(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            pp4 pp4Var = this.a.d;
            pp4Var.d(fkdVar);
            ArrayList arrayList = (ArrayList) pp4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        oe5Var.getClass();
                    } catch (Throwable unused) {
                        oe5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw fkdVar;
        }
    }

    public final void c() {
        boolean z;
        ekd ekdVar = this.a;
        synchronized (ekdVar.g) {
            ekdVar.p = true;
            z = ekdVar.o;
        }
        ekdVar.a();
        if (z) {
            ekdVar.f();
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
                    } catch (fkd unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (fkd unused3) {
                return;
            }
        }
    }

    public final void d() {
        ekd ekdVar = this.a;
        ikd ikdVar = this.e;
        synchronized (ekdVar.g) {
            ekdVar.r = true;
            ekdVar.t = ikdVar;
            if (!ekdVar.q) {
                return;
            }
            ekdVar.d();
        }
    }

    public final void e(ikd ikdVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = ikdVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = ikdVar.e;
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
                    int i4 = ((ikd) it.next()).e;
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
                linkedList.add(i3, ikdVar);
            } else {
                this.b.addLast(ikdVar);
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

    public final void g(ikd ikdVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        cm8 cm8Var = this.c;
        boolean z = true;
        if (cm8Var != null && (((i = ikdVar.e) == 1 || i == 2) && ikdVar.a && !ikdVar.b && (bArr = ikdVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = cm8Var.b(bArr);
            } catch (fkd unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                ikdVar.c(bArr2);
                ikdVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            oe5 oe5Var = (oe5) obj;
            try {
                try {
                    oe5Var.getClass();
                } catch (Throwable unused2) {
                    oe5Var.getClass();
                }
            } catch (Throwable unused3) {
            }
        }
        if (this.e != null) {
            ArrayList arrayList2 = (ArrayList) this.a.d.r();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                oe5 oe5Var2 = (oe5) obj2;
                try {
                    try {
                        oe5Var2.getClass();
                    } catch (Throwable unused4) {
                        oe5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = ikdVar.e;
        if (i4 == 8) {
            this.e = ikdVar;
        }
        if (i4 == 8) {
            mg9 mg9Var = this.a.b;
            synchronized (mg9Var) {
                int i5 = mg9Var.b;
                if (i5 != 4 && i5 != 5) {
                    mg9Var.b = 4;
                    if (mg9Var.c == 1) {
                        mg9Var.c = 3;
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
            this.a.i.a(ikdVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.r();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                oe5 oe5Var3 = (oe5) obj3;
                try {
                    try {
                        oe5Var3.getClass();
                    } catch (Throwable unused6) {
                        oe5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            fkd fkdVar = new fkd(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            pp4 pp4Var = this.a.d;
            pp4Var.d(fkdVar);
            ArrayList arrayList4 = (ArrayList) pp4Var.r();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                oe5 oe5Var4 = (oe5) obj4;
                try {
                    try {
                        oe5Var4.getClass();
                    } catch (Throwable unused8) {
                        oe5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw fkdVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bpd.h(boolean):void");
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
