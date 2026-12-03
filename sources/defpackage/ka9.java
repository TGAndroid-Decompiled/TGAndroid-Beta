package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class ka9 extends n5d {
    public boolean b;
    public l5d c;
    public final ArrayList d;
    public final sb8 e;
    public final Object f;
    public Timer h;
    public yy3 n;
    public short r;
    public boolean s;

    public ka9(h5d h5dVar) {
        super("ReadingThread", h5dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = h5dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            i5d i5dVar = new i5d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            pk4 pk4Var = this.a.d;
            pk4Var.f(i5dVar);
            ArrayList arrayList = (ArrayList) pk4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        k75Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    k75Var.getClass();
                }
            }
        }
        h5d h5dVar = this.a;
        l5d l5dVar = this.c;
        synchronized (h5dVar.g) {
            h5dVar.q = true;
            h5dVar.s = l5dVar;
            if (h5dVar.r) {
                h5dVar.d();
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
            k75 k75Var = (k75) obj;
            try {
                try {
                    k75Var.getClass();
                } catch (Throwable unused) {
                    k75Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        h5d h5dVar = this.a;
        h5dVar.getClass();
        pk4 pk4Var = h5dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = mk7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) pk4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        k75Var.b((h5d) pk4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    k75Var.getClass();
                }
            }
        } catch (Throwable th) {
            h5dVar.d.f(new i5d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) pk4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                k75 k75Var2 = (k75) obj2;
                try {
                    try {
                        k75Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    k75Var2.getClass();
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
        } catch (i5d e) {
            h5d h5dVar = this.a;
            h5dVar.d.f(e);
            ArrayList arrayList = (ArrayList) h5dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        k75Var.getClass();
                    } catch (Throwable unused) {
                        k75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            h5dVar.g(l5d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(l5d l5dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            k75 k75Var = (k75) obj;
            try {
                try {
                    k75Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                k75Var.getClass();
            }
        }
        int i3 = l5dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            v59 v59Var = this.a.b;
                            this.c = l5dVar;
                            synchronized (v59Var) {
                                int i4 = v59Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    v59Var.b = 4;
                                    if (v59Var.c == 1) {
                                        v59Var.c = 2;
                                    }
                                    this.a.g(l5dVar);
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
                                k75 k75Var2 = (k75) obj2;
                                try {
                                    try {
                                        k75Var2.getClass();
                                    } catch (Throwable unused3) {
                                        k75Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            h5d h5dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) h5dVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                k75 k75Var3 = (k75) obj3;
                                try {
                                    try {
                                        k75Var3.getClass();
                                    } catch (Throwable unused5) {
                                        k75Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = l5dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            h5dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                k75 k75Var4 = (k75) obj5;
                                try {
                                    try {
                                        k75Var4.getClass();
                                    } catch (Throwable unused7) {
                                        k75Var4.getClass();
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
                        k75 k75Var5 = (k75) obj6;
                        try {
                            try {
                                k75Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            k75Var5.getClass();
                        }
                    }
                    if (!l5dVar.a) {
                        this.d.add(l5dVar);
                    } else {
                        byte[] bArr3 = l5dVar.g;
                        if (this.e != null && l5dVar.b) {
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
                    k75 k75Var6 = (k75) obj7;
                    try {
                        try {
                            k75Var6.getClass();
                        } catch (Throwable unused11) {
                            k75Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!l5dVar.a) {
                    this.d.add(l5dVar);
                } else {
                    byte[] bArr4 = l5dVar.g;
                    if (this.e != null && l5dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        h5d h5dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) h5dVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            k75 k75Var7 = (k75) obj8;
            try {
                try {
                    k75Var7.getClass();
                } catch (Throwable unused13) {
                    k75Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(l5dVar);
        if (l5dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((l5d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                i5d i5dVar = new i5d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.f(i5dVar);
                ArrayList arrayList9 = (ArrayList) h5dVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    k75 k75Var8 = (k75) obj10;
                    try {
                        try {
                            k75Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        k75Var8.getClass();
                    }
                }
                h5dVar2.g(l5d.a(1009, i5dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((l5d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((l5d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka9.g():void");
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

    public final void j(l5d l5dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = l5dVar.e) == 1 || i == 2)) || !l5dVar.b) {
            if (!l5dVar.c) {
                if (!l5dVar.d) {
                    int i2 = l5dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(l5dVar.e);
                                throw new i5d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!l5dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!l5dVar.a) {
                                throw new i5d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = l5dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new i5d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new i5d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = l5dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new i5d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new i5d(30, "A frame from the server is masked.");
                }
                throw new i5d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new i5d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new i5d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
