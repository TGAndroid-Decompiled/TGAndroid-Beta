package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class gf9 extends k0g {
    public boolean b;
    public i0g c;
    public final ArrayList d;
    public final yg8 e;
    public final Object f;
    public Timer h;
    public s04 n;
    public short r;
    public boolean s;

    public gf9(e0g e0gVar) {
        super("ReadingThread", e0gVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = e0gVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            f0g f0gVar = new f0g(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            tm4 tm4Var = this.a.d;
            tm4Var.e(f0gVar);
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    ob5Var.getClass();
                }
            }
        }
        e0g e0gVar = this.a;
        i0g i0gVar = this.c;
        synchronized (e0gVar.g) {
            e0gVar.q = true;
            e0gVar.s = i0gVar;
            if (e0gVar.r) {
                e0gVar.d();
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
            ob5 ob5Var = (ob5) obj;
            try {
                try {
                    ob5Var.getClass();
                } catch (Throwable unused) {
                    ob5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        e0g e0gVar = this.a;
        e0gVar.getClass();
        tm4 tm4Var = e0gVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = bo7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.b((e0g) tm4Var.c, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    ob5Var.getClass();
                }
            }
        } catch (Throwable th) {
            e0gVar.d.e(new f0g(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) tm4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ob5 ob5Var2 = (ob5) obj2;
                try {
                    try {
                        ob5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    ob5Var2.getClass();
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
            s04 s04Var = this.n;
            if (s04Var != null) {
                s04Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (f0g e) {
            e0g e0gVar = this.a;
            e0gVar.d.e(e);
            ArrayList arrayList = (ArrayList) e0gVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.getClass();
                    } catch (Throwable unused) {
                        ob5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            e0gVar.g(i0g.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(i0g i0gVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ob5 ob5Var = (ob5) obj;
            try {
                try {
                    ob5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                ob5Var.getClass();
            }
        }
        int i3 = i0gVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            ua9 ua9Var = this.a.b;
                            this.c = i0gVar;
                            synchronized (ua9Var) {
                                int i4 = ua9Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    ua9Var.b = 4;
                                    if (ua9Var.c == 1) {
                                        ua9Var.c = 2;
                                    }
                                    this.a.g(i0gVar);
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
                                ob5 ob5Var2 = (ob5) obj2;
                                try {
                                    try {
                                        ob5Var2.getClass();
                                    } catch (Throwable unused3) {
                                        ob5Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            e0g e0gVar = this.a;
                            ArrayList arrayList3 = (ArrayList) e0gVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                ob5 ob5Var3 = (ob5) obj3;
                                try {
                                    try {
                                        ob5Var3.getClass();
                                    } catch (Throwable unused5) {
                                        ob5Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = i0gVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            e0gVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                ob5 ob5Var4 = (ob5) obj5;
                                try {
                                    try {
                                        ob5Var4.getClass();
                                    } catch (Throwable unused7) {
                                        ob5Var4.getClass();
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
                        ob5 ob5Var5 = (ob5) obj6;
                        try {
                            try {
                                ob5Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            ob5Var5.getClass();
                        }
                    }
                    if (!i0gVar.a) {
                        this.d.add(i0gVar);
                    } else {
                        byte[] bArr3 = i0gVar.g;
                        if (this.e != null && i0gVar.b) {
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
                    ob5 ob5Var6 = (ob5) obj7;
                    try {
                        try {
                            ob5Var6.getClass();
                        } catch (Throwable unused11) {
                            ob5Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!i0gVar.a) {
                    this.d.add(i0gVar);
                } else {
                    byte[] bArr4 = i0gVar.g;
                    if (this.e != null && i0gVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        e0g e0gVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) e0gVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            ob5 ob5Var7 = (ob5) obj8;
            try {
                try {
                    ob5Var7.getClass();
                } catch (Throwable unused13) {
                    ob5Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(i0gVar);
        if (i0gVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((i0g) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                f0g f0gVar = new f0g(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.e(f0gVar);
                ArrayList arrayList9 = (ArrayList) e0gVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    ob5 ob5Var8 = (ob5) obj10;
                    try {
                        try {
                            ob5Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        ob5Var8.getClass();
                    }
                }
                e0gVar2.g(i0g.a(1009, f0gVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((i0g) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((i0g) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf9.g():void");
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
            s04 s04Var = this.n;
            if (s04Var != null) {
                s04Var.cancel();
                this.n = null;
            }
            this.n = new s04(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(i0g i0gVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = i0gVar.e) == 1 || i == 2)) || !i0gVar.b) {
            if (!i0gVar.c) {
                if (!i0gVar.d) {
                    int i2 = i0gVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(i0gVar.e);
                                throw new f0g(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!i0gVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!i0gVar.a) {
                                throw new f0g(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = i0gVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new f0g(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new f0g(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = i0gVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new f0g(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new f0g(30, "A frame from the server is masked.");
                }
                throw new f0g(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new f0g(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new f0g(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
