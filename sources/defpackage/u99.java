package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class u99 extends q4d {
    public boolean b;
    public o4d c;
    public final ArrayList d;
    public final db8 e;
    public final Object f;
    public Timer h;
    public ey3 n;
    public short r;
    public boolean s;

    public u99(k4d k4dVar) {
        super("ReadingThread", k4dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = k4dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            l4d l4dVar = new l4d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            wj4 wj4Var = this.a.d;
            wj4Var.f(l4dVar);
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
        k4d k4dVar = this.a;
        o4d o4dVar = this.c;
        synchronized (k4dVar.g) {
            k4dVar.q = true;
            k4dVar.s = o4dVar;
            if (k4dVar.r) {
                k4dVar.d();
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
        k4d k4dVar = this.a;
        k4dVar.getClass();
        wj4 wj4Var = k4dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = tj7.a;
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
                        q65Var.b((k4d) wj4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    q65Var.getClass();
                }
            }
        } catch (Throwable th) {
            k4dVar.d.f(new l4d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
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
        } catch (l4d e) {
            k4d k4dVar = this.a;
            k4dVar.d.f(e);
            ArrayList arrayList = (ArrayList) k4dVar.d.u();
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
            k4dVar.g(o4d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(o4d o4dVar) {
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
        int i3 = o4dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            e59 e59Var = this.a.b;
                            this.c = o4dVar;
                            synchronized (e59Var) {
                                int i4 = e59Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    e59Var.b = 4;
                                    if (e59Var.c == 1) {
                                        e59Var.c = 2;
                                    }
                                    this.a.g(o4dVar);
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
                            k4d k4dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) k4dVar.d.u();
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
                            byte[] bArr2 = o4dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            k4dVar.g(obj4);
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
                    if (!o4dVar.a) {
                        this.d.add(o4dVar);
                    } else {
                        byte[] bArr3 = o4dVar.g;
                        if (this.e != null && o4dVar.b) {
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
                if (!o4dVar.a) {
                    this.d.add(o4dVar);
                } else {
                    byte[] bArr4 = o4dVar.g;
                    if (this.e != null && o4dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        k4d k4dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) k4dVar2.d.u();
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
        arrayList7.add(o4dVar);
        if (o4dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((o4d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                l4d l4dVar = new l4d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.f(l4dVar);
                ArrayList arrayList9 = (ArrayList) k4dVar2.d.u();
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
                k4dVar2.g(o4d.a(1009, l4dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((o4d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((o4d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u99.g():void");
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

    public final void j(o4d o4dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = o4dVar.e) == 1 || i == 2)) || !o4dVar.b) {
            if (!o4dVar.c) {
                if (!o4dVar.d) {
                    int i2 = o4dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(o4dVar.e);
                                throw new l4d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!o4dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!o4dVar.a) {
                                throw new l4d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = o4dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new l4d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new l4d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = o4dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new l4d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new l4d(30, "A frame from the server is masked.");
                }
                throw new l4d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new l4d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new l4d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
