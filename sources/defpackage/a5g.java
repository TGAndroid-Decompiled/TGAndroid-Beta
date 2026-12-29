package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public final class a5g extends k0g {
    public final LinkedList b;
    public final yg8 c;
    public boolean d;
    public i0g e;
    public boolean f;

    public a5g(e0g e0gVar) {
        super("WritingThread", e0gVar, 2);
        this.b = new LinkedList();
        this.c = e0gVar.u;
    }

    @Override
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            f0g f0gVar = new f0g(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            tm4 tm4Var = this.a.d;
            tm4Var.e(f0gVar);
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    ob5Var.getClass();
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
            f0g f0gVar = new f0g(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            tm4 tm4Var = this.a.d;
            tm4Var.e(f0gVar);
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.getClass();
                    } catch (Throwable unused) {
                        ob5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw f0gVar;
        }
    }

    public final void c() {
        boolean z;
        e0g e0gVar = this.a;
        synchronized (e0gVar.g) {
            e0gVar.p = true;
            z = e0gVar.o;
        }
        e0gVar.a();
        if (z) {
            e0gVar.f();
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
                    } catch (f0g unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (f0g unused3) {
                return;
            }
        }
    }

    public final void d() {
        e0g e0gVar = this.a;
        i0g i0gVar = this.e;
        synchronized (e0gVar.g) {
            e0gVar.r = true;
            e0gVar.t = i0gVar;
            if (!e0gVar.q) {
                return;
            }
            e0gVar.d();
        }
    }

    public final void e(i0g i0gVar) {
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = i0gVar.e;
                if (8 <= i && i <= 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    this.a.getClass();
                }
            }
            int i2 = i0gVar.e;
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
                    int i4 = ((i0g) it.next()).e;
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
                linkedList.add(i3, i0gVar);
            } else {
                this.b.addLast(i0gVar);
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

    public final void g(i0g i0gVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        yg8 yg8Var = this.c;
        boolean z = true;
        if (yg8Var != null && (((i = i0gVar.e) == 1 || i == 2) && i0gVar.a && !i0gVar.b && (bArr = i0gVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = yg8Var.b(bArr);
            } catch (f0g unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                i0gVar.c(bArr2);
                i0gVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ob5 ob5Var = (ob5) obj;
            try {
                try {
                    ob5Var.getClass();
                } catch (Throwable unused2) {
                    ob5Var.getClass();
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
                ob5 ob5Var2 = (ob5) obj2;
                try {
                    try {
                        ob5Var2.getClass();
                    } catch (Throwable unused4) {
                        ob5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = i0gVar.e;
        if (i4 == 8) {
            this.e = i0gVar;
        }
        if (i4 == 8) {
            ua9 ua9Var = this.a.b;
            synchronized (ua9Var) {
                int i5 = ua9Var.b;
                if (i5 != 4 && i5 != 5) {
                    ua9Var.b = 4;
                    if (ua9Var.c == 1) {
                        ua9Var.c = 3;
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
            this.a.i.a(i0gVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                ob5 ob5Var3 = (ob5) obj3;
                try {
                    try {
                        ob5Var3.getClass();
                    } catch (Throwable unused6) {
                        ob5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            f0g f0gVar = new f0g(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            tm4 tm4Var = this.a.d;
            tm4Var.e(f0gVar);
            ArrayList arrayList4 = (ArrayList) tm4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                ob5 ob5Var4 = (ob5) obj4;
                try {
                    try {
                        ob5Var4.getClass();
                    } catch (Throwable unused8) {
                        ob5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw f0gVar;
        }
    }

    public final void h(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5g.h(boolean):void");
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
