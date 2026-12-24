package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class bg9 extends idd {
    public boolean b;
    public gdd c;
    public final ArrayList d;
    public final ah8 e;
    public final Object f;
    public Timer h;
    public xz3 n;
    public short r;
    public boolean s;

    public bg9(cdd cddVar) {
        super("ReadingThread", cddVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = cddVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            ddd dddVar = new ddd(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            sl4 sl4Var = this.a.d;
            sl4Var.e(dddVar);
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    ha5Var.getClass();
                }
            }
        }
        cdd cddVar = this.a;
        gdd gddVar = this.c;
        synchronized (cddVar.g) {
            cddVar.q = true;
            cddVar.s = gddVar;
            if (cddVar.r) {
                cddVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ha5 ha5Var = (ha5) obj;
            try {
                try {
                    ha5Var.getClass();
                } catch (Throwable unused) {
                    ha5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        cdd cddVar = this.a;
        cddVar.getClass();
        sl4 sl4Var = cddVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = co7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.b((cdd) sl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    ha5Var.getClass();
                }
            }
        } catch (Throwable th) {
            cddVar.d.e(new ddd(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) sl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ha5 ha5Var2 = (ha5) obj2;
                try {
                    try {
                        ha5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    ha5Var2.getClass();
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
            xz3 xz3Var = this.n;
            if (xz3Var != null) {
                xz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (ddd e) {
            cdd cddVar = this.a;
            cddVar.d.e(e);
            ArrayList arrayList = (ArrayList) cddVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.getClass();
                    } catch (Throwable unused) {
                        ha5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            cddVar.g(gdd.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(gdd gddVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ha5 ha5Var = (ha5) obj;
            try {
                try {
                    ha5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                ha5Var.getClass();
            }
        }
        int i3 = gddVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            mb9 mb9Var = this.a.b;
                            this.c = gddVar;
                            synchronized (mb9Var) {
                                int i4 = mb9Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    mb9Var.b = 4;
                                    if (mb9Var.c == 1) {
                                        mb9Var.c = 2;
                                    }
                                    this.a.g(gddVar);
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                this.a.d.f();
                            }
                            ArrayList arrayList2 = (ArrayList) this.a.d.u();
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj2 = arrayList2.get(i5);
                                i5++;
                                ha5 ha5Var2 = (ha5) obj2;
                                try {
                                    try {
                                        ha5Var2.getClass();
                                    } catch (Throwable unused3) {
                                        ha5Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            cdd cddVar = this.a;
                            ArrayList arrayList3 = (ArrayList) cddVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                ha5 ha5Var3 = (ha5) obj3;
                                try {
                                    try {
                                        ha5Var3.getClass();
                                    } catch (Throwable unused5) {
                                        ha5Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = gddVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            cddVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                ha5 ha5Var4 = (ha5) obj5;
                                try {
                                    try {
                                        ha5Var4.getClass();
                                    } catch (Throwable unused7) {
                                        ha5Var4.getClass();
                                    }
                                } catch (Throwable unused8) {
                                }
                            }
                            break;
                    }
                } else {
                    ArrayList arrayList5 = (ArrayList) this.a.d.u();
                    int size5 = arrayList5.size();
                    while (i < size5) {
                        Object obj6 = arrayList5.get(i);
                        i++;
                        ha5 ha5Var5 = (ha5) obj6;
                        try {
                            try {
                                ha5Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            ha5Var5.getClass();
                        }
                    }
                    if (!gddVar.a) {
                        this.d.add(gddVar);
                    } else {
                        byte[] bArr3 = gddVar.g;
                        if (this.e != null && gddVar.b) {
                            e(bArr3);
                        }
                        b();
                    }
                }
            } else {
                ArrayList arrayList6 = (ArrayList) this.a.d.u();
                int size6 = arrayList6.size();
                while (i < size6) {
                    Object obj7 = arrayList6.get(i);
                    i++;
                    ha5 ha5Var6 = (ha5) obj7;
                    try {
                        try {
                            ha5Var6.getClass();
                        } catch (Throwable unused11) {
                            ha5Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!gddVar.a) {
                    this.d.add(gddVar);
                } else {
                    byte[] bArr4 = gddVar.g;
                    if (this.e != null && gddVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        cdd cddVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) cddVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            ha5 ha5Var7 = (ha5) obj8;
            try {
                try {
                    ha5Var7.getClass();
                } catch (Throwable unused13) {
                    ha5Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(gddVar);
        if (gddVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((gdd) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                ddd dddVar = new ddd(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.e(dddVar);
                ArrayList arrayList9 = (ArrayList) cddVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    ha5 ha5Var8 = (ha5) obj10;
                    try {
                        try {
                            ha5Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        ha5Var8.getClass();
                    }
                }
                cddVar2.g(gdd.a(1009, dddVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((gdd) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((gdd) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg9.g():void");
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
            xz3 xz3Var = this.n;
            if (xz3Var != null) {
                xz3Var.cancel();
                this.n = null;
            }
            this.n = new xz3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(gdd gddVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = gddVar.e) == 1 || i == 2)) || !gddVar.b) {
            if (!gddVar.c) {
                if (!gddVar.d) {
                    int i2 = gddVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(gddVar.e);
                                throw new ddd(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!gddVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!gddVar.a) {
                                throw new ddd(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = gddVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new ddd(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new ddd(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = gddVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new ddd(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new ddd(30, "A frame from the server is masked.");
                }
                throw new ddd(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new ddd(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new ddd(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
