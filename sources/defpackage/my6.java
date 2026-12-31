package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.util.Log;
import j$.util.Objects;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
public final class my6 extends AsyncTask {
    public final Bitmap a;
    public final Uri b;
    public int c;
    public long d;
    public final qy6 e;

    public my6(qy6 qy6Var) {
        Bitmap bitmap;
        this.e = qy6Var;
        MediaDescriptionCompat mediaDescriptionCompat = qy6Var.p0;
        if (mediaDescriptionCompat == null) {
            bitmap = null;
        } else {
            bitmap = mediaDescriptionCompat.e;
        }
        if (bitmap != null && bitmap.isRecycled()) {
            Log.w("MediaRouteCtrlDialog", "Can't fetch the given art bitmap because it's already recycled.");
            bitmap = null;
        }
        this.a = bitmap;
        MediaDescriptionCompat mediaDescriptionCompat2 = qy6Var.p0;
        this.b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f : null;
    }

    public final BufferedInputStream a(Uri uri) {
        InputStream openInputStream;
        String lowerCase = uri.getScheme().toLowerCase();
        if (!"android.resource".equals(lowerCase) && !"content".equals(lowerCase) && !"file".equals(lowerCase)) {
            URLConnection openConnection = new URL(uri.toString()).openConnection();
            short s = qy6.J0;
            openConnection.setConnectTimeout(s);
            openConnection.setReadTimeout(s);
            openInputStream = openConnection.getInputStream();
        } else {
            openInputStream = this.e.s.getContentResolver().openInputStream(uri);
        }
        if (openInputStream == null) {
            return null;
        }
        return new BufferedInputStream(openInputStream);
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.my6.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        qy6 qy6Var = this.e;
        qy6Var.q0 = null;
        Bitmap bitmap2 = qy6Var.r0;
        Bitmap bitmap3 = this.a;
        boolean equals = Objects.equals(bitmap2, bitmap3);
        Uri uri = this.b;
        if (equals && Objects.equals(qy6Var.s0, uri)) {
            return;
        }
        qy6Var.r0 = bitmap3;
        qy6Var.u0 = bitmap;
        qy6Var.s0 = uri;
        qy6Var.v0 = this.c;
        boolean z = true;
        qy6Var.t0 = true;
        if (SystemClock.uptimeMillis() - this.d <= 120) {
            z = false;
        }
        qy6Var.q(z);
    }

    @Override
    public final void onPreExecute() {
        this.d = SystemClock.uptimeMillis();
        qy6 qy6Var = this.e;
        qy6Var.t0 = false;
        qy6Var.u0 = null;
        qy6Var.v0 = 0;
    }
}
