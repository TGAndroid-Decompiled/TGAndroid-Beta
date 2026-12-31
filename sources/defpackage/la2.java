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
public class la2 extends LinearLayout implements tue {
    public static final int M = 0;
    public boolean H;
    public boolean I;
    public AnimatorSet J;
    public boolean K;
    public boolean L;
    public TLRPC.Document a;
    public final TextView b;
    public final TextView c;
    public ka2 d;
    public final int e;
    public final FrameLayout f;
    public wf0 h;
    public wf0 n;
    public final wue r;
    public boolean s;
    public d79 w;
    public TextView x;
    public ia2 y;

    public la2(Context context, int i, TLRPC.Document document, wue wueVar) {
        super(context);
        setOrientation(1);
        this.e = i;
        this.r = wueVar;
        setPadding(0, pm.M(8.0f), 0, 0);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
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
        wf0 wf0Var = new wf0(context);
        this.h = wf0Var;
        wf0Var.getImageReceiver().V0 = true;
        frameLayout.addView(this.h, g2i.c(112.0f, 112));
        u8i.a(this.h);
        wf0 wf0Var2 = new wf0(context);
        this.n = wf0Var2;
        wf0Var2.getImageReceiver().V0 = true;
        frameLayout.addView(this.n, g2i.c(112.0f, 112));
        this.n.setVisibility(8);
        this.n.setAlpha(0.0f);
        u8i.a(this.n);
        e();
        updateColors();
        String M0 = rf6.M0(2131747729, null);
        String M02 = rf6.M0(2131747727, null);
        textView.setText(M0);
        textView2.setText(M02);
        textView2.setMaxWidth(wj5.a(textView2.getText(), textView2.getPaint()));
        this.h.setContentDescription(textView2.getText());
        this.a = document;
        if (document == null) {
            cw6 e0 = cw6.e0(i);
            TLRPC.Document document2 = e0.C0;
            e0.q1();
            this.a = document2;
        }
    }

    public static String a(TLRPC.Document document) {
        float min;
        float f;
        int i;
        if (pm.S1()) {
            min = pm.S0();
            f = 0.4f;
        } else {
            Point point = pm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        float f2 = min * f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 < document.attributes.size()) {
                jvb jvbVar = document.attributes.get(i3);
                if (jvbVar instanceof ovb) {
                    i2 = jvbVar.w;
                    i = jvbVar.h;
                    break;
                }
                i3++;
            } else {
                i = 0;
                break;
            }
        }
        if (z77.W2(document, true) && i2 == 0 && i == 0) {
            i2 = 512;
            i = 512;
        }
        if (i2 == 0) {
            i = (int) f2;
            i2 = pm.M(100.0f) + i;
        }
        int i4 = (int) ((f2 / i2) * i);
        int i5 = (int) f2;
        float f3 = i4;
        if (f3 > f2) {
            i5 = (int) ((f2 / f3) * i5);
            i4 = i5;
        }
        float f4 = i5;
        float f5 = pm.p;
        Locale locale = Locale.US;
        return of4.p((int) (f4 / f5), (int) (i4 / f5), "_");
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
                this.w.setBackground(ave.I(pm.M(78.0f), 469762048));
                d79 d79Var = this.w;
                if (z2) {
                    d79Var.setImageResource(2131231103);
                } else {
                    d79Var.f(2131624096, 80, 80, null);
                    this.w.setOnClickListener(new d81(this, (byte) 15));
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
            textView2.setMaxWidth(wj5.a(textView2.getText(), this.x.getPaint()));
            TextView textView3 = this.x;
            int i = ave.Tc;
            wue wueVar = this.r;
            bwe.X(textView3, i, wueVar);
            this.x.setLineSpacing(pm.M(2.0f), 1.0f);
            if (this.y == null) {
                ia2 ia2Var = new ia2(getContext());
                this.y = ia2Var;
                ia2Var.setTextAlignment(4);
                this.y.setGravity(17);
                this.y.setTypeface(pm.o());
                this.y.setTextSize(1, 14.0f);
                this.y.setPadding(pm.M(13.0f), pm.M(5.0f), pm.M(13.0f), pm.M(8.0f));
                ia2 ia2Var2 = this.y;
                int M2 = pm.M(15.0f);
                ia2Var2.setBackground(ave.h0(M2, M2, M2, M2, 503316480, 855638016, 855638016));
                u8i.a(this.y);
            }
            this.y.setText(str);
            bwe.X(this.y, i, wueVar);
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
            charSequence = rf6.M0(2131747729, null);
        }
        this.b.setText(charSequence);
        if (charSequence2 == null) {
            trim2 = null;
        } else {
            trim2 = charSequence2.toString().trim();
        }
        if (TextUtils.isEmpty(trim2)) {
            charSequence2 = rf6.M0(2131747727, null);
        }
        TextView textView = this.c;
        textView.setText(charSequence2);
        if (textView.getText().length() > 60) {
            i = Math.min((int) (pm.q.x * 0.5f), wj5.a(textView.getText(), textView.getPaint()));
        } else {
            i = (int) (pm.q.x * 0.5f);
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
        this.J.setInterpolator(t43.h);
        this.J.addListener(new a8(this));
        AnimatorSet animatorSet3 = this.J;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.n, property, 0.0f, 1.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.n, property2, 0.7f, 1.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.n, property3, 0.7f, 1.0f);
        wf0 wf0Var = this.n;
        float[] fArr = {-pm.M(24.0f), 0.0f};
        Property property4 = View.TRANSLATION_Y;
        animatorSet3.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(wf0Var, property4, fArr), ObjectAnimator.ofFloat(this.h, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.h, property2, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, property3, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, property4, 0.0f, pm.M(24.0f)));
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
            addView(this.w, g2i.t(78, 78, 49, 20, 9, 20, 9));
            boolean R3 = gg7.w1(this.e).R3();
            TextView textView = this.x;
            if (R3) {
                i = 13;
            } else {
                i = 9;
            }
            addView(textView, g2i.t(-2, -2, 49, 20, 0, 20, i));
            if (!R3) {
                ia2 ia2Var = this.y;
                if ((ia2Var != null && !TextUtils.isEmpty(ia2Var.getText())) || !this.I) {
                    addView(this.y, g2i.t(-2, 30, 49, 20, 2, 20, 13));
                    return;
                }
                return;
            }
            return;
        }
        addView(this.b, g2i.t(-2, -2, 1, 20, 6, 20, 6));
        addView(this.c, g2i.t(-2, -2, 1, 20, 6, 20, 6));
        addView(this.f, g2i.t(112, 112, 1, 16, 10, 16, 16));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == null) {
            cw6 e0 = cw6.e0(this.e);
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

    public void setListener(ka2 ka2Var) {
        this.d = ka2Var;
    }

    public void setSticker(TLRPC.Document document) {
        TLRPC.Document document2;
        if (document == null) {
            return;
        }
        this.s = true;
        this.n.c();
        ijb f = lr3.f(document, ave.Wc, 1.0f, null);
        if (f != null) {
            this.h.q(tq5.c(document), a(document), f, document);
            document2 = document;
        } else {
            document2 = document;
            this.h.j(tq5.c(document), a(document), tq5.d(le4.y(document.thumbs, 90, false, null, false), document), null, 0, document2);
        }
        this.h.setOnClickListener(new sc1(this, document2, (byte) 16));
    }

    @Override
    public final void updateColors() {
        wue wueVar = this.r;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(ave.u0(ave.Tc, wueVar));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(ave.u0(ave.Tc, wueVar));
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
        this.h.j(tq5.g(str), "256_256", null, null, 0, null);
    }
}
