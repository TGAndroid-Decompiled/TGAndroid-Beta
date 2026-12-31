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
public final class cz6 extends AsyncTask {
    public final Bitmap a;
    public final Uri b;
    public int c;
    public final lz6 d;

    public cz6(lz6 lz6Var) {
        Bitmap bitmap;
        this.d = lz6Var;
        MediaDescriptionCompat mediaDescriptionCompat = lz6Var.f0;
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
        MediaDescriptionCompat mediaDescriptionCompat2 = lz6Var.f0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cz6.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        lz6 lz6Var = this.d;
        lz6Var.g0 = null;
        Bitmap bitmap2 = lz6Var.h0;
        Bitmap bitmap3 = this.a;
        boolean equals = Objects.equals(bitmap2, bitmap3);
        Uri uri = this.b;
        if (equals && Objects.equals(lz6Var.i0, uri)) {
            return;
        }
        lz6Var.h0 = bitmap3;
        lz6Var.k0 = bitmap;
        lz6Var.i0 = uri;
        lz6Var.l0 = this.c;
        lz6Var.j0 = true;
        lz6Var.k();
    }

    @Override
    public final void onPreExecute() {
        lz6 lz6Var = this.d;
        lz6Var.j0 = false;
        lz6Var.k0 = null;
        lz6Var.l0 = 0;
    }
}
