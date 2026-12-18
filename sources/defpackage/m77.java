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
public final class m77 extends AsyncTask {
    public final Bitmap a;
    public final Uri b;
    public int c;
    public final v77 d;

    public m77(v77 v77Var) {
        Bitmap bitmap;
        this.d = v77Var;
        MediaDescriptionCompat mediaDescriptionCompat = v77Var.f0;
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
        MediaDescriptionCompat mediaDescriptionCompat2 = v77Var.f0;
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
            openInputStream = this.d.H.getContentResolver().openInputStream(uri);
        }
        if (openInputStream == null) {
            return null;
        }
        return new BufferedInputStream(openInputStream);
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m77.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        v77 v77Var = this.d;
        v77Var.g0 = null;
        Bitmap bitmap2 = v77Var.h0;
        Bitmap bitmap3 = this.a;
        boolean equals = Objects.equals(bitmap2, bitmap3);
        Uri uri = this.b;
        if (equals && Objects.equals(v77Var.i0, uri)) {
            return;
        }
        v77Var.h0 = bitmap3;
        v77Var.k0 = bitmap;
        v77Var.i0 = uri;
        v77Var.l0 = this.c;
        v77Var.j0 = true;
        v77Var.k();
    }

    @Override
    public final void onPreExecute() {
        v77 v77Var = this.d;
        v77Var.j0 = false;
        v77Var.k0 = null;
        v77Var.l0 = 0;
    }
}
