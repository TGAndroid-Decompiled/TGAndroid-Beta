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
public final class fn5 extends ViewGroup {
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
    public final lc1 a0;
    public xg2 b;
    public final gn5 b0;
    public final xse c;
    public final jc1 d;
    public final TextView e;
    public final Paint f;
    public final RectF h;
    public TLRPC.GroupCallParticipant n;
    public boolean r;
    public volatile long s;
    public volatile int w;
    public volatile int x;
    public long y;

    public fn5(gn5 gn5Var, Context context, String str, xg2 xg2Var) {
        super(context);
        Context context2;
        this.b0 = gn5Var;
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
        this.a0 = new lc1(this, (byte) 1);
        this.a = str;
        this.b = xg2Var;
        setBackgroundColor(-14999773);
        setOutlineProvider(new sk((byte) 4));
        setClipToOutline(true);
        if (xg2Var != null) {
            context2 = context;
            xse xseVar = new xse(context2, false, false, false, false);
            this.c = xseVar;
            RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
            wse wseVar = xseVar.d;
            wseVar.setScalingType(scalingType);
            wseVar.setEnableHardwareScaler(true);
            xseVar.e0 = (byte) 1;
            wseVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new en5(this));
            View view = xseVar.h;
            if (view != null) {
                view.setVisibility(8);
            }
            addView(xseVar);
        } else {
            context2 = context;
            this.c = null;
        }
        jc1 jc1Var = new jc1(context2);
        this.d = jc1Var;
        addView(jc1Var);
        TextView textView = new TextView(context2);
        this.e = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(an.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        addView(textView);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
        paint.setColor(ord.v0(null, ord.Zg, false));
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
        xse xseVar = this.c;
        if (xseVar != null) {
            xseVar.d.e();
        }
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        xg2 xg2Var = this.b;
        if (xg2Var != null && this.c != null && this.n == null && sharedInstance != null && sharedInstance.addExtraRemoteSink(xg2Var.a, xg2Var.b, this.a0)) {
            xg2 xg2Var2 = this.b;
            this.n = xg2Var2.a;
            this.r = xg2Var2.b;
        }
    }

    public final void c(boolean z) {
        xg2 xg2Var;
        int i;
        int i2;
        int i3 = this.w;
        int i4 = this.x;
        if (i3 > 0 && i4 > 0) {
            this.N = i3 / i4;
            return;
        }
        xse xseVar = this.c;
        if (xseVar != null) {
            wse wseVar = xseVar.d;
            if (wseVar.c.S && (i = wseVar.e) > 0 && (i2 = wseVar.f) > 0) {
                this.N = i / i2;
                return;
            }
        }
        if (z && this.N <= 0.0f && (xg2Var = this.b) != null) {
            float f = xg2Var.c;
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
            canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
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
        xse xseVar = this.c;
        if (xseVar != null) {
            int measuredWidth = xseVar.getMeasuredWidth();
            int measuredHeight = xseVar.getMeasuredHeight();
            int i8 = (i5 - measuredWidth) / 2;
            int i9 = (i6 - measuredHeight) / 2;
            xseVar.layout(i8, i9, i8 + measuredWidth, i9 + measuredHeight);
            float max = Math.max(i5 / measuredWidth, i6 / measuredHeight);
            xseVar.setScaleX(max);
            xseVar.setScaleY(max);
        }
        if (i5 >= an.M(72.0f) && i6 >= an.M(48.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            i7 = 8;
        }
        TextView textView = this.e;
        textView.setVisibility(i7);
        int M = (i6 - an.M(6.0f)) - textView.getMeasuredHeight();
        textView.layout(an.M(6.0f), M, textView.getMeasuredWidth() + an.M(6.0f), textView.getMeasuredHeight() + M);
        invalidateOutline();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        this.e.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - an.M(12.0f)), 1073741824), 0);
        xse xseVar = this.c;
        if (xseVar != null) {
            int i3 = this.V;
            if (i3 > 0) {
                size = i3;
            }
            int i4 = this.W;
            if (i4 > 0) {
                size2 = i4;
            }
            if (xseVar.getMeasuredWidth() != size || xseVar.getMeasuredHeight() != size2 || xseVar.isLayoutRequested()) {
                xseVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            }
        }
    }
}
