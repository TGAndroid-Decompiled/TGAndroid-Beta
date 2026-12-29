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
import org.webrtc.RendererCommon;
public final class bi5 extends ViewGroup {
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
    public final eb1 a0;
    public pe2 b;
    public final ix0 b0;
    public final enf c;
    public final cb1 d;
    public final TextView e;
    public final Paint f;
    public final RectF h;
    public u3c n;
    public boolean r;
    public volatile long s;
    public volatile int w;
    public volatile int x;
    public long y;

    public bi5(ix0 ix0Var, Context context, String str, pe2 pe2Var) {
        super(context);
        Context context2;
        this.b0 = ix0Var;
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
        this.a0 = new eb1(this, (byte) 1);
        this.a = str;
        this.b = pe2Var;
        setBackgroundColor(-14999773);
        setOutlineProvider(new hk((byte) 4));
        setClipToOutline(true);
        if (pe2Var != null) {
            context2 = context;
            enf enfVar = new enf(context2, false, false, false, false);
            this.c = enfVar;
            RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
            dnf dnfVar = enfVar.d;
            dnfVar.setScalingType(scalingType);
            dnfVar.setEnableHardwareScaler(true);
            enfVar.e0 = (byte) 1;
            dnfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ai5(this));
            View view = enfVar.h;
            if (view != null) {
                view.setVisibility(8);
            }
            addView(enfVar);
        } else {
            context2 = context;
            this.c = null;
        }
        cb1 cb1Var = new cb1(context2);
        this.d = cb1Var;
        addView(cb1Var);
        TextView textView = new TextView(context2);
        this.e = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(nm.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        addView(textView);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setColor(yle.v0(null, yle.Zg, false));
        setWillNotDraw(false);
        b();
    }

    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        u3c u3cVar = this.n;
        if (u3cVar != null && sharedInstance != null) {
            sharedInstance.removeExtraRemoteSink(u3cVar, this.r, this.a0);
        }
        this.n = null;
        enf enfVar = this.c;
        if (enfVar != null) {
            enfVar.d.e();
        }
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        pe2 pe2Var = this.b;
        if (pe2Var != null && this.c != null && this.n == null && sharedInstance != null && sharedInstance.addExtraRemoteSink(pe2Var.a, pe2Var.b, this.a0)) {
            pe2 pe2Var2 = this.b;
            this.n = pe2Var2.a;
            this.r = pe2Var2.b;
        }
    }

    public final void c(boolean z) {
        pe2 pe2Var;
        int i;
        int i2;
        int i3 = this.w;
        int i4 = this.x;
        if (i3 > 0 && i4 > 0) {
            this.N = i3 / i4;
            return;
        }
        enf enfVar = this.c;
        if (enfVar != null) {
            dnf dnfVar = enfVar.d;
            if (dnfVar.c.S && (i = dnfVar.e) > 0 && (i2 = dnfVar.f) > 0) {
                this.N = i / i2;
                return;
            }
        }
        if (z && this.N <= 0.0f && (pe2Var = this.b) != null) {
            float f = pe2Var.c;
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
            canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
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
        enf enfVar = this.c;
        if (enfVar != null) {
            int measuredWidth = enfVar.getMeasuredWidth();
            int measuredHeight = enfVar.getMeasuredHeight();
            int i8 = (i5 - measuredWidth) / 2;
            int i9 = (i6 - measuredHeight) / 2;
            enfVar.layout(i8, i9, i8 + measuredWidth, i9 + measuredHeight);
            float max = Math.max(i5 / measuredWidth, i6 / measuredHeight);
            enfVar.setScaleX(max);
            enfVar.setScaleY(max);
        }
        if (i5 >= nm.M(72.0f) && i6 >= nm.M(48.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            i7 = 8;
        }
        TextView textView = this.e;
        textView.setVisibility(i7);
        int M = (i6 - nm.M(6.0f)) - textView.getMeasuredHeight();
        textView.layout(nm.M(6.0f), M, textView.getMeasuredWidth() + nm.M(6.0f), textView.getMeasuredHeight() + M);
        invalidateOutline();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        this.e.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - nm.M(12.0f)), 1073741824), 0);
        enf enfVar = this.c;
        if (enfVar != null) {
            int i3 = this.V;
            if (i3 > 0) {
                size = i3;
            }
            int i4 = this.W;
            if (i4 > 0) {
                size2 = i4;
            }
            if (enfVar.getMeasuredWidth() != size || enfVar.getMeasuredHeight() != size2 || enfVar.isLayoutRequested()) {
                enfVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            }
        }
    }
}
