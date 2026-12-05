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
public final class ef5 extends ViewGroup {
    public static final int W = 0;
    public final long E;
    public boolean F;
    public long G;
    public boolean H;
    public float I;
    public long J;
    public float K;
    public float L;
    public boolean M;
    public final float[] N;
    public final float[] O;
    public final float[] P;
    public float Q;
    public float R;
    public int S;
    public int T;
    public final oa1 U;
    public final ff5 V;
    public final String a;
    public me2 b;
    public final ztc c;
    public final ma1 d;
    public final TextView e;
    public final Paint f;
    public final RectF h;
    public TLRPC.GroupCallParticipant n;
    public boolean r;
    public volatile long s;
    public volatile int w;
    public volatile int x;
    public long y;

    public ef5(ff5 ff5Var, Context context, String str, me2 me2Var) {
        super(context);
        Context context2;
        this.V = ff5Var;
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new RectF();
        this.E = SystemClock.elapsedRealtime();
        this.F = false;
        this.K = 0.0f;
        this.L = 0.0f;
        this.N = new float[4];
        this.O = new float[4];
        this.P = new float[4];
        this.U = new oa1(this, (byte) 1);
        this.a = str;
        this.b = me2Var;
        setBackgroundColor(-14999773);
        setOutlineProvider(new gj((byte) 4));
        setClipToOutline(true);
        if (me2Var != null) {
            context2 = context;
            ztc ztcVar = new ztc(context2, false, false, false, false);
            this.c = ztcVar;
            RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
            ytc ytcVar = ztcVar.d;
            ytcVar.setScalingType(scalingType);
            ytcVar.setEnableHardwareScaler(true);
            ztcVar.b0 = (byte) 1;
            ytcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new df5(this));
            View view = ztcVar.h;
            if (view != null) {
                view.setVisibility(8);
            }
            addView(ztcVar);
        } else {
            context2 = context;
            this.c = null;
        }
        ma1 ma1Var = new ma1(context2);
        this.d = ma1Var;
        addView(ma1Var);
        TextView textView = new TextView(context2);
        this.e = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(pl.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        addView(textView);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
        paint.setColor(lvb.w0(null, lvb.hh, false));
        setWillNotDraw(false);
        b();
    }

    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        TLRPC.GroupCallParticipant groupCallParticipant = this.n;
        if (groupCallParticipant != null && sharedInstance != null) {
            sharedInstance.removeExtraRemoteSink(groupCallParticipant, this.r, this.U);
        }
        this.n = null;
        ztc ztcVar = this.c;
        if (ztcVar != null) {
            ztcVar.d.e();
        }
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        me2 me2Var = this.b;
        if (me2Var != null && this.c != null && this.n == null && sharedInstance != null && sharedInstance.addExtraRemoteSink(me2Var.a, me2Var.b, this.U)) {
            me2 me2Var2 = this.b;
            this.n = me2Var2.a;
            this.r = me2Var2.b;
        }
    }

    public final void c(boolean z) {
        me2 me2Var;
        int i;
        int i2;
        int i3 = this.w;
        int i4 = this.x;
        if (i3 > 0 && i4 > 0) {
            this.K = i3 / i4;
            return;
        }
        ztc ztcVar = this.c;
        if (ztcVar != null) {
            ytc ytcVar = ztcVar.d;
            if (ytcVar.c.P && (i = ytcVar.e) > 0 && (i2 = ytcVar.f) > 0) {
                this.K = i / i2;
                return;
            }
        }
        if (z && this.K <= 0.0f && (me2Var = this.b) != null) {
            float f = me2Var.c;
            if (f > 0.0f) {
                this.K = f;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        long min;
        float f;
        super.dispatchDraw(canvas);
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.J;
        if (j == 0) {
            min = 16;
        } else {
            min = Math.min(48L, uptimeMillis - j);
        }
        this.J = uptimeMillis;
        if (this.H && this.F) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.I;
        float min2 = (Math.min(1.0f, ((float) min) / 150.0f) * (f - f2)) + f2;
        this.I = min2;
        if (min2 > 0.01f) {
            Paint paint = this.f;
            float strokeWidth = paint.getStrokeWidth() / 2.0f;
            RectF rectF = this.h;
            rectF.set(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
            paint.setAlpha((int) (this.I * 255.0f));
            canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
        }
        if (Math.abs(f - this.I) > 0.01f) {
            invalidate();
            return;
        }
        this.I = f;
        this.J = 0L;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        this.d.layout(0, 0, i5, i6);
        ztc ztcVar = this.c;
        if (ztcVar != null) {
            int measuredWidth = ztcVar.getMeasuredWidth();
            int measuredHeight = ztcVar.getMeasuredHeight();
            int i8 = (i5 - measuredWidth) / 2;
            int i9 = (i6 - measuredHeight) / 2;
            ztcVar.layout(i8, i9, i8 + measuredWidth, i9 + measuredHeight);
            float max = Math.max(i5 / measuredWidth, i6 / measuredHeight);
            ztcVar.setScaleX(max);
            ztcVar.setScaleY(max);
        }
        if (i5 >= pl.M(72.0f) && i6 >= pl.M(48.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            i7 = 8;
        }
        TextView textView = this.e;
        textView.setVisibility(i7);
        int M = (i6 - pl.M(6.0f)) - textView.getMeasuredHeight();
        textView.layout(pl.M(6.0f), M, textView.getMeasuredWidth() + pl.M(6.0f), textView.getMeasuredHeight() + M);
        invalidateOutline();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        this.e.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - pl.M(12.0f)), 1073741824), 0);
        ztc ztcVar = this.c;
        if (ztcVar != null) {
            int i3 = this.S;
            if (i3 > 0) {
                size = i3;
            }
            int i4 = this.T;
            if (i4 > 0) {
                size2 = i4;
            }
            if (ztcVar.getMeasuredWidth() != size || ztcVar.getMeasuredHeight() != size2 || ztcVar.isLayoutRequested()) {
                ztcVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            }
        }
    }
}
