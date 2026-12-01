package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import javax.xml.parsers.SAXParserFactory;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;
public abstract class e1d {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static volatile File b;

    public static ArrayList a(String str) {
        byte[] v = Utilities.v(str);
        int length = v.length / 52;
        SerializedData serializedData = new SerializedData(v);
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            float readFloat = serializedData.readFloat(true);
            float readFloat2 = serializedData.readFloat(true);
            RectF rectF = new RectF(readFloat, readFloat2, serializedData.readFloat(true) + readFloat, serializedData.readFloat(true) + readFloat2);
            Matrix matrix = new Matrix();
            matrix.setValues(new float[]{serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true), serializedData.readFloat(true)});
            arrayList.add(new z0d(rectF, matrix));
        }
        serializedData.cleanup();
        return arrayList;
    }

    public static File b(pl5 pl5Var) {
        File file = b;
        if (file == null) {
            file = new File(a.b.getCacheDir(), "wallpaper/mask");
            b = file;
            Pattern pattern = x0d.a;
            SharedPreferences e1 = fg7.e1();
            if (e1.getInt("wallpaperFilesCleanup", 0) < 1) {
                Utilities.e.c(new lpc(e1, (byte) 24));
            }
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, pl5Var.a());
    }

    public static r0d c() {
        Point point = gl.q;
        return e(new pl5("r-default_pattern", Math.min(1440, Math.min(point.x, point.y))), new nic((byte) 9));
    }

    public static r0d d(String str) {
        r0d g;
        Object putIfAbsent;
        if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
            return c();
        }
        pl5 c = pl5.c(str);
        String a2 = c.a();
        ConcurrentHashMap concurrentHashMap = a;
        Object obj = concurrentHashMap.get(a2);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(a2, (obj = new Object()))) != null) {
            obj = putIfAbsent;
        }
        synchronized (obj) {
            g = g(b(c));
        }
        return g;
    }

    public static r0d e(pl5 pl5Var, d1d d1dVar) {
        Object putIfAbsent;
        String a2 = pl5Var.a();
        ConcurrentHashMap concurrentHashMap = a;
        Object obj = concurrentHashMap.get(a2);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(a2, (obj = new Object()))) != null) {
            obj = putIfAbsent;
        }
        synchronized (obj) {
            File b2 = b(pl5Var);
            r0d g = g(b2);
            if (g != null) {
                return g;
            }
            r0d f = f(pl5Var, d1dVar);
            if (f != null) {
                i(b2, f);
            }
            return f;
        }
    }

    public static r0d f(pl5 pl5Var, d1d d1dVar) {
        hlb hlbVar;
        Bitmap bitmap;
        boolean z;
        Bitmap extractAlpha;
        r0d r0dVar;
        try {
            InputStream b2 = d1dVar.b();
            if (b2 == null) {
                if (b2 != null) {
                    b2.close();
                    return null;
                }
            } else {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(b2, 65536);
                byte[] bArr = new byte[4];
                bufferedInputStream.mark(4);
                int read = bufferedInputStream.read(bArr);
                bufferedInputStream.reset();
                if (read >= 4) {
                    boolean z2 = false;
                    byte b3 = bArr[0];
                    if (b3 == -119 && bArr[1] == 80 && bArr[2] == 78 && bArr[3] == 71) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (b3 == -1 && bArr[1] == -40) {
                        z2 = true;
                    }
                    if (z || z2) {
                        int i = pl5Var.b;
                        Bitmap decodeStream = BitmapFactory.decodeStream(bufferedInputStream);
                        if (decodeStream == null) {
                            extractAlpha = null;
                        } else {
                            if (decodeStream.getWidth() != i) {
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeStream, i, Math.max(1, Math.round((i / decodeStream.getWidth()) * decodeStream.getHeight())), true);
                                if (createScaledBitmap != decodeStream) {
                                    decodeStream.recycle();
                                    decodeStream = createScaledBitmap;
                                }
                            }
                            extractAlpha = decodeStream.extractAlpha();
                            decodeStream.recycle();
                        }
                        if (extractAlpha != null) {
                            r0dVar = new r0d(extractAlpha, 1, null);
                        } else {
                            r0dVar = null;
                        }
                        b2.close();
                        return r0dVar;
                    }
                }
                int i2 = pl5Var.b;
                double[] dArr = klb.a;
                try {
                    XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                    hlbVar = new hlb(i2, i2, null, false, 1.0f, 2);
                    hlbVar.F = true;
                    xMLReader.setContentHandler(hlbVar);
                    xMLReader.parse(new InputSource(bufferedInputStream));
                } catch (Exception e) {
                    zd4.g(e, true);
                    hlbVar = null;
                }
                if (hlbVar != null) {
                    bitmap = hlbVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap == null) {
                    b2.close();
                } else {
                    r0d r0dVar2 = new r0d(bitmap, 1, hlbVar.K);
                    b2.close();
                    return r0dVar2;
                }
            }
            return null;
        } catch (Throwable th) {
            zd4.g(th, true);
            return null;
        }
    }

    public static defpackage.r0d g(java.io.File r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e1d.g(java.io.File):r0d");
    }

    public static String h(List list) {
        SerializedData serializedData = new SerializedData(list.size() * 52);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            z0d z0dVar = (z0d) list.get(i);
            RectF rectF = z0dVar.a;
            serializedData.writeFloat(rectF.left);
            serializedData.writeFloat(rectF.top);
            serializedData.writeFloat(rectF.width());
            serializedData.writeFloat(rectF.height());
            float[] fArr = new float[9];
            z0dVar.b.getValues(fArr);
            for (int i2 = 0; i2 < 9; i2++) {
                serializedData.writeFloat(fArr[i2]);
            }
        }
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        return f;
    }

    public static void i(File file, r0d r0dVar) {
        Bitmap bitmap;
        Bitmap bitmap2 = r0dVar.a;
        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
        Bitmap bitmap3 = null;
        r3 = null;
        List singletonList = null;
        try {
            List list = r0dVar.b;
            if (bitmap2.getConfig() == Bitmap.Config.ALPHA_8) {
                bitmap = null;
            } else {
                bitmap2 = bitmap2.extractAlpha();
                bitmap = bitmap2;
            }
            if (list != null) {
                try {
                    if (!list.isEmpty()) {
                        singletonList = Collections.singletonList("patterns = ".concat(h(list)));
                    }
                } catch (Throwable th) {
                    th = th;
                    bitmap3 = bitmap;
                    try {
                        zd4.g(th, true);
                    } finally {
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        file2.delete();
                    }
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new BufferedOutputStream(fileOutputStream, 65536));
            b1f.e(bitmap2, gZIPOutputStream, singletonList);
            gZIPOutputStream.finish();
            gZIPOutputStream.flush();
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            boolean renameTo = file2.renameTo(file);
            if (bitmap != null) {
                bitmap.recycle();
            }
            if (renameTo) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
