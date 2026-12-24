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
public final class ttc extends FrameLayout implements z48, tw7 {
    public static final float[] c0 = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public final int E;
    public final byte F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public float L;
    public sn2 M;
    public final rtc N;
    public final TextureView O;
    public final l0a P;
    public final pf1 Q;
    public float R;
    public final u6b S;
    public final r0b T;
    public wm5 U;
    public final la V;
    public final TLRPC.Document W;
    public final tsb a;
    public int a0;
    public final Paint b;
    public long b0;
    public final Paint c;
    private final Path d;
    private final Path e;
    private final Path f;
    public final RectF h;
    public final boolean n;
    public File r;
    public float s;
    public final String w;
    public final ImageReceiver x;
    public hsc y;

    public ttc(android.content.Context r18, defpackage.tsb r19, int r20, int r21, defpackage.k0c r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ttc.<init>(android.content.Context, tsb, int, int, k0c):void");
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
        if ((file != null && file.exists()) || hqa.v0) {
            File file2 = this.r;
            if (file2 != null && file2.exists()) {
                if ((xw7.e().p & 512) != 0) {
                    hsc hscVar = this.y;
                    if (hscVar != null) {
                        bm.r(hscVar);
                    }
                    hsc hscVar2 = new hsc(this, (byte) 6);
                    this.y = hscVar2;
                    bm.h3(hscVar2, 300L);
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
            if (this.J) {
                c();
            }
        }
        this.y = null;
    }

    public final void c() {
        Uri uri;
        TLRPC.Document document = this.W;
        int i = this.E;
        if ((this.r != null || hqa.v0) && this.M == null) {
            this.N.a(this.s, 0);
            sn2 sn2Var = new sn2(this, (byte) 1);
            this.M = sn2Var;
            TextureView textureView = this.O;
            sn2Var.with(textureView);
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
                    sb.append(uf4.I(i).H(uz6.e0(i).E));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(uf4.D(document), "UTF-8"));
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
            this.M.preparePlayer(uri, false, 1.0f);
            if (!this.K) {
                this.x.v0();
                textureView.setAlpha(0.0f);
            }
            this.M.seekTo(this.b0 + 60);
            this.M.play();
        }
    }

    public final void d() {
        boolean z;
        if (this.G && this.H) {
            z = true;
        } else {
            z = false;
        }
        if (this.I != z) {
            this.I = z;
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
        if (i == xw7.a2) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ttc.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        d();
        if (!this.K) {
            b();
        }
        xw7.f(this.E).b(this, xw7.a2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        d();
        xw7.f(this.E).n(this, xw7.a2);
        wm5 wm5Var = this.U;
        if (wm5Var != null) {
            HashMap hashMap = wm5Var.c;
            for (Bitmap bitmap : hashMap.values()) {
                bitmap.recycle();
            }
            hashMap.clear();
            this.U = null;
        }
        sn2 sn2Var = this.M;
        if (sn2Var != null) {
            this.b0 = sn2Var.getCurrentPosition();
            this.M.release(new vc((byte) 10));
            this.M = null;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
        RectF rectF = bm.P;
        rectF.set(this.h);
        if (this.n) {
            rectF.top -= this.R;
        } else {
            rectF.bottom += this.R;
        }
        if (this.a0 != measuredWidth) {
            this.a0 = measuredWidth;
            la laVar = this.V;
            if (laVar != null) {
                RectF rectF2 = (RectF) laVar.c;
                ((Rect) laVar.e).set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                rectF2.set(rectF);
                rectF2.inset(bm.M(16.0f), bm.M(16.0f));
            }
            u6b u6bVar = this.S;
            if (u6bVar != null) {
                RectF rectF3 = u6bVar.c;
                RectF rectF4 = u6bVar.a;
                byte b = this.F;
                if (b != 6 && b != 9 && b != 3 && b != 7 && b != 24 && b != 43 && b != 11 && b != 4) {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    u6bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                } else {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(bm.M(30.0f), bm.M(30.0f));
                }
                u6bVar.f();
                rectF3.set(rectF);
                rectF3.inset(bm.M(10.0f), bm.M(10.0f));
            }
            r0b r0bVar = this.T;
            if (r0bVar != null) {
                RectF rectF5 = r0bVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                r0bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(bm.M(100.0f), bm.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = r0bVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((q0b) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            wm5 wm5Var = this.U;
            if (wm5Var != null) {
                wm5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.U.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.U.d.inset(bm.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.U.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((vm5) arrayList2.get(i6)).a(i6, true);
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
        this.R = f2;
        a(this.f, rectF, f2, 0.6f, z);
        float f3 = 18.0f * f;
        RectF rectF2 = bm.P;
        rectF2.set(rectF);
        float f4 = -f3;
        rectF2.inset(f4, f4);
        a(this.d, rectF2, this.R + f3, 0.56f, z);
        float f5 = (f * 14.0f) + f3;
        rectF2.set(rectF);
        float f6 = -f5;
        rectF2.inset(f6, f6);
        a(this.e, rectF2, this.R + f5, 0.54f, z);
        rtc rtcVar = this.N;
        rtcVar.invalidateOutline();
        rtcVar.getLayoutParams().width = (int) rectF.width();
        rtcVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) rtcVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) rtcVar.getLayoutParams()).topMargin = (int) rectF.top;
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
            this.L = Math.abs(measuredWidth);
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
            this.L = Math.abs(measuredWidth2);
        }
        if (z != this.G) {
            this.G = z;
            d();
        }
        if (z3 != this.J) {
            this.J = z3;
            ImageReceiver imageReceiver = this.x;
            imageReceiver.u0 = z3;
            if (z3) {
                imageReceiver.u0(false);
                c();
                return;
            }
            sn2 sn2Var = this.M;
            if (sn2Var != null) {
                this.b0 = sn2Var.getCurrentPosition();
                this.M.release(new vc((byte) 10));
                this.M = null;
            }
            imageReceiver.v0();
        }
    }
}
