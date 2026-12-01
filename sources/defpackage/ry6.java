package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.support.v4.media.MediaDescriptionCompat;
import android.util.Log;
import j$.util.Objects;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
public final class ry6 extends AsyncTask {
    public final Bitmap a;
    public final Uri b;
    public int c;
    public final az6 d;

    public ry6(az6 az6Var) {
        Bitmap bitmap;
        this.d = az6Var;
        MediaDescriptionCompat mediaDescriptionCompat = az6Var.c0;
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
        MediaDescriptionCompat mediaDescriptionCompat2 = az6Var.c0;
        this.b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f : null;
    }

    public final BufferedInputStream a(Uri uri) {
        InputStream openInputStream;
        String lowerCase = uri.getScheme().toLowerCase();
        if (!"android.resource".equals(lowerCase) && !"content".equals(lowerCase) && !"file".equals(lowerCase)) {
            URLConnection openConnection = new URL(uri.toString()).openConnection();
            openConnection.setConnectTimeout(30000);
            openConnection.setReadTimeout(30000);
            openInputStream = openConnection.getInputStream();
        } else {
            openInputStream = this.d.E.getContentResolver().openInputStream(uri);
        }
        if (openInputStream == null) {
            return null;
        }
        return new BufferedInputStream(openInputStream);
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ry6.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        az6 az6Var = this.d;
        az6Var.d0 = null;
        Bitmap bitmap2 = az6Var.e0;
        Bitmap bitmap3 = this.a;
        boolean equals = Objects.equals(bitmap2, bitmap3);
        Uri uri = this.b;
        if (equals && Objects.equals(az6Var.f0, uri)) {
            return;
        }
        az6Var.e0 = bitmap3;
        az6Var.h0 = bitmap;
        az6Var.f0 = uri;
        az6Var.i0 = this.c;
        az6Var.g0 = true;
        az6Var.k();
    }

    @Override
    public final void onPreExecute() {
        az6 az6Var = this.d;
        az6Var.g0 = false;
        az6Var.h0 = null;
        az6Var.i0 = 0;
    }
}
