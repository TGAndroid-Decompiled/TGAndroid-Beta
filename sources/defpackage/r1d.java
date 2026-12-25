package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class r1d extends FrameLayout implements oa8, r28 {
    public static final float[] f0 = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public final int H;
    public final byte I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public float O;
    public xp2 P;
    public final p1d Q;
    public final TextureView R;
    public final s6a S;
    public final gh1 T;
    public float U;
    public final tdb V;
    public final m7b W;
    public final jzb a;
    public gs5 a0;
    public final Paint b;
    public final la b0;
    public final Paint c;
    public final TLRPC.Document c0;
    private final Path d;
    public int d0;
    private final Path e;
    public long e0;
    private final Path f;
    public final RectF h;
    public final boolean n;
    public File r;
    public float s;
    public final String w;
    public final ImageReceiver x;
    public ulc y;

    public r1d(android.content.Context r19, defpackage.jzb r20, int r21, int r22, defpackage.z6c r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1d.<init>(android.content.Context, jzb, int, int, z6c):void");
    }

    public static void a(Path path, RectF rectF, float f, float f2, boolean z) {
        float f3 = f2 * 45.0f;
        float f4 = (1.0f - f2) * 90.0f;
        double radians = Math.toRadians(f3);
        float f5 = (f2 + 1.0f) * f;
        double d = f;
        float cos = (float) (Math.cos(radians) * Math.tan(radians / 2.0d) * d);
        float tan = (float) (Math.tan(radians) * cos);
        float sin = (((f5 - ((float) ((Math.sin(Math.toRadians(f4 / 2.0f)) * d) * 1.4142135623730951d))) - cos) - tan) / 3.0f;
        float f6 = f5 - (sin * 2.0f);
        float f7 = f6 - sin;
        float f8 = f7 - cos;
        float f9 = rectF.left;
        float f10 = rectF.right;
        float f11 = rectF.top;
        path.rewind();
        path.moveTo(f9, rectF.bottom);
        float f12 = f11 + f5;
        path.lineTo(f9, f12);
        float f13 = f11 + f6;
        float f14 = f11 + f7;
        path.cubicTo(f9, f13, f9, f14, f9 + tan, f11 + f8);
        float f15 = f * 2.0f;
        float f16 = f11 + f15;
        path.arcTo(new RectF(f9, f11, f9 + f15, f16), 180.0f + f3, f4);
        path.cubicTo(f9 + f7, f11, f9 + f6, f11, f9 + f5, f11);
        path.lineTo(f10 - f5, f11);
        path.cubicTo(f10 - f6, f11, f10 - f7, f11, f10 - f8, f11 + tan);
        path.arcTo(new RectF(f10 - f15, f11, f10, f16), f3 + 270.0f, f4);
        path.cubicTo(f10, f14, f10, f13, f10, f12);
        path.lineTo(f10, rectF.bottom);
        path.close();
        if (z) {
            Matrix matrix = new Matrix();
            matrix.setScale(1.0f, -1.0f, 0.0f, rectF.centerY());
            path.transform(matrix);
        }
    }

    public final void b() {
        File file = this.r;
        if ((file != null && file.exists()) || xwa.v0) {
            File file2 = this.r;
            if (file2 != null && file2.exists()) {
                if ((v28.e().p & 512) != 0) {
                    ulc ulcVar = this.y;
                    if (ulcVar != null) {
                        cn.r(ulcVar);
                    }
                    ulc ulcVar2 = new ulc(this, (byte) 23);
                    this.y = ulcVar2;
                    cn.h3(ulcVar2, 300L);
                    return;
                }
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(this.r));
                    int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                    int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                    mediaMetadataRetriever.release();
                    this.s = parseInt / parseInt2;
                } catch (Exception unused) {
                    this.s = 0.6666667f;
                }
            } else {
                this.s = 0.6666667f;
            }
            if (this.M) {
                c();
            }
        }
        this.y = null;
    }

    public final void c() {
        Uri uri;
        TLRPC.Document document = this.c0;
        int i = this.H;
        if ((this.r != null || xwa.v0) && this.P == null) {
            this.Q.a(this.s, 0);
            xp2 xp2Var = new xp2(this, (byte) 1);
            this.P = xp2Var;
            TextureView textureView = this.R;
            xp2Var.with(textureView);
            File file = this.r;
            if (file != null && file.exists()) {
                uri = Uri.fromFile(this.r);
            } else {
                try {
                    StringBuilder sb = new StringBuilder("?account=");
                    sb.append(i);
                    sb.append("&id=");
                    sb.append(document.id);
                    sb.append("&hash=");
                    sb.append(document.access_hash);
                    sb.append("&dc=");
                    sb.append(document.dc_id);
                    sb.append("&size=");
                    sb.append(document.size);
                    sb.append("&mime=");
                    sb.append(URLEncoder.encode(document.mime_type, "UTF-8"));
                    sb.append("&rid=");
                    sb.append(mk4.I(i).H(i57.e0(i).H));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(mk4.D(document), "UTF-8"));
                    sb.append("&reference=");
                    byte[] bArr = document.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    sb.append(Utilities.f(bArr));
                    String sb2 = sb.toString();
                    uri = Uri.parse("tg://" + this.w + sb2);
                } catch (Exception unused) {
                    uri = null;
                }
            }
            if (uri == null) {
                return;
            }
            this.P.preparePlayer(uri, false, 1.0f);
            if (!this.N) {
                this.x.w0();
                textureView.setAlpha(0.0f);
            }
            this.P.seekTo(this.e0 + 60);
            this.P.play();
        }
    }

    public final void d() {
        boolean z;
        if (this.J && this.K) {
            z = true;
        } else {
            z = false;
        }
        if (this.L != z) {
            this.L = z;
            ImageReceiver imageReceiver = this.x;
            if (z) {
                imageReceiver.H();
            } else {
                imageReceiver.J();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.a2) {
            String str = (String) objArr[0];
            String str2 = this.w;
            if (str2 != null && str2.equals(str)) {
                this.r = (File) objArr[1];
                b();
            }
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1d.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        d();
        if (!this.N) {
            b();
        }
        v28.f(this.H).b(this, v28.a2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        d();
        v28.f(this.H).n(this, v28.a2);
        gs5 gs5Var = this.a0;
        if (gs5Var != null) {
            HashMap hashMap = gs5Var.c;
            for (Bitmap bitmap : hashMap.values()) {
                bitmap.recycle();
            }
            hashMap.clear();
            this.a0 = null;
        }
        xp2 xp2Var = this.P;
        if (xp2Var != null) {
            this.e0 = xp2Var.getCurrentPosition();
            this.P.release(new wd((byte) 10));
            this.P = null;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
        RectF rectF = cn.P;
        rectF.set(this.h);
        if (this.n) {
            rectF.top -= this.U;
        } else {
            rectF.bottom += this.U;
        }
        if (this.d0 != measuredWidth) {
            this.d0 = measuredWidth;
            la laVar = this.b0;
            if (laVar != null) {
                RectF rectF2 = (RectF) laVar.c;
                ((Rect) laVar.e).set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                rectF2.set(rectF);
                rectF2.inset(cn.M(16.0f), cn.M(16.0f));
            }
            tdb tdbVar = this.V;
            if (tdbVar != null) {
                RectF rectF3 = tdbVar.c;
                RectF rectF4 = tdbVar.a;
                byte b = this.I;
                if (b != 6 && b != 9 && b != 3 && b != 7 && b != 24 && b != 43 && b != 11 && b != 4) {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    tdbVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                } else {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(cn.M(30.0f), cn.M(30.0f));
                }
                tdbVar.f();
                rectF3.set(rectF);
                rectF3.inset(cn.M(10.0f), cn.M(10.0f));
            }
            m7b m7bVar = this.W;
            if (m7bVar != null) {
                RectF rectF5 = m7bVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                m7bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(cn.M(100.0f), cn.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = m7bVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((l7b) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            gs5 gs5Var = this.a0;
            if (gs5Var != null) {
                gs5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.a0.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.a0.d.inset(cn.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.a0.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((fs5) arrayList2.get(i6)).a(i6, true);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int min = (int) (Math.min(size, size2) * 0.9f);
        int round = Math.round(min * 0.6666667f);
        int i4 = (size - round) / 2;
        boolean z = this.n;
        if (z) {
            i3 = 0;
        } else {
            i3 = size2 - min;
        }
        RectF rectF = this.h;
        rectF.set(i4, i3, i4 + round, i3 + min);
        float f = round / 780.0f;
        float f2 = 110.0f * f;
        this.U = f2;
        a(this.f, rectF, f2, 0.6f, z);
        float f3 = 18.0f * f;
        RectF rectF2 = cn.P;
        rectF2.set(rectF);
        float f4 = -f3;
        rectF2.inset(f4, f4);
        a(this.d, rectF2, this.U + f3, 0.56f, z);
        float f5 = (f * 14.0f) + f3;
        rectF2.set(rectF);
        float f6 = -f5;
        rectF2.inset(f6, f6);
        a(this.e, rectF2, this.U + f5, 0.54f, z);
        p1d p1dVar = this.Q;
        p1dVar.invalidateOutline();
        p1dVar.getLayoutParams().width = (int) rectF.width();
        p1dVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) p1dVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) p1dVar.getLayoutParams()).topMargin = (int) rectF.top;
        super.onMeasure(i, i2);
    }

    @Override
    public void setOffset(float f) {
        boolean z;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        boolean z2 = this.n;
        boolean z3 = true;
        float f2 = -f;
        if (i < 0) {
            float measuredWidth = f2 / getMeasuredWidth();
            setAlpha((Utilities.i(1.0f - measuredWidth, 1.0f, 0.0f) * 0.5f) + 0.5f);
            setRotationY(50.0f * measuredWidth);
            invalidate();
            if (z2) {
                setTranslationY((-getMeasuredHeight()) * 0.3f * measuredWidth);
            } else {
                setTranslationY(getMeasuredHeight() * 0.3f * measuredWidth);
            }
            this.O = Math.abs(measuredWidth);
            if (measuredWidth < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (measuredWidth >= 0.1f) {
                z3 = false;
            }
        } else {
            float measuredWidth2 = f2 / getMeasuredWidth();
            invalidate();
            setRotationY(50.0f * measuredWidth2);
            if (z2) {
                setTranslationY(getMeasuredHeight() * 0.3f * measuredWidth2);
            } else {
                setTranslationY((-getMeasuredHeight()) * 0.3f * measuredWidth2);
            }
            if (measuredWidth2 > -1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (measuredWidth2 <= -0.1f) {
                z3 = false;
            }
            this.O = Math.abs(measuredWidth2);
        }
        if (z != this.J) {
            this.J = z;
            d();
        }
        if (z3 != this.M) {
            this.M = z3;
            ImageReceiver imageReceiver = this.x;
            imageReceiver.x0 = z3;
            if (z3) {
                imageReceiver.v0(false);
                c();
                return;
            }
            xp2 xp2Var = this.P;
            if (xp2Var != null) {
                this.e0 = xp2Var.getCurrentPosition();
                this.P.release(new wd((byte) 10));
                this.P = null;
            }
            imageReceiver.w0();
        }
    }
}
