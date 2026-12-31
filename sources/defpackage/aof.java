package defpackage;

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class aof {
    public int a;
    public boolean b;
    public long c;
    public Uri d;
    public long e;
    public Uri f;
    public TLRPC.Document g;
    public TLRPC.Document h;
    public int i;
    public int j;
    public long k;
    public double l;
    public String m;

    public static Uri a(int i, int i2, TLRPC.Document document) {
        StringBuilder n = loa.n(i, "?account=", "&id=");
        n.append(document.id);
        n.append("&hash=");
        n.append(document.access_hash);
        n.append("&dc=");
        n.append(document.dc_id);
        n.append("&size=");
        n.append(document.size);
        n.append("&mime=");
        n.append(URLEncoder.encode(document.mime_type, "UTF-8"));
        n.append("&rid=");
        n.append(i2);
        n.append("&name=");
        n.append(URLEncoder.encode(le4.D(document), "UTF-8"));
        n.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        n.append(Utilities.f(bArr));
        String sb = n.toString();
        return Uri.parse("tg://" + le4.t(null, document) + sb);
    }

    public static aof d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        String str;
        qvb qvbVar;
        String str2;
        ?? obj = new Object();
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 < document.attributes.size()) {
                jvb jvbVar = document.attributes.get(i3);
                if (jvbVar instanceof qvb) {
                    qvbVar = (qvb) jvbVar;
                    break;
                }
                i3++;
            } else {
                qvbVar = null;
                break;
            }
        }
        if (qvbVar != null && (str2 = qvbVar.video_codec) != null) {
            str = str2.toLowerCase();
        }
        obj.a = i;
        obj.g = document;
        obj.c = document.id;
        obj.d = a(i, i2, document);
        if (document2 != null) {
            obj.h = document2;
            obj.e = document2.id;
            obj.f = a(i, i2, document2);
        }
        obj.m = str;
        long j = document.size;
        obj.k = j;
        if (qvbVar != null) {
            double d = qvbVar.duration;
            obj.i = qvbVar.w;
            obj.j = qvbVar.h;
            obj.l = j / d;
        }
        return obj;
    }

    public final boolean b() {
        Uri uri = this.d;
        if (uri != null && "file".equalsIgnoreCase(uri.getScheme())) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        Uri uri = this.f;
        if (uri != null && "file".equalsIgnoreCase(uri.getScheme())) {
            return true;
        }
        return false;
    }

    public final void e(boolean z) {
        if (!b() && this.g != null) {
            le4.I(this.a);
            File M = le4.M(this.g, null, false, z);
            if (ye4.e(M)) {
                this.d = Uri.fromFile(M);
            } else {
                le4.I(this.a);
                File M2 = le4.M(this.g, null, true, z);
                if (ye4.e(M2)) {
                    this.d = Uri.fromFile(M2);
                }
            }
        }
        if (!c() && this.h != null) {
            le4.I(this.a);
            File M3 = le4.M(this.h, null, false, z);
            if (ye4.e(M3)) {
                this.f = Uri.fromFile(M3);
                return;
            }
            le4.I(this.a);
            File M4 = le4.M(this.h, null, true, z);
            if (ye4.e(M4)) {
                this.f = Uri.fromFile(M4);
            }
        }
    }
}
