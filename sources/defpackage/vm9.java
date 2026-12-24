package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class vm9 extends zmd {
    public boolean b;
    public xmd c;
    public final ArrayList d;
    public final on8 e;
    public final Object f;
    public Timer h;
    public z34 n;
    public short r;
    public boolean s;

    public vm9(tmd tmdVar) {
        super("ReadingThread", tmdVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = tmdVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            umd umdVar = new umd(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            vq4 vq4Var = this.a.d;
            vq4Var.d(umdVar);
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    yf5Var.getClass();
                }
            }
        }
        tmd tmdVar = this.a;
        xmd xmdVar = this.c;
        synchronized (tmdVar.g) {
            tmdVar.q = true;
            tmdVar.s = xmdVar;
            if (tmdVar.r) {
                tmdVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yf5 yf5Var = (yf5) obj;
            try {
                try {
                    yf5Var.getClass();
                } catch (Throwable unused) {
                    yf5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        tmd tmdVar = this.a;
        tmdVar.getClass();
        vq4 vq4Var = tmdVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = du7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.b((tmd) vq4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    yf5Var.getClass();
                }
            }
        } catch (Throwable th) {
            tmdVar.d.d(new umd(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) vq4Var.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                yf5 yf5Var2 = (yf5) obj2;
                try {
                    try {
                        yf5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    yf5Var2.getClass();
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
            z34 z34Var = this.n;
            if (z34Var != null) {
                z34Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (umd e) {
            tmd tmdVar = this.a;
            tmdVar.d.d(e);
            ArrayList arrayList = (ArrayList) tmdVar.d.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.getClass();
                    } catch (Throwable unused) {
                        yf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            tmdVar.g(xmd.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(xmd xmdVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            yf5 yf5Var = (yf5) obj;
            try {
                try {
                    yf5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                yf5Var.getClass();
            }
        }
        int i3 = xmdVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            gi9 gi9Var = this.a.b;
                            this.c = xmdVar;
                            synchronized (gi9Var) {
                                int i4 = gi9Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    gi9Var.b = 4;
                                    if (gi9Var.c == 1) {
                                        gi9Var.c = 2;
                                    }
                                    this.a.g(xmdVar);
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                this.a.d.e();
                            }
                            ArrayList arrayList2 = (ArrayList) this.a.d.r();
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj2 = arrayList2.get(i5);
                                i5++;
                                yf5 yf5Var2 = (yf5) obj2;
                                try {
                                    try {
                                        yf5Var2.getClass();
                                    } catch (Throwable unused3) {
                                        yf5Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            tmd tmdVar = this.a;
                            ArrayList arrayList3 = (ArrayList) tmdVar.d.r();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                yf5 yf5Var3 = (yf5) obj3;
                                try {
                                    try {
                                        yf5Var3.getClass();
                                    } catch (Throwable unused5) {
                                        yf5Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = xmdVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            tmdVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.r();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                yf5 yf5Var4 = (yf5) obj5;
                                try {
                                    try {
                                        yf5Var4.getClass();
                                    } catch (Throwable unused7) {
                                        yf5Var4.getClass();
                                    }
                                } catch (Throwable unused8) {
                                }
                            }
                            break;
                    }
                } else {
                    ArrayList arrayList5 = (ArrayList) this.a.d.r();
                    int size5 = arrayList5.size();
                    while (i < size5) {
                        Object obj6 = arrayList5.get(i);
                        i++;
                        yf5 yf5Var5 = (yf5) obj6;
                        try {
                            try {
                                yf5Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            yf5Var5.getClass();
                        }
                    }
                    if (!xmdVar.a) {
                        this.d.add(xmdVar);
                    } else {
                        byte[] bArr3 = xmdVar.g;
                        if (this.e != null && xmdVar.b) {
                            e(bArr3);
                        }
                        b();
                    }
                }
            } else {
                ArrayList arrayList6 = (ArrayList) this.a.d.r();
                int size6 = arrayList6.size();
                while (i < size6) {
                    Object obj7 = arrayList6.get(i);
                    i++;
                    yf5 yf5Var6 = (yf5) obj7;
                    try {
                        try {
                            yf5Var6.getClass();
                        } catch (Throwable unused11) {
                            yf5Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!xmdVar.a) {
                    this.d.add(xmdVar);
                } else {
                    byte[] bArr4 = xmdVar.g;
                    if (this.e != null && xmdVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        tmd tmdVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) tmdVar2.d.r();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            yf5 yf5Var7 = (yf5) obj8;
            try {
                try {
                    yf5Var7.getClass();
                } catch (Throwable unused13) {
                    yf5Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(xmdVar);
        if (xmdVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((xmd) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                umd umdVar = new umd(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(umdVar);
                ArrayList arrayList9 = (ArrayList) tmdVar2.d.r();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    yf5 yf5Var8 = (yf5) obj10;
                    try {
                        try {
                            yf5Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        yf5Var8.getClass();
                    }
                }
                tmdVar2.g(xmd.a(1009, umdVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((xmd) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((xmd) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm9.g():void");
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
            z34 z34Var = this.n;
            if (z34Var != null) {
                z34Var.cancel();
                this.n = null;
            }
            this.n = new z34(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(xmd xmdVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = xmdVar.e) == 1 || i == 2)) || !xmdVar.b) {
            if (!xmdVar.c) {
                if (!xmdVar.d) {
                    int i2 = xmdVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(xmdVar.e);
                                throw new umd(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!xmdVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!xmdVar.a) {
                                throw new umd(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = xmdVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new umd(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new umd(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = xmdVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new umd(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new umd(30, "A frame from the server is masked.");
                }
                throw new umd(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new umd(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new umd(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
