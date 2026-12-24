package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class qrd extends zmd {
    public final LinkedList b;
    public final on8 c;
    public boolean d;
    public xmd e;
    public boolean f;

    public qrd(tmd tmdVar) {
        super("WritingThread", tmdVar, 2);
        this.b = new LinkedList();
        this.c = tmdVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            umd umdVar = new umd(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            vq4 vq4Var = this.a.d;
            vq4Var.d(umdVar);
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    yf5Var.getClass();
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
            umd umdVar = new umd(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            vq4 vq4Var = this.a.d;
            vq4Var.d(umdVar);
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.getClass();
                    } catch (Throwable unused) {
                        yf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw umdVar;
        }
    }

    public final void c() {
        boolean z;
        tmd tmdVar = this.a;
        synchronized (tmdVar.g) {
            tmdVar.p = true;
            z = tmdVar.o;
        }
        tmdVar.a();
        if (z) {
            tmdVar.f();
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
                    } catch (umd unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (umd unused3) {
                return;
            }
        }
    }

    public final void d() {
        tmd tmdVar = this.a;
        xmd xmdVar = this.e;
        synchronized (tmdVar.g) {
            tmdVar.r = true;
            tmdVar.t = xmdVar;
            if (!tmdVar.q) {
                return;
            }
            tmdVar.d();
        }
    }

    public final void e(xmd xmdVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = xmdVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = xmdVar.e;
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
                    int i4 = ((xmd) it.next()).e;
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
                linkedList.add(i3, xmdVar);
            } else {
                this.b.addLast(xmdVar);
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

    public final void g(xmd xmdVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        on8 on8Var = this.c;
        boolean z = true;
        if (on8Var != null && (((i = xmdVar.e) == 1 || i == 2) && xmdVar.a && !xmdVar.b && (bArr = xmdVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = on8Var.b(bArr);
            } catch (umd unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                xmdVar.c(bArr2);
                xmdVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            yf5 yf5Var = (yf5) obj;
            try {
                try {
                    yf5Var.getClass();
                } catch (Throwable unused2) {
                    yf5Var.getClass();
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
                yf5 yf5Var2 = (yf5) obj2;
                try {
                    try {
                        yf5Var2.getClass();
                    } catch (Throwable unused4) {
                        yf5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = xmdVar.e;
        if (i4 == 8) {
            this.e = xmdVar;
        }
        if (i4 == 8) {
            gi9 gi9Var = this.a.b;
            synchronized (gi9Var) {
                int i5 = gi9Var.b;
                if (i5 != 4 && i5 != 5) {
                    gi9Var.b = 4;
                    if (gi9Var.c == 1) {
                        gi9Var.c = 3;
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
            this.a.i.a(xmdVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.r();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                yf5 yf5Var3 = (yf5) obj3;
                try {
                    try {
                        yf5Var3.getClass();
                    } catch (Throwable unused6) {
                        yf5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            umd umdVar = new umd(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            vq4 vq4Var = this.a.d;
            vq4Var.d(umdVar);
            ArrayList arrayList4 = (ArrayList) vq4Var.r();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                yf5 yf5Var4 = (yf5) obj4;
                try {
                    try {
                        yf5Var4.getClass();
                    } catch (Throwable unused8) {
                        yf5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw umdVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qrd.h(boolean):void");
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
