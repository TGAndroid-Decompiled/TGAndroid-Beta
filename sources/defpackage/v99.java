package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class v99 extends d8g {
    public boolean b;
    public b8g c;
    public final ArrayList d;
    public final cc8 e;
    public final Object f;
    public Timer h;
    public bz3 n;
    public short r;
    public boolean s;

    public v99(x7g x7gVar) {
        super("ReadingThread", x7gVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = x7gVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            y7g y7gVar = new y7g(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            gk4 gk4Var = this.a.d;
            gk4Var.g(y7gVar);
            ArrayList arrayList = (ArrayList) gk4Var.v();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        u85Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    u85Var.getClass();
                }
            }
        }
        x7g x7gVar = this.a;
        b8g b8gVar = this.c;
        synchronized (x7gVar.g) {
            x7gVar.q = true;
            x7gVar.s = b8gVar;
            if (x7gVar.r) {
                x7gVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.v();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u85 u85Var = (u85) obj;
            try {
                try {
                    u85Var.getClass();
                } catch (Throwable unused) {
                    u85Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        x7g x7gVar = this.a;
        x7gVar.getClass();
        gk4 gk4Var = x7gVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = vj7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) gk4Var.v();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        u85Var.b((x7g) gk4Var.c, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    u85Var.getClass();
                }
            }
        } catch (Throwable th) {
            x7gVar.d.g(new y7g(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) gk4Var.v();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                u85 u85Var2 = (u85) obj2;
                try {
                    try {
                        u85Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    u85Var2.getClass();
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
            bz3 bz3Var = this.n;
            if (bz3Var != null) {
                bz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (y7g e) {
            x7g x7gVar = this.a;
            x7gVar.d.g(e);
            ArrayList arrayList = (ArrayList) x7gVar.d.v();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        u85Var.getClass();
                    } catch (Throwable unused) {
                        u85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            x7gVar.g(b8g.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(b8g b8gVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.v();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            u85 u85Var = (u85) obj;
            try {
                try {
                    u85Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                u85Var.getClass();
            }
        }
        int i3 = b8gVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            n59 n59Var = this.a.b;
                            this.c = b8gVar;
                            synchronized (n59Var) {
                                int i4 = n59Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    n59Var.b = 4;
                                    if (n59Var.c == 1) {
                                        n59Var.c = 2;
                                    }
                                    this.a.g(b8gVar);
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                this.a.d.h();
                            }
                            ArrayList arrayList2 = (ArrayList) this.a.d.v();
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj2 = arrayList2.get(i5);
                                i5++;
                                u85 u85Var2 = (u85) obj2;
                                try {
                                    try {
                                        u85Var2.getClass();
                                    } catch (Throwable unused3) {
                                        u85Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            x7g x7gVar = this.a;
                            ArrayList arrayList3 = (ArrayList) x7gVar.d.v();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                u85 u85Var3 = (u85) obj3;
                                try {
                                    try {
                                        u85Var3.getClass();
                                    } catch (Throwable unused5) {
                                        u85Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = b8gVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            x7gVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.v();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                u85 u85Var4 = (u85) obj5;
                                try {
                                    try {
                                        u85Var4.getClass();
                                    } catch (Throwable unused7) {
                                        u85Var4.getClass();
                                    }
                                } catch (Throwable unused8) {
                                }
                            }
                            break;
                    }
                } else {
                    ArrayList arrayList5 = (ArrayList) this.a.d.v();
                    int size5 = arrayList5.size();
                    while (i < size5) {
                        Object obj6 = arrayList5.get(i);
                        i++;
                        u85 u85Var5 = (u85) obj6;
                        try {
                            try {
                                u85Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            u85Var5.getClass();
                        }
                    }
                    if (!b8gVar.a) {
                        this.d.add(b8gVar);
                    } else {
                        byte[] bArr3 = b8gVar.g;
                        if (this.e != null && b8gVar.b) {
                            e(bArr3);
                        }
                        b();
                    }
                }
            } else {
                ArrayList arrayList6 = (ArrayList) this.a.d.v();
                int size6 = arrayList6.size();
                while (i < size6) {
                    Object obj7 = arrayList6.get(i);
                    i++;
                    u85 u85Var6 = (u85) obj7;
                    try {
                        try {
                            u85Var6.getClass();
                        } catch (Throwable unused11) {
                            u85Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!b8gVar.a) {
                    this.d.add(b8gVar);
                } else {
                    byte[] bArr4 = b8gVar.g;
                    if (this.e != null && b8gVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        x7g x7gVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) x7gVar2.d.v();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            u85 u85Var7 = (u85) obj8;
            try {
                try {
                    u85Var7.getClass();
                } catch (Throwable unused13) {
                    u85Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(b8gVar);
        if (b8gVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((b8g) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                y7g y7gVar = new y7g(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.g(y7gVar);
                ArrayList arrayList9 = (ArrayList) x7gVar2.d.v();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    u85 u85Var8 = (u85) obj10;
                    try {
                        try {
                            u85Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        u85Var8.getClass();
                    }
                }
                x7gVar2.g(b8g.a(1009, y7gVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((b8g) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((b8g) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v99.g():void");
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
            bz3 bz3Var = this.n;
            if (bz3Var != null) {
                bz3Var.cancel();
                this.n = null;
            }
            this.n = new bz3(this, (byte) 2);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(b8g b8gVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = b8gVar.e) == 1 || i == 2)) || !b8gVar.b) {
            if (!b8gVar.c) {
                if (!b8gVar.d) {
                    int i2 = b8gVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(b8gVar.e);
                                throw new y7g(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!b8gVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!b8gVar.a) {
                                throw new y7g(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = b8gVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new y7g(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new y7g(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = b8gVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new y7g(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new y7g(30, "A frame from the server is masked.");
                }
                throw new y7g(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new y7g(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new y7g(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
