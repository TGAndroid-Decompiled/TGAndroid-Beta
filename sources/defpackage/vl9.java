package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class vl9 extends rld {
    public boolean b;
    public pld c;
    public final ArrayList d;
    public final om8 e;
    public final Object f;
    public Timer h;
    public x34 n;
    public short r;
    public boolean s;

    public vl9(lld lldVar) {
        super("ReadingThread", lldVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = lldVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            mld mldVar = new mld(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            tq4 tq4Var = this.a.d;
            tq4Var.d(mldVar);
            ArrayList arrayList = (ArrayList) tq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        uf5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    uf5Var.getClass();
                }
            }
        }
        lld lldVar = this.a;
        pld pldVar = this.c;
        synchronized (lldVar.g) {
            lldVar.q = true;
            lldVar.s = pldVar;
            if (lldVar.r) {
                lldVar.d();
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
            uf5 uf5Var = (uf5) obj;
            try {
                try {
                    uf5Var.getClass();
                } catch (Throwable unused) {
                    uf5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        lld lldVar = this.a;
        lldVar.getClass();
        tq4 tq4Var = lldVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = pt7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) tq4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        uf5Var.b((lld) tq4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    uf5Var.getClass();
                }
            }
        } catch (Throwable th) {
            lldVar.d.d(new mld(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) tq4Var.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                uf5 uf5Var2 = (uf5) obj2;
                try {
                    try {
                        uf5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    uf5Var2.getClass();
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
            x34 x34Var = this.n;
            if (x34Var != null) {
                x34Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (mld e) {
            lld lldVar = this.a;
            lldVar.d.d(e);
            ArrayList arrayList = (ArrayList) lldVar.d.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        uf5Var.getClass();
                    } catch (Throwable unused) {
                        uf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            lldVar.g(pld.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(pld pldVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            uf5 uf5Var = (uf5) obj;
            try {
                try {
                    uf5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                uf5Var.getClass();
            }
        }
        int i3 = pldVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            gh9 gh9Var = this.a.b;
                            this.c = pldVar;
                            synchronized (gh9Var) {
                                int i4 = gh9Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    gh9Var.b = 4;
                                    if (gh9Var.c == 1) {
                                        gh9Var.c = 2;
                                    }
                                    this.a.g(pldVar);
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
                                uf5 uf5Var2 = (uf5) obj2;
                                try {
                                    try {
                                        uf5Var2.getClass();
                                    } catch (Throwable unused3) {
                                        uf5Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            lld lldVar = this.a;
                            ArrayList arrayList3 = (ArrayList) lldVar.d.r();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                uf5 uf5Var3 = (uf5) obj3;
                                try {
                                    try {
                                        uf5Var3.getClass();
                                    } catch (Throwable unused5) {
                                        uf5Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = pldVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            lldVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.r();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                uf5 uf5Var4 = (uf5) obj5;
                                try {
                                    try {
                                        uf5Var4.getClass();
                                    } catch (Throwable unused7) {
                                        uf5Var4.getClass();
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
                        uf5 uf5Var5 = (uf5) obj6;
                        try {
                            try {
                                uf5Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            uf5Var5.getClass();
                        }
                    }
                    if (!pldVar.a) {
                        this.d.add(pldVar);
                    } else {
                        byte[] bArr3 = pldVar.g;
                        if (this.e != null && pldVar.b) {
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
                    uf5 uf5Var6 = (uf5) obj7;
                    try {
                        try {
                            uf5Var6.getClass();
                        } catch (Throwable unused11) {
                            uf5Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!pldVar.a) {
                    this.d.add(pldVar);
                } else {
                    byte[] bArr4 = pldVar.g;
                    if (this.e != null && pldVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        lld lldVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) lldVar2.d.r();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            uf5 uf5Var7 = (uf5) obj8;
            try {
                try {
                    uf5Var7.getClass();
                } catch (Throwable unused13) {
                    uf5Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(pldVar);
        if (pldVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((pld) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                mld mldVar = new mld(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(mldVar);
                ArrayList arrayList9 = (ArrayList) lldVar2.d.r();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    uf5 uf5Var8 = (uf5) obj10;
                    try {
                        try {
                            uf5Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        uf5Var8.getClass();
                    }
                }
                lldVar2.g(pld.a(1009, mldVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((pld) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((pld) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl9.g():void");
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
            x34 x34Var = this.n;
            if (x34Var != null) {
                x34Var.cancel();
                this.n = null;
            }
            this.n = new x34(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(pld pldVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = pldVar.e) == 1 || i == 2)) || !pldVar.b) {
            if (!pldVar.c) {
                if (!pldVar.d) {
                    int i2 = pldVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(pldVar.e);
                                throw new mld(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!pldVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!pldVar.a) {
                                throw new mld(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = pldVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new mld(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new mld(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = pldVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new mld(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new mld(30, "A frame from the server is masked.");
                }
                throw new mld(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new mld(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new mld(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
