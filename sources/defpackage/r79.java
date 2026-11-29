package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class r79 extends e2d {
    public boolean b;
    public c2d c;
    public final ArrayList d;
    public final c98 e;
    public final Object f;
    public Timer h;
    public by3 n;
    public short r;
    public boolean s;

    public r79(y1d y1dVar) {
        super("ReadingThread", y1dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = y1dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            z1d z1dVar = new z1d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            bj4 bj4Var = this.a.d;
            bj4Var.d(z1dVar);
            ArrayList arrayList = (ArrayList) bj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        l55Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    l55Var.getClass();
                }
            }
        }
        y1d y1dVar = this.a;
        c2d c2dVar = this.c;
        synchronized (y1dVar.g) {
            y1dVar.q = true;
            y1dVar.s = c2dVar;
            if (y1dVar.r) {
                y1dVar.d();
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
            l55 l55Var = (l55) obj;
            try {
                try {
                    l55Var.getClass();
                } catch (Throwable unused) {
                    l55Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        y1d y1dVar = this.a;
        y1dVar.getClass();
        bj4 bj4Var = y1dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = li7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) bj4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        l55Var.b((y1d) bj4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    l55Var.getClass();
                }
            }
        } catch (Throwable th) {
            y1dVar.d.d(new z1d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) bj4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                l55 l55Var2 = (l55) obj2;
                try {
                    try {
                        l55Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    l55Var2.getClass();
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
            by3 by3Var = this.n;
            if (by3Var != null) {
                by3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (z1d e) {
            y1d y1dVar = this.a;
            y1dVar.d.d(e);
            ArrayList arrayList = (ArrayList) y1dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        l55Var.getClass();
                    } catch (Throwable unused) {
                        l55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            y1dVar.g(c2d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(c2d c2dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            l55 l55Var = (l55) obj;
            try {
                try {
                    l55Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                l55Var.getClass();
            }
        }
        int i3 = c2dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            b39 b39Var = this.a.b;
                            this.c = c2dVar;
                            synchronized (b39Var) {
                                int i4 = b39Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    b39Var.b = 4;
                                    if (b39Var.c == 1) {
                                        b39Var.c = 2;
                                    }
                                    this.a.g(c2dVar);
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
                                l55 l55Var2 = (l55) obj2;
                                try {
                                    try {
                                        l55Var2.getClass();
                                    } catch (Throwable unused3) {
                                        l55Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            y1d y1dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) y1dVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                l55 l55Var3 = (l55) obj3;
                                try {
                                    try {
                                        l55Var3.getClass();
                                    } catch (Throwable unused5) {
                                        l55Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = c2dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            y1dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                l55 l55Var4 = (l55) obj5;
                                try {
                                    try {
                                        l55Var4.getClass();
                                    } catch (Throwable unused7) {
                                        l55Var4.getClass();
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
                        l55 l55Var5 = (l55) obj6;
                        try {
                            try {
                                l55Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            l55Var5.getClass();
                        }
                    }
                    if (!c2dVar.a) {
                        this.d.add(c2dVar);
                    } else {
                        byte[] bArr3 = c2dVar.g;
                        if (this.e != null && c2dVar.b) {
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
                    l55 l55Var6 = (l55) obj7;
                    try {
                        try {
                            l55Var6.getClass();
                        } catch (Throwable unused11) {
                            l55Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!c2dVar.a) {
                    this.d.add(c2dVar);
                } else {
                    byte[] bArr4 = c2dVar.g;
                    if (this.e != null && c2dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        y1d y1dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) y1dVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            l55 l55Var7 = (l55) obj8;
            try {
                try {
                    l55Var7.getClass();
                } catch (Throwable unused13) {
                    l55Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(c2dVar);
        if (c2dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((c2d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                z1d z1dVar = new z1d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(z1dVar);
                ArrayList arrayList9 = (ArrayList) y1dVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    l55 l55Var8 = (l55) obj10;
                    try {
                        try {
                            l55Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        l55Var8.getClass();
                    }
                }
                y1dVar2.g(c2d.a(1009, z1dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((c2d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((c2d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r79.g():void");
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
            by3 by3Var = this.n;
            if (by3Var != null) {
                by3Var.cancel();
                this.n = null;
            }
            this.n = new by3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(c2d c2dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = c2dVar.e) == 1 || i == 2)) || !c2dVar.b) {
            if (!c2dVar.c) {
                if (!c2dVar.d) {
                    int i2 = c2dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(c2dVar.e);
                                throw new z1d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!c2dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!c2dVar.a) {
                                throw new z1d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = c2dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new z1d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new z1d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = c2dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new z1d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new z1d(30, "A frame from the server is masked.");
                }
                throw new z1d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new z1d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new z1d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
