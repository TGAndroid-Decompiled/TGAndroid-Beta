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
public final class de4 implements q73, ec4 {
    public static final ConcurrentHashMap I = new ConcurrentHashMap();
    public static final ConcurrentHashMap J = new ConcurrentHashMap();
    public boolean E = true;
    public final ArrayList F = new ArrayList(1);
    public int G;
    public w73 H;
    public dc4 a;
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

    public static Uri j(int i, Object obj, TLRPC.Document document) {
        String s = tc4.s(null, document);
        tc4.H(i);
        File J2 = tc4.J(document);
        if (J2 != null && J2.exists()) {
            return Uri.fromFile(J2);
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
            sb.append(tc4.H(i).G(obj));
            sb.append("&name=");
            sb.append(URLEncoder.encode(tc4.C(document), "UTF-8"));
            sb.append("&reference=");
            byte[] bArr = document.file_reference;
            if (bArr == null) {
                bArr = new byte[0];
            }
            sb.append(Utilities.f(bArr));
            String sb2 = sb.toString();
            return Uri.parse("tg://" + s + sb2);
        } catch (UnsupportedEncodingException e) {
            yc4.g(e, true);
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
    public final void addTransferListener(m5c m5cVar) {
        m5cVar.getClass();
        ArrayList arrayList = this.F;
        if (!arrayList.contains(m5cVar)) {
            arrayList.add(m5cVar);
            this.G++;
        }
    }

    @Override
    public final void close() {
        yc4.d("FileStreamLoadOperation " + this.s.id + " close me=" + this);
        dc4 dc4Var = this.a;
        if (dc4Var != null) {
            Utilities.d.c(new ub4(dc4Var, this, (byte) 1));
        }
        RandomAccessFile randomAccessFile = this.r;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e) {
                yc4.g(e, true);
            }
            this.r = null;
        }
        this.b = null;
        I.remove(Long.valueOf(this.s.id));
        if (this.f) {
            this.f = false;
            w73 w73Var = this.H;
            String str = xec.a;
            for (int i = 0; i < this.G; i++) {
                ((ua3) ((m5c) this.F.get(i))).g(w73Var, this.E);
            }
            this.H = null;
        }
        CountDownLatch countDownLatch = this.n;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.n = null;
        }
    }

    public final void f(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de4.f(int):void");
    }

    @Override
    public final Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override
    public final Uri getUri() {
        return this.b;
    }

    public final int i() {
        Integer num = (Integer) ConcurrentMap$EL.getOrDefault(J, Long.valueOf(this.s.id), null);
        if (num != null) {
            return num.intValue();
        }
        return 3;
    }

    @Override
    public final long open(defpackage.w73 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de4.open(w73):long");
    }

    @Override
    public final int read(byte[] r27, int r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de4.read(byte[], int, int):int");
    }
}
