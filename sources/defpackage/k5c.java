package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class k5c {
    public long a;
    public volatile long b;
    public int c;
    public volatile int f;
    public volatile int g;
    public final boolean h;
    public final String i;
    public final long j;
    public a5c k;
    public boolean l;
    public long m;
    private Path p;
    public final m5c q;
    public final ArrayList d = new ArrayList();
    public boolean n = false;
    public final Paint o = new Paint(3);
    public MediaMetadataRetriever e = new MediaMetadataRetriever();

    public k5c(m5c m5cVar, boolean z, final String str, final int i, final int i2, final Long l, final long j, final long j2, final long j3, final Runnable runnable) {
        this.q = m5cVar;
        this.h = z;
        this.i = str;
        this.j = j2;
        Utilities.i.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.i5c.run():void");
            }
        });
    }

    public final void a() {
        this.l = true;
        a5c a5cVar = this.k;
        if (a5cVar != null) {
            a5cVar.g();
            this.k = null;
        }
        Utilities.i.a(new h5c(this, (byte) 1));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Bitmap bitmap = ((j5c) obj).a;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.d.clear();
        MediaMetadataRetriever mediaMetadataRetriever = this.e;
        if (mediaMetadataRetriever != null) {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e) {
                this.e = null;
                zf4.g(e, true);
            }
        }
    }

    public final void b() {
        if (!this.n && this.e != null && this.d.size() < this.c) {
            this.n = true;
            this.m += this.b;
            Utilities.i.a(new h5c(this, (byte) 0));
            Utilities.i.b(new h5c(this, (byte) 0));
        }
    }

    public final void c() {
        MediaMetadataRetriever mediaMetadataRetriever = this.e;
        if (mediaMetadataRetriever == null) {
            return;
        }
        Bitmap bitmap = null;
        try {
            bitmap = mediaMetadataRetriever.getFrameAtTime(this.m * 1000, 2);
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(this.f, this.g, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                float max = Math.max(this.f / bitmap.getWidth(), this.g / bitmap.getHeight());
                Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                Rect rect2 = new Rect((int) ((createBitmap.getWidth() - (bitmap.getWidth() * max)) / 2.0f), (int) ((createBitmap.getHeight() - (bitmap.getHeight() * max)) / 2.0f), (int) (((bitmap.getWidth() * max) + createBitmap.getWidth()) / 2.0f), (int) (((bitmap.getHeight() * max) + createBitmap.getHeight()) / 2.0f));
                if (this.h) {
                    Path path = this.p;
                    if (path == null) {
                        path = new Path();
                        this.p = path;
                    }
                    path.rewind();
                    this.p.addCircle(this.f / 2.0f, this.g / 2.0f, Math.min(this.f, this.g) / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.p);
                }
                canvas.drawBitmap(bitmap, rect, rect2, this.o);
                bitmap.recycle();
                bitmap = createBitmap;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        bm.g3(new ijb(this, bitmap, (byte) 20));
    }
}
