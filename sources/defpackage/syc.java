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
public abstract class syc {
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
            arrayList.add(new nyc(rectF, matrix));
        }
        serializedData.cleanup();
        return arrayList;
    }

    public static File b(jk5 jk5Var) {
        File file = b;
        if (file == null) {
            file = new File(a.b.getCacheDir(), "wallpaper/mask");
            b = file;
            Pattern pattern = lyc.a;
            SharedPreferences f1 = ye7.f1();
            if (f1.getInt("wallpaperFilesCleanup", 0) < 1) {
                Utilities.e.c(new boc(f1, (byte) 19));
            }
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, jk5Var.a());
    }

    public static fyc c() {
        Point point = hm.q;
        return e(new jk5("r-default_pattern", Math.min(1440, Math.min(point.x, point.y))), new xjc((byte) 7));
    }

    public static fyc d(String str) {
        fyc g;
        Object putIfAbsent;
        if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
            return c();
        }
        jk5 c = jk5.c(str);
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

    public static fyc e(jk5 jk5Var, ryc rycVar) {
        Object putIfAbsent;
        String a2 = jk5Var.a();
        ConcurrentHashMap concurrentHashMap = a;
        Object obj = concurrentHashMap.get(a2);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(a2, (obj = new Object()))) != null) {
            obj = putIfAbsent;
        }
        synchronized (obj) {
            File b2 = b(jk5Var);
            fyc g = g(b2);
            if (g != null) {
                return g;
            }
            fyc f = f(jk5Var, rycVar);
            if (f != null) {
                i(b2, f);
            }
            return f;
        }
    }

    public static fyc f(jk5 jk5Var, ryc rycVar) {
        ejb ejbVar;
        Bitmap bitmap;
        boolean z;
        Bitmap extractAlpha;
        fyc fycVar;
        try {
            InputStream b2 = rycVar.b();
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
                        int i = jk5Var.b;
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
                            fycVar = new fyc(extractAlpha, 1, null);
                        } else {
                            fycVar = null;
                        }
                        b2.close();
                        return fycVar;
                    }
                }
                int i2 = jk5Var.b;
                double[] dArr = hjb.a;
                try {
                    XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                    ejbVar = new ejb(i2, i2, null, false, 1.0f, 2);
                    ejbVar.F = true;
                    xMLReader.setContentHandler(ejbVar);
                    xMLReader.parse(new InputSource(bufferedInputStream));
                } catch (Exception e) {
                    fd4.g(e, true);
                    ejbVar = null;
                }
                if (ejbVar != null) {
                    bitmap = ejbVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap == null) {
                    b2.close();
                } else {
                    fyc fycVar2 = new fyc(bitmap, 1, ejbVar.K);
                    b2.close();
                    return fycVar2;
                }
            }
            return null;
        } catch (Throwable th) {
            fd4.g(th, true);
            return null;
        }
    }

    public static defpackage.fyc g(java.io.File r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.syc.g(java.io.File):fyc");
    }

    public static String h(List list) {
        SerializedData serializedData = new SerializedData(list.size() * 52);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            nyc nycVar = (nyc) list.get(i);
            RectF rectF = nycVar.a;
            serializedData.writeFloat(rectF.left);
            serializedData.writeFloat(rectF.top);
            serializedData.writeFloat(rectF.width());
            serializedData.writeFloat(rectF.height());
            float[] fArr = new float[9];
            nycVar.b.getValues(fArr);
            for (int i2 = 0; i2 < 9; i2++) {
                serializedData.writeFloat(fArr[i2]);
            }
        }
        String f = Utilities.f(serializedData.toByteArray());
        serializedData.cleanup();
        return f;
    }

    public static void i(File file, fyc fycVar) {
        Bitmap bitmap;
        Bitmap bitmap2 = fycVar.a;
        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
        Bitmap bitmap3 = null;
        r3 = null;
        List singletonList = null;
        try {
            List list = fycVar.b;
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
                        fd4.g(th, true);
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
            mye.e(bitmap2, gZIPOutputStream, singletonList);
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
