package defpackage;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.media.AudioDescriptor;
import android.media.MediaDrm;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.media.session.MediaSession;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Comparator$CC;
import j$.util.Comparator$EL;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import org.telegram.utils.twidget.y;
public abstract class m00 {
    public static float a = -1.0f;
    public static RenderEffect b;

    public static void A(fr frVar, jw8 jw8Var) {
        LogSessionId logSessionId;
        LogSessionId a2 = jw8Var.a();
        logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        if (!a2.equals(logSessionId)) {
            ((MediaFormat) frVar.b).setString("log-session-id", a2.getStringId());
        }
    }

    public static void B(MediaFormat mediaFormat, LogSessionId logSessionId) {
        LogSessionId logSessionId2;
        logSessionId2 = LogSessionId.LOG_SESSION_ID_NONE;
        if (!logSessionId.equals(logSessionId2)) {
            mediaFormat.setString("log-session-id", logSessionId.getStringId());
        }
    }

    public static void C(la7 la7Var, ComponentName componentName) {
        try {
            MediaSession mediaSession = ((ba7) la7Var.b).a;
            mediaSession.getClass();
            mediaSession.setMediaButtonBroadcastReceiver(componentName);
        } catch (IllegalArgumentException e) {
            if (Build.MANUFACTURER.equals("motorola")) {
                b2e.e("MediaSessionLegacyStub", "caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details.", e);
                return;
            }
            throw e;
        }
    }

    public static ColorFilter D(int i) {
        BlendMode blendMode;
        yx1.j();
        blendMode = BlendMode.SRC_IN;
        return new BlendModeColorFilter(i, blendMode);
    }

    public static void a(y yVar, q6b q6bVar, smd smdVar, int i, pq2 pq2Var, RectF rectF, float[] fArr, ond ondVar, float f) {
        RectF rectF2;
        RenderEffect k = k(pq2Var, f, Shader.TileMode.CLAMP);
        Matrix matrix = new Matrix();
        if (k != null && ((Matrix) q6bVar.f).invert(matrix) && !rectF.isEmpty()) {
            if (yVar.q(q6bVar, new RectF(rectF), y.k(pq2Var, new RectF(rectF)))) {
                int floor = (int) Math.floor(rectF2.left * f);
                int floor2 = (int) Math.floor(rectF2.top * f);
                int ceil = (int) Math.ceil(rectF2.right * f);
                int ceil2 = (int) Math.ceil(rectF2.bottom * f);
                if (yVar.p((ceil2 - floor2) * (ceil - floor))) {
                    yVar.w++;
                    RenderNode renderNode = new RenderNode("widget-backdrop");
                    renderNode.setPosition(floor, floor2, ceil, ceil2);
                    RecordingCanvas beginRecording = renderNode.beginRecording();
                    beginRecording.translate(-floor, -floor2);
                    beginRecording.scale(f, f);
                    beginRecording.concat(matrix);
                    yVar.f(beginRecording, smdVar, i, ondVar, f, false);
                    renderNode.endRecording();
                    renderNode.setRenderEffect(k);
                    Canvas canvas = (Canvas) q6bVar.d;
                    canvas.save();
                    Path a2 = y.a(yVar);
                    a2.rewind();
                    if (fArr == null) {
                        a2.addRect(rectF, Path.Direction.CW);
                    } else {
                        a2.addRoundRect(rectF, fArr, Path.Direction.CW);
                    }
                    canvas.clipPath(a2);
                    canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    float f2 = 1.0f / f;
                    canvas.scale(f2, f2);
                    canvas.drawRenderNode(renderNode);
                    canvas.restore();
                }
            }
        }
    }

    public static Canvas b(y yVar, nnd nndVar, RectF rectF, pq2 pq2Var, float f) {
        Shader.TileMode tileMode;
        tileMode = Shader.TileMode.DECAL;
        RenderEffect k = k(pq2Var, f, tileMode);
        if (k != null) {
            int floor = ((int) Math.floor(rectF.left * f)) - 1;
            int floor2 = ((int) Math.floor(rectF.top * f)) - 1;
            int ceil = ((int) Math.ceil(rectF.right * f)) + 1;
            int ceil2 = ((int) Math.ceil(rectF.bottom * f)) + 1;
            if (!yVar.p((ceil2 - floor2) * (ceil - floor))) {
                return null;
            }
            RenderNode renderNode = new RenderNode("widget-filter");
            nndVar.d = floor;
            nndVar.e = floor2;
            renderNode.setPosition(floor, floor2, ceil, ceil2);
            renderNode.setRenderEffect(k);
            nndVar.c = renderNode;
            RecordingCanvas beginRecording = renderNode.beginRecording();
            beginRecording.translate(-nndVar.d, -nndVar.e);
            beginRecording.scale(f, f);
            return beginRecording;
        }
        return null;
    }

    public static Canvas c(int i, int i2, Object obj) {
        RenderNode f = oo0.f(obj);
        f.setPosition(0, 0, i, i2);
        return f.beginRecording();
    }

    public static int d(WindowInsets windowInsets) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(3);
        if (roundedCorner == null) {
            return 0;
        }
        return roundedCorner.getRadius();
    }

    public static int e(WindowInsets windowInsets) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(2);
        if (roundedCorner == null) {
            return 0;
        }
        return roundedCorner.getRadius();
    }

    public static void f(Canvas canvas, Path path) {
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutPath(path);
        } else {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
        }
    }

    public static RenderEffect g() {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.125f);
        return RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
    }

    public static Bitmap h(byte[] bArr, int i, BitmapFactory.Options options, int i2) {
        int i3 = 0;
        if (i2 != -1) {
            if (options == null) {
                options = new BitmapFactory.Options();
            }
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, i, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
            for (int max = Math.max(options.outWidth, options.outHeight); max > i2; max /= 2) {
                options.inSampleSize <<= 1;
            }
        }
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i, options);
        if (options != null) {
            options.inSampleSize = 1;
        }
        if (decodeByteArray != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                yc4 yc4Var = new yc4(byteArrayInputStream);
                byteArrayInputStream.close();
                switch (yc4Var.c()) {
                    case 3:
                    case 4:
                        i3 = 180;
                        break;
                    case 5:
                    case 8:
                        i3 = 270;
                        break;
                    case 6:
                    case 7:
                        i3 = 90;
                        break;
                }
                if (i3 != 0) {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(i3);
                    return Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, false);
                }
                return decodeByteArray;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        throw be8.a("Could not decode image data", new IllegalStateException());
    }

    public static void i(Context context, u03 u03Var) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            telephonyManager.getClass();
            yy7 yy7Var = new yy7(u03Var);
            telephonyManager.registerTelephonyCallback((Executor) u03Var.b, yy7Var);
            telephonyManager.unregisterTelephonyCallback(yy7Var);
        } catch (RuntimeException unused) {
            u03Var.i(5);
        }
    }

    public static void j(Canvas canvas, Object obj) {
        canvas.drawRenderNode(oo0.f(obj));
    }

    public static RenderEffect k(pq2 pq2Var, float f, Shader.TileMode tileMode) {
        float f2;
        float f3;
        BlendMode blendMode;
        Shader.TileMode tileMode2;
        RenderEffect renderEffect = null;
        int i = 0;
        while (true) {
            int[] iArr = (int[]) pq2Var.b;
            if (i < iArr.length) {
                float f4 = ((float[]) pq2Var.f)[i];
                int i2 = iArr[i];
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 9) {
                            if (renderEffect == null) {
                                renderEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f);
                            }
                            RenderEffect createOffsetEffect = RenderEffect.createOffsetEffect(((float[]) pq2Var.d)[i] * f, ((float[]) pq2Var.e)[i] * f, RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(((int[]) pq2Var.c)[i], PorterDuff.Mode.SRC_IN), renderEffect));
                            float f5 = (f4 / 2.0f) * f;
                            if (f5 > 0.5f) {
                                f3 = (f5 - 0.5f) / 0.57735f;
                            } else {
                                f3 = 0.0f;
                            }
                            if (f3 > 0.0f) {
                                tileMode2 = Shader.TileMode.DECAL;
                                createOffsetEffect = RenderEffect.createBlurEffect(f3, f3, createOffsetEffect, tileMode2);
                            }
                            blendMode = BlendMode.SRC_OVER;
                            renderEffect = RenderEffect.createBlendModeEffect(createOffsetEffect, renderEffect, blendMode);
                        }
                    } else if (renderEffect == null) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setScale(f4, f4, f4, 1.0f);
                        renderEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
                    } else {
                        ColorMatrix colorMatrix2 = new ColorMatrix();
                        colorMatrix2.setScale(f4, f4, f4, 1.0f);
                        renderEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2), renderEffect);
                    }
                } else {
                    float f6 = f4 * f;
                    if (f6 > 0.5f) {
                        f2 = (f6 - 0.5f) / 0.57735f;
                    } else {
                        f2 = 0.0f;
                    }
                    if (f2 > 0.0f) {
                        if (renderEffect == null) {
                            renderEffect = RenderEffect.createBlurEffect(f2, f2, tileMode);
                        } else {
                            renderEffect = RenderEffect.createBlurEffect(f2, f2, renderEffect, tileMode);
                        }
                    }
                }
                i++;
            } else {
                return renderEffect;
            }
        }
    }

    public static void l(nnd nndVar, float f) {
        RenderNode f2 = oo0.f(nndVar.c);
        f2.endRecording();
        nndVar.a.save();
        float f3 = 1.0f / f;
        nndVar.a.scale(f3, f3);
        nndVar.a.drawRenderNode(f2);
        nndVar.a.restore();
    }

    public static void m(Object obj) {
        oo0.f(obj).endRecording();
    }

    public static x06 n(List list) {
        if (Build.VERSION.SDK_INT >= 31 && list != null) {
            TreeSet treeSet = new TreeSet(Comparator$EL.reversed(Comparator$CC.comparing(new m20((byte) 0))));
            for (Object obj : list) {
                AudioDescriptor b2 = a00.b(obj);
                if (b2.getStandard() == 1) {
                    byte[] descriptor = b2.getDescriptor();
                    if (descriptor.length != 3) {
                        b2e.g("AudioDescriptorUtil", "Invalid SAD length: " + descriptor.length);
                    } else {
                        byte b3 = descriptor[0];
                        int i = (b3 & 7) + 1;
                        if (((b3 >> 3) & 15) == 1) {
                            treeSet.add(Integer.valueOf(swc.v(i)));
                        }
                    }
                }
            }
            return x06.q(treeSet);
        }
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    public static RenderEffect o() {
        RenderEffect renderEffect = b;
        if (renderEffect == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(3.0f);
            RenderEffect createColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
            b = createColorFilterEffect;
            return createColorFilterEffect;
        }
        return renderEffect;
    }

    public static boolean p(Object obj) {
        if (obj != null && oo0.f(obj).hasDisplayList()) {
            return true;
        }
        return false;
    }

    public static boolean q() {
        if (Build.VERSION.SDK_INT >= 31) {
            return true;
        }
        return false;
    }

    public static Bitmap r(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 31) {
            return bitmap.asShared();
        }
        return bitmap;
    }

    public static boolean s(MediaDrm mediaDrm, String str, int i) {
        return mediaDrm.requiresSecureDecoder(str, i);
    }

    public static float t(View view) {
        float f;
        int identifier;
        WindowInsets windowInsets;
        float f2;
        if (Build.VERSION.SDK_INT >= 31) {
            if (view != null) {
                windowInsets = view.getRootWindowInsets();
            } else {
                windowInsets = null;
            }
            if (windowInsets == null) {
                f2 = -1.0f;
            } else {
                RoundedCorner roundedCorner = windowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    f2 = roundedCorner.getRadius();
                } else {
                    f2 = 0.0f;
                }
            }
            if (f2 >= 0.0f) {
                return f2;
            }
        }
        float f3 = a;
        if (f3 < 0.0f) {
            try {
                Resources system = Resources.getSystem();
                int identifier2 = system.getIdentifier("rounded_corner_radius_top", "dimen", "android");
                if (identifier2 != 0) {
                    f = system.getDimensionPixelSize(identifier2);
                } else {
                    f = 0.0f;
                }
                if (f <= 0.0f && (identifier = system.getIdentifier("rounded_corner_radius", "dimen", "android")) != 0) {
                    f = system.getDimensionPixelSize(identifier);
                }
            } catch (Exception unused) {
                f = 0.0f;
            }
            float max = Math.max(0.0f, f);
            a = max;
            return max;
        }
        return f3;
    }

    public static void u(Object obj, float f) {
        oo0.f(obj).setAlpha(f);
    }

    public static void v(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static void w(int i, Paint paint) {
        BlendMode blendMode;
        switch (i) {
            case 1:
                blendMode = BlendMode.PLUS;
                break;
            case 2:
                blendMode = BlendMode.SCREEN;
                break;
            case 3:
                blendMode = BlendMode.COLOR_DODGE;
                break;
            case 4:
                blendMode = BlendMode.OVERLAY;
                break;
            case 5:
                blendMode = BlendMode.SOFT_LIGHT;
                break;
            case 6:
                blendMode = BlendMode.COLOR_BURN;
                break;
            default:
                blendMode = null;
                break;
        }
        paint.setBlendMode(blendMode);
    }

    public static void x(Object obj, float f) {
        RenderEffect renderEffect;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RenderNode renderNode = (RenderNode) obj;
        if (f > 0.0f) {
            renderEffect = RenderEffect.createBlurEffect(f, f, tileMode);
        } else {
            renderEffect = null;
        }
        renderNode.setRenderEffect(renderEffect);
    }

    public static void y(Object obj, float f, float[] fArr) {
        oo0.f(obj).setRenderEffect(RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(fArr), RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP)));
    }

    public static void z(MediaDrm mediaDrm, byte[] bArr, jw8 jw8Var) {
        LogSessionId logSessionId;
        LogSessionId a2 = jw8Var.a();
        logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        if (!a2.equals(logSessionId)) {
            MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
            playbackComponent.getClass();
            playbackComponent.setLogSessionId(a2);
        }
    }
}
