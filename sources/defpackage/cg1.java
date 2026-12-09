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
public abstract class cg1 extends FrameLayout implements fwb {
    public final gn E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final gn J;
    public boolean a;
    public final iwb b;
    public final qua c;
    public final ImageView d;
    public final bk2 e;
    public final io f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public cg1(Context context, iwb iwbVar) {
        super(context);
        this.a = false;
        this.E = new gn(300L, this, t63.f);
        this.J = new gn(400L, this, t63.h);
        this.b = iwbVar;
        lxb.h(nwb.d6, iwbVar, this);
        qua quaVar = new qua(getContext());
        this.c = quaVar;
        quaVar.setTextSize(16);
        lxb.W(quaVar, nwb.G6, iwbVar);
        quaVar.setEllipsizeByGradient(true);
        addView(quaVar, k1f.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        bk2 bk2Var = new bk2(bm.M(7.0f), bm.M(1.35f), nwb.w0(nwb.n6, iwbVar));
        this.e = bk2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(bk2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        bk2Var.setBounds(0, 0, bm.M(14.0f), bm.M(14.0f));
        addView(imageView, k1f.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        io ioVar = new io(getContext(), false, true, true);
        this.f = ioVar;
        ioVar.setTextColor(nwb.w0(nwb.z6, iwbVar));
        ioVar.b(0.4f, 120L, t63.g);
        ioVar.setTextSize(bm.M(13.0f));
        addView(ioVar, k1f.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232215).mutate(), context.getDrawable(2131232216).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        gg1.I.setColor(nwb.w0(nwb.Di, iwbVar));
        gg1.J.setColor(nwb.w0(nwb.V8, iwbVar));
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
        io ioVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743234;
            } else if (this.H) {
                i2 = 2131743235;
            } else {
                i2 = 2131743233;
            }
            ioVar.c(kh6.M0(i2, null), z2, !this.H);
        } else {
            if (z6) {
                i = 2131743238;
            } else if (this.H) {
                i = 2131743239;
            } else {
                i = 2131743237;
            }
            ioVar.c(kh6.M0(i, null), z2, !this.H);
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
            ofFloat.addUpdateListener(new bg1(this, (byte) 1));
            this.G.setDuration(120L);
            this.G.setInterpolator(t63.g);
            this.G.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.F = f;
        int i3 = nwb.z6;
        iwb iwbVar = this.b;
        int f3 = vo2.f(this.F, nwb.w0(i3, iwbVar), nwb.w0(nwb.n6, iwbVar));
        this.e.b(f3);
        ioVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Di));
        hashSet.add(Integer.valueOf(nwb.V8));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        qua quaVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(kh6.M0(2131743236, null));
            spannableString.setSpan(new rr4(nwb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            quaVar.l(spannableStringBuilder, false);
            return;
        }
        quaVar.l("@" + str, false);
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
            canvas.drawCircle(bm.M(35.0f), bm.M(29.0f), bm.M(16.0f), gg1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(nq1.A(2, bm.M(35.0f), drawableArr[1]), nq1.z(2, bm.M(29.0f), drawableArr[1]), nq1.x(2, bm.M(35.0f), drawableArr[1]), nq1.k(2, bm.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (e > f3) {
            Paint paint = gg1.I;
            int i2 = (int) (e * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(bm.M(35.0f), bm.M(29.0f), bm.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(nq1.A(2, bm.M(35.0f), drawableArr[0]), nq1.z(2, bm.M(29.0f), drawableArr[0]), nq1.x(2, bm.M(35.0f), drawableArr[0]), nq1.k(2, bm.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float e2 = this.E.e(false, f4);
        if (e2 > f3) {
            int alpha = nwb.j0.getAlpha();
            nwb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(bm.M(70.0f), getHeight() - 1, getWidth(), getHeight(), nwb.j0);
            nwb.j0.setAlpha(alpha);
        }
        Paint paint2 = gg1.K;
        paint2.setColor(nwb.x0(null, nwb.Ji, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = bm.P;
        rectF.set(getWidth() - bm.M(37.0f), bm.M(25.0f), getWidth() - bm.M(21.0f), bm.M(27.0f));
        canvas.drawRoundRect(rectF, bm.M(0.3f), bm.M(0.3f), paint2);
        rectF.set(getWidth() - bm.M(37.0f), bm.M(31.0f), getWidth() - bm.M(21.0f), bm.M(33.0f));
        canvas.drawRoundRect(rectF, bm.M(0.3f), bm.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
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
            ofFloat.addUpdateListener(new bg1(this, (byte) 0));
            this.s.addListener(new a8((byte) 12, this, z));
            this.s.setInterpolator(t63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        bk2 bk2Var;
        io ioVar;
        iwb iwbVar = this.b;
        try {
            gg1.I.setColor(nwb.w0(nwb.Di, iwbVar));
            gg1.J.setColor(nwb.w0(nwb.V8, iwbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (bk2Var = this.e) != null && (ioVar = this.f) != null) {
                int f = vo2.f(this.F, nwb.w0(nwb.z6, iwbVar), nwb.w0(nwb.n6, iwbVar));
                bk2Var.b(f);
                ioVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
