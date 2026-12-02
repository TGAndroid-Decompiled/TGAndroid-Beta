package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class la9 extends o5d {
    public boolean b;
    public m5d c;
    public final ArrayList d;
    public final tb8 e;
    public final Object f;
    public Timer h;
    public yy3 n;
    public short r;
    public boolean s;

    public la9(i5d i5dVar) {
        super("ReadingThread", i5dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = i5dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            j5d j5dVar = new j5d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            qk4 qk4Var = this.a.d;
            qk4Var.f(j5dVar);
            ArrayList arrayList = (ArrayList) qk4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l75 l75Var = (l75) obj;
                try {
                    try {
                        l75Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    l75Var.getClass();
                }
            }
        }
        i5d i5dVar = this.a;
        m5d m5dVar = this.c;
        synchronized (i5dVar.g) {
            i5dVar.q = true;
            i5dVar.s = m5dVar;
            if (i5dVar.r) {
                i5dVar.d();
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
            l75 l75Var = (l75) obj;
            try {
                try {
                    l75Var.getClass();
                } catch (Throwable unused) {
                    l75Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        i5d i5dVar = this.a;
        i5dVar.getClass();
        qk4 qk4Var = i5dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = nk7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) qk4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                l75 l75Var = (l75) obj;
                try {
                    try {
                        l75Var.b((i5d) qk4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    l75Var.getClass();
                }
            }
        } catch (Throwable th) {
            i5dVar.d.f(new j5d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) qk4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                l75 l75Var2 = (l75) obj2;
                try {
                    try {
                        l75Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    l75Var2.getClass();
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
            yy3 yy3Var = this.n;
            if (yy3Var != null) {
                yy3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (j5d e) {
            i5d i5dVar = this.a;
            i5dVar.d.f(e);
            ArrayList arrayList = (ArrayList) i5dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l75 l75Var = (l75) obj;
                try {
                    try {
                        l75Var.getClass();
                    } catch (Throwable unused) {
                        l75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            i5dVar.g(m5d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(m5d m5dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            l75 l75Var = (l75) obj;
            try {
                try {
                    l75Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                l75Var.getClass();
            }
        }
        int i3 = m5dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            w59 w59Var = this.a.b;
                            this.c = m5dVar;
                            synchronized (w59Var) {
                                int i4 = w59Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    w59Var.b = 4;
                                    if (w59Var.c == 1) {
                                        w59Var.c = 2;
                                    }
                                    this.a.g(m5dVar);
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
                                l75 l75Var2 = (l75) obj2;
                                try {
                                    try {
                                        l75Var2.getClass();
                                    } catch (Throwable unused3) {
                                        l75Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            i5d i5dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) i5dVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                l75 l75Var3 = (l75) obj3;
                                try {
                                    try {
                                        l75Var3.getClass();
                                    } catch (Throwable unused5) {
                                        l75Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = m5dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            i5dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                l75 l75Var4 = (l75) obj5;
                                try {
                                    try {
                                        l75Var4.getClass();
                                    } catch (Throwable unused7) {
                                        l75Var4.getClass();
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
                        l75 l75Var5 = (l75) obj6;
                        try {
                            try {
                                l75Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            l75Var5.getClass();
                        }
                    }
                    if (!m5dVar.a) {
                        this.d.add(m5dVar);
                    } else {
                        byte[] bArr3 = m5dVar.g;
                        if (this.e != null && m5dVar.b) {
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
                    l75 l75Var6 = (l75) obj7;
                    try {
                        try {
                            l75Var6.getClass();
                        } catch (Throwable unused11) {
                            l75Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!m5dVar.a) {
                    this.d.add(m5dVar);
                } else {
                    byte[] bArr4 = m5dVar.g;
                    if (this.e != null && m5dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        i5d i5dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) i5dVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            l75 l75Var7 = (l75) obj8;
            try {
                try {
                    l75Var7.getClass();
                } catch (Throwable unused13) {
                    l75Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(m5dVar);
        if (m5dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((m5d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                j5d j5dVar = new j5d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.f(j5dVar);
                ArrayList arrayList9 = (ArrayList) i5dVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    l75 l75Var8 = (l75) obj10;
                    try {
                        try {
                            l75Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        l75Var8.getClass();
                    }
                }
                i5dVar2.g(m5d.a(1009, j5dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((m5d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((m5d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la9.g():void");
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
            yy3 yy3Var = this.n;
            if (yy3Var != null) {
                yy3Var.cancel();
                this.n = null;
            }
            this.n = new yy3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(m5d m5dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = m5dVar.e) == 1 || i == 2)) || !m5dVar.b) {
            if (!m5dVar.c) {
                if (!m5dVar.d) {
                    int i2 = m5dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(m5dVar.e);
                                throw new j5d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!m5dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!m5dVar.a) {
                                throw new j5d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = m5dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new j5d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new j5d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = m5dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new j5d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new j5d(30, "A frame from the server is masked.");
                }
                throw new j5d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new j5d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new j5d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
