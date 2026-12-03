package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class sf1 extends FrameLayout implements otb {
    public final tm E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final tm J;
    public boolean a;
    public final rtb b;
    public final tra c;
    public final ImageView d;
    public final sj2 e;
    public final un f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public sf1(Context context, rtb rtbVar) {
        super(context);
        this.a = false;
        this.E = new tm(300L, this, j63.f);
        this.J = new tm(400L, this, j63.h);
        this.b = rtbVar;
        uub.h(wtb.d6, rtbVar, this);
        tra traVar = new tra(getContext());
        this.c = traVar;
        traVar.setTextSize(16);
        uub.W(traVar, wtb.G6, rtbVar);
        traVar.setEllipsizeByGradient(true);
        addView(traVar, sye.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        sj2 sj2Var = new sj2(ol.M(7.0f), ol.M(1.35f), wtb.v0(wtb.n6, rtbVar));
        this.e = sj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(sj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        sj2Var.setBounds(0, 0, ol.M(14.0f), ol.M(14.0f));
        addView(imageView, sye.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        un unVar = new un(getContext(), false, true, true);
        this.f = unVar;
        unVar.setTextColor(wtb.v0(wtb.z6, rtbVar));
        unVar.b(0.4f, 120L, j63.g);
        unVar.setTextSize(ol.M(13.0f));
        addView(unVar, sye.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232213).mutate(), context.getDrawable(2131232214).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        wf1.I.setColor(wtb.v0(wtb.Fi, rtbVar));
        wf1.J.setColor(wtb.v0(wtb.V8, rtbVar));
    }

    public final void a(TLRPC.TL_username tL_username, boolean z, boolean z2, long j) {
        boolean z3;
        int i;
        boolean z4;
        int i2;
        this.w = tL_username;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.H = false;
            this.I = false;
            return;
        }
        this.H = tL_username.active;
        if (j == 0 && tL_username.editable) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.I = z3;
        b(tL_username.username);
        boolean z5 = this.a;
        boolean z6 = this.I;
        un unVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743287;
            } else if (this.H) {
                i2 = 2131743288;
            } else {
                i2 = 2131743286;
            }
            unVar.c(of6.M0(i2, null), z2, !this.H);
        } else {
            if (z6) {
                i = 2131743291;
            } else if (this.H) {
                i = 2131743292;
            } else {
                i = 2131743290;
            }
            unVar.c(of6.M0(i, null), z2, !this.H);
        }
        if (!this.H && !this.I) {
            z4 = false;
        } else {
            z4 = true;
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.F;
            if (z4) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new rf1(this, (byte) 1));
            this.G.setDuration(120L);
            this.G.setInterpolator(j63.g);
            this.G.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.F = f;
        int i3 = wtb.z6;
        rtb rtbVar = this.b;
        int f3 = lo2.f(this.F, wtb.v0(i3, rtbVar), wtb.v0(wtb.n6, rtbVar));
        this.e.b(f3);
        unVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.V8));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        tra traVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(of6.M0(2131743289, null));
            spannableString.setSpan(new zq4(wtb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            traVar.l(spannableStringBuilder, false);
            return;
        }
        traVar.l("@" + str, false);
    }

    public String getUsernameEditable() {
        return null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        super.onDraw(canvas);
        if (this.H) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.J.e(false, f);
        int i = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        Drawable[] drawableArr = this.h;
        if (i < 0) {
            f3 = 0.0f;
            canvas.drawCircle(ol.M(35.0f), ol.M(29.0f), ol.M(16.0f), wf1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(cq1.A(2, ol.M(35.0f), drawableArr[1]), cq1.y(2, ol.M(29.0f), drawableArr[1]), cq1.w(2, ol.M(35.0f), drawableArr[1]), cq1.i(2, ol.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (e > f3) {
            Paint paint = wf1.I;
            int i2 = (int) (e * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(ol.M(35.0f), ol.M(29.0f), ol.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(cq1.A(2, ol.M(35.0f), drawableArr[0]), cq1.y(2, ol.M(29.0f), drawableArr[0]), cq1.w(2, ol.M(35.0f), drawableArr[0]), cq1.i(2, ol.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float e2 = this.E.e(false, f4);
        if (e2 > f3) {
            int alpha = wtb.j0.getAlpha();
            wtb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(ol.M(70.0f), getHeight() - 1, getWidth(), getHeight(), wtb.j0);
            wtb.j0.setAlpha(alpha);
        }
        Paint paint2 = wf1.K;
        paint2.setColor(wtb.w0(null, wtb.Li, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = ol.P;
        rectF.set(getWidth() - ol.M(37.0f), ol.M(25.0f), getWidth() - ol.M(21.0f), ol.M(27.0f));
        canvas.drawRoundRect(rectF, ol.M(0.3f), ol.M(0.3f), paint2);
        rectF.set(getWidth() - ol.M(37.0f), ol.M(31.0f), getWidth() - ol.M(21.0f), ol.M(33.0f));
        canvas.drawRoundRect(rectF, ol.M(0.3f), ol.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(58.0f), 1073741824));
    }

    public void setLoading(boolean z) {
        float f;
        if (this.r != z) {
            this.r = z;
            ValueAnimator valueAnimator = this.s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d.setVisibility(0);
            float f2 = this.n;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new rf1(this, (byte) 0));
            this.s.addListener(new y7((byte) 12, this, z));
            this.s.setInterpolator(j63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        sj2 sj2Var;
        un unVar;
        rtb rtbVar = this.b;
        try {
            wf1.I.setColor(wtb.v0(wtb.Fi, rtbVar));
            wf1.J.setColor(wtb.v0(wtb.V8, rtbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (sj2Var = this.e) != null && (unVar = this.f) != null) {
                int f = lo2.f(this.F, wtb.v0(wtb.z6, rtbVar), wtb.v0(wtb.n6, rtbVar));
                sj2Var.b(f);
                unVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
