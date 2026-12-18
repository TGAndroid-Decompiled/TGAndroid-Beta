package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class bl9 extends kkd {
    public boolean b;
    public ikd c;
    public final ArrayList d;
    public final cm8 e;
    public final Object f;
    public Timer h;
    public r24 n;
    public short r;
    public boolean s;

    public bl9(ekd ekdVar) {
        super("ReadingThread", ekdVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = ekdVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            fkd fkdVar = new fkd(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            pp4 pp4Var = this.a.d;
            pp4Var.d(fkdVar);
            ArrayList arrayList = (ArrayList) pp4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        oe5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    oe5Var.getClass();
                }
            }
        }
        ekd ekdVar = this.a;
        ikd ikdVar = this.c;
        synchronized (ekdVar.g) {
            ekdVar.q = true;
            ekdVar.s = ikdVar;
            if (ekdVar.r) {
                ekdVar.d();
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
            oe5 oe5Var = (oe5) obj;
            try {
                try {
                    oe5Var.getClass();
                } catch (Throwable unused) {
                    oe5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        ekd ekdVar = this.a;
        ekdVar.getClass();
        pp4 pp4Var = ekdVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = rs7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) pp4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        oe5Var.b((ekd) pp4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    oe5Var.getClass();
                }
            }
        } catch (Throwable th) {
            ekdVar.d.d(new fkd(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) pp4Var.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                oe5 oe5Var2 = (oe5) obj2;
                try {
                    try {
                        oe5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    oe5Var2.getClass();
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
            r24 r24Var = this.n;
            if (r24Var != null) {
                r24Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (fkd e) {
            ekd ekdVar = this.a;
            ekdVar.d.d(e);
            ArrayList arrayList = (ArrayList) ekdVar.d.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        oe5Var.getClass();
                    } catch (Throwable unused) {
                        oe5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            ekdVar.g(ikd.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(ikd ikdVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            oe5 oe5Var = (oe5) obj;
            try {
                try {
                    oe5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                oe5Var.getClass();
            }
        }
        int i3 = ikdVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            mg9 mg9Var = this.a.b;
                            this.c = ikdVar;
                            synchronized (mg9Var) {
                                int i4 = mg9Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    mg9Var.b = 4;
                                    if (mg9Var.c == 1) {
                                        mg9Var.c = 2;
                                    }
                                    this.a.g(ikdVar);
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
                                oe5 oe5Var2 = (oe5) obj2;
                                try {
                                    try {
                                        oe5Var2.getClass();
                                    } catch (Throwable unused3) {
                                        oe5Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            ekd ekdVar = this.a;
                            ArrayList arrayList3 = (ArrayList) ekdVar.d.r();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                oe5 oe5Var3 = (oe5) obj3;
                                try {
                                    try {
                                        oe5Var3.getClass();
                                    } catch (Throwable unused5) {
                                        oe5Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = ikdVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            ekdVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.r();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                oe5 oe5Var4 = (oe5) obj5;
                                try {
                                    try {
                                        oe5Var4.getClass();
                                    } catch (Throwable unused7) {
                                        oe5Var4.getClass();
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
                        oe5 oe5Var5 = (oe5) obj6;
                        try {
                            try {
                                oe5Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            oe5Var5.getClass();
                        }
                    }
                    if (!ikdVar.a) {
                        this.d.add(ikdVar);
                    } else {
                        byte[] bArr3 = ikdVar.g;
                        if (this.e != null && ikdVar.b) {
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
                    oe5 oe5Var6 = (oe5) obj7;
                    try {
                        try {
                            oe5Var6.getClass();
                        } catch (Throwable unused11) {
                            oe5Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!ikdVar.a) {
                    this.d.add(ikdVar);
                } else {
                    byte[] bArr4 = ikdVar.g;
                    if (this.e != null && ikdVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        ekd ekdVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) ekdVar2.d.r();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            oe5 oe5Var7 = (oe5) obj8;
            try {
                try {
                    oe5Var7.getClass();
                } catch (Throwable unused13) {
                    oe5Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(ikdVar);
        if (ikdVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((ikd) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                fkd fkdVar = new fkd(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(fkdVar);
                ArrayList arrayList9 = (ArrayList) ekdVar2.d.r();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    oe5 oe5Var8 = (oe5) obj10;
                    try {
                        try {
                            oe5Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        oe5Var8.getClass();
                    }
                }
                ekdVar2.g(ikd.a(1009, fkdVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((ikd) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((ikd) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl9.g():void");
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
            r24 r24Var = this.n;
            if (r24Var != null) {
                r24Var.cancel();
                this.n = null;
            }
            this.n = new r24(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(ikd ikdVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = ikdVar.e) == 1 || i == 2)) || !ikdVar.b) {
            if (!ikdVar.c) {
                if (!ikdVar.d) {
                    int i2 = ikdVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(ikdVar.e);
                                throw new fkd(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!ikdVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!ikdVar.a) {
                                throw new fkd(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = ikdVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new fkd(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new fkd(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = ikdVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new fkd(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new fkd(30, "A frame from the server is masked.");
                }
                throw new fkd(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new fkd(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new fkd(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
