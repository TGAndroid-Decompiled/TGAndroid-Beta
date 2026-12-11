package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
public final class ts5 implements Runnable {
    public final File a;
    public final byte b;
    public final ss5 c;
    public final us5 d;

    public ts5(us5 us5Var, int i, File file, ss5 ss5Var) {
        this.d = us5Var;
        this.b = i;
        this.a = file;
        this.c = ss5Var;
    }

    public final void a() {
        this.d.s.b(new ti5(this, gf4.s(null, this.c.a), (byte) 13));
    }

    @Override
    public final void run() {
        int min;
        int i;
        Bitmap createScaledBitmap;
        File file = this.a;
        ss5 ss5Var = this.c;
        try {
            String str = "q_" + ss5Var.a.dc_id + "_" + ss5Var.a.id;
            File file2 = new File(gf4.A(4), str.concat(".jpg"));
            try {
                if (!file2.exists() && file.exists()) {
                    if (ss5Var.e) {
                        Point point = am.q;
                        min = Math.max(point.x, point.y);
                    } else {
                        Point point2 = am.q;
                        min = Math.min(180, Math.min(point2.x, point2.y) / 4);
                    }
                    byte b = this.b;
                    Bitmap bitmap = null;
                    if (b == 0) {
                        float f = min;
                        bitmap = us5.H(file.toString(), null, f, f, false);
                    } else {
                        int i2 = 2;
                        if (b == 2) {
                            String file3 = file.toString();
                            if (!ss5Var.e) {
                                i2 = 1;
                            }
                            bitmap = ifa.q(i2, file3);
                        } else if (b == 3) {
                            String lowerCase = file.toString().toLowerCase();
                            if (lowerCase.endsWith("mp4")) {
                                String file4 = file.toString();
                                if (!ss5Var.e) {
                                    i2 = 1;
                                }
                                bitmap = ifa.q(i2, file4);
                            } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                                float f2 = min;
                                bitmap = us5.H(lowerCase, null, f2, f2, false);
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
                        if (ss5Var.e) {
                            i = 83;
                        } else {
                            i = 60;
                        }
                        bitmap.compress(compressFormat, i, fileOutputStream);
                        try {
                            fileOutputStream.close();
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        am.f3(new v15(this, str, new ArrayList(ss5Var.c), new BitmapDrawable(bitmap), new ArrayList(ss5Var.d), (byte) 9));
                        return;
                    }
                    a();
                    return;
                }
                a();
            } catch (Throwable th) {
                th = th;
                lf4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            lf4.g(th, true);
            a();
        }
    }
}
