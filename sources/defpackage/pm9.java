package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class pm9 extends f6f {
    public boolean b;
    public d6f c;
    public final ArrayList d;
    public final kn8 e;
    public final Object f;
    public Timer h;
    public u34 n;
    public short r;
    public boolean s;

    public pm9(z5f z5fVar) {
        super("ReadingThread", z5fVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = z5fVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            a6f a6fVar = new a6f(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            mq4 mq4Var = this.a.d;
            mq4Var.d(a6fVar);
            ArrayList arrayList = (ArrayList) mq4Var.q();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qf5 qf5Var = (qf5) obj;
                try {
                    try {
                        qf5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    qf5Var.getClass();
                }
            }
        }
        z5f z5fVar = this.a;
        d6f d6fVar = this.c;
        synchronized (z5fVar.g) {
            z5fVar.q = true;
            z5fVar.s = d6fVar;
            if (z5fVar.r) {
                z5fVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.q();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qf5 qf5Var = (qf5) obj;
            try {
                try {
                    qf5Var.getClass();
                } catch (Throwable unused) {
                    qf5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        z5f z5fVar = this.a;
        z5fVar.getClass();
        mq4 mq4Var = z5fVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = zt7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) mq4Var.q();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                qf5 qf5Var = (qf5) obj;
                try {
                    try {
                        qf5Var.b((z5f) mq4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    qf5Var.getClass();
                }
            }
        } catch (Throwable th) {
            z5fVar.d.d(new a6f(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) mq4Var.q();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                qf5 qf5Var2 = (qf5) obj2;
                try {
                    try {
                        qf5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    qf5Var2.getClass();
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
            u34 u34Var = this.n;
            if (u34Var != null) {
                u34Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (a6f e) {
            z5f z5fVar = this.a;
            z5fVar.d.d(e);
            ArrayList arrayList = (ArrayList) z5fVar.d.q();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qf5 qf5Var = (qf5) obj;
                try {
                    try {
                        qf5Var.getClass();
                    } catch (Throwable unused) {
                        qf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            z5fVar.g(d6f.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(d6f d6fVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.q();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qf5 qf5Var = (qf5) obj;
            try {
                try {
                    qf5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                qf5Var.getClass();
            }
        }
        int i3 = d6fVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            ai9 ai9Var = this.a.b;
                            this.c = d6fVar;
                            synchronized (ai9Var) {
                                int i4 = ai9Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    ai9Var.b = 4;
                                    if (ai9Var.c == 1) {
                                        ai9Var.c = 2;
                                    }
                                    this.a.g(d6fVar);
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                this.a.d.e();
                            }
                            ArrayList arrayList2 = (ArrayList) this.a.d.q();
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj2 = arrayList2.get(i5);
                                i5++;
                                qf5 qf5Var2 = (qf5) obj2;
                                try {
                                    try {
                                        qf5Var2.getClass();
                                    } catch (Throwable unused3) {
                                        qf5Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            z5f z5fVar = this.a;
                            ArrayList arrayList3 = (ArrayList) z5fVar.d.q();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                qf5 qf5Var3 = (qf5) obj3;
                                try {
                                    try {
                                        qf5Var3.getClass();
                                    } catch (Throwable unused5) {
                                        qf5Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = d6fVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            z5fVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.q();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                qf5 qf5Var4 = (qf5) obj5;
                                try {
                                    try {
                                        qf5Var4.getClass();
                                    } catch (Throwable unused7) {
                                        qf5Var4.getClass();
                                    }
                                } catch (Throwable unused8) {
                                }
                            }
                            break;
                    }
                } else {
                    ArrayList arrayList5 = (ArrayList) this.a.d.q();
                    int size5 = arrayList5.size();
                    while (i < size5) {
                        Object obj6 = arrayList5.get(i);
                        i++;
                        qf5 qf5Var5 = (qf5) obj6;
                        try {
                            try {
                                qf5Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            qf5Var5.getClass();
                        }
                    }
                    if (!d6fVar.a) {
                        this.d.add(d6fVar);
                    } else {
                        byte[] bArr3 = d6fVar.g;
                        if (this.e != null && d6fVar.b) {
                            e(bArr3);
                        }
                        b();
                    }
                }
            } else {
                ArrayList arrayList6 = (ArrayList) this.a.d.q();
                int size6 = arrayList6.size();
                while (i < size6) {
                    Object obj7 = arrayList6.get(i);
                    i++;
                    qf5 qf5Var6 = (qf5) obj7;
                    try {
                        try {
                            qf5Var6.getClass();
                        } catch (Throwable unused11) {
                            qf5Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!d6fVar.a) {
                    this.d.add(d6fVar);
                } else {
                    byte[] bArr4 = d6fVar.g;
                    if (this.e != null && d6fVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        z5f z5fVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) z5fVar2.d.q();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            qf5 qf5Var7 = (qf5) obj8;
            try {
                try {
                    qf5Var7.getClass();
                } catch (Throwable unused13) {
                    qf5Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(d6fVar);
        if (d6fVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((d6f) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                a6f a6fVar = new a6f(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(a6fVar);
                ArrayList arrayList9 = (ArrayList) z5fVar2.d.q();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    qf5 qf5Var8 = (qf5) obj10;
                    try {
                        try {
                            qf5Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        qf5Var8.getClass();
                    }
                }
                z5fVar2.g(d6f.a(1009, a6fVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((d6f) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((d6f) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm9.g():void");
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
            u34 u34Var = this.n;
            if (u34Var != null) {
                u34Var.cancel();
                this.n = null;
            }
            this.n = new u34(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(d6f d6fVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = d6fVar.e) == 1 || i == 2)) || !d6fVar.b) {
            if (!d6fVar.c) {
                if (!d6fVar.d) {
                    int i2 = d6fVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(d6fVar.e);
                                throw new a6f(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!d6fVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!d6fVar.a) {
                                throw new a6f(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = d6fVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new a6f(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new a6f(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = d6fVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new a6f(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new a6f(30, "A frame from the server is masked.");
                }
                throw new a6f(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new a6f(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new a6f(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
