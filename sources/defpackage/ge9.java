package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class ge9 extends dad {
    public boolean b;
    public bad c;
    public final ArrayList d;
    public final mf8 e;
    public final Object f;
    public Timer h;
    public xz3 n;
    public short r;
    public boolean s;

    public ge9(x9d x9dVar) {
        super("ReadingThread", x9dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = x9dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            y9d y9dVar = new y9d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            wl4 wl4Var = this.a.d;
            wl4Var.d(y9dVar);
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        aa5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    aa5Var.getClass();
                }
            }
        }
        x9d x9dVar = this.a;
        bad badVar = this.c;
        synchronized (x9dVar.g) {
            x9dVar.q = true;
            x9dVar.s = badVar;
            if (x9dVar.r) {
                x9dVar.d();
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
            aa5 aa5Var = (aa5) obj;
            try {
                try {
                    aa5Var.getClass();
                } catch (Throwable unused) {
                    aa5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        x9d x9dVar = this.a;
        x9dVar.getClass();
        wl4 wl4Var = x9dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = an7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        aa5Var.b((x9d) wl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    aa5Var.getClass();
                }
            }
        } catch (Throwable th) {
            x9dVar.d.d(new y9d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) wl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                aa5 aa5Var2 = (aa5) obj2;
                try {
                    try {
                        aa5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    aa5Var2.getClass();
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
        } catch (y9d e) {
            x9d x9dVar = this.a;
            x9dVar.d.d(e);
            ArrayList arrayList = (ArrayList) x9dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        aa5Var.getClass();
                    } catch (Throwable unused) {
                        aa5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            x9dVar.g(bad.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(bad badVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            aa5 aa5Var = (aa5) obj;
            try {
                try {
                    aa5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                aa5Var.getClass();
            }
        }
        int i3 = badVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            r99 r99Var = this.a.b;
                            this.c = badVar;
                            synchronized (r99Var) {
                                int i4 = r99Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    r99Var.b = 4;
                                    if (r99Var.c == 1) {
                                        r99Var.c = 2;
                                    }
                                    this.a.g(badVar);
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
                                aa5 aa5Var2 = (aa5) obj2;
                                try {
                                    try {
                                        aa5Var2.getClass();
                                    } catch (Throwable unused3) {
                                        aa5Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            x9d x9dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) x9dVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                aa5 aa5Var3 = (aa5) obj3;
                                try {
                                    try {
                                        aa5Var3.getClass();
                                    } catch (Throwable unused5) {
                                        aa5Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = badVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            x9dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                aa5 aa5Var4 = (aa5) obj5;
                                try {
                                    try {
                                        aa5Var4.getClass();
                                    } catch (Throwable unused7) {
                                        aa5Var4.getClass();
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
                        aa5 aa5Var5 = (aa5) obj6;
                        try {
                            try {
                                aa5Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            aa5Var5.getClass();
                        }
                    }
                    if (!badVar.a) {
                        this.d.add(badVar);
                    } else {
                        byte[] bArr3 = badVar.g;
                        if (this.e != null && badVar.b) {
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
                    aa5 aa5Var6 = (aa5) obj7;
                    try {
                        try {
                            aa5Var6.getClass();
                        } catch (Throwable unused11) {
                            aa5Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!badVar.a) {
                    this.d.add(badVar);
                } else {
                    byte[] bArr4 = badVar.g;
                    if (this.e != null && badVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        x9d x9dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) x9dVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            aa5 aa5Var7 = (aa5) obj8;
            try {
                try {
                    aa5Var7.getClass();
                } catch (Throwable unused13) {
                    aa5Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(badVar);
        if (badVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((bad) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                y9d y9dVar = new y9d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(y9dVar);
                ArrayList arrayList9 = (ArrayList) x9dVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    aa5 aa5Var8 = (aa5) obj10;
                    try {
                        try {
                            aa5Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        aa5Var8.getClass();
                    }
                }
                x9dVar2.g(bad.a(1009, y9dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((bad) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((bad) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge9.g():void");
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

    public final void j(bad badVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = badVar.e) == 1 || i == 2)) || !badVar.b) {
            if (!badVar.c) {
                if (!badVar.d) {
                    int i2 = badVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(badVar.e);
                                throw new y9d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!badVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!badVar.a) {
                                throw new y9d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = badVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new y9d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new y9d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = badVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new y9d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new y9d(30, "A frame from the server is masked.");
                }
                throw new y9d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new y9d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new y9d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
