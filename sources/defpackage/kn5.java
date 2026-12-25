package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;
public final class kn5 extends ViewGroup {
    public static final int c0 = 0;
    public final long H;
    public boolean I;
    public long J;
    public boolean K;
    public float L;
    public long M;
    public float N;
    public float O;
    public boolean P;
    public final float[] Q;
    public final float[] R;
    public final float[] S;
    public float T;
    public float U;
    public int V;
    public int W;
    public final String a;
    public final pc1 a0;
    public eh2 b;
    public final ln5 b0;
    public final f8d c;
    public final nc1 d;
    public final TextView e;
    public final Paint f;
    public final RectF h;
    public TLRPC.GroupCallParticipant n;
    public boolean r;
    public volatile long s;
    public volatile int w;
    public volatile int x;
    public long y;

    public kn5(ln5 ln5Var, Context context, String str, eh2 eh2Var) {
        super(context);
        Context context2;
        this.b0 = ln5Var;
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new RectF();
        this.H = SystemClock.elapsedRealtime();
        this.I = false;
        this.N = 0.0f;
        this.O = 0.0f;
        this.Q = new float[4];
        this.R = new float[4];
        this.S = new float[4];
        this.a0 = new pc1(this, (byte) 1);
        this.a = str;
        this.b = eh2Var;
        setBackgroundColor(-14999773);
        setOutlineProvider(new tk((byte) 4));
        setClipToOutline(true);
        if (eh2Var != null) {
            context2 = context;
            f8d f8dVar = new f8d(context2, false, false, false, false);
            this.c = f8dVar;
            RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
            d8d d8dVar = f8dVar.d;
            d8dVar.setScalingType(scalingType);
            d8dVar.setEnableHardwareScaler(true);
            f8dVar.e0 = (byte) 1;
            d8dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new jn5(this));
            View view = f8dVar.h;
            if (view != null) {
                view.setVisibility(8);
            }
            addView(f8dVar);
        } else {
            context2 = context;
            this.c = null;
        }
        nc1 nc1Var = new nc1(context2);
        this.d = nc1Var;
        addView(nc1Var);
        TextView textView = new TextView(context2);
        this.e = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(cn.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        addView(textView);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setColor(d7c.v0(null, d7c.Zg, false));
        setWillNotDraw(false);
        b();
    }

    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        TLRPC.GroupCallParticipant groupCallParticipant = this.n;
        if (groupCallParticipant != null && sharedInstance != null) {
            sharedInstance.removeExtraRemoteSink(groupCallParticipant, this.r, this.a0);
        }
        this.n = null;
        f8d f8dVar = this.c;
        if (f8dVar != null) {
            f8dVar.d.e();
        }
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        eh2 eh2Var = this.b;
        if (eh2Var != null && this.c != null && this.n == null && sharedInstance != null && sharedInstance.addExtraRemoteSink(eh2Var.a, eh2Var.b, this.a0)) {
            eh2 eh2Var2 = this.b;
            this.n = eh2Var2.a;
            this.r = eh2Var2.b;
        }
    }

    public final void c(boolean z) {
        eh2 eh2Var;
        int i;
        int i2;
        int i3 = this.w;
        int i4 = this.x;
        if (i3 > 0 && i4 > 0) {
            this.N = i3 / i4;
            return;
        }
        f8d f8dVar = this.c;
        if (f8dVar != null) {
            d8d d8dVar = f8dVar.d;
            if (d8dVar.c.S && (i = d8dVar.e) > 0 && (i2 = d8dVar.f) > 0) {
                this.N = i / i2;
                return;
            }
        }
        if (z && this.N <= 0.0f && (eh2Var = this.b) != null) {
            float f = eh2Var.c;
            if (f > 0.0f) {
                this.N = f;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        long min;
        float f;
        super.dispatchDraw(canvas);
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.M;
        if (j == 0) {
            min = 16;
        } else {
            min = Math.min(48L, uptimeMillis - j);
        }
        this.M = uptimeMillis;
        if (this.K && this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.L;
        float min2 = (Math.min(1.0f, ((float) min) / 150.0f) * (f - f2)) + f2;
        this.L = min2;
        if (min2 > 0.01f) {
            Paint paint = this.f;
            float strokeWidth = paint.getStrokeWidth() / 2.0f;
            RectF rectF = this.h;
            rectF.set(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
            paint.setAlpha((int) (this.L * 255.0f));
            canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
        }
        if (Math.abs(f - this.L) > 0.01f) {
            invalidate();
            return;
        }
        this.L = f;
        this.M = 0L;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        this.d.layout(0, 0, i5, i6);
        f8d f8dVar = this.c;
        if (f8dVar != null) {
            int measuredWidth = f8dVar.getMeasuredWidth();
            int measuredHeight = f8dVar.getMeasuredHeight();
            int i8 = (i5 - measuredWidth) / 2;
            int i9 = (i6 - measuredHeight) / 2;
            f8dVar.layout(i8, i9, i8 + measuredWidth, i9 + measuredHeight);
            float max = Math.max(i5 / measuredWidth, i6 / measuredHeight);
            f8dVar.setScaleX(max);
            f8dVar.setScaleY(max);
        }
        if (i5 >= cn.M(72.0f) && i6 >= cn.M(48.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            i7 = 8;
        }
        TextView textView = this.e;
        textView.setVisibility(i7);
        int M = (i6 - cn.M(6.0f)) - textView.getMeasuredHeight();
        textView.layout(cn.M(6.0f), M, textView.getMeasuredWidth() + cn.M(6.0f), textView.getMeasuredHeight() + M);
        invalidateOutline();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        this.e.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - cn.M(12.0f)), 1073741824), 0);
        f8d f8dVar = this.c;
        if (f8dVar != null) {
            int i3 = this.V;
            if (i3 > 0) {
                size = i3;
            }
            int i4 = this.W;
            if (i4 > 0) {
                size2 = i4;
            }
            if (f8dVar.getMeasuredWidth() != size || f8dVar.getMeasuredHeight() != size2 || f8dVar.isLayoutRequested()) {
                f8dVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            }
        }
    }
}
