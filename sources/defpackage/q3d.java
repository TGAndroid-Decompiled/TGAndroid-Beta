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
public abstract class q3d {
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
            arrayList.add(new l3d(rectF, matrix));
        }
        serializedData.cleanup();
        return arrayList;
    }

    public static File b(sm5 sm5Var) {
        File file = b;
        if (file == null) {
            file = new File(a.b.getCacheDir(), "wallpaper/mask");
            b = file;
            Pattern pattern = i3d.a;
            SharedPreferences e1 = kh7.e1();
            if (e1.getInt("wallpaperFilesCleanup", 0) < 1) {
                Utilities.e.b(new nnc(e1, (byte) 28));
            }
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, sm5Var.a());
    }

    public static c3d c() {
        Point point = pl.q;
        return e(new sm5("r-default_pattern", Math.min(1440, Math.min(point.x, point.y))), new ucc((byte) 15));
    }

    public static c3d d(String str) {
        c3d g;
        Object putIfAbsent;
        if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
            return c();
        }
        sm5 c = sm5.c(str);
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

    public static c3d e(sm5 sm5Var, p3d p3dVar) {
        Object putIfAbsent;
        String a2 = sm5Var.a();
        ConcurrentHashMap concurrentHashMap = a;
        Object obj = concurrentHashMap.get(a2);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(a2, (obj = new Object()))) != null) {
            obj = putIfAbsent;
        }
        synchronized (obj) {
            File b2 = b(sm5Var);
            c3d g = g(b2);
            if (g != null) {
                return g;
            }
            c3d f = f(sm5Var, p3dVar);
            if (f != null) {
                i(b2, f);
            }
            return f;
        }
    }

    public static c3d f(sm5 sm5Var, p3d p3dVar) {
        nnb nnbVar;
        Bitmap bitmap;
        boolean z;
        Bitmap extractAlpha;
        c3d c3dVar;
        try {
            InputStream a2 = p3dVar.a();
            if (a2 == null) {
                if (a2 != null) {
                    a2.close();
                    return null;
                }
            } else {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(a2, 65536);
                byte[] bArr = new byte[4];
                bufferedInputStream.mark(4);
                int read = bufferedInputStream.read(bArr);
                bufferedInputStream.reset();
                if (read >= 4) {
                    boolean z2 = false;
                    byte b2 = bArr[0];
                    if (b2 == -119 && bArr[1] == 80 && bArr[2] == 78 && bArr[3] == 71) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (b2 == -1 && bArr[1] == -40) {
                        z2 = true;
                    }
                    if (z || z2) {
                        int i = sm5Var.b;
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
                            c3dVar = new c3d(extractAlpha, 1, null);
                        } else {
                            c3dVar = null;
                        }
                        a2.close();
                        return c3dVar;
                    }
                }
                int i2 = sm5Var.b;
                double[] dArr = qnb.a;
                try {
                    XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                    nnbVar = new nnb(i2, i2, null, false, 1.0f, 2);
                    nnbVar.F = true;
                    xMLReader.setContentHandler(nnbVar);
                    xMLReader.parse(new InputSource(bufferedInputStream));
                } catch (Exception e) {
                    ef4.g(e, true);
                    nnbVar = null;
                }
                if (nnbVar != null) {
                    bitmap = nnbVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap == null) {
                    a2.close();
                } else {
                    c3d c3dVar2 = new c3d(bitmap, 1, nnbVar.K);
                    a2.close();
                    return c3dVar2;
                }
            }
            return null;
        } catch (Throwable th) {
            ef4.g(th, true);
            return null;
        }
    }

    public static defpackage.c3d g(java.io.File r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q3d.g(java.io.File):c3d");
    }

    public static String h(List list) {
        SerializedData serializedData = new SerializedData(list.size() * 52);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            l3d l3dVar = (l3d) list.get(i);
            RectF rectF = l3dVar.a;
            serializedData.writeFloat(rectF.left);
            serializedData.writeFloat(rectF.top);
            serializedData.writeFloat(rectF.width());
            serializedData.writeFloat(rectF.height());
            float[] fArr = new float[9];
            l3dVar.b.getValues(fArr);
            for (int i2 = 0; i2 < 9; i2++) {
                serializedData.writeFloat(fArr[i2]);
            }
        }
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        return f;
    }

    public static void i(File file, c3d c3dVar) {
        Bitmap bitmap;
        Bitmap bitmap2 = c3dVar.a;
        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
        Bitmap bitmap3 = null;
        r3 = null;
        List singletonList = null;
        try {
            List list = c3dVar.b;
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
                        ef4.g(th, true);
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
            u3f.e(bitmap2, gZIPOutputStream, singletonList);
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
