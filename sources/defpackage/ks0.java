package defpackage;

import android.app.DownloadManager;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class ks0 {
    public Long a;
    public final String b;
    public final String c;
    public File d;
    public final String e;
    public long f;
    public long g;
    public boolean h;
    public boolean i;
    public long j;
    public boolean k;
    public boolean l;
    public final Runnable m = new h00(this, (byte) 24);
    public final ls0 n;

    public ks0(ls0 ls0Var, String str, String str2) {
        String m;
        this.n = ls0Var;
        this.b = str;
        this.c = str2;
        TLRPC.User a2 = pq7.v1(ls0Var.b).a2(Long.valueOf(ls0Var.c));
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.setTitle(uwc.r(a2));
        if (TextUtils.isEmpty(str2)) {
            m = "Downloading file...";
        } else {
            m = yz6.m("Downloading ", str2, "...");
        }
        request.setDescription(m);
        request.setNotificationVisibility(0);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str2);
        this.a = Long.valueOf(ls0Var.d.enqueue(request));
    }

    public final void a() {
        ls0 ls0Var = this.n;
        ls0Var.getClass();
        this.i = true;
        Long l = this.a;
        if (l != null) {
            ls0Var.d.remove(l.longValue());
            this.a = null;
        }
        ls0Var.e.remove(this);
        ls0Var.e();
    }

    public final Pair b() {
        if (this.h) {
            return new Pair(Long.valueOf(this.g), Long.valueOf(this.g));
        }
        if (this.a != null && !this.i) {
            if (System.currentTimeMillis() - this.j < 150) {
                return new Pair(Long.valueOf(this.f), Long.valueOf(this.g));
            }
            d();
            return new Pair(Long.valueOf(this.f), Long.valueOf(this.g));
        }
        return new Pair(Long.valueOf(this.f), Long.valueOf(this.g));
    }

    public final boolean c() {
        if (!this.h && this.a != null) {
            return true;
        }
        return false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ks0.d():void");
    }

    public ks0(ls0 ls0Var, JSONObject jSONObject) {
        this.n = ls0Var;
        this.b = jSONObject.optString("url");
        this.c = jSONObject.optString("file_name");
        this.g = jSONObject.optLong("size");
        this.h = jSONObject.optBoolean("done");
        this.e = jSONObject.optString("mime");
        String optString = jSONObject.optString("path");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        this.d = new File(optString);
    }
}
