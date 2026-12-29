package defpackage;

import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ag4 {
    public static xu5 i1;
    public File A;
    public boolean A0;
    public final boolean B;
    public boolean B0;
    public long C;
    public final ArrayList C0;
    public long D;
    public ArrayList D0;
    public long E;
    public ArrayList E0;
    public long F;
    public ArrayList F0;
    public byte G;
    public File G0;
    public final byte[] H;
    public File H0;
    public int I;
    public File I0;
    public final int J;
    public File J0;
    public boolean K;
    public File K0;
    public long L;
    public boolean L0;
    public ArrayList M;
    public final String M0;
    public volatile ArrayList N;
    public RandomAccessFile N0;
    public ArrayList O;
    public RandomAccessFile O0;
    public long P;
    public RandomAccessFile P0;
    public int Q;
    public File Q0;
    public boolean R;
    public File R0;
    public int S;
    public boolean S0;
    public final int T;
    public int T0;
    public h6c U;
    public final bh4 U0;
    public final icc V;
    public volatile boolean V0;
    public final wyf W;
    public volatile boolean W0;
    public volatile byte X;
    public boolean X0;
    public volatile boolean Y;
    public final int Y0;
    public long Z;
    public iz Z0;
    public boolean a;
    public long a0;
    public long a1;
    public bg4 b;
    public final long b0;
    public rg4 b1;
    public boolean c;
    public long c0;
    public final Runnable c1;
    public long d;
    public long d0;
    public long d1;
    public boolean e;
    public zf4 e0;
    public long e1;
    public boolean f;
    public ng4 f0;
    public long f1;
    public byte g;
    public final byte[] g0;
    public int g1;
    public final Runnable h;
    public final byte[] h0;
    public c04 i;
    public int i0;
    public boolean j;
    public int j0;
    public final boolean k;
    public int k0;
    public volatile boolean l;
    public int l0;
    public boolean m;
    public boolean m0;
    public ArrayList n;
    public boolean n0;
    public int o;
    public Object o0;
    public byte p;
    public HashMap p0;
    public byte q;
    public final boolean q0;
    public String r;
    public byte[] r0;
    public String s;
    public byte[] s0;
    public HashMap t;
    public boolean t0;
    public HashMap u;
    public byte[] u0;
    public RandomAccessFile v;
    public byte[] v0;
    public int w;
    public byte[] w0;
    public int x;
    public int x0;
    public boolean y;
    public boolean y0;
    public boolean z;
    public boolean z0;
    public static volatile js3 h1 = new js3("writeFileQueue");
    public static final Object j1 = new Object();

    public ag4(Object obj, TLRPC.Document document) {
        boolean z;
        int lastIndexOf;
        this.g = (byte) 2;
        this.h = new qf4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new qf4(this, (byte) 4);
        this.k = dc7.Y4(document);
        if (document != null && !dc7.Z2(document)) {
            "application/x-tgwallpattern".equals(document.mime_type);
        }
        u();
        try {
            this.o0 = obj;
            this.j = obj instanceof TL_stories.TL_storyItem;
            this.U0 = pg4.G(obj);
            String str = "";
            if (document instanceof TLRPC.TL_documentEncrypted) {
                j6c j6cVar = new j6c((byte) 0);
                this.U = j6cVar;
                j6cVar.id = document.id;
                j6cVar.access_hash = document.access_hash;
                int i = document.dc_id;
                this.S = i;
                this.T = i;
                byte[] bArr = new byte[32];
                this.h0 = bArr;
                System.arraycopy(document.iv, 0, bArr, 0, 32);
                this.g0 = document.key;
            } else if (document instanceof TLRPC.TL_document) {
                ?? tLObject = new TLObject();
                this.U = tLObject;
                tLObject.id = document.id;
                tLObject.access_hash = document.access_hash;
                byte[] bArr2 = document.file_reference;
                tLObject.file_reference = bArr2;
                tLObject.thumb_size = "";
                if (bArr2 == null) {
                    tLObject.file_reference = new byte[0];
                }
                int i2 = document.dc_id;
                this.S = i2;
                this.T = i2;
                this.n0 = true;
                int size = document.attributes.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    } else if (document.attributes.get(i3) instanceof b1c) {
                        this.B = true;
                        this.J = document.attributes.get(i3).preload_prefix_size;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (this.j && this.B && this.J <= 0) {
                    this.J = 524288;
                }
            }
            if (!"application/x-tgsticker".equals(document.mime_type) && !"application/x-tgwallpattern".equals(document.mime_type)) {
                z = false;
            } else {
                z = true;
            }
            this.X0 = z;
            long j = document.size;
            this.a0 = j;
            if (this.g0 != null && j % 16 != 0) {
                long j2 = 16 - (j % 16);
                this.b0 = j2;
                this.a0 = j + j2;
            }
            String D = pg4.D(document);
            this.M0 = D;
            if (D != null && (lastIndexOf = D.lastIndexOf(46)) != -1) {
                str = D.substring(lastIndexOf);
                this.M0 = str;
            } else {
                this.M0 = "";
            }
            if ("audio/ogg".equals(document.mime_type)) {
                this.Y0 = 50331648;
            } else {
                String str2 = document.mime_type;
                if (!"video/mp4".equals(str2) && (!apa.x0 || !"video/x-matroska".equals(str2))) {
                    this.Y0 = 67108864;
                } else {
                    this.Y0 = 33554432;
                }
            }
            if (str.length() <= 1) {
                this.M0 = pg4.E(document.mime_type);
            }
        } catch (Exception e) {
            ug4.g(e, true);
            j(0, true);
        }
    }

    public static void o(long j, long j2, ArrayList arrayList) {
        boolean z;
        if (arrayList != null && j2 >= j) {
            int size = arrayList.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                yf4 yf4Var = (yf4) arrayList.get(i2);
                if (j == yf4Var.b) {
                    yf4Var.b = j2;
                } else if (j2 == yf4Var.a) {
                    yf4Var.a = j;
                }
                z = true;
            }
            z = false;
            Collections.sort(arrayList, new b23((byte) 17));
            while (i < arrayList.size() - 1) {
                yf4 yf4Var2 = (yf4) arrayList.get(i);
                int i3 = i + 1;
                yf4 yf4Var3 = (yf4) arrayList.get(i3);
                if (yf4Var2.b == yf4Var3.a) {
                    yf4Var2.b = yf4Var3.b;
                    arrayList.remove(i3);
                    i--;
                }
                i++;
            }
            if (!z) {
                arrayList.add(new yf4(j, j2));
            }
        }
    }

    public final void a(long j, long j2, ArrayList arrayList, boolean z) {
        if (arrayList != null && j2 >= j) {
            int size = arrayList.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                yf4 yf4Var = (yf4) arrayList.get(i);
                long j3 = yf4Var.a;
                int i2 = (j > j3 ? 1 : (j == j3 ? 0 : -1));
                long j4 = yf4Var.b;
                if (i2 <= 0) {
                    if (j2 >= j4) {
                        arrayList.remove(i);
                    } else if (j2 > j3) {
                        yf4Var.a = j2;
                    }
                    z2 = true;
                    break;
                }
                if (j2 < j4) {
                    arrayList.add(0, new yf4(j3, j));
                    yf4Var.a = j2;
                } else if (j < j4) {
                    yf4Var.b = j;
                }
                z2 = true;
                break;
            }
            if (z) {
                if (z2) {
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    if (this.i != null) {
                        h1.a(this.i);
                    }
                    synchronized (this) {
                        this.V0 = true;
                    }
                    js3 js3Var = h1;
                    c04 c04Var = new c04(this, arrayList2, (byte) 19);
                    this.i = c04Var;
                    js3Var.b(c04Var);
                    i();
                } else if (z21.a) {
                    ug4.d(this.I0 + " downloaded duplicate file part " + j + " - " + j2);
                }
            }
        }
    }

    public final void b() {
        if (this.M == null) {
            long j = (this.Z / 131072) << 17;
            this.Z = j;
            this.P = j;
            this.N0.seek(j);
            return;
        }
        ArrayList arrayList = new ArrayList(this.M);
        Collections.sort(arrayList, new b23((byte) 18));
        this.M.clear();
        this.O.clear();
        this.Z = this.a0;
        yf4 yf4Var = null;
        for (int i = 0; i < arrayList.size(); i++) {
            yf4 yf4Var2 = (yf4) arrayList.get(i);
            long j2 = (yf4Var2.a / 131072) << 17;
            long min = Math.min(this.a0, ((yf4Var2.b + 131071) / 131072) << 17);
            if (min > j2) {
                if (yf4Var != null) {
                    long j3 = yf4Var.b;
                    if (j2 <= j3) {
                        yf4Var.b = Math.max(j3, min);
                    }
                }
                ArrayList arrayList2 = this.M;
                yf4 yf4Var3 = new yf4(j2, min);
                arrayList2.add(yf4Var3);
                yf4Var = yf4Var3;
            }
        }
        for (int i2 = 0; i2 < this.M.size(); i2++) {
            yf4 yf4Var4 = (yf4) this.M.get(i2);
            this.O.add(new yf4(yf4Var4.a, yf4Var4.b));
            this.Z -= yf4Var4.b - yf4Var4.a;
        }
        this.P = this.Z;
        if (this.M == null) {
            return;
        }
        this.N = new ArrayList(this.M);
    }

    public final boolean c(zf4 zf4Var) {
        if (zf4Var.j) {
            if (this.a0 <= 0) {
                HashMap hashMap = this.p0;
                if (hashMap != null && hashMap.containsKey(Long.valueOf(zf4Var.e))) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void d() {
        try {
            RandomAccessFile randomAccessFile = this.N0;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.getChannel().close();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                this.N0.close();
                this.N0 = null;
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        try {
            RandomAccessFile randomAccessFile2 = this.v;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.getChannel().close();
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                this.v.close();
                this.v = null;
            }
        } catch (Exception e4) {
            ug4.g(e4, true);
        }
        try {
            if (this.P0 != null) {
                synchronized (this) {
                    if (!this.V0) {
                        try {
                            this.P0.getChannel().close();
                        } catch (Exception e5) {
                            ug4.g(e5, true);
                        }
                        this.P0.close();
                        this.P0 = null;
                    } else {
                        this.W0 = true;
                    }
                }
            }
        } catch (Exception e6) {
            ug4.g(e6, true);
        }
        try {
            RandomAccessFile randomAccessFile3 = this.O0;
            if (randomAccessFile3 != null) {
                randomAccessFile3.close();
                this.O0 = null;
            }
        } catch (Exception e7) {
            ug4.g(e7, true);
        }
        if (this.F0 != null) {
            int i = 0;
            while (true) {
                int size = this.F0.size();
                ArrayList arrayList = this.F0;
                if (i < size) {
                    zf4 zf4Var = (zf4) arrayList.get(i);
                    jld jldVar = zf4Var.f;
                    if (jldVar != null) {
                        jldVar.disableFree = false;
                        jldVar.freeResources();
                    } else {
                        lld lldVar = zf4Var.g;
                        if (lldVar != null) {
                            lldVar.disableFree = false;
                            lldVar.freeResources();
                        } else {
                            gld gldVar = zf4Var.h;
                            if (gldVar != null) {
                                gldVar.disableFree = false;
                                gldVar.freeResources();
                            }
                        }
                    }
                    i++;
                } else {
                    arrayList.clear();
                    return;
                }
            }
        }
    }

    public final void e(zf4 zf4Var, boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = Long.MAX_VALUE;
        int i = 0;
        while (true) {
            int size = this.D0.size();
            arrayList = this.D0;
            if (i >= size) {
                break;
            }
            zf4 zf4Var2 = (zf4) arrayList.get(i);
            j = Math.min(zf4Var2.e, j);
            if (this.y) {
                this.u.remove(Long.valueOf(zf4Var2.e));
            } else {
                ArrayList arrayList3 = this.O;
                long j2 = zf4Var2.e;
                o(j2, zf4Var2.c + j2, arrayList3);
            }
            if (zf4Var != zf4Var2 && zf4Var2.a != 0) {
                zf4Var2.k = true;
                if (z2) {
                    this.E0.add(zf4Var2);
                    zf4Var2.m = new tf4(this, zf4Var2, (byte) 1);
                    ConnectionsManager.getInstance(this.Q).cancelRequest(zf4Var2.a, true, new uf4(zf4Var2, (byte) 0));
                } else {
                    ConnectionsManager.getInstance(this.Q).cancelRequest(zf4Var2.a, true);
                    zf4Var2.l = true;
                }
            }
            i++;
        }
        arrayList.clear();
        nm.h3(new qf4(this, (byte) 3));
        int i2 = 0;
        while (true) {
            int size2 = this.F0.size();
            arrayList2 = this.F0;
            if (i2 >= size2) {
                break;
            }
            zf4 zf4Var3 = (zf4) arrayList2.get(i2);
            if (this.y) {
                this.u.remove(Long.valueOf(zf4Var3.e));
            } else {
                ArrayList arrayList4 = this.O;
                long j3 = zf4Var3.e;
                o(j3, zf4Var3.c + j3, arrayList4);
            }
            jld jldVar = zf4Var3.f;
            if (jldVar != null) {
                jldVar.disableFree = false;
                jldVar.freeResources();
            } else {
                lld lldVar = zf4Var3.g;
                if (lldVar != null) {
                    lldVar.disableFree = false;
                    lldVar.freeResources();
                } else {
                    gld gldVar = zf4Var3.h;
                    if (gldVar != null) {
                        gldVar.disableFree = false;
                        gldVar.freeResources();
                    }
                }
            }
            j = Math.min(zf4Var3.e, j);
            i2++;
        }
        arrayList2.clear();
        this.k0 = 0;
        if (!z && this.y) {
            this.P = this.x;
        } else if (this.M == null) {
            this.Z = j;
            this.P = j;
        }
    }

    public final long f(long j, long j2, NativeByteBuffer nativeByteBuffer) {
        long j3;
        int limit = nativeByteBuffer.limit();
        long j4 = j;
        while (j4 >= j2 - 16) {
            long j5 = j2 + limit;
            if (j4 >= j5) {
                break;
            }
            int i = (j4 > (j5 - 16) ? 1 : (j4 == (j5 - 16) ? 0 : -1));
            byte[] bArr = this.H;
            if (i >= 0) {
                long j6 = j5 - j4;
                if (j6 <= 2147483647L) {
                    this.I = (int) j6;
                    nativeByteBuffer.position(nativeByteBuffer.limit() - this.I);
                    nativeByteBuffer.readBytes(bArr, 0, this.I, false);
                    return j5;
                }
                gn4.h("!!!");
                return 0L;
            }
            if (this.I != 0) {
                nativeByteBuffer.position(0);
                int i2 = this.I;
                nativeByteBuffer.readBytes(bArr, i2, 16 - i2, false);
                this.I = 0;
                j3 = 0;
            } else {
                j3 = 0;
                long j7 = j4 - j2;
                if (j7 <= 2147483647L) {
                    nativeByteBuffer.position((int) j7);
                    nativeByteBuffer.readBytes(bArr, 0, 16, false);
                } else {
                    gn4.h("!!!");
                    return 0L;
                }
            }
            int i3 = ((bArr[0] & 255) << 24) + ((bArr[1] & 255) << 16) + ((bArr[2] & 255) << 8) + (bArr[3] & 255);
            if (i3 != 0) {
                if (i3 == 1) {
                    i3 = ((bArr[12] & 255) << 24) + ((bArr[13] & 255) << 16) + ((bArr[14] & 255) << 8) + (bArr[15] & 255);
                }
                if (bArr[4] == 109 && bArr[5] == 111 && bArr[6] == 111 && bArr[7] == 118) {
                    return -i3;
                }
                j4 += i3;
                if (j4 >= j5) {
                    return j4;
                }
            } else {
                return j3;
            }
        }
        return 0L;
    }

    public final File g() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        File[] fileArr = new File[1];
        Utilities.d.b(new ex2(this, fileArr, countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        return fileArr[0];
    }

    public final long h(long j, long j2, ArrayList arrayList) {
        long j3;
        if (arrayList != null && this.X != 3 && !arrayList.isEmpty()) {
            int size = arrayList.size();
            yf4 yf4Var = null;
            int i = 0;
            while (true) {
                if (i < size) {
                    yf4 yf4Var2 = (yf4) arrayList.get(i);
                    long j4 = yf4Var2.a;
                    if (j <= j4 && (yf4Var == null || j4 < yf4Var.a)) {
                        yf4Var = yf4Var2;
                    }
                    if (j4 <= j && yf4Var2.b > j) {
                        j3 = 0;
                        break;
                    }
                    i++;
                } else {
                    j3 = j2;
                    break;
                }
            }
            if (j3 != 0) {
                if (yf4Var != null) {
                    return Math.min(j2, yf4Var.a - j);
                }
                return Math.min(j2, Math.max(this.a0 - j, 0L));
            }
        } else if (this.X == 3) {
            return j2;
        } else {
            long j5 = this.Z;
            if (j5 != 0) {
                return Math.min(j2, Math.max(j5 - j, 0L));
            }
        }
        return 0L;
    }

    public final void i() {
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((bg4) this.n.get(i)).a();
            }
        }
    }

    public final void j(int i, boolean z) {
        byte b;
        d();
        if (i == 1) {
            b = 4;
        } else {
            b = 2;
        }
        this.X = b;
        if (this.f0 != null && z21.a) {
            long j = 0;
            if (this.a1 != 0) {
                j = System.currentTimeMillis() - this.a1;
            }
            File file = this.I0;
            if (i == 1) {
                ug4.b("cancel downloading file to " + file + " time = " + j + " dc = " + this.S + " size = " + nm.j0(this.a0, false, false));
            } else {
                ug4.b("failed downloading file to " + file + " reason = " + i + " time = " + j + " dc = " + this.S + " size = " + nm.j0(this.a0, false, false));
            }
        }
        if (z) {
            Utilities.d.b(new sf4(this, i, (byte) 0));
            return;
        }
        ng4 ng4Var = this.f0;
        if (ng4Var != null) {
            ng4Var.b(this, i);
        }
        i();
    }

    public final void k(int i, boolean z, boolean z2) {
        if (this.X != 1 && this.X != 5) {
            return;
        }
        this.X = (byte) 3;
        i();
        d();
        if (!this.y && !z2) {
            h1.b(new jga(this, this.J0, this.K0, this.A, this.G0, z, (byte) 9));
            this.J0 = null;
            this.K0 = null;
            this.A = null;
            this.f0.getClass();
            pg4.N.b(new c04(this, this.b1, (byte) 24));
            return;
        }
        this.z = true;
        boolean z3 = z21.a;
        File file = this.G0;
        if (i == 1) {
            ug4.b("file already exist " + file);
        } else {
            StringBuilder sb = new StringBuilder("finished preloading file to ");
            sb.append(file);
            sb.append(" loaded ");
            sb.append(this.Z);
            sb.append(" of ");
            sb.append(this.a0);
            sb.append(" prefSize=");
            h50.q(this.J, sb);
        }
        if (this.U0 != null) {
            if (this.G0 != null) {
                ch4 ch4Var = pg4.I(this.Q).d;
                List singletonList = Collections.singletonList(new w81(this.G0));
                ch4Var.getClass();
                ch4Var.i(new c04(ch4Var, singletonList, (byte) 26));
            }
            if (this.K0 != null) {
                ch4 ch4Var2 = pg4.I(this.Q).d;
                List singletonList2 = Collections.singletonList(new w81(this.K0));
                ch4Var2.getClass();
                ch4Var2.i(new c04(ch4Var2, singletonList2, (byte) 26));
            }
        }
        this.f0.getClass();
        pg4.N.b(new c04(this, this.b1, (byte) 24));
        this.f0.c(this, this.I0);
    }

    public final void l(zf4 zf4Var) {
        if (z21.a) {
            ug4.d("invalid cdn response " + this.r + " offset = " + zf4Var.e);
        }
        j(0, false);
        this.G0.delete();
    }

    public final void m() {
        if (this.X != 1) {
            return;
        }
        this.Y = true;
        this.d1 = 0L;
        Utilities.d.b(new qf4(this, (byte) 1));
    }

    public final boolean n(defpackage.zf4 r43, org.telegram.tgnet.TLRPC.TL_error r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag4.n(zf4, org.telegram.tgnet.TLRPC$TL_error):boolean");
    }

    public final void p(zf4 zf4Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        d5d d5dVar;
        if (this.z0) {
            return;
        }
        e(null, false, false);
        this.z0 = true;
        this.A0 = true;
        Object obj = this.o0;
        if (obj instanceof dc7) {
            dc7 dc7Var = (dc7) obj;
            if (dc7Var.j1() < 0 && (message = dc7Var.k) != null && (messageMedia = message.media) != null && (d5dVar = messageMedia.webpage) != null) {
                this.o0 = d5dVar;
                this.j = false;
            }
        }
        if (z21.a) {
            ug4.b("debug_loading: " + this.I0.getName() + " file reference expired ");
        }
        rh4.n(this.Q).u(new Object[]{this.U, this, zf4Var}, this.o0);
    }

    public final void q(boolean z) {
        if (this.y != z) {
            if (!z || this.a0 > 2097152) {
                ug4.d("setIsPreloadVideoOperation " + z + " file=" + this.r);
                if (!z && this.y) {
                    if (this.X == 3) {
                        this.y = z;
                        if (this.i0 != 0 && !this.e && !this.j && !this.q0) {
                            t();
                        }
                        this.X = (byte) 0;
                        this.z = false;
                        r();
                        return;
                    } else if (this.X == 1) {
                        Utilities.d.b(new vf4(this, z, (byte) 2));
                        return;
                    } else {
                        this.y = z;
                        return;
                    }
                }
                this.y = z;
            }
        }
    }

    public final void r() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag4.r():void");
    }

    public final void s(int r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag4.s(int):void");
    }

    public final void t() {
        boolean z;
        byte b;
        if (!mk7.w1(this.Q).r4.L0.f && this.a0 > 0 && this.g0 == null && !this.m0 && !this.y && this.J == 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        if (z) {
            boolean p = t9f.h(this.Q).p();
            int i = 2;
            if (p) {
                b = 8;
            } else {
                b = 2;
            }
            this.g = b;
            if (p) {
                i = 16;
            }
            this.j0 = (i << 20) / this.i0;
        }
    }

    public final void u() {
        if ((this.J > 0 || mk7.w1(this.Q).r4.j3.f) && !this.e) {
            this.o = 524288;
            this.p = (byte) 8;
            this.q = (byte) 8;
        } else {
            this.o = 131072;
            this.p = (byte) 4;
            this.q = (byte) 4;
        }
        if (this.j) {
            this.o = 131072;
            this.q = (byte) 8;
        }
    }

    public ag4(n8a n8aVar) {
        this.g = (byte) 2;
        this.h = new qf4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new qf4(this, (byte) 4);
        u();
        j6c j6cVar = new j6c((byte) 1);
        this.U = j6cVar;
        jpc jpcVar = n8aVar.b;
        j6cVar.id = jpcVar.id;
        j6cVar.access_hash = jpcVar.access_hash;
        this.S = jpcVar.dc_id;
        this.a0 = jpcVar.size;
        this.n0 = true;
        this.Y0 = 67108864;
        this.M0 = ".jpg";
    }

    public ag4(int i, wyf wyfVar) {
        this.g = (byte) 2;
        this.h = new qf4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new qf4(this, (byte) 4);
        u();
        this.Q = i;
        this.W = wyfVar;
        this.V = wyfVar.b;
        this.a0 = wyfVar.d;
        int i2 = mk7.w1(i).x3;
        this.S = i2;
        this.T = i2;
        String J = pg4.J(wyfVar.e);
        if (wyfVar.e.startsWith("image/")) {
            this.Y0 = 16777216;
        } else if (wyfVar.e.equals("audio/ogg")) {
            this.Y0 = 50331648;
        } else if (wyfVar.e.startsWith("video/")) {
            this.Y0 = 33554432;
        } else {
            this.Y0 = 67108864;
        }
        this.n0 = true;
        this.M0 = zt5.x(wyfVar.a, J);
    }

    public ag4(au5 au5Var, Object obj, String str, long j) {
        h6c h6cVar;
        this.g = (byte) 2;
        boolean z = false;
        this.h = new qf4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new qf4(this, (byte) 4);
        u();
        this.o0 = obj;
        this.j = obj instanceof TL_stories.TL_storyItem;
        this.U0 = pg4.G(obj);
        this.q0 = au5Var.p == 2;
        if (au5Var.c != null) {
            j6c j6cVar = new j6c((byte) 0);
            this.U = j6cVar;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = au5Var.f;
            long j2 = tL_fileLocationToBeDeprecated.volume_id;
            j6cVar.id = j2;
            j6cVar.volume_id = j2;
            j6cVar.local_id = tL_fileLocationToBeDeprecated.local_id;
            j6cVar.access_hash = au5Var.e;
            byte[] bArr = new byte[32];
            this.h0 = bArr;
            System.arraycopy(au5Var.d, 0, bArr, 0, 32);
            this.g0 = au5Var.c;
        } else if (au5Var.n != null) {
            ?? tLObject = new TLObject();
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = au5Var.f;
            long j3 = tL_fileLocationToBeDeprecated2.volume_id;
            tLObject.id = j3;
            tLObject.volume_id = j3;
            tLObject.local_id = tL_fileLocationToBeDeprecated2.local_id;
            tLObject.photo_id = au5Var.s;
            tLObject.big = au5Var.m == 0;
            tLObject.peer = au5Var.n;
            this.U = tLObject;
        } else if (au5Var.o != null) {
            ?? tLObject2 = new TLObject();
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = au5Var.f;
            long j4 = tL_fileLocationToBeDeprecated3.volume_id;
            tLObject2.id = j4;
            tLObject2.volume_id = j4;
            tLObject2.local_id = tL_fileLocationToBeDeprecated3.local_id;
            tLObject2.thumb_version = au5Var.q;
            tLObject2.stickerset = au5Var.o;
            this.U = tLObject2;
        } else if (au5Var.u != null) {
            if (au5Var.s != 0) {
                ?? tLObject3 = new TLObject();
                this.U = tLObject3;
                tLObject3.id = au5Var.s;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated4 = au5Var.f;
                tLObject3.volume_id = tL_fileLocationToBeDeprecated4.volume_id;
                tLObject3.local_id = tL_fileLocationToBeDeprecated4.local_id;
                tLObject3.access_hash = au5Var.e;
                tLObject3.file_reference = au5Var.b;
                tLObject3.thumb_size = au5Var.u;
                h6cVar = tLObject3;
                if (au5Var.p == 2) {
                    this.n0 = true;
                    h6cVar = tLObject3;
                }
            } else {
                ?? tLObject4 = new TLObject();
                this.U = tLObject4;
                tLObject4.id = au5Var.t;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated5 = au5Var.f;
                tLObject4.volume_id = tL_fileLocationToBeDeprecated5.volume_id;
                tLObject4.local_id = tL_fileLocationToBeDeprecated5.local_id;
                tLObject4.access_hash = au5Var.e;
                tLObject4.file_reference = au5Var.b;
                tLObject4.thumb_size = au5Var.u;
                h6cVar = tLObject4;
            }
            if (h6cVar.file_reference == null) {
                h6cVar.file_reference = new byte[0];
            }
        } else {
            ?? tLObject5 = new TLObject();
            this.U = tLObject5;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated6 = au5Var.f;
            tLObject5.volume_id = tL_fileLocationToBeDeprecated6.volume_id;
            tLObject5.local_id = tL_fileLocationToBeDeprecated6.local_id;
            tLObject5.secret = au5Var.e;
            byte[] bArr2 = au5Var.b;
            tLObject5.file_reference = bArr2;
            if (bArr2 == null) {
                tLObject5.file_reference = new byte[0];
            }
            this.n0 = true;
        }
        byte b = au5Var.p;
        this.X0 = (b == 1 || b == 3) ? true : z;
        int i = au5Var.a;
        this.S = i;
        this.T = i;
        this.Y0 = 16777216;
        this.a0 = j;
        this.M0 = str == null ? "jpg" : str;
    }
}
