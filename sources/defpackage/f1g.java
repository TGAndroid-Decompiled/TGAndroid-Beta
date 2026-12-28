package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class f1g extends pwf {
    public final LinkedList b;
    public final gf8 c;
    public boolean d;
    public nwf e;
    public boolean f;

    public f1g(jwf jwfVar) {
        super("WritingThread", jwfVar, 2);
        this.b = new LinkedList();
        this.c = jwfVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            kwf kwfVar = new kwf(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            sm4 sm4Var = this.a.d;
            sm4Var.e(kwfVar);
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    mb5Var.getClass();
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
            kwf kwfVar = new kwf(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            sm4 sm4Var = this.a.d;
            sm4Var.e(kwfVar);
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.getClass();
                    } catch (Throwable unused) {
                        mb5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw kwfVar;
        }
    }

    public final void c() {
        boolean z;
        jwf jwfVar = this.a;
        synchronized (jwfVar.g) {
            jwfVar.p = true;
            z = jwfVar.o;
        }
        jwfVar.a();
        if (z) {
            jwfVar.f();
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
                    } catch (kwf unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (kwf unused3) {
                return;
            }
        }
    }

    public final void d() {
        jwf jwfVar = this.a;
        nwf nwfVar = this.e;
        synchronized (jwfVar.g) {
            jwfVar.r = true;
            jwfVar.t = nwfVar;
            if (!jwfVar.q) {
                return;
            }
            jwfVar.d();
        }
    }

    public final void e(nwf nwfVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = nwfVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = nwfVar.e;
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
                    int i4 = ((nwf) it.next()).e;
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
                linkedList.add(i3, nwfVar);
            } else {
                this.b.addLast(nwfVar);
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

    public final void g(nwf nwfVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        gf8 gf8Var = this.c;
        boolean z = true;
        if (gf8Var != null && (((i = nwfVar.e) == 1 || i == 2) && nwfVar.a && !nwfVar.b && (bArr = nwfVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = gf8Var.b(bArr);
            } catch (kwf unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                nwfVar.c(bArr2);
                nwfVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            mb5 mb5Var = (mb5) obj;
            try {
                try {
                    mb5Var.getClass();
                } catch (Throwable unused2) {
                    mb5Var.getClass();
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
                mb5 mb5Var2 = (mb5) obj2;
                try {
                    try {
                        mb5Var2.getClass();
                    } catch (Throwable unused4) {
                        mb5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = nwfVar.e;
        if (i4 == 8) {
            this.e = nwfVar;
        }
        if (i4 == 8) {
            b99 b99Var = this.a.b;
            synchronized (b99Var) {
                int i5 = b99Var.b;
                if (i5 != 4 && i5 != 5) {
                    b99Var.b = 4;
                    if (b99Var.c == 1) {
                        b99Var.c = 3;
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
            this.a.i.a(nwfVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                mb5 mb5Var3 = (mb5) obj3;
                try {
                    try {
                        mb5Var3.getClass();
                    } catch (Throwable unused6) {
                        mb5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            kwf kwfVar = new kwf(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            sm4 sm4Var = this.a.d;
            sm4Var.e(kwfVar);
            ArrayList arrayList4 = (ArrayList) sm4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                mb5 mb5Var4 = (mb5) obj4;
                try {
                    try {
                        mb5Var4.getClass();
                    } catch (Throwable unused8) {
                        mb5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw kwfVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1g.h(boolean):void");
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
