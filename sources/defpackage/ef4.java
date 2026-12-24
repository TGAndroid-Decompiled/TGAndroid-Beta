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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_upload_getCdnFileHashes;
public final class ef4 {
    public static cv5 m1;
    public boolean A;
    public boolean A0;
    public File B;
    public boolean B0;
    public final boolean C;
    public boolean C0;
    public long D;
    public RandomAccessFile D0;
    public long E;
    public byte[] E0;
    public long F;
    public boolean F0;
    public long G;
    public final ArrayList G0;
    public byte H;
    public ArrayList H0;
    public final byte[] I;
    public ArrayList I0;
    public int J;
    public ArrayList J0;
    public final int K;
    public File K0;
    public boolean L;
    public File L0;
    public long M;
    public File M0;
    public ArrayList N;
    public File N0;
    public volatile ArrayList O;
    public File O0;
    public ArrayList P;
    public boolean P0;
    public ArrayList Q;
    public final String Q0;
    public long R;
    public RandomAccessFile R0;
    public int S;
    public RandomAccessFile S0;
    public boolean T;
    public RandomAccessFile T0;
    public int U;
    public File U0;
    public final int V;
    public File V0;
    public TLRPC.InputFileLocation W;
    public boolean W0;
    public final TLRPC.InputWebFileLocation X;
    public int X0;
    public final vbd Y;
    public final fg4 Y0;
    public volatile byte Z;
    public volatile boolean Z0;
    public boolean a;
    public volatile boolean a0;
    public volatile boolean a1;
    public ff4 b;
    public long b0;
    public boolean b1;
    public boolean c;
    public long c0;
    public final int c1;
    public long d;
    public final long d0;
    public uy d1;
    public boolean e;
    public long e0;
    public long e1;
    public boolean f;
    public long f0;
    public wf4 f1;
    public byte g;
    public df4 g0;
    public final Runnable g1;
    public final Runnable h;
    public sf4 h0;
    public long h1;
    public z24 i;
    public final byte[] i0;
    public long i1;
    public boolean j;
    public final byte[] j0;
    public long j1;
    public final boolean k;
    public int k0;
    public int k1;
    public volatile boolean l;
    public int l0;
    public boolean m;
    public int m0;
    public ArrayList n;
    public int n0;
    public int o;
    public boolean o0;
    public byte p;
    public boolean p0;
    public byte q;
    public Object q0;
    public int r;
    public HashMap r0;
    public String s;
    public final boolean s0;
    public String t;
    public byte[] t0;
    public HashMap u;
    public byte[] u0;
    public HashMap v;
    public boolean v0;
    public RandomAccessFile w;
    public byte[] w0;
    public int x;
    public byte[] x0;
    public int y;
    public byte[] y0;
    public boolean z;
    public int z0;
    public static volatile wr3 l1 = new wr3("writeFileQueue");
    public static final Object n1 = new Object();

    public ef4(Object obj, TLRPC.Document document) {
        boolean z;
        int lastIndexOf;
        this.g = (byte) 2;
        this.h = new ue4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.r = 16000;
        this.I = new byte[24];
        this.Z = (byte) 0;
        this.G0 = new ArrayList();
        this.g1 = new ue4(this, (byte) 4);
        this.k = fc7.U4(document);
        if (document != null && !fc7.T2(document)) {
            "application/x-tgwallpattern".equals(document.mime_type);
        }
        s();
        try {
            this.q0 = obj;
            this.j = obj instanceof TL_stories.TL_storyItem;
            this.Y0 = uf4.G(obj);
            String str = "";
            if (document instanceof TLRPC.TL_documentEncrypted) {
                TLRPC.TL_inputEncryptedFileLocation tL_inputEncryptedFileLocation = new TLRPC.TL_inputEncryptedFileLocation();
                this.W = tL_inputEncryptedFileLocation;
                tL_inputEncryptedFileLocation.id = document.id;
                tL_inputEncryptedFileLocation.access_hash = document.access_hash;
                int i = document.dc_id;
                this.U = i;
                this.V = i;
                byte[] bArr = new byte[32];
                this.j0 = bArr;
                System.arraycopy(document.iv, 0, bArr, 0, 32);
                this.i0 = document.key;
            } else if (document instanceof TLRPC.TL_document) {
                TLRPC.TL_inputDocumentFileLocation tL_inputDocumentFileLocation = new TLRPC.TL_inputDocumentFileLocation();
                this.W = tL_inputDocumentFileLocation;
                tL_inputDocumentFileLocation.id = document.id;
                tL_inputDocumentFileLocation.access_hash = document.access_hash;
                byte[] bArr2 = document.file_reference;
                tL_inputDocumentFileLocation.file_reference = bArr2;
                tL_inputDocumentFileLocation.thumb_size = "";
                if (bArr2 == null) {
                    tL_inputDocumentFileLocation.file_reference = new byte[0];
                }
                int i2 = document.dc_id;
                this.U = i2;
                this.V = i2;
                this.p0 = true;
                int size = document.attributes.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    } else if (document.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                        this.C = true;
                        this.K = document.attributes.get(i3).preload_prefix_size;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (this.j && this.C && this.K <= 0) {
                    this.K = 524288;
                }
            }
            if (!"application/x-tgsticker".equals(document.mime_type) && !"application/x-tgwallpattern".equals(document.mime_type)) {
                z = false;
            } else {
                z = true;
            }
            this.b1 = z;
            long j = document.size;
            this.c0 = j;
            if (this.i0 != null && j % 16 != 0) {
                long j2 = 16 - (j % 16);
                this.d0 = j2;
                this.c0 = j + j2;
            }
            String D = uf4.D(document);
            this.Q0 = D;
            if (D != null && (lastIndexOf = D.lastIndexOf(46)) != -1) {
                str = D.substring(lastIndexOf);
                this.Q0 = str;
            } else {
                this.Q0 = "";
            }
            if ("audio/ogg".equals(document.mime_type)) {
                this.c1 = 50331648;
            } else {
                String str2 = document.mime_type;
                if (!"video/mp4".equals(str2) && (!hqa.x0 || !"video/x-matroska".equals(str2))) {
                    this.c1 = 67108864;
                } else {
                    this.c1 = 33554432;
                }
            }
            if (str.length() <= 1) {
                this.Q0 = uf4.E(document.mime_type);
            }
        } catch (Exception e) {
            zf4.g(e, true);
            h(0, true);
        }
    }

    public static void l(long j, long j2, ArrayList arrayList) {
        boolean z;
        if (arrayList != null && j2 >= j) {
            int size = arrayList.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                cf4 cf4Var = (cf4) arrayList.get(i2);
                if (j == cf4Var.b) {
                    cf4Var.b = j2;
                } else if (j2 == cf4Var.a) {
                    cf4Var.a = j;
                }
                z = true;
            }
            z = false;
            Collections.sort(arrayList, new t23((byte) 17));
            while (i < arrayList.size() - 1) {
                cf4 cf4Var2 = (cf4) arrayList.get(i);
                int i3 = i + 1;
                cf4 cf4Var3 = (cf4) arrayList.get(i3);
                if (cf4Var2.b == cf4Var3.a) {
                    cf4Var2.b = cf4Var3.b;
                    arrayList.remove(i3);
                    i--;
                }
                i++;
            }
            if (!z) {
                arrayList.add(new cf4(j, j2));
            }
        }
    }

    public final void a(long j, long j2, ArrayList arrayList, boolean z) {
        if (arrayList != null && j2 >= j) {
            int size = arrayList.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                cf4 cf4Var = (cf4) arrayList.get(i);
                long j3 = cf4Var.a;
                int i2 = (j > j3 ? 1 : (j == j3 ? 0 : -1));
                long j4 = cf4Var.b;
                if (i2 <= 0) {
                    if (j2 >= j4) {
                        arrayList.remove(i);
                    } else if (j2 > j3) {
                        cf4Var.a = j2;
                    }
                    z2 = true;
                    break;
                }
                if (j2 < j4) {
                    arrayList.add(0, new cf4(j3, j));
                    cf4Var.a = j2;
                } else if (j < j4) {
                    cf4Var.b = j;
                }
                z2 = true;
                break;
            }
            if (z) {
                if (z2) {
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    if (this.i != null) {
                        l1.a(this.i);
                    }
                    synchronized (this) {
                        this.Z0 = true;
                    }
                    wr3 wr3Var = l1;
                    z24 z24Var = new z24(this, arrayList2, (byte) 15);
                    this.i = z24Var;
                    wr3Var.b(z24Var);
                    g();
                } else if (l21.a) {
                    zf4.d(this.M0 + " downloaded duplicate file part " + j + " - " + j2);
                }
            }
        }
    }

    public final void b() {
        try {
            RandomAccessFile randomAccessFile = this.R0;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.getChannel().close();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                this.R0.close();
                this.R0 = null;
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        try {
            RandomAccessFile randomAccessFile2 = this.w;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.getChannel().close();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                this.w.close();
                this.w = null;
            }
        } catch (Exception e4) {
            zf4.g(e4, true);
        }
        try {
            RandomAccessFile randomAccessFile3 = this.D0;
            if (randomAccessFile3 != null) {
                try {
                    randomAccessFile3.getChannel().close();
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
                this.D0.close();
                this.D0 = null;
            }
        } catch (Exception e6) {
            zf4.g(e6, true);
        }
        try {
            if (this.T0 != null) {
                synchronized (this) {
                    if (!this.Z0) {
                        try {
                            this.T0.getChannel().close();
                        } catch (Exception e7) {
                            zf4.g(e7, true);
                        }
                        this.T0.close();
                        this.T0 = null;
                    } else {
                        this.a1 = true;
                    }
                }
            }
        } catch (Exception e8) {
            zf4.g(e8, true);
        }
        try {
            RandomAccessFile randomAccessFile4 = this.S0;
            if (randomAccessFile4 != null) {
                randomAccessFile4.close();
                this.S0 = null;
            }
        } catch (Exception e9) {
            zf4.g(e9, true);
        }
        if (this.J0 != null) {
            int i = 0;
            while (true) {
                int size = this.J0.size();
                ArrayList arrayList = this.J0;
                if (i < size) {
                    df4 df4Var = (df4) arrayList.get(i);
                    TLRPC.TL_upload_file tL_upload_file = df4Var.f;
                    if (tL_upload_file != null) {
                        tL_upload_file.disableFree = false;
                        tL_upload_file.freeResources();
                    } else {
                        TLRPC.TL_upload_webFile tL_upload_webFile = df4Var.g;
                        if (tL_upload_webFile != null) {
                            tL_upload_webFile.disableFree = false;
                            tL_upload_webFile.freeResources();
                        } else {
                            TLRPC.TL_upload_cdnFile tL_upload_cdnFile = df4Var.h;
                            if (tL_upload_cdnFile != null) {
                                tL_upload_cdnFile.disableFree = false;
                                tL_upload_cdnFile.freeResources();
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

    public final void c(df4 df4Var, boolean z, boolean z2) {
        ArrayList arrayList;
        int i;
        int i2;
        int[] iArr = new int[8];
        long j = Long.MAX_VALUE;
        for (int i3 = 0; i3 < this.H0.size(); i3++) {
            df4 df4Var2 = (df4) this.H0.get(i3);
            j = Math.min(df4Var2.e, j);
            if (this.z) {
                this.v.remove(Long.valueOf(df4Var2.e));
            } else {
                ArrayList arrayList2 = this.P;
                long j2 = df4Var2.e;
                l(j2, df4Var2.c + j2, arrayList2);
            }
            if (df4Var != df4Var2 && df4Var2.a != 0) {
                df4Var2.j = true;
                if (z2) {
                    this.I0.add(df4Var2);
                    df4Var2.l = new xe4(this, df4Var2, (byte) 1);
                    ConnectionsManager.getInstance(this.S).cancelRequest(df4Var2.a, true, new ye4(df4Var2, (byte) 0));
                } else {
                    ConnectionsManager.getInstance(this.S).cancelRequest(df4Var2.a, true);
                    df4Var2.k = true;
                }
                if (!st3.d()) {
                    int i4 = df4Var2.d >>> 16;
                    iArr[i4] = iArr[i4] + df4Var2.c;
                }
            }
        }
        for (int i5 = 0; i5 < 8; i5++) {
            int i6 = (i5 << 16) | 2;
            int i7 = iArr[i5];
            if (this.j && !st3.d()) {
                i = 262144;
            } else {
                i = 1048576;
            }
            if (i7 > i) {
                if (this.v0) {
                    i2 = this.z0;
                } else {
                    i2 = this.U;
                }
                ConnectionsManager.getInstance(this.S).discardConnection(i2, i6);
            }
        }
        this.H0.clear();
        bm.g3(new ue4(this, (byte) 3));
        int i8 = 0;
        while (true) {
            int size = this.J0.size();
            arrayList = this.J0;
            if (i8 >= size) {
                break;
            }
            df4 df4Var3 = (df4) arrayList.get(i8);
            if (this.z) {
                this.v.remove(Long.valueOf(df4Var3.e));
            } else {
                ArrayList arrayList3 = this.P;
                long j3 = df4Var3.e;
                l(j3, df4Var3.c + j3, arrayList3);
            }
            TLRPC.TL_upload_file tL_upload_file = df4Var3.f;
            if (tL_upload_file != null) {
                tL_upload_file.disableFree = false;
                tL_upload_file.freeResources();
            } else {
                TLRPC.TL_upload_webFile tL_upload_webFile = df4Var3.g;
                if (tL_upload_webFile != null) {
                    tL_upload_webFile.disableFree = false;
                    tL_upload_webFile.freeResources();
                } else {
                    TLRPC.TL_upload_cdnFile tL_upload_cdnFile = df4Var3.h;
                    if (tL_upload_cdnFile != null) {
                        tL_upload_cdnFile.disableFree = false;
                        tL_upload_cdnFile.freeResources();
                    }
                }
            }
            j = Math.min(df4Var3.e, j);
            i8++;
        }
        arrayList.clear();
        this.m0 = 0;
        if (!z && this.z) {
            this.R = this.y;
        } else if (this.N == null) {
            this.b0 = j;
            this.R = j;
        }
    }

    public final long d(long j, long j2, NativeByteBuffer nativeByteBuffer) {
        long j3;
        int limit = nativeByteBuffer.limit();
        long j4 = j;
        while (j4 >= j2 - 16) {
            long j5 = j2 + limit;
            if (j4 >= j5) {
                break;
            }
            int i = (j4 > (j5 - 16) ? 1 : (j4 == (j5 - 16) ? 0 : -1));
            byte[] bArr = this.I;
            if (i >= 0) {
                long j6 = j5 - j4;
                if (j6 <= 2147483647L) {
                    this.J = (int) j6;
                    nativeByteBuffer.position(nativeByteBuffer.limit() - this.J);
                    nativeByteBuffer.readBytes(bArr, 0, this.J, false);
                    return j5;
                }
                nm4.j("!!!");
                return 0L;
            }
            if (this.J != 0) {
                nativeByteBuffer.position(0);
                int i2 = this.J;
                nativeByteBuffer.readBytes(bArr, i2, 16 - i2, false);
                this.J = 0;
                j3 = 0;
            } else {
                j3 = 0;
                long j7 = j4 - j2;
                if (j7 <= 2147483647L) {
                    nativeByteBuffer.position((int) j7);
                    nativeByteBuffer.readBytes(bArr, 0, 16, false);
                } else {
                    nm4.j("!!!");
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

    public final File e() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        File[] fileArr = new File[1];
        Utilities.d.b(new n13(this, fileArr, countDownLatch, (byte) 25));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        return fileArr[0];
    }

    public final long f(long j, long j2, ArrayList arrayList) {
        long j3;
        if (arrayList != null && this.Z != 3 && !arrayList.isEmpty()) {
            int size = arrayList.size();
            cf4 cf4Var = null;
            int i = 0;
            while (true) {
                if (i < size) {
                    cf4 cf4Var2 = (cf4) arrayList.get(i);
                    long j4 = cf4Var2.a;
                    if (j <= j4 && (cf4Var == null || j4 < cf4Var.a)) {
                        cf4Var = cf4Var2;
                    }
                    if (j4 <= j && cf4Var2.b > j) {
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
                if (cf4Var != null) {
                    return Math.min(j2, cf4Var.a - j);
                }
                return Math.min(j2, Math.max(this.c0 - j, 0L));
            }
        } else if (this.Z == 3) {
            return j2;
        } else {
            long j5 = this.b0;
            if (j5 != 0) {
                return Math.min(j2, Math.max(j5 - j, 0L));
            }
        }
        return 0L;
    }

    public final void g() {
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ff4) this.n.get(i)).a();
            }
        }
    }

    public final void h(int i, boolean z) {
        byte b;
        b();
        if (i == 1) {
            b = 4;
        } else {
            b = 2;
        }
        this.Z = b;
        if (this.h0 != null && l21.a) {
            long j = 0;
            if (this.e1 != 0) {
                j = System.currentTimeMillis() - this.e1;
            }
            File file = this.M0;
            if (i == 1) {
                zf4.b("cancel downloading file to " + file + " time = " + j + " dc = " + this.U + " size = " + bm.j0(this.c0, false, false));
            } else {
                zf4.b("failed downloading file to " + file + " reason = " + i + " time = " + j + " dc = " + this.U + " size = " + bm.j0(this.c0, false, false));
            }
        }
        if (z) {
            Utilities.d.b(new we4(this, i, (byte) 0));
            return;
        }
        sf4 sf4Var = this.h0;
        if (sf4Var != null) {
            sf4Var.b(this, i);
        }
        g();
    }

    public final void i(int i, boolean z, boolean z2) {
        if (this.Z != 1 && this.Z != 5) {
            return;
        }
        this.Z = (byte) 3;
        g();
        b();
        if (!this.z && !z2) {
            l1.b(new kha(this, this.N0, this.O0, this.B, this.K0, z, (byte) 9));
            this.N0 = null;
            this.O0 = null;
            this.B = null;
            this.h0.getClass();
            uf4.K.b(new z24(this, this.f1, (byte) 20));
            return;
        }
        this.A = true;
        boolean z3 = l21.a;
        File file = this.K0;
        if (i == 1) {
            zf4.b("file already exist " + file);
        } else {
            StringBuilder sb = new StringBuilder("finished preloading file to ");
            sb.append(file);
            sb.append(" loaded ");
            sb.append(this.b0);
            sb.append(" of ");
            sb.append(this.c0);
            sb.append(" prefSize=");
            o40.q(this.K, sb);
        }
        if (this.Y0 != null) {
            if (this.K0 != null) {
                gg4 gg4Var = uf4.I(this.S).d;
                List singletonList = Collections.singletonList(new l81(this.K0));
                gg4Var.getClass();
                gg4Var.i(new z24(gg4Var, singletonList, (byte) 22));
            }
            if (this.O0 != null) {
                gg4 gg4Var2 = uf4.I(this.S).d;
                List singletonList2 = Collections.singletonList(new l81(this.O0));
                gg4Var2.getClass();
                gg4Var2.i(new z24(gg4Var2, singletonList2, (byte) 22));
            }
        }
        this.h0.getClass();
        uf4.K.b(new z24(this, this.f1, (byte) 20));
        this.h0.c(this, this.M0);
    }

    public final void j() {
        if (this.Z != 1) {
            return;
        }
        this.a0 = true;
        this.h1 = 0L;
        Utilities.d.b(new ue4(this, (byte) 1));
    }

    public final boolean k(defpackage.df4 r45, org.telegram.tgnet.TLRPC.TL_error r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef4.k(df4, org.telegram.tgnet.TLRPC$TL_error):boolean");
    }

    public final void m(long j) {
        if (this.F0) {
            return;
        }
        this.F0 = true;
        TLMethod_upload_getCdnFileHashes tLMethod_upload_getCdnFileHashes = new TLMethod_upload_getCdnFileHashes();
        tLMethod_upload_getCdnFileHashes.file_token = this.y0;
        tLMethod_upload_getCdnFileHashes.offset = j;
        ConnectionsManager.getInstance(this.S).sendRequest(tLMethod_upload_getCdnFileHashes, new tf(this, (byte) 25), null, null, 0, this.U, 1, true);
    }

    public final void n(df4 df4Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (this.B0) {
            return;
        }
        c(null, false, false);
        this.B0 = true;
        this.C0 = true;
        Object obj = this.q0;
        if (obj instanceof fc7) {
            fc7 fc7Var = (fc7) obj;
            if (fc7Var.i1() < 0 && (message = fc7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null) {
                this.q0 = webPage;
                this.j = false;
            }
        }
        if (l21.a) {
            zf4.b("debug_loading: " + this.M0.getName() + " file reference expired ");
        }
        vg4.n(this.S).u(new Object[]{this.W, this, df4Var}, this.q0);
    }

    public final void o(boolean z) {
        if (this.z != z) {
            if (!z || this.c0 > 2097152) {
                zf4.d("setIsPreloadVideoOperation " + z + " file=" + this.s);
                if (!z && this.z) {
                    if (this.Z == 3) {
                        this.z = z;
                        if (this.k0 != 0 && !this.e && !this.j && !this.s0) {
                            r();
                        }
                        this.Z = (byte) 0;
                        this.A = false;
                        p();
                        return;
                    } else if (this.Z == 1) {
                        Utilities.d.b(new ze4(this, z, (byte) 2));
                        return;
                    } else {
                        this.z = z;
                        return;
                    }
                }
                this.z = z;
            }
        }
    }

    public final void p() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef4.p():void");
    }

    public final void q(int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef4.q(int):void");
    }

    public final void r() {
        boolean z;
        byte b;
        if (!pk7.u1(this.S).n4.J0.f && this.c0 > 0 && this.i0 == null && !this.o0 && !this.z && this.K == 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        if (z) {
            boolean p = znc.h(this.S).p();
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
            this.l0 = (i << 20) / this.k0;
        }
    }

    public final void s() {
        int i;
        int i2 = 131072;
        if ((this.K > 0 || pk7.u1(this.S).n4.g3.f) && !this.e) {
            i = 524288;
            this.o = 524288;
            this.p = (byte) 8;
            this.q = (byte) 8;
        } else {
            this.o = 131072;
            this.p = (byte) 4;
            this.q = (byte) 4;
            i = 131072;
        }
        if (this.j) {
            this.o = 131072;
            this.q = (byte) 8;
        } else {
            i2 = i;
        }
        this.r = (int) (2097152000 / i2);
    }

    public ef4(i9a i9aVar) {
        this.g = (byte) 2;
        this.h = new ue4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.r = 16000;
        this.I = new byte[24];
        this.Z = (byte) 0;
        this.G0 = new ArrayList();
        this.g1 = new ue4(this, (byte) 4);
        s();
        TLRPC.TL_inputSecureFileLocation tL_inputSecureFileLocation = new TLRPC.TL_inputSecureFileLocation();
        this.W = tL_inputSecureFileLocation;
        TLRPC.TL_secureFile tL_secureFile = i9aVar.b;
        tL_inputSecureFileLocation.id = tL_secureFile.id;
        tL_inputSecureFileLocation.access_hash = tL_secureFile.access_hash;
        this.U = tL_secureFile.dc_id;
        this.c0 = tL_secureFile.size;
        this.p0 = true;
        this.c1 = 67108864;
        this.Q0 = ".jpg";
    }

    public ef4(int i, vbd vbdVar) {
        this.g = (byte) 2;
        this.h = new ue4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.r = 16000;
        this.I = new byte[24];
        this.Z = (byte) 0;
        this.G0 = new ArrayList();
        this.g1 = new ue4(this, (byte) 4);
        s();
        this.S = i;
        this.Y = vbdVar;
        this.X = vbdVar.b;
        this.c0 = vbdVar.d;
        int i2 = pk7.u1(i).u3;
        this.U = i2;
        this.V = i2;
        String J = uf4.J(vbdVar.e);
        if (vbdVar.e.startsWith("image/")) {
            this.c1 = 16777216;
        } else if (vbdVar.e.equals("audio/ogg")) {
            this.c1 = 50331648;
        } else if (vbdVar.e.startsWith("video/")) {
            this.c1 = 33554432;
        } else {
            this.c1 = 67108864;
        }
        this.p0 = true;
        this.Q0 = fu5.x(vbdVar.a, J);
    }

    public ef4(gu5 gu5Var, Object obj, String str, long j) {
        TLRPC.InputFileLocation tL_inputDocumentFileLocation;
        this.g = (byte) 2;
        boolean z = false;
        this.h = new ue4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.r = 16000;
        this.I = new byte[24];
        this.Z = (byte) 0;
        this.G0 = new ArrayList();
        this.g1 = new ue4(this, (byte) 4);
        s();
        this.q0 = obj;
        this.j = obj instanceof TL_stories.TL_storyItem;
        this.Y0 = uf4.G(obj);
        this.s0 = gu5Var.p == 2;
        if (gu5Var.c != null) {
            TLRPC.TL_inputEncryptedFileLocation tL_inputEncryptedFileLocation = new TLRPC.TL_inputEncryptedFileLocation();
            this.W = tL_inputEncryptedFileLocation;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = gu5Var.f;
            long j2 = tL_fileLocationToBeDeprecated.volume_id;
            tL_inputEncryptedFileLocation.id = j2;
            tL_inputEncryptedFileLocation.volume_id = j2;
            tL_inputEncryptedFileLocation.local_id = tL_fileLocationToBeDeprecated.local_id;
            tL_inputEncryptedFileLocation.access_hash = gu5Var.e;
            byte[] bArr = new byte[32];
            this.j0 = bArr;
            System.arraycopy(gu5Var.d, 0, bArr, 0, 32);
            this.i0 = gu5Var.c;
        } else if (gu5Var.n != null) {
            TLRPC.TL_inputPeerPhotoFileLocation tL_inputPeerPhotoFileLocation = new TLRPC.TL_inputPeerPhotoFileLocation();
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = gu5Var.f;
            long j3 = tL_fileLocationToBeDeprecated2.volume_id;
            tL_inputPeerPhotoFileLocation.id = j3;
            tL_inputPeerPhotoFileLocation.volume_id = j3;
            tL_inputPeerPhotoFileLocation.local_id = tL_fileLocationToBeDeprecated2.local_id;
            tL_inputPeerPhotoFileLocation.photo_id = gu5Var.s;
            tL_inputPeerPhotoFileLocation.big = gu5Var.m == 0;
            tL_inputPeerPhotoFileLocation.peer = gu5Var.n;
            this.W = tL_inputPeerPhotoFileLocation;
        } else if (gu5Var.o != null) {
            TLRPC.TL_inputStickerSetThumb tL_inputStickerSetThumb = new TLRPC.TL_inputStickerSetThumb();
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = gu5Var.f;
            long j4 = tL_fileLocationToBeDeprecated3.volume_id;
            tL_inputStickerSetThumb.id = j4;
            tL_inputStickerSetThumb.volume_id = j4;
            tL_inputStickerSetThumb.local_id = tL_fileLocationToBeDeprecated3.local_id;
            tL_inputStickerSetThumb.thumb_version = gu5Var.q;
            tL_inputStickerSetThumb.stickerset = gu5Var.o;
            this.W = tL_inputStickerSetThumb;
        } else if (gu5Var.u != null) {
            if (gu5Var.s != 0) {
                tL_inputDocumentFileLocation = new TLRPC.TL_inputPhotoFileLocation();
                this.W = tL_inputDocumentFileLocation;
                tL_inputDocumentFileLocation.id = gu5Var.s;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated4 = gu5Var.f;
                tL_inputDocumentFileLocation.volume_id = tL_fileLocationToBeDeprecated4.volume_id;
                tL_inputDocumentFileLocation.local_id = tL_fileLocationToBeDeprecated4.local_id;
                tL_inputDocumentFileLocation.access_hash = gu5Var.e;
                tL_inputDocumentFileLocation.file_reference = gu5Var.b;
                tL_inputDocumentFileLocation.thumb_size = gu5Var.u;
                if (gu5Var.p == 2) {
                    this.p0 = true;
                }
            } else {
                tL_inputDocumentFileLocation = new TLRPC.TL_inputDocumentFileLocation();
                this.W = tL_inputDocumentFileLocation;
                tL_inputDocumentFileLocation.id = gu5Var.t;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated5 = gu5Var.f;
                tL_inputDocumentFileLocation.volume_id = tL_fileLocationToBeDeprecated5.volume_id;
                tL_inputDocumentFileLocation.local_id = tL_fileLocationToBeDeprecated5.local_id;
                tL_inputDocumentFileLocation.access_hash = gu5Var.e;
                tL_inputDocumentFileLocation.file_reference = gu5Var.b;
                tL_inputDocumentFileLocation.thumb_size = gu5Var.u;
            }
            if (tL_inputDocumentFileLocation.file_reference == null) {
                tL_inputDocumentFileLocation.file_reference = new byte[0];
            }
        } else {
            TLRPC.TL_inputFileLocation tL_inputFileLocation = new TLRPC.TL_inputFileLocation();
            this.W = tL_inputFileLocation;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated6 = gu5Var.f;
            tL_inputFileLocation.volume_id = tL_fileLocationToBeDeprecated6.volume_id;
            tL_inputFileLocation.local_id = tL_fileLocationToBeDeprecated6.local_id;
            tL_inputFileLocation.secret = gu5Var.e;
            byte[] bArr2 = gu5Var.b;
            tL_inputFileLocation.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputFileLocation.file_reference = new byte[0];
            }
            this.p0 = true;
        }
        byte b = gu5Var.p;
        this.b1 = (b == 1 || b == 3) ? true : z;
        int i = gu5Var.a;
        this.U = i;
        this.V = i;
        this.c1 = 16777216;
        this.c0 = j;
        this.Q0 = str == null ? "jpg" : str;
    }
}
