package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class q99 extends l4d {
    public boolean b;
    public j4d c;
    public final ArrayList d;
    public final za8 e;
    public final Object f;
    public Timer h;
    public ey3 n;
    public short r;
    public boolean s;

    public q99(f4d f4dVar) {
        super("ReadingThread", f4dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = f4dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            g4d g4dVar = new g4d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            wj4 wj4Var = this.a.d;
            wj4Var.f(g4dVar);
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    q65Var.getClass();
                }
            }
        }
        f4d f4dVar = this.a;
        j4d j4dVar = this.c;
        synchronized (f4dVar.g) {
            f4dVar.q = true;
            f4dVar.s = j4dVar;
            if (f4dVar.r) {
                f4dVar.d();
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
            q65 q65Var = (q65) obj;
            try {
                try {
                    q65Var.getClass();
                } catch (Throwable unused) {
                    q65Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        f4d f4dVar = this.a;
        f4dVar.getClass();
        wj4 wj4Var = f4dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = sj7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.b((f4d) wj4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    q65Var.getClass();
                }
            }
        } catch (Throwable th) {
            f4dVar.d.f(new g4d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) wj4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                q65 q65Var2 = (q65) obj2;
                try {
                    try {
                        q65Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    q65Var2.getClass();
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
            ey3 ey3Var = this.n;
            if (ey3Var != null) {
                ey3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (g4d e) {
            f4d f4dVar = this.a;
            f4dVar.d.f(e);
            ArrayList arrayList = (ArrayList) f4dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.getClass();
                    } catch (Throwable unused) {
                        q65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            f4dVar.g(j4d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(j4d j4dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            q65 q65Var = (q65) obj;
            try {
                try {
                    q65Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                q65Var.getClass();
            }
        }
        int i3 = j4dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            z49 z49Var = this.a.b;
                            this.c = j4dVar;
                            synchronized (z49Var) {
                                int i4 = z49Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    z49Var.b = 4;
                                    if (z49Var.c == 1) {
                                        z49Var.c = 2;
                                    }
                                    this.a.g(j4dVar);
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                this.a.d.g();
                            }
                            ArrayList arrayList2 = (ArrayList) this.a.d.u();
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj2 = arrayList2.get(i5);
                                i5++;
                                q65 q65Var2 = (q65) obj2;
                                try {
                                    try {
                                        q65Var2.getClass();
                                    } catch (Throwable unused3) {
                                        q65Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            f4d f4dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) f4dVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                q65 q65Var3 = (q65) obj3;
                                try {
                                    try {
                                        q65Var3.getClass();
                                    } catch (Throwable unused5) {
                                        q65Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = j4dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            f4dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                q65 q65Var4 = (q65) obj5;
                                try {
                                    try {
                                        q65Var4.getClass();
                                    } catch (Throwable unused7) {
                                        q65Var4.getClass();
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
                        q65 q65Var5 = (q65) obj6;
                        try {
                            try {
                                q65Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            q65Var5.getClass();
                        }
                    }
                    if (!j4dVar.a) {
                        this.d.add(j4dVar);
                    } else {
                        byte[] bArr3 = j4dVar.g;
                        if (this.e != null && j4dVar.b) {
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
                    q65 q65Var6 = (q65) obj7;
                    try {
                        try {
                            q65Var6.getClass();
                        } catch (Throwable unused11) {
                            q65Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!j4dVar.a) {
                    this.d.add(j4dVar);
                } else {
                    byte[] bArr4 = j4dVar.g;
                    if (this.e != null && j4dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        f4d f4dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) f4dVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            q65 q65Var7 = (q65) obj8;
            try {
                try {
                    q65Var7.getClass();
                } catch (Throwable unused13) {
                    q65Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(j4dVar);
        if (j4dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((j4d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                g4d g4dVar = new g4d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.f(g4dVar);
                ArrayList arrayList9 = (ArrayList) f4dVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    q65 q65Var8 = (q65) obj10;
                    try {
                        try {
                            q65Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        q65Var8.getClass();
                    }
                }
                f4dVar2.g(j4d.a(1009, g4dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((j4d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((j4d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q99.g():void");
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
            ey3 ey3Var = this.n;
            if (ey3Var != null) {
                ey3Var.cancel();
                this.n = null;
            }
            this.n = new ey3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(j4d j4dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = j4dVar.e) == 1 || i == 2)) || !j4dVar.b) {
            if (!j4dVar.c) {
                if (!j4dVar.d) {
                    int i2 = j4dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(j4dVar.e);
                                throw new g4d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!j4dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!j4dVar.a) {
                                throw new g4d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = j4dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new g4d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new g4d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = j4dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new g4d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new g4d(30, "A frame from the server is masked.");
                }
                throw new g4d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new g4d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new g4d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
