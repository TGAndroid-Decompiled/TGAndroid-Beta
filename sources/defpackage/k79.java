package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class k79 extends u1d {
    public boolean b;
    public s1d c;
    public final ArrayList d;
    public final r88 e;
    public final Object f;
    public Timer h;
    public ex3 n;
    public short r;
    public boolean s;

    public k79(o1d o1dVar) {
        super("ReadingThread", o1dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = o1dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            p1d p1dVar = new p1d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            si4 si4Var = this.a.d;
            si4Var.d(p1dVar);
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    p45Var.getClass();
                }
            }
        }
        o1d o1dVar = this.a;
        s1d s1dVar = this.c;
        synchronized (o1dVar.g) {
            o1dVar.q = true;
            o1dVar.s = s1dVar;
            if (o1dVar.r) {
                o1dVar.d();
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
            p45 p45Var = (p45) obj;
            try {
                try {
                    p45Var.getClass();
                } catch (Throwable unused) {
                    p45Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        o1d o1dVar = this.a;
        o1dVar.getClass();
        si4 si4Var = o1dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = ph7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.b((o1d) si4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    p45Var.getClass();
                }
            }
        } catch (Throwable th) {
            o1dVar.d.d(new p1d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) si4Var.s();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                p45 p45Var2 = (p45) obj2;
                try {
                    try {
                        p45Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    p45Var2.getClass();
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
            ex3 ex3Var = this.n;
            if (ex3Var != null) {
                ex3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (p1d e) {
            o1d o1dVar = this.a;
            o1dVar.d.d(e);
            ArrayList arrayList = (ArrayList) o1dVar.d.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.getClass();
                    } catch (Throwable unused) {
                        p45Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            o1dVar.g(s1d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(s1d s1dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.s();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            p45 p45Var = (p45) obj;
            try {
                try {
                    p45Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                p45Var.getClass();
            }
        }
        int i3 = s1dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            u29 u29Var = this.a.b;
                            this.c = s1dVar;
                            synchronized (u29Var) {
                                int i4 = u29Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    u29Var.b = 4;
                                    if (u29Var.c == 1) {
                                        u29Var.c = 2;
                                    }
                                    this.a.g(s1dVar);
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                this.a.d.e();
                            }
                            ArrayList arrayList2 = (ArrayList) this.a.d.s();
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj2 = arrayList2.get(i5);
                                i5++;
                                p45 p45Var2 = (p45) obj2;
                                try {
                                    try {
                                        p45Var2.getClass();
                                    } catch (Throwable unused3) {
                                        p45Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            o1d o1dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) o1dVar.d.s();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                p45 p45Var3 = (p45) obj3;
                                try {
                                    try {
                                        p45Var3.getClass();
                                    } catch (Throwable unused5) {
                                        p45Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = s1dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            o1dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.s();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                p45 p45Var4 = (p45) obj5;
                                try {
                                    try {
                                        p45Var4.getClass();
                                    } catch (Throwable unused7) {
                                        p45Var4.getClass();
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
                        p45 p45Var5 = (p45) obj6;
                        try {
                            try {
                                p45Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            p45Var5.getClass();
                        }
                    }
                    if (!s1dVar.a) {
                        this.d.add(s1dVar);
                    } else {
                        byte[] bArr3 = s1dVar.g;
                        if (this.e != null && s1dVar.b) {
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
                    p45 p45Var6 = (p45) obj7;
                    try {
                        try {
                            p45Var6.getClass();
                        } catch (Throwable unused11) {
                            p45Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!s1dVar.a) {
                    this.d.add(s1dVar);
                } else {
                    byte[] bArr4 = s1dVar.g;
                    if (this.e != null && s1dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        o1d o1dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) o1dVar2.d.s();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            p45 p45Var7 = (p45) obj8;
            try {
                try {
                    p45Var7.getClass();
                } catch (Throwable unused13) {
                    p45Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(s1dVar);
        if (s1dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((s1d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                p1d p1dVar = new p1d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(p1dVar);
                ArrayList arrayList9 = (ArrayList) o1dVar2.d.s();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    p45 p45Var8 = (p45) obj10;
                    try {
                        try {
                            p45Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        p45Var8.getClass();
                    }
                }
                o1dVar2.g(s1d.a(1009, p1dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((s1d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((s1d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k79.g():void");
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
            ex3 ex3Var = this.n;
            if (ex3Var != null) {
                ex3Var.cancel();
                this.n = null;
            }
            this.n = new ex3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(s1d s1dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = s1dVar.e) == 1 || i == 2)) || !s1dVar.b) {
            if (!s1dVar.c) {
                if (!s1dVar.d) {
                    int i2 = s1dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(s1dVar.e);
                                throw new p1d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!s1dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!s1dVar.a) {
                                throw new p1d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = s1dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new p1d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new p1d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = s1dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new p1d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new p1d(30, "A frame from the server is masked.");
                }
                throw new p1d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new p1d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new p1d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
