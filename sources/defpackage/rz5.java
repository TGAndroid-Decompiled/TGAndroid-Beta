package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
public final class rz5 implements Runnable {
    public final File a;
    public final byte b;
    public final qz5 c;
    public final sz5 d;

    public rz5(sz5 sz5Var, int i, File file, qz5 qz5Var) {
        this.d = sz5Var;
        this.b = i;
        this.a = file;
        this.c = qz5Var;
    }

    public final void a() {
        this.d.s.b(new af5(this, mk4.t(null, this.c.a), (byte) 21));
    }

    @Override
    public final void run() {
        int min;
        int i;
        Bitmap createScaledBitmap;
        File file = this.a;
        qz5 qz5Var = this.c;
        try {
            String str = "q_" + qz5Var.a.dc_id + "_" + qz5Var.a.id;
            File file2 = new File(mk4.B(4), str.concat(".jpg"));
            try {
                if (!file2.exists() && file.exists()) {
                    if (qz5Var.e) {
                        Point point = cn.q;
                        min = Math.max(point.x, point.y);
                    } else {
                        Point point2 = cn.q;
                        min = Math.min(180, Math.min(point2.x, point2.y) / 4);
                    }
                    byte b = this.b;
                    Bitmap bitmap = null;
                    if (b == 0) {
                        float f = min;
                        bitmap = sz5.H(file.toString(), null, f, f, false);
                    } else {
                        int i2 = 2;
                        if (b == 2) {
                            String file3 = file.toString();
                            if (!qz5Var.e) {
                                i2 = 1;
                            }
                            bitmap = epa.q(i2, file3);
                        } else if (b == 3) {
                            String lowerCase = file.toString().toLowerCase();
                            if (lowerCase.endsWith("mp4")) {
                                String file4 = file.toString();
                                if (!qz5Var.e) {
                                    i2 = 1;
                                }
                                bitmap = epa.q(i2, file4);
                            } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                                float f2 = min;
                                bitmap = sz5.H(lowerCase, null, f2, f2, false);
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
                        if (qz5Var.e) {
                            i = 83;
                        } else {
                            i = 60;
                        }
                        bitmap.compress(compressFormat, i, fileOutputStream);
                        try {
                            fileOutputStream.close();
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        cn.g3(new m75(this, str, new ArrayList(qz5Var.c), new BitmapDrawable(bitmap), new ArrayList(qz5Var.d), (byte) 10));
                        return;
                    }
                    a();
                    return;
                }
                a();
            } catch (Throwable th) {
                th = th;
                rk4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            rk4.g(th, true);
            a();
        }
    }
}
