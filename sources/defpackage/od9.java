package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class od9 extends pwf {
    public boolean b;
    public nwf c;
    public final ArrayList d;
    public final gf8 e;
    public final Object f;
    public Timer h;
    public r04 n;
    public short r;
    public boolean s;

    public od9(jwf jwfVar) {
        super("ReadingThread", jwfVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = jwfVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            kwf kwfVar = new kwf(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            sm4 sm4Var = this.a.d;
            sm4Var.e(kwfVar);
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    mb5Var.getClass();
                }
            }
        }
        jwf jwfVar = this.a;
        nwf nwfVar = this.c;
        synchronized (jwfVar.g) {
            jwfVar.q = true;
            jwfVar.s = nwfVar;
            if (jwfVar.r) {
                jwfVar.d();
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
            mb5 mb5Var = (mb5) obj;
            try {
                try {
                    mb5Var.getClass();
                } catch (Throwable unused) {
                    mb5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        jwf jwfVar = this.a;
        jwfVar.getClass();
        sm4 sm4Var = jwfVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = wm7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.b((jwf) sm4Var.c, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    mb5Var.getClass();
                }
            }
        } catch (Throwable th) {
            jwfVar.d.e(new kwf(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) sm4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                mb5 mb5Var2 = (mb5) obj2;
                try {
                    try {
                        mb5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    mb5Var2.getClass();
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
            r04 r04Var = this.n;
            if (r04Var != null) {
                r04Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (kwf e) {
            jwf jwfVar = this.a;
            jwfVar.d.e(e);
            ArrayList arrayList = (ArrayList) jwfVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.getClass();
                    } catch (Throwable unused) {
                        mb5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            jwfVar.g(nwf.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(nwf nwfVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mb5 mb5Var = (mb5) obj;
            try {
                try {
                    mb5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                mb5Var.getClass();
            }
        }
        int i3 = nwfVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            b99 b99Var = this.a.b;
                            this.c = nwfVar;
                            synchronized (b99Var) {
                                int i4 = b99Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    b99Var.b = 4;
                                    if (b99Var.c == 1) {
                                        b99Var.c = 2;
                                    }
                                    this.a.g(nwfVar);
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
                                mb5 mb5Var2 = (mb5) obj2;
                                try {
                                    try {
                                        mb5Var2.getClass();
                                    } catch (Throwable unused3) {
                                        mb5Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            jwf jwfVar = this.a;
                            ArrayList arrayList3 = (ArrayList) jwfVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                mb5 mb5Var3 = (mb5) obj3;
                                try {
                                    try {
                                        mb5Var3.getClass();
                                    } catch (Throwable unused5) {
                                        mb5Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = nwfVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            jwfVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                mb5 mb5Var4 = (mb5) obj5;
                                try {
                                    try {
                                        mb5Var4.getClass();
                                    } catch (Throwable unused7) {
                                        mb5Var4.getClass();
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
                        mb5 mb5Var5 = (mb5) obj6;
                        try {
                            try {
                                mb5Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            mb5Var5.getClass();
                        }
                    }
                    if (!nwfVar.a) {
                        this.d.add(nwfVar);
                    } else {
                        byte[] bArr3 = nwfVar.g;
                        if (this.e != null && nwfVar.b) {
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
                    mb5 mb5Var6 = (mb5) obj7;
                    try {
                        try {
                            mb5Var6.getClass();
                        } catch (Throwable unused11) {
                            mb5Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!nwfVar.a) {
                    this.d.add(nwfVar);
                } else {
                    byte[] bArr4 = nwfVar.g;
                    if (this.e != null && nwfVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        jwf jwfVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) jwfVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            mb5 mb5Var7 = (mb5) obj8;
            try {
                try {
                    mb5Var7.getClass();
                } catch (Throwable unused13) {
                    mb5Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(nwfVar);
        if (nwfVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((nwf) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                kwf kwfVar = new kwf(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.e(kwfVar);
                ArrayList arrayList9 = (ArrayList) jwfVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    mb5 mb5Var8 = (mb5) obj10;
                    try {
                        try {
                            mb5Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        mb5Var8.getClass();
                    }
                }
                jwfVar2.g(nwf.a(1009, kwfVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((nwf) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((nwf) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od9.g():void");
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
            r04 r04Var = this.n;
            if (r04Var != null) {
                r04Var.cancel();
                this.n = null;
            }
            this.n = new r04(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(nwf nwfVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = nwfVar.e) == 1 || i == 2)) || !nwfVar.b) {
            if (!nwfVar.c) {
                if (!nwfVar.d) {
                    int i2 = nwfVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(nwfVar.e);
                                throw new kwf(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!nwfVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!nwfVar.a) {
                                throw new kwf(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = nwfVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new kwf(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new kwf(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = nwfVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new kwf(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new kwf(30, "A frame from the server is masked.");
                }
                throw new kwf(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new kwf(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new kwf(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
