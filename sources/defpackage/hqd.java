package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class hqd extends rld {
    public final LinkedList b;
    public final om8 c;
    public boolean d;
    public pld e;
    public boolean f;

    public hqd(lld lldVar) {
        super("WritingThread", lldVar, 2);
        this.b = new LinkedList();
        this.c = lldVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            mld mldVar = new mld(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            tq4 tq4Var = this.a.d;
            tq4Var.d(mldVar);
            ArrayList arrayList = (ArrayList) tq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        uf5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    uf5Var.getClass();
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
            mld mldVar = new mld(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            tq4 tq4Var = this.a.d;
            tq4Var.d(mldVar);
            ArrayList arrayList = (ArrayList) tq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        uf5Var.getClass();
                    } catch (Throwable unused) {
                        uf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw mldVar;
        }
    }

    public final void c() {
        boolean z;
        lld lldVar = this.a;
        synchronized (lldVar.g) {
            lldVar.p = true;
            z = lldVar.o;
        }
        lldVar.a();
        if (z) {
            lldVar.f();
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
                    } catch (mld unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (mld unused3) {
                return;
            }
        }
    }

    public final void d() {
        lld lldVar = this.a;
        pld pldVar = this.e;
        synchronized (lldVar.g) {
            lldVar.r = true;
            lldVar.t = pldVar;
            if (!lldVar.q) {
                return;
            }
            lldVar.d();
        }
    }

    public final void e(pld pldVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = pldVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = pldVar.e;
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
                    int i4 = ((pld) it.next()).e;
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
                linkedList.add(i3, pldVar);
            } else {
                this.b.addLast(pldVar);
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

    public final void g(pld pldVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        om8 om8Var = this.c;
        boolean z = true;
        if (om8Var != null && (((i = pldVar.e) == 1 || i == 2) && pldVar.a && !pldVar.b && (bArr = pldVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = om8Var.b(bArr);
            } catch (mld unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                pldVar.c(bArr2);
                pldVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            uf5 uf5Var = (uf5) obj;
            try {
                try {
                    uf5Var.getClass();
                } catch (Throwable unused2) {
                    uf5Var.getClass();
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
                uf5 uf5Var2 = (uf5) obj2;
                try {
                    try {
                        uf5Var2.getClass();
                    } catch (Throwable unused4) {
                        uf5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = pldVar.e;
        if (i4 == 8) {
            this.e = pldVar;
        }
        if (i4 == 8) {
            gh9 gh9Var = this.a.b;
            synchronized (gh9Var) {
                int i5 = gh9Var.b;
                if (i5 != 4 && i5 != 5) {
                    gh9Var.b = 4;
                    if (gh9Var.c == 1) {
                        gh9Var.c = 3;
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
            this.a.i.a(pldVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.r();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                uf5 uf5Var3 = (uf5) obj3;
                try {
                    try {
                        uf5Var3.getClass();
                    } catch (Throwable unused6) {
                        uf5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            mld mldVar = new mld(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            tq4 tq4Var = this.a.d;
            tq4Var.d(mldVar);
            ArrayList arrayList4 = (ArrayList) tq4Var.r();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                uf5 uf5Var4 = (uf5) obj4;
                try {
                    try {
                        uf5Var4.getClass();
                    } catch (Throwable unused8) {
                        uf5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw mldVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hqd.h(boolean):void");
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
