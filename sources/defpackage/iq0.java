package defpackage;

import android.app.DownloadManager;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class iq0 {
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
    public final Runnable m = new e00(this, (byte) 22);
    public final jq0 n;

    public iq0(jq0 jq0Var, String str, String str2) {
        String y;
        this.n = jq0Var;
        this.b = str;
        this.c = str2;
        TLRPC.User X1 = yg7.s1(jq0Var.b).X1(Long.valueOf(jq0Var.c));
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.setTitle(lhc.r(X1));
        if (TextUtils.isEmpty(str2)) {
            y = "Downloading file...";
        } else {
            y = ig4.y("Downloading ", str2, "...");
        }
        request.setDescription(y);
        request.setNotificationVisibility(0);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str2);
        this.a = Long.valueOf(jq0Var.d.enqueue(request));
    }

    public final void a() {
        jq0 jq0Var = this.n;
        jq0Var.getClass();
        this.i = true;
        Long l = this.a;
        if (l != null) {
            jq0Var.d.remove(l.longValue());
            this.a = null;
        }
        jq0Var.e.remove(this);
        jq0Var.e();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iq0.d():void");
    }

    public iq0(jq0 jq0Var, JSONObject jSONObject) {
        this.n = jq0Var;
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
