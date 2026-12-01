package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
public final class gq5 implements Runnable {
    public final File a;
    public final byte b;
    public final fq5 c;
    public final hq5 d;

    public gq5(hq5 hq5Var, int i, File file, fq5 fq5Var) {
        this.d = hq5Var;
        this.b = i;
        this.a = file;
        this.c = fq5Var;
    }

    public final void a() {
        this.d.s.c(new tj5(this, ud4.s(null, this.c.a), (byte) 8));
    }

    @Override
    public final void run() {
        int min;
        int i;
        Bitmap createScaledBitmap;
        File file = this.a;
        fq5 fq5Var = this.c;
        try {
            String str = "q_" + fq5Var.a.dc_id + "_" + fq5Var.a.id;
            File file2 = new File(ud4.A(4), str.concat(".jpg"));
            try {
                if (!file2.exists() && file.exists()) {
                    if (fq5Var.e) {
                        Point point = gl.q;
                        min = Math.max(point.x, point.y);
                    } else {
                        Point point2 = gl.q;
                        min = Math.min(180, Math.min(point2.x, point2.y) / 4);
                    }
                    byte b = this.b;
                    Bitmap bitmap = null;
                    if (b == 0) {
                        float f = min;
                        bitmap = hq5.G(file.toString(), null, f, f, false);
                    } else {
                        int i2 = 2;
                        if (b == 2) {
                            String file3 = file.toString();
                            if (!fq5Var.e) {
                                i2 = 1;
                            }
                            bitmap = oca.q(i2, file3);
                        } else if (b == 3) {
                            String lowerCase = file.toString().toLowerCase();
                            if (lowerCase.endsWith("mp4")) {
                                String file4 = file.toString();
                                if (!fq5Var.e) {
                                    i2 = 1;
                                }
                                bitmap = oca.q(i2, file4);
                            } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                                float f2 = min;
                                bitmap = hq5.G(lowerCase, null, f2, f2, false);
                            }
                        }
                    }
                    if (bitmap == null) {
                        a();
                        return;
                    }
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (width != 0 && height != 0) {
                        float f3 = width;
                        float f4 = min;
                        float f5 = height;
                        float min2 = Math.min(f3 / f4, f5 / f4);
                        if (min2 > 1.0f && (createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (f3 / min2), (int) (f5 / min2), true)) != bitmap) {
                            bitmap.recycle();
                            bitmap = createScaledBitmap;
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                        if (fq5Var.e) {
                            i = 83;
                        } else {
                            i = 60;
                        }
                        bitmap.compress(compressFormat, i, fileOutputStream);
                        try {
                            fileOutputStream.close();
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        gl.d3(new hz4(this, str, new ArrayList(fq5Var.c), new BitmapDrawable(bitmap), new ArrayList(fq5Var.d), (byte) 9));
                        return;
                    }
                    a();
                    return;
                }
                a();
            } catch (Throwable th) {
                th = th;
                zd4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            zd4.g(th, true);
            a();
        }
    }
}
