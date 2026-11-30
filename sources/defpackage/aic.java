package defpackage;

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class aic {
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
        StringBuilder m = ck9.m(i, "?account=", "&id=");
        m.append(document.id);
        m.append("&hash=");
        m.append(document.access_hash);
        m.append("&dc=");
        m.append(document.dc_id);
        m.append("&size=");
        m.append(document.size);
        m.append("&mime=");
        m.append(URLEncoder.encode(document.mime_type, "UTF-8"));
        m.append("&rid=");
        m.append(i2);
        m.append("&name=");
        m.append(URLEncoder.encode(tc4.C(document), "UTF-8"));
        m.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        m.append(Utilities.f(bArr));
        String sb = m.toString();
        return Uri.parse("tg://" + tc4.s(null, document) + sb);
    }

    public static aic d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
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
            tc4.H(i);
            File K = tc4.K(document2, null, false, z);
            if (K != null && K.exists()) {
                obj.f = Uri.fromFile(K);
            } else {
                tc4.H(i);
                File K2 = tc4.K(document2, null, true, z);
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
        tc4.H(i);
        File K3 = tc4.K(document, null, false, z);
        if (K3 != null && K3.exists()) {
            obj.d = Uri.fromFile(K3);
            return obj;
        }
        tc4.H(i);
        File K4 = tc4.K(document, null, true, z);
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
            tc4.H(this.a);
            File K = tc4.K(this.g, null, false, z);
            if (K != null && K.exists()) {
                this.d = Uri.fromFile(K);
            } else {
                tc4.H(this.a);
                File K2 = tc4.K(this.g, null, true, z);
                if (K2 != null && K2.exists()) {
                    this.d = Uri.fromFile(K2);
                }
            }
        }
        if (!c() && this.h != null) {
            tc4.H(this.a);
            File K3 = tc4.K(this.h, null, false, z);
            if (K3 != null && K3.exists()) {
                this.f = Uri.fromFile(K3);
                return;
            }
            tc4.H(this.a);
            File K4 = tc4.K(this.h, null, true, z);
            if (K4 != null && K4.exists()) {
                this.f = Uri.fromFile(K4);
            }
        }
    }
}
