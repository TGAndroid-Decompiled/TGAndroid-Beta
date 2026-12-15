package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class ae9 extends q9d {
    public boolean b;
    public o9d c;
    public final ArrayList d;
    public final gf8 e;
    public final Object f;
    public Timer h;
    public uz3 n;
    public short r;
    public boolean s;

    public ae9(k9d k9dVar) {
        super("ReadingThread", k9dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = k9dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            l9d l9dVar = new l9d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            tl4 tl4Var = this.a.d;
            tl4Var.d(l9dVar);
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    v95Var.getClass();
                }
            }
        }
        k9d k9dVar = this.a;
        o9d o9dVar = this.c;
        synchronized (k9dVar.g) {
            k9dVar.q = true;
            k9dVar.s = o9dVar;
            if (k9dVar.r) {
                k9dVar.d();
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
            v95 v95Var = (v95) obj;
            try {
                try {
                    v95Var.getClass();
                } catch (Throwable unused) {
                    v95Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        k9d k9dVar = this.a;
        k9dVar.getClass();
        tl4 tl4Var = k9dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = um7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.b((k9d) tl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    v95Var.getClass();
                }
            }
        } catch (Throwable th) {
            k9dVar.d.d(new l9d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) tl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                v95 v95Var2 = (v95) obj2;
                try {
                    try {
                        v95Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    v95Var2.getClass();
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
            uz3 uz3Var = this.n;
            if (uz3Var != null) {
                uz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (l9d e) {
            k9d k9dVar = this.a;
            k9dVar.d.d(e);
            ArrayList arrayList = (ArrayList) k9dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.getClass();
                    } catch (Throwable unused) {
                        v95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            k9dVar.g(o9d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(o9d o9dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            v95 v95Var = (v95) obj;
            try {
                try {
                    v95Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                v95Var.getClass();
            }
        }
        int i3 = o9dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            l99 l99Var = this.a.b;
                            this.c = o9dVar;
                            synchronized (l99Var) {
                                int i4 = l99Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    l99Var.b = 4;
                                    if (l99Var.c == 1) {
                                        l99Var.c = 2;
                                    }
                                    this.a.g(o9dVar);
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
                                v95 v95Var2 = (v95) obj2;
                                try {
                                    try {
                                        v95Var2.getClass();
                                    } catch (Throwable unused3) {
                                        v95Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            k9d k9dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) k9dVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                v95 v95Var3 = (v95) obj3;
                                try {
                                    try {
                                        v95Var3.getClass();
                                    } catch (Throwable unused5) {
                                        v95Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = o9dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            k9dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                v95 v95Var4 = (v95) obj5;
                                try {
                                    try {
                                        v95Var4.getClass();
                                    } catch (Throwable unused7) {
                                        v95Var4.getClass();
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
                        v95 v95Var5 = (v95) obj6;
                        try {
                            try {
                                v95Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            v95Var5.getClass();
                        }
                    }
                    if (!o9dVar.a) {
                        this.d.add(o9dVar);
                    } else {
                        byte[] bArr3 = o9dVar.g;
                        if (this.e != null && o9dVar.b) {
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
                    v95 v95Var6 = (v95) obj7;
                    try {
                        try {
                            v95Var6.getClass();
                        } catch (Throwable unused11) {
                            v95Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!o9dVar.a) {
                    this.d.add(o9dVar);
                } else {
                    byte[] bArr4 = o9dVar.g;
                    if (this.e != null && o9dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        k9d k9dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) k9dVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            v95 v95Var7 = (v95) obj8;
            try {
                try {
                    v95Var7.getClass();
                } catch (Throwable unused13) {
                    v95Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(o9dVar);
        if (o9dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((o9d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                l9d l9dVar = new l9d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(l9dVar);
                ArrayList arrayList9 = (ArrayList) k9dVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    v95 v95Var8 = (v95) obj10;
                    try {
                        try {
                            v95Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        v95Var8.getClass();
                    }
                }
                k9dVar2.g(o9d.a(1009, l9dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((o9d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((o9d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae9.g():void");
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
            uz3 uz3Var = this.n;
            if (uz3Var != null) {
                uz3Var.cancel();
                this.n = null;
            }
            this.n = new uz3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(o9d o9dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = o9dVar.e) == 1 || i == 2)) || !o9dVar.b) {
            if (!o9dVar.c) {
                if (!o9dVar.d) {
                    int i2 = o9dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(o9dVar.e);
                                throw new l9d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!o9dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!o9dVar.a) {
                                throw new l9d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = o9dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new l9d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new l9d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = o9dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new l9d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new l9d(30, "A frame from the server is masked.");
                }
                throw new l9d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new l9d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new l9d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
