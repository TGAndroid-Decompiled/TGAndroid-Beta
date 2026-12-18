package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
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
public final class s0d extends FrameLayout implements y98, r18 {
    public static final float[] b0 = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public boolean H;
    public boolean I;
    public boolean J;
    public float K;
    public xo2 L;
    public final q0d M;
    public final TextureView N;
    public final e6a O;
    public final kg1 P;
    public float Q;
    public final vcb R;
    public final p6b S;
    public dr5 T;
    public final la U;
    public final TLRPC.Document V;
    public int W;
    public final oyb a;
    public long a0;
    public final Paint b;
    public final Paint c;
    public final boolean d;
    public File e;
    public float f;
    public final String h;
    public final ImageReceiver n;
    public noc r;
    public final int s;
    public final byte w;
    public boolean x;
    public boolean y;

    public s0d(android.content.Context r19, defpackage.oyb r20, int r21, int r22, defpackage.f6c r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s0d.<init>(android.content.Context, oyb, int, int, f6c):void");
    }

    public final void a() {
        File file = this.e;
        if ((file != null && file.exists()) || hwa.w0) {
            File file2 = this.e;
            if (file2 != null && file2.exists()) {
                if ((v18.e().p & 512) != 0) {
                    noc nocVar = this.r;
                    if (nocVar != null) {
                        cm.r(nocVar);
                    }
                    noc nocVar2 = new noc(this, (byte) 19);
                    this.r = nocVar2;
                    cm.g3(nocVar2, 300L);
                    return;
                }
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(this.e));
                    int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                    int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                    mediaMetadataRetriever.release();
                    this.f = parseInt / parseInt2;
                } catch (Exception unused) {
                    this.f = 0.671f;
                }
            } else {
                this.f = 0.671f;
            }
            if (this.I) {
                b();
            }
        }
        this.r = null;
    }

    public final void b() {
        Uri uri;
        TLRPC.Document document = this.V;
        int i = this.s;
        if ((this.e != null || hwa.w0) && this.L == null) {
            this.M.a(this.f, 0);
            xo2 xo2Var = new xo2(this, (byte) 1);
            this.L = xo2Var;
            TextureView textureView = this.N;
            xo2Var.with(textureView);
            File file = this.e;
            if (file != null && file.exists()) {
                uri = Uri.fromFile(this.e);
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
                    sb.append(kj4.H(i).G(l47.d0(i).H));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(kj4.C(document), "UTF-8"));
                    sb.append("&reference=");
                    byte[] bArr = document.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    sb.append(Utilities.f(bArr));
                    String sb2 = sb.toString();
                    uri = Uri.parse("tg://" + this.h + sb2);
                } catch (Exception unused) {
                    uri = null;
                }
            }
            if (uri == null) {
                return;
            }
            this.L.preparePlayer(uri, false, 1.0f);
            if (!this.J) {
                this.n.w0();
                textureView.setAlpha(0.0f);
            }
            this.L.seekTo(this.a0 + 60);
            this.L.play();
        }
    }

    public final void c() {
        boolean z;
        if (this.x && this.y) {
            z = true;
        } else {
            z = false;
        }
        if (this.H != z) {
            this.H = z;
            ImageReceiver imageReceiver = this.n;
            if (z) {
                imageReceiver.H();
            } else {
                imageReceiver.J();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.a2) {
            String str = (String) objArr[0];
            String str2 = this.h;
            if (str2 != null && str2.equals(str)) {
                this.e = (File) objArr[1];
                a();
            }
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s0d.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        c();
        if (!this.J) {
            a();
        }
        v18.f(this.s).b(this, v18.a2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        c();
        v18.f(this.s).n(this, v18.a2);
        dr5 dr5Var = this.T;
        if (dr5Var != null) {
            HashMap hashMap = dr5Var.c;
            for (Bitmap bitmap : hashMap.values()) {
                bitmap.recycle();
            }
            hashMap.clear();
            this.T = null;
        }
        xo2 xo2Var = this.L;
        if (xo2Var != null) {
            this.a0 = xo2Var.getCurrentPosition();
            this.L.release(new vc((byte) 10));
            this.L = null;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        RectF rectF;
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
        float min = (int) (Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.9f);
        float measuredWidth2 = (getMeasuredWidth() - (0.671f * min)) / 2.0f;
        if (this.d) {
            rectF = cm.P;
            rectF.set(measuredWidth2, -this.Q, getMeasuredWidth() - measuredWidth2, min);
        } else {
            rectF = cm.P;
            rectF.set(measuredWidth2, getMeasuredHeight() - min, getMeasuredWidth() - measuredWidth2, getMeasuredHeight() + this.Q);
        }
        if (this.W != measuredWidth) {
            this.W = measuredWidth;
            la laVar = this.U;
            if (laVar != null) {
                RectF rectF2 = (RectF) laVar.c;
                ((Rect) laVar.e).set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                rectF2.set(rectF);
                rectF2.inset(cm.M(16.0f), cm.M(16.0f));
            }
            vcb vcbVar = this.R;
            if (vcbVar != null) {
                RectF rectF3 = vcbVar.c;
                RectF rectF4 = vcbVar.a;
                byte b = this.w;
                if (b != 6 && b != 9 && b != 3 && b != 7 && b != 24 && b != 43 && b != 11 && b != 4) {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    vcbVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                } else {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(cm.M(30.0f), cm.M(30.0f));
                }
                vcbVar.f();
                rectF3.set(rectF);
                rectF3.inset(cm.M(10.0f), cm.M(10.0f));
            }
            p6b p6bVar = this.S;
            if (p6bVar != null) {
                RectF rectF5 = p6bVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                p6bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(cm.M(100.0f), cm.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = p6bVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((o6b) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            dr5 dr5Var = this.T;
            if (dr5Var != null) {
                dr5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.T.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.T.d.inset(cm.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.T.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((cr5) arrayList2.get(i6)).a(i6, true);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float min = (int) (Math.min(size2, size) * 0.9f);
        float f = size;
        float f2 = (f - (0.671f * min)) / 2.0f;
        this.Q = 0.0671f * min;
        q0d q0dVar = this.M;
        q0dVar.invalidateOutline();
        if (this.d) {
            rectF = cm.P;
            rectF.set(f2, 0.0f, f - f2, min);
        } else {
            RectF rectF2 = cm.P;
            float f3 = size2;
            rectF2.set(f2, f3 - min, f - f2, f3);
            rectF = rectF2;
        }
        q0dVar.getLayoutParams().width = (int) rectF.width();
        q0dVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) q0dVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) q0dVar.getLayoutParams()).topMargin = (int) rectF.top;
        super.onMeasure(i, i2);
    }

    @Override
    public void setOffset(float f) {
        boolean z;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        boolean z2 = this.d;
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
            this.K = Math.abs(measuredWidth);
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
            this.K = Math.abs(measuredWidth2);
        }
        if (z != this.x) {
            this.x = z;
            c();
        }
        if (z3 != this.I) {
            this.I = z3;
            ImageReceiver imageReceiver = this.n;
            imageReceiver.x0 = z3;
            if (z3) {
                imageReceiver.v0(false);
                b();
                return;
            }
            xo2 xo2Var = this.L;
            if (xo2Var != null) {
                this.a0 = xo2Var.getCurrentPosition();
                this.L.release(new vc((byte) 10));
                this.L = null;
            }
            imageReceiver.w0();
        }
    }
}
