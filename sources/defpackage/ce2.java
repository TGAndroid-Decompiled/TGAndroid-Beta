package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public class ce2 extends LinearLayout implements w6c {
    public static final int M = 0;
    public boolean H;
    public boolean I;
    public AnimatorSet J;
    public boolean K;
    public boolean L;
    public TLRPC.Document a;
    public final TextView b;
    public final TextView c;
    public be2 d;
    public final int e;
    public final FrameLayout f;
    public yg0 h;
    public yg0 n;
    public final z6c r;
    public boolean s;
    public yi9 w;
    public TextView x;
    public zd2 y;

    public ce2(Context context, int i, TLRPC.Document document, z6c z6cVar) {
        super(context);
        setOrientation(1);
        this.e = i;
        this.r = z6cVar;
        setPadding(0, cn.M(8.0f), 0, 0);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setTextAlignment(4);
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextAlignment(4);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        yg0 yg0Var = new yg0(context);
        this.h = yg0Var;
        yg0Var.getImageReceiver().V0 = true;
        frameLayout.addView(this.h, eff.c(112.0f, 112));
        slf.a(this.h);
        yg0 yg0Var2 = new yg0(context);
        this.n = yg0Var2;
        yg0Var2.getImageReceiver().V0 = true;
        frameLayout.addView(this.n, eff.c(112.0f, 112));
        this.n.setVisibility(8);
        this.n.setAlpha(0.0f);
        slf.a(this.n);
        e();
        updateColors();
        String M0 = uo6.M0(2131747762, null);
        String M02 = uo6.M0(2131747760, null);
        textView.setText(M0);
        textView2.setText(M02);
        textView2.setMaxWidth(ss5.a(textView2.getText(), textView2.getPaint()));
        this.h.setContentDescription(textView2.getText());
        this.a = document;
        if (document == null) {
            i57 e0 = i57.e0(i);
            TLRPC.Document document2 = e0.C0;
            e0.q1();
            this.a = document2;
        }
    }

    public static String a(TLRPC.Document document) {
        float min;
        float f;
        int i;
        if (cn.S1()) {
            min = cn.S0();
            f = 0.4f;
        } else {
            Point point = cn.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        float f2 = min * f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 < document.attributes.size()) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                    i2 = documentAttribute.w;
                    i = documentAttribute.h;
                    break;
                }
                i3++;
            } else {
                i = 0;
                break;
            }
        }
        if (qh7.U2(document, true) && i2 == 0 && i == 0) {
            i2 = 512;
            i = 512;
        }
        if (i2 == 0) {
            i = (int) f2;
            i2 = cn.M(100.0f) + i;
        }
        int i4 = (int) ((f2 / i2) * i);
        int i5 = (int) f2;
        float f3 = i4;
        if (f3 > f2) {
            i5 = (int) ((f2 / f3) * i5);
            i4 = i5;
        }
        float f4 = i5;
        float f5 = cn.p;
        Locale locale = Locale.US;
        return pl4.o((int) (f4 / f5), (int) (i4 / f5), "_");
    }

    public final void b(boolean z, boolean z2, SpannableStringBuilder spannableStringBuilder, String str, View.OnClickListener onClickListener) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.I = z2;
        if (z) {
            if (this.w == null) {
                ?? imageView = new ImageView(getContext());
                this.w = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.w.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                this.w.setBackground(d7c.I(cn.M(78.0f), 469762048));
                yi9 yi9Var = this.w;
                if (z2) {
                    yi9Var.setImageResource(2131231103);
                } else {
                    yi9Var.f(2131624096, 80, 80, null);
                    this.w.setOnClickListener(new x91(this, (byte) 15));
                }
            }
            this.w.d();
            if (this.x == null) {
                TextView textView = new TextView(getContext());
                this.x = textView;
                textView.setTextAlignment(4);
                this.x.setGravity(17);
                this.x.setTextSize(1, 13.0f);
            }
            this.x.setText(spannableStringBuilder);
            TextView textView2 = this.x;
            textView2.setMaxWidth(ss5.a(textView2.getText(), this.x.getPaint()));
            TextView textView3 = this.x;
            int i = d7c.Tc;
            z6c z6cVar = this.r;
            f8c.X(textView3, i, z6cVar);
            this.x.setLineSpacing(cn.M(2.0f), 1.0f);
            if (this.y == null) {
                zd2 zd2Var = new zd2(getContext());
                this.y = zd2Var;
                zd2Var.setTextAlignment(4);
                this.y.setGravity(17);
                this.y.setTypeface(cn.o());
                this.y.setTextSize(1, 14.0f);
                this.y.setPadding(cn.M(13.0f), cn.M(5.0f), cn.M(13.0f), cn.M(8.0f));
                zd2 zd2Var2 = this.y;
                int M2 = cn.M(15.0f);
                zd2Var2.setBackground(d7c.h0(M2, M2, M2, M2, 503316480, 855638016, 855638016));
                slf.a(this.y);
            }
            this.y.setText(str);
            f8c.X(this.y, i, z6cVar);
            this.y.setOnClickListener(onClickListener);
        }
        e();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2) {
        String trim;
        String trim2;
        int i;
        this.L = true;
        if (charSequence == null) {
            trim = null;
        } else {
            trim = charSequence.toString().trim();
        }
        if (TextUtils.isEmpty(trim)) {
            charSequence = uo6.M0(2131747762, null);
        }
        this.b.setText(charSequence);
        if (charSequence2 == null) {
            trim2 = null;
        } else {
            trim2 = charSequence2.toString().trim();
        }
        if (TextUtils.isEmpty(trim2)) {
            charSequence2 = uo6.M0(2131747760, null);
        }
        TextView textView = this.c;
        textView.setText(charSequence2);
        if (textView.getText().length() > 60) {
            i = Math.min((int) (cn.q.x * 0.5f), ss5.a(textView.getText(), textView.getPaint()));
        } else {
            i = (int) (cn.q.x * 0.5f);
        }
        textView.setMaxWidth(i);
    }

    public final void d() {
        AnimatorSet animatorSet = this.J;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.n.setVisibility(0);
        this.h.setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.J = animatorSet2;
        animatorSet2.setDuration(420L);
        this.J.setInterpolator(k93.h);
        this.J.addListener(new a8(this));
        AnimatorSet animatorSet3 = this.J;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.n, property, 0.0f, 1.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.n, property2, 0.7f, 1.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.n, property3, 0.7f, 1.0f);
        yg0 yg0Var = this.n;
        float[] fArr = {-cn.M(24.0f), 0.0f};
        Property property4 = View.TRANSLATION_Y;
        animatorSet3.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(yg0Var, property4, fArr), ObjectAnimator.ofFloat(this.h, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.h, property2, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, property3, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, property4, 0.0f, cn.M(24.0f)));
        this.J.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.s) {
            this.s = true;
            setSticker(this.a);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        int i;
        removeAllViews();
        if (this.H) {
            addView(this.w, eff.t(78, 78, 49, 20, 9, 20, 9));
            boolean S3 = cq7.w1(this.e).S3();
            TextView textView = this.x;
            if (S3) {
                i = 13;
            } else {
                i = 9;
            }
            addView(textView, eff.t(-2, -2, 49, 20, 0, 20, i));
            if (!S3) {
                zd2 zd2Var = this.y;
                if ((zd2Var != null && !TextUtils.isEmpty(zd2Var.getText())) || !this.I) {
                    addView(this.y, eff.t(-2, 30, 49, 20, 2, 20, 13));
                    return;
                }
                return;
            }
            return;
        }
        addView(this.b, eff.t(-2, -2, 1, 20, 6, 20, 6));
        addView(this.c, eff.t(-2, -2, 1, 20, 6, 20, 6));
        addView(this.f, eff.t(112, 112, 1, 16, 10, 16, 16));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == null) {
            i57 e0 = i57.e0(this.e);
            TLRPC.Document document = e0.C0;
            e0.q1();
            this.a = document;
            if (this.s) {
                setSticker(document);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override
    public void onMeasure(int i, int i2) {
        this.K = true;
        boolean z = this.L;
        TextView textView = this.c;
        if (!z) {
            textView.setVisibility(0);
        }
        this.h.setVisibility(0);
        super.onMeasure(i, i2);
        if (getMeasuredHeight() > View.MeasureSpec.getSize(i2) && !this.L) {
            textView.setVisibility(8);
            this.h.setVisibility(8);
        } else {
            if (!this.L) {
                textView.setVisibility(0);
            }
            this.h.setVisibility(0);
        }
        this.K = false;
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    public void setListener(be2 be2Var) {
        this.d = be2Var;
    }

    public void setSticker(TLRPC.Document document) {
        TLRPC.Document document2;
        if (document == null) {
            return;
        }
        this.s = true;
        this.n.c();
        jzb f = fw3.f(document, d7c.Wc, 1.0f, null);
        if (f != null) {
            this.h.q(tz5.b(document), a(document), f, document);
            document2 = document;
        } else {
            document2 = document;
            this.h.j(tz5.b(document), a(document), tz5.c(mk4.y(document.thumbs, 90, false, null, false), document), null, 0, document2);
        }
        this.h.setOnClickListener(new te1(this, document2, (byte) 17));
    }

    @Override
    public final void updateColors() {
        z6c z6cVar = this.r;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(d7c.u0(d7c.Tc, z6cVar));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(d7c.u0(d7c.Tc, z6cVar));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setSticker(String str) {
        if (str == null) {
            return;
        }
        this.s = true;
        this.n.c();
        this.h.j(tz5.g(str), "256_256", null, null, 0, null);
    }
}
