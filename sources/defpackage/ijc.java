package defpackage;

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ijc {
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
        StringBuilder l = jl9.l(i, "?account=", "&id=");
        l.append(document.id);
        l.append("&hash=");
        l.append(document.access_hash);
        l.append("&dc=");
        l.append(document.dc_id);
        l.append("&size=");
        l.append(document.size);
        l.append("&mime=");
        l.append(URLEncoder.encode(document.mime_type, "UTF-8"));
        l.append("&rid=");
        l.append(i2);
        l.append("&name=");
        l.append(URLEncoder.encode(zc4.C(document), "UTF-8"));
        l.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        l.append(Utilities.f(bArr));
        String sb = l.toString();
        return Uri.parse("tg://" + zc4.s(null, document) + sb);
    }

    public static ijc d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str;
        String str2;
        ?? obj = new Object();
        int i3 = 0;
        while (true) {
            if (i3 < document.attributes.size()) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) documentAttribute;
                    break;
                }
                i3++;
            } else {
                tL_documentAttributeVideo = null;
                break;
            }
        }
        if (tL_documentAttributeVideo != null && (str2 = tL_documentAttributeVideo.video_codec) != null) {
            str = str2.toLowerCase();
        } else {
            str = null;
        }
        obj.a = i;
        obj.g = document;
        obj.c = document.id;
        obj.d = a(i, i2, document);
        if (document2 != null) {
            obj.h = document2;
            obj.e = document2.id;
            obj.f = a(i, i2, document2);
            zc4.H(i);
            File K = zc4.K(document2, null, false, z);
            if (K != null && K.exists()) {
                obj.f = Uri.fromFile(K);
            } else {
                zc4.H(i);
                File K2 = zc4.K(document2, null, true, z);
                if (K2 != null && K2.exists()) {
                    obj.f = Uri.fromFile(K2);
                }
            }
        }
        obj.m = str;
        long j = document.size;
        obj.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            obj.i = tL_documentAttributeVideo.w;
            obj.j = tL_documentAttributeVideo.h;
            obj.l = j / d;
        }
        zc4.H(i);
        File K3 = zc4.K(document, null, false, z);
        if (K3 != null && K3.exists()) {
            obj.d = Uri.fromFile(K3);
            return obj;
        }
        zc4.H(i);
        File K4 = zc4.K(document, null, true, z);
        if (K4 != null && K4.exists()) {
            obj.d = Uri.fromFile(K4);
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
            zc4.H(this.a);
            File K = zc4.K(this.g, null, false, z);
            if (K != null && K.exists()) {
                this.d = Uri.fromFile(K);
            } else {
                zc4.H(this.a);
                File K2 = zc4.K(this.g, null, true, z);
                if (K2 != null && K2.exists()) {
                    this.d = Uri.fromFile(K2);
                }
            }
        }
        if (!c() && this.h != null) {
            zc4.H(this.a);
            File K3 = zc4.K(this.h, null, false, z);
            if (K3 != null && K3.exists()) {
                this.f = Uri.fromFile(K3);
                return;
            }
            zc4.H(this.a);
            File K4 = zc4.K(this.h, null, true, z);
            if (K4 != null && K4.exists()) {
                this.f = Uri.fromFile(K4);
            }
        }
    }
}
