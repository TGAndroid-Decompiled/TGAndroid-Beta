package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class cc9 extends k7d {
    public boolean b;
    public i7d c;
    public final ArrayList d;
    public final id8 e;
    public final Object f;
    public Timer h;
    public ez3 n;
    public short r;
    public boolean s;

    public cc9(e7d e7dVar) {
        super("ReadingThread", e7dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = e7dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            f7d f7dVar = new f7d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            dl4 dl4Var = this.a.d;
            dl4Var.d(f7dVar);
            ArrayList arrayList = (ArrayList) dl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        a85Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    a85Var.getClass();
                }
            }
        }
        e7d e7dVar = this.a;
        i7d i7dVar = this.c;
        synchronized (e7dVar.g) {
            e7dVar.q = true;
            e7dVar.s = i7dVar;
            if (e7dVar.r) {
                e7dVar.d();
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
            a85 a85Var = (a85) obj;
            try {
                try {
                    a85Var.getClass();
                } catch (Throwable unused) {
                    a85Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        e7d e7dVar = this.a;
        e7dVar.getClass();
        dl4 dl4Var = e7dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = el7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) dl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        a85Var.b((e7d) dl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    a85Var.getClass();
                }
            }
        } catch (Throwable th) {
            e7dVar.d.d(new f7d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) dl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                a85 a85Var2 = (a85) obj2;
                try {
                    try {
                        a85Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    a85Var2.getClass();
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
            ez3 ez3Var = this.n;
            if (ez3Var != null) {
                ez3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (f7d e) {
            e7d e7dVar = this.a;
            e7dVar.d.d(e);
            ArrayList arrayList = (ArrayList) e7dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        a85Var.getClass();
                    } catch (Throwable unused) {
                        a85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            e7dVar.g(i7d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(i7d i7dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            a85 a85Var = (a85) obj;
            try {
                try {
                    a85Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                a85Var.getClass();
            }
        }
        int i3 = i7dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            n79 n79Var = this.a.b;
                            this.c = i7dVar;
                            synchronized (n79Var) {
                                int i4 = n79Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    n79Var.b = 4;
                                    if (n79Var.c == 1) {
                                        n79Var.c = 2;
                                    }
                                    this.a.g(i7dVar);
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
                                a85 a85Var2 = (a85) obj2;
                                try {
                                    try {
                                        a85Var2.getClass();
                                    } catch (Throwable unused3) {
                                        a85Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            e7d e7dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) e7dVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                a85 a85Var3 = (a85) obj3;
                                try {
                                    try {
                                        a85Var3.getClass();
                                    } catch (Throwable unused5) {
                                        a85Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = i7dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            e7dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                a85 a85Var4 = (a85) obj5;
                                try {
                                    try {
                                        a85Var4.getClass();
                                    } catch (Throwable unused7) {
                                        a85Var4.getClass();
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
                        a85 a85Var5 = (a85) obj6;
                        try {
                            try {
                                a85Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            a85Var5.getClass();
                        }
                    }
                    if (!i7dVar.a) {
                        this.d.add(i7dVar);
                    } else {
                        byte[] bArr3 = i7dVar.g;
                        if (this.e != null && i7dVar.b) {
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
                    a85 a85Var6 = (a85) obj7;
                    try {
                        try {
                            a85Var6.getClass();
                        } catch (Throwable unused11) {
                            a85Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!i7dVar.a) {
                    this.d.add(i7dVar);
                } else {
                    byte[] bArr4 = i7dVar.g;
                    if (this.e != null && i7dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        e7d e7dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) e7dVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            a85 a85Var7 = (a85) obj8;
            try {
                try {
                    a85Var7.getClass();
                } catch (Throwable unused13) {
                    a85Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(i7dVar);
        if (i7dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((i7d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                f7d f7dVar = new f7d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(f7dVar);
                ArrayList arrayList9 = (ArrayList) e7dVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    a85 a85Var8 = (a85) obj10;
                    try {
                        try {
                            a85Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        a85Var8.getClass();
                    }
                }
                e7dVar2.g(i7d.a(1009, f7dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((i7d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((i7d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc9.g():void");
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
            ez3 ez3Var = this.n;
            if (ez3Var != null) {
                ez3Var.cancel();
                this.n = null;
            }
            this.n = new ez3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(i7d i7dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = i7dVar.e) == 1 || i == 2)) || !i7dVar.b) {
            if (!i7dVar.c) {
                if (!i7dVar.d) {
                    int i2 = i7dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(i7dVar.e);
                                throw new f7d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!i7dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!i7dVar.a) {
                                throw new f7d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = i7dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new f7d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new f7d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = i7dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new f7d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new f7d(30, "A frame from the server is masked.");
                }
                throw new f7d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new f7d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new f7d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
