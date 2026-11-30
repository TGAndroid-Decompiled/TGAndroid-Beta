package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class q89 extends l3d {
    public boolean b;
    public j3d c;
    public final ArrayList d;
    public final y98 e;
    public final Object f;
    public Timer h;
    public hx3 n;
    public short r;
    public boolean s;

    public q89(f3d f3dVar) {
        super("ReadingThread", f3dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = f3dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            g3d g3dVar = new g3d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            zi4 zi4Var = this.a.d;
            zi4Var.d(g3dVar);
            ArrayList arrayList = (ArrayList) zi4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        t55Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    t55Var.getClass();
                }
            }
        }
        f3d f3dVar = this.a;
        j3d j3dVar = this.c;
        synchronized (f3dVar.g) {
            f3dVar.q = true;
            f3dVar.s = j3dVar;
            if (f3dVar.r) {
                f3dVar.d();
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
            t55 t55Var = (t55) obj;
            try {
                try {
                    t55Var.getClass();
                } catch (Throwable unused) {
                    t55Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        f3d f3dVar = this.a;
        f3dVar.getClass();
        zi4 zi4Var = f3dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = si7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) zi4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        t55Var.b((f3d) zi4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    t55Var.getClass();
                }
            }
        } catch (Throwable th) {
            f3dVar.d.d(new g3d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) zi4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                t55 t55Var2 = (t55) obj2;
                try {
                    try {
                        t55Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    t55Var2.getClass();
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
            hx3 hx3Var = this.n;
            if (hx3Var != null) {
                hx3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (g3d e) {
            f3d f3dVar = this.a;
            f3dVar.d.d(e);
            ArrayList arrayList = (ArrayList) f3dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        t55Var.getClass();
                    } catch (Throwable unused) {
                        t55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            f3dVar.g(j3d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(j3d j3dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            t55 t55Var = (t55) obj;
            try {
                try {
                    t55Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                t55Var.getClass();
            }
        }
        int i3 = j3dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            a49 a49Var = this.a.b;
                            this.c = j3dVar;
                            synchronized (a49Var) {
                                int i4 = a49Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    a49Var.b = 4;
                                    if (a49Var.c == 1) {
                                        a49Var.c = 2;
                                    }
                                    this.a.g(j3dVar);
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                this.a.d.e();
                            }
                            ArrayList arrayList2 = (ArrayList) this.a.d.u();
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj2 = arrayList2.get(i5);
                                i5++;
                                t55 t55Var2 = (t55) obj2;
                                try {
                                    try {
                                        t55Var2.getClass();
                                    } catch (Throwable unused3) {
                                        t55Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            f3d f3dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) f3dVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                t55 t55Var3 = (t55) obj3;
                                try {
                                    try {
                                        t55Var3.getClass();
                                    } catch (Throwable unused5) {
                                        t55Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = j3dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            f3dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                t55 t55Var4 = (t55) obj5;
                                try {
                                    try {
                                        t55Var4.getClass();
                                    } catch (Throwable unused7) {
                                        t55Var4.getClass();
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
                        t55 t55Var5 = (t55) obj6;
                        try {
                            try {
                                t55Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            t55Var5.getClass();
                        }
                    }
                    if (!j3dVar.a) {
                        this.d.add(j3dVar);
                    } else {
                        byte[] bArr3 = j3dVar.g;
                        if (this.e != null && j3dVar.b) {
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
                    t55 t55Var6 = (t55) obj7;
                    try {
                        try {
                            t55Var6.getClass();
                        } catch (Throwable unused11) {
                            t55Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!j3dVar.a) {
                    this.d.add(j3dVar);
                } else {
                    byte[] bArr4 = j3dVar.g;
                    if (this.e != null && j3dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        f3d f3dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) f3dVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            t55 t55Var7 = (t55) obj8;
            try {
                try {
                    t55Var7.getClass();
                } catch (Throwable unused13) {
                    t55Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(j3dVar);
        if (j3dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((j3d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                g3d g3dVar = new g3d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(g3dVar);
                ArrayList arrayList9 = (ArrayList) f3dVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    t55 t55Var8 = (t55) obj10;
                    try {
                        try {
                            t55Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        t55Var8.getClass();
                    }
                }
                f3dVar2.g(j3d.a(1009, g3dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((j3d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((j3d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q89.g():void");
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
            hx3 hx3Var = this.n;
            if (hx3Var != null) {
                hx3Var.cancel();
                this.n = null;
            }
            this.n = new hx3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(j3d j3dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = j3dVar.e) == 1 || i == 2)) || !j3dVar.b) {
            if (!j3dVar.c) {
                if (!j3dVar.d) {
                    int i2 = j3dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(j3dVar.e);
                                throw new g3d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!j3dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!j3dVar.a) {
                                throw new g3d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = j3dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new g3d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new g3d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = j3dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new g3d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new g3d(30, "A frame from the server is masked.");
                }
                throw new g3d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new g3d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new g3d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
