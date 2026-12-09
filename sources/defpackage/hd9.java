package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class hd9 extends e8d {
    public boolean b;
    public c8d c;
    public final ArrayList d;
    public final ne8 e;
    public final Object f;
    public Timer h;
    public iz3 n;
    public short r;
    public boolean s;

    public hd9(y7d y7dVar) {
        super("ReadingThread", y7dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = y7dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            z7d z7dVar = new z7d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            hl4 hl4Var = this.a.d;
            hl4Var.d(z7dVar);
            ArrayList arrayList = (ArrayList) hl4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        f95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    f95Var.getClass();
                }
            }
        }
        y7d y7dVar = this.a;
        c8d c8dVar = this.c;
        synchronized (y7dVar.g) {
            y7dVar.q = true;
            y7dVar.s = c8dVar;
            if (y7dVar.r) {
                y7dVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.s();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f95 f95Var = (f95) obj;
            try {
                try {
                    f95Var.getClass();
                } catch (Throwable unused) {
                    f95Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        y7d y7dVar = this.a;
        y7dVar.getClass();
        hl4 hl4Var = y7dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = km7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) hl4Var.s();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        f95Var.b((y7d) hl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    f95Var.getClass();
                }
            }
        } catch (Throwable th) {
            y7dVar.d.d(new z7d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) hl4Var.s();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                f95 f95Var2 = (f95) obj2;
                try {
                    try {
                        f95Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    f95Var2.getClass();
                }
            }
        }
    }

    public final void d() {
        synchronized (this.f) {
            Timer timer = this.h;
            if (timer != null) {
                timer.cancel();
                this.h = null;
            }
            iz3 iz3Var = this.n;
            if (iz3Var != null) {
                iz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (z7d e) {
            y7d y7dVar = this.a;
            y7dVar.d.d(e);
            ArrayList arrayList = (ArrayList) y7dVar.d.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        f95Var.getClass();
                    } catch (Throwable unused) {
                        f95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            y7dVar.g(c8d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(c8d c8dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.s();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            f95 f95Var = (f95) obj;
            try {
                try {
                    f95Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                f95Var.getClass();
            }
        }
        int i3 = c8dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            t89 t89Var = this.a.b;
                            this.c = c8dVar;
                            synchronized (t89Var) {
                                int i4 = t89Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    t89Var.b = 4;
                                    if (t89Var.c == 1) {
                                        t89Var.c = 2;
                                    }
                                    this.a.g(c8dVar);
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                this.a.d.f();
                            }
                            ArrayList arrayList2 = (ArrayList) this.a.d.s();
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj2 = arrayList2.get(i5);
                                i5++;
                                f95 f95Var2 = (f95) obj2;
                                try {
                                    try {
                                        f95Var2.getClass();
                                    } catch (Throwable unused3) {
                                        f95Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            y7d y7dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) y7dVar.d.s();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                f95 f95Var3 = (f95) obj3;
                                try {
                                    try {
                                        f95Var3.getClass();
                                    } catch (Throwable unused5) {
                                        f95Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = c8dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            y7dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.s();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                f95 f95Var4 = (f95) obj5;
                                try {
                                    try {
                                        f95Var4.getClass();
                                    } catch (Throwable unused7) {
                                        f95Var4.getClass();
                                    }
                                } catch (Throwable unused8) {
                                }
                            }
                            break;
                    }
                } else {
                    ArrayList arrayList5 = (ArrayList) this.a.d.s();
                    int size5 = arrayList5.size();
                    while (i < size5) {
                        Object obj6 = arrayList5.get(i);
                        i++;
                        f95 f95Var5 = (f95) obj6;
                        try {
                            try {
                                f95Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            f95Var5.getClass();
                        }
                    }
                    if (!c8dVar.a) {
                        this.d.add(c8dVar);
                    } else {
                        byte[] bArr3 = c8dVar.g;
                        if (this.e != null && c8dVar.b) {
                            e(bArr3);
                        }
                        b();
                    }
                }
            } else {
                ArrayList arrayList6 = (ArrayList) this.a.d.s();
                int size6 = arrayList6.size();
                while (i < size6) {
                    Object obj7 = arrayList6.get(i);
                    i++;
                    f95 f95Var6 = (f95) obj7;
                    try {
                        try {
                            f95Var6.getClass();
                        } catch (Throwable unused11) {
                            f95Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!c8dVar.a) {
                    this.d.add(c8dVar);
                } else {
                    byte[] bArr4 = c8dVar.g;
                    if (this.e != null && c8dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        y7d y7dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) y7dVar2.d.s();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            f95 f95Var7 = (f95) obj8;
            try {
                try {
                    f95Var7.getClass();
                } catch (Throwable unused13) {
                    f95Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(c8dVar);
        if (c8dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((c8d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                z7d z7dVar = new z7d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(z7dVar);
                ArrayList arrayList9 = (ArrayList) y7dVar2.d.s();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    f95 f95Var8 = (f95) obj10;
                    try {
                        try {
                            f95Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        f95Var8.getClass();
                    }
                }
                y7dVar2.g(c8d.a(1009, z7dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((c8d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((c8d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd9.g():void");
    }

    public final void h() {
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            interrupt();
            this.r = (short) 10000;
            i();
        }
    }

    public final void i() {
        synchronized (this.f) {
            Timer timer = this.h;
            if (timer != null) {
                timer.cancel();
                this.h = null;
            }
            iz3 iz3Var = this.n;
            if (iz3Var != null) {
                iz3Var.cancel();
                this.n = null;
            }
            this.n = new iz3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(c8d c8dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = c8dVar.e) == 1 || i == 2)) || !c8dVar.b) {
            if (!c8dVar.c) {
                if (!c8dVar.d) {
                    int i2 = c8dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(c8dVar.e);
                                throw new z7d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!c8dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!c8dVar.a) {
                                throw new z7d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = c8dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new z7d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new z7d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = c8dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new z7d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new z7d(30, "A frame from the server is masked.");
                }
                throw new z7d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new z7d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new z7d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
