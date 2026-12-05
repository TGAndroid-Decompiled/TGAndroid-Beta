package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class tb9 extends d7d {
    public boolean b;
    public b7d c;
    public final ArrayList d;
    public final bd8 e;
    public final Object f;
    public Timer h;
    public az3 n;
    public short r;
    public boolean s;

    public tb9(x6d x6dVar) {
        super("ReadingThread", x6dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = x6dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            y6d y6dVar = new y6d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            bl4 bl4Var = this.a.d;
            bl4Var.e(y6dVar);
            ArrayList arrayList = (ArrayList) bl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        u75Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    u75Var.getClass();
                }
            }
        }
        x6d x6dVar = this.a;
        b7d b7dVar = this.c;
        synchronized (x6dVar.g) {
            x6dVar.q = true;
            x6dVar.s = b7dVar;
            if (x6dVar.r) {
                x6dVar.d();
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
            u75 u75Var = (u75) obj;
            try {
                try {
                    u75Var.getClass();
                } catch (Throwable unused) {
                    u75Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        x6d x6dVar = this.a;
        x6dVar.getClass();
        bl4 bl4Var = x6dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = yk7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) bl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        u75Var.b((x6d) bl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    u75Var.getClass();
                }
            }
        } catch (Throwable th) {
            x6dVar.d.e(new y6d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) bl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                u75 u75Var2 = (u75) obj2;
                try {
                    try {
                        u75Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    u75Var2.getClass();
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
            az3 az3Var = this.n;
            if (az3Var != null) {
                az3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (y6d e) {
            x6d x6dVar = this.a;
            x6dVar.d.e(e);
            ArrayList arrayList = (ArrayList) x6dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        u75Var.getClass();
                    } catch (Throwable unused) {
                        u75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            x6dVar.g(b7d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(b7d b7dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            u75 u75Var = (u75) obj;
            try {
                try {
                    u75Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                u75Var.getClass();
            }
        }
        int i3 = b7dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            e79 e79Var = this.a.b;
                            this.c = b7dVar;
                            synchronized (e79Var) {
                                int i4 = e79Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    e79Var.b = 4;
                                    if (e79Var.c == 1) {
                                        e79Var.c = 2;
                                    }
                                    this.a.g(b7dVar);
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
                                u75 u75Var2 = (u75) obj2;
                                try {
                                    try {
                                        u75Var2.getClass();
                                    } catch (Throwable unused3) {
                                        u75Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            x6d x6dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) x6dVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                u75 u75Var3 = (u75) obj3;
                                try {
                                    try {
                                        u75Var3.getClass();
                                    } catch (Throwable unused5) {
                                        u75Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = b7dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            x6dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                u75 u75Var4 = (u75) obj5;
                                try {
                                    try {
                                        u75Var4.getClass();
                                    } catch (Throwable unused7) {
                                        u75Var4.getClass();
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
                        u75 u75Var5 = (u75) obj6;
                        try {
                            try {
                                u75Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            u75Var5.getClass();
                        }
                    }
                    if (!b7dVar.a) {
                        this.d.add(b7dVar);
                    } else {
                        byte[] bArr3 = b7dVar.g;
                        if (this.e != null && b7dVar.b) {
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
                    u75 u75Var6 = (u75) obj7;
                    try {
                        try {
                            u75Var6.getClass();
                        } catch (Throwable unused11) {
                            u75Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!b7dVar.a) {
                    this.d.add(b7dVar);
                } else {
                    byte[] bArr4 = b7dVar.g;
                    if (this.e != null && b7dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        x6d x6dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) x6dVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            u75 u75Var7 = (u75) obj8;
            try {
                try {
                    u75Var7.getClass();
                } catch (Throwable unused13) {
                    u75Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(b7dVar);
        if (b7dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((b7d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                y6d y6dVar = new y6d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.e(y6dVar);
                ArrayList arrayList9 = (ArrayList) x6dVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    u75 u75Var8 = (u75) obj10;
                    try {
                        try {
                            u75Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        u75Var8.getClass();
                    }
                }
                x6dVar2.g(b7d.a(1009, y6dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((b7d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((b7d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb9.g():void");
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
            az3 az3Var = this.n;
            if (az3Var != null) {
                az3Var.cancel();
                this.n = null;
            }
            this.n = new az3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(b7d b7dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = b7dVar.e) == 1 || i == 2)) || !b7dVar.b) {
            if (!b7dVar.c) {
                if (!b7dVar.d) {
                    int i2 = b7dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(b7dVar.e);
                                throw new y6d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!b7dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!b7dVar.a) {
                                throw new y6d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = b7dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new y6d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new y6d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = b7dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new y6d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new y6d(30, "A frame from the server is masked.");
                }
                throw new y6d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new y6d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new y6d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
