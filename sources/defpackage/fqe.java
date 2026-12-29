package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import java.io.File;
public final class fqe {
    public static ks3 q;
    public final View a;
    public final String b;
    public final long c;
    public final int d;
    public final int e;
    public final boolean f;
    public volatile int j;
    public float m;
    public MediaMetadataRetriever n;
    public ParcelFileDescriptor o;
    public boolean p;
    public final SparseArray g = new SparseArray();
    public final SparseBooleanArray h = new SparseBooleanArray();
    public int i = 64;
    public int k = -1;
    public long l = -1;

    public fqe(View view, String str, long j, int i, int i2, boolean z) {
        this.a = view;
        this.b = str;
        this.c = j;
        this.d = Math.max(1, i);
        this.e = Math.max(1, i2);
        this.f = z;
    }

    public static Bitmap c(int i, int i2, Bitmap bitmap, boolean z) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f = i;
        float f2 = i2;
        float max = Math.max(f / bitmap.getWidth(), f2 / bitmap.getHeight());
        float width = bitmap.getWidth() * max;
        float height = bitmap.getHeight() * max;
        Rect rect = new Rect((int) ((f - width) / 2.0f), (int) ((f2 - height) / 2.0f), (int) ((width + f) / 2.0f), (int) ((height + f2) / 2.0f));
        if (z) {
            Path path = new Path();
            path.addCircle(f / 2.0f, f2 / 2.0f, Math.min(i, i2) / 2.0f, Path.Direction.CW);
            canvas.clipPath(path);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, new Paint(3));
        return createBitmap;
    }

    public final void a() {
        this.j++;
        this.k = -1;
        int i = 0;
        while (true) {
            int size = this.g.size();
            SparseArray sparseArray = this.g;
            if (i < size) {
                Bitmap bitmap = ((eqe) sparseArray.valueAt(i)).a;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                i++;
            } else {
                sparseArray.clear();
                this.h.clear();
                return;
            }
        }
    }

    public final void b() {
        MediaMetadataRetriever mediaMetadataRetriever = this.n;
        if (mediaMetadataRetriever != null) {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e) {
                ug4.g(e, true);
            }
            this.n = null;
        }
        ParcelFileDescriptor parcelFileDescriptor = this.o;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
            this.o = null;
        }
    }

    public final float d(int i) {
        eqe eqeVar = (eqe) this.g.get(i);
        if (eqeVar == null) {
            return 0.0f;
        }
        float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - eqeVar.b)) / 200.0f);
        if (min < 1.0f) {
            this.a.invalidate();
        }
        return i63.h.getInterpolation(min);
    }

    public final void e(int i, int i2, long j) {
        Bitmap frameAtTime;
        Bitmap bitmap = null;
        if (i == this.j) {
            int i3 = this.e;
            int i4 = this.d;
            String str = this.b;
            long j2 = this.c;
            if (!this.p) {
                try {
                    if (this.n == null) {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        this.n = mediaMetadataRetriever;
                        if (j2 > 0) {
                            File file = new File(str);
                            ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
                            this.o = open;
                            this.n.setDataSource(open.getFileDescriptor(), this.c, file.length() - j2);
                        } else {
                            mediaMetadataRetriever.setDataSource(str);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 27) {
                        int max = Math.max(i4, i3) << 2;
                        frameAtTime = this.n.getScaledFrameAtTime(j, 3, max, max);
                    } else {
                        frameAtTime = this.n.getFrameAtTime(j, 3);
                    }
                    if (frameAtTime != null) {
                        Bitmap c = c(i4, i3, frameAtTime, this.f);
                        frameAtTime.recycle();
                        bitmap = c;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    this.p = true;
                    b();
                }
            }
        }
        nm.h3(new kr1(this, i, i2, bitmap, (byte) 13));
    }

    public final void f(int i) {
        if (i >= 0 && this.k < 0 && h(i) && this.l >= 0) {
            this.k = i;
            int i2 = this.j;
            long A = mob.A(i, this.m, (float) this.l, 1000.0f);
            ks3 ks3Var = q;
            if (ks3Var == null) {
                ks3Var = new ks3("timelineDetailFrames", true);
                q = ks3Var;
            }
            ks3Var.postRunnable(new fv6(this, i2, A, i, (byte) 2));
        }
    }

    public final void g() {
        if (this.g.size() == 0 && this.k < 0 && this.l < 0) {
            return;
        }
        a();
        this.l = -1L;
        ks3 ks3Var = q;
        if (ks3Var == null) {
            ks3Var = new ks3("timelineDetailFrames", true);
            q = ks3Var;
        }
        ks3Var.postRunnable(new vib(this, (byte) 25));
    }

    public final boolean h(int i) {
        if (this.g.get(i) == null && !this.h.get(i)) {
            return true;
        }
        return false;
    }
}
