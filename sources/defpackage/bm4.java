package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.concurrent.ConcurrentMap$EL;
import java.io.File;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class bm4 implements mc3, zj4 {
    public static final ConcurrentHashMap L = new ConcurrentHashMap();
    public static final ConcurrentHashMap M = new ConcurrentHashMap();
    public boolean H = true;
    public final ArrayList I = new ArrayList(1);
    public int J;
    public sc3 K;
    public yj4 a;
    public Uri b;
    public long c;
    public long d;
    public long e;
    public boolean f;
    public long h;
    public CountDownLatch n;
    public RandomAccessFile r;
    public TLRPC.TL_document s;
    public Object w;
    public int x;
    public File y;

    public static Uri d(int i, Object obj, TLRPC.Document document) {
        String t = ok4.t(null, document);
        ok4.I(i);
        File L2 = ok4.L(document);
        if (L2 != null && L2.exists()) {
            return Uri.fromFile(L2);
        }
        try {
            StringBuilder sb = new StringBuilder("?account=");
            sb.append(i);
            sb.append("&id=");
            sb.append(document.id);
            sb.append("&hash=");
            sb.append(document.access_hash);
            sb.append("&dc=");
            sb.append(document.dc_id);
            sb.append("&size=");
            sb.append(document.size);
            sb.append("&mime=");
            sb.append(URLEncoder.encode(document.mime_type, "UTF-8"));
            sb.append("&rid=");
            sb.append(ok4.I(i).H(obj));
            sb.append("&name=");
            sb.append(URLEncoder.encode(ok4.D(document), "UTF-8"));
            sb.append("&reference=");
            byte[] bArr = document.file_reference;
            if (bArr == null) {
                bArr = new byte[0];
            }
            sb.append(Utilities.f(bArr));
            String sb2 = sb.toString();
            return Uri.parse("tg://" + t + sb2);
        } catch (UnsupportedEncodingException e) {
            tk4.g(e, true);
            return null;
        }
    }

    @Override
    public final void a() {
        CountDownLatch countDownLatch = this.n;
        this.n = null;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override
    public final void addTransferListener(snc sncVar) {
        sncVar.getClass();
        ArrayList arrayList = this.I;
        if (!arrayList.contains(sncVar)) {
            arrayList.add(sncVar);
            this.J++;
        }
    }

    public final void b(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm4.b(int):void");
    }

    public final int c() {
        Integer num = (Integer) ConcurrentMap$EL.getOrDefault(M, Long.valueOf(this.s.id), null);
        if (num != null) {
            return num.intValue();
        }
        return 3;
    }

    @Override
    public final void close() {
        tk4.d("FileStreamLoadOperation " + this.s.id + " close me=" + this);
        yj4 yj4Var = this.a;
        if (yj4Var != null) {
            Utilities.d.b(new pj4(yj4Var, this, (byte) 1));
        }
        RandomAccessFile randomAccessFile = this.r;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e) {
                tk4.g(e, true);
            }
            this.r = null;
        }
        this.b = null;
        L.remove(Long.valueOf(this.s.id));
        if (this.f) {
            this.f = false;
            sc3 sc3Var = this.K;
            String str = ayc.a;
            for (int i = 0; i < this.J; i++) {
                ((yf3) ((snc) this.I.get(i))).g(sc3Var, this.H);
            }
            this.K = null;
        }
        CountDownLatch countDownLatch = this.n;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.n = null;
        }
    }

    @Override
    public final Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override
    public final Uri getUri() {
        return this.b;
    }

    @Override
    public final long open(defpackage.sc3 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm4.open(sc3):long");
    }

    @Override
    public final int read(byte[] r27, int r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm4.read(byte[], int, int):int");
    }
}
