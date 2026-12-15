package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class de9 extends z9d {
    public boolean b;
    public x9d c;
    public final ArrayList d;
    public final jf8 e;
    public final Object f;
    public Timer h;
    public wz3 n;
    public short r;
    public boolean s;

    public de9(t9d t9dVar) {
        super("ReadingThread", t9dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = t9dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            u9d u9dVar = new u9d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            vl4 vl4Var = this.a.d;
            vl4Var.d(u9dVar);
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    x95Var.getClass();
                }
            }
        }
        t9d t9dVar = this.a;
        x9d x9dVar = this.c;
        synchronized (t9dVar.g) {
            t9dVar.q = true;
            t9dVar.s = x9dVar;
            if (t9dVar.r) {
                t9dVar.d();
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
            x95 x95Var = (x95) obj;
            try {
                try {
                    x95Var.getClass();
                } catch (Throwable unused) {
                    x95Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        t9d t9dVar = this.a;
        t9dVar.getClass();
        vl4 vl4Var = t9dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = xm7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.b((t9d) vl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    x95Var.getClass();
                }
            }
        } catch (Throwable th) {
            t9dVar.d.d(new u9d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) vl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                x95 x95Var2 = (x95) obj2;
                try {
                    try {
                        x95Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    x95Var2.getClass();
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
            wz3 wz3Var = this.n;
            if (wz3Var != null) {
                wz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (u9d e) {
            t9d t9dVar = this.a;
            t9dVar.d.d(e);
            ArrayList arrayList = (ArrayList) t9dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.getClass();
                    } catch (Throwable unused) {
                        x95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            t9dVar.g(x9d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(x9d x9dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            x95 x95Var = (x95) obj;
            try {
                try {
                    x95Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                x95Var.getClass();
            }
        }
        int i3 = x9dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            o99 o99Var = this.a.b;
                            this.c = x9dVar;
                            synchronized (o99Var) {
                                int i4 = o99Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    o99Var.b = 4;
                                    if (o99Var.c == 1) {
                                        o99Var.c = 2;
                                    }
                                    this.a.g(x9dVar);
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
                                x95 x95Var2 = (x95) obj2;
                                try {
                                    try {
                                        x95Var2.getClass();
                                    } catch (Throwable unused3) {
                                        x95Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            t9d t9dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) t9dVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                x95 x95Var3 = (x95) obj3;
                                try {
                                    try {
                                        x95Var3.getClass();
                                    } catch (Throwable unused5) {
                                        x95Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = x9dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            t9dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                x95 x95Var4 = (x95) obj5;
                                try {
                                    try {
                                        x95Var4.getClass();
                                    } catch (Throwable unused7) {
                                        x95Var4.getClass();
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
                        x95 x95Var5 = (x95) obj6;
                        try {
                            try {
                                x95Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            x95Var5.getClass();
                        }
                    }
                    if (!x9dVar.a) {
                        this.d.add(x9dVar);
                    } else {
                        byte[] bArr3 = x9dVar.g;
                        if (this.e != null && x9dVar.b) {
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
                    x95 x95Var6 = (x95) obj7;
                    try {
                        try {
                            x95Var6.getClass();
                        } catch (Throwable unused11) {
                            x95Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!x9dVar.a) {
                    this.d.add(x9dVar);
                } else {
                    byte[] bArr4 = x9dVar.g;
                    if (this.e != null && x9dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        t9d t9dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) t9dVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            x95 x95Var7 = (x95) obj8;
            try {
                try {
                    x95Var7.getClass();
                } catch (Throwable unused13) {
                    x95Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(x9dVar);
        if (x9dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((x9d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                u9d u9dVar = new u9d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(u9dVar);
                ArrayList arrayList9 = (ArrayList) t9dVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    x95 x95Var8 = (x95) obj10;
                    try {
                        try {
                            x95Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        x95Var8.getClass();
                    }
                }
                t9dVar2.g(x9d.a(1009, u9dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((x9d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((x9d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de9.g():void");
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
            wz3 wz3Var = this.n;
            if (wz3Var != null) {
                wz3Var.cancel();
                this.n = null;
            }
            this.n = new wz3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(x9d x9dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = x9dVar.e) == 1 || i == 2)) || !x9dVar.b) {
            if (!x9dVar.c) {
                if (!x9dVar.d) {
                    int i2 = x9dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(x9dVar.e);
                                throw new u9d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!x9dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!x9dVar.a) {
                                throw new u9d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = x9dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new u9d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new u9d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = x9dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new u9d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new u9d(30, "A frame from the server is masked.");
                }
                throw new u9d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new u9d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new u9d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
