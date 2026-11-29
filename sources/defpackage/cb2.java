package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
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
public abstract class cb2 extends LinearLayout implements tqb {
    public static final int M = 0;
    public boolean E;
    public boolean F;
    public AnimatorSet G;
    public boolean H;
    public boolean I;
    public float J;
    public int K;
    public boolean L;
    public TLRPC.Document a;
    public final TextView b;
    public final TextView c;
    public bb2 d;
    public final int e;
    public final FrameLayout f;
    public df0 h;
    public df0 n;
    public final wqb r;
    public boolean s;
    public t49 w;
    public TextView x;
    public za2 y;

    public cb2(Context context, int i, TLRPC.Document document, wqb wqbVar) {
        super(context);
        setOrientation(1);
        this.e = i;
        this.r = wqbVar;
        setPadding(0, hm.L(8.0f), 0, 0);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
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
        df0 df0Var = new df0(context);
        this.h = df0Var;
        df0Var.getImageReceiver().S0 = true;
        frameLayout.addView(this.h, dve.c(112.0f, 112));
        s1f.a(this.h);
        df0 df0Var2 = new df0(context);
        this.n = df0Var2;
        df0Var2.getImageReceiver().S0 = true;
        frameLayout.addView(this.n, dve.c(112.0f, 112));
        this.n.setVisibility(8);
        this.n.setAlpha(0.0f);
        s1f.a(this.n);
        e();
        updateColors();
        String M0 = nd6.M0(2131747892, null);
        String M02 = nd6.M0(2131747890, null);
        textView.setText(M0);
        textView2.setText(M02);
        textView2.setMaxWidth(ei5.a(textView2.getText(), textView2.getPaint()));
        this.h.setContentDescription(textView2.getText());
        this.a = document;
        if (document == null) {
            iu6 d0 = iu6.d0(i);
            TLRPC.Document document2 = d0.z0;
            d0.p1();
            this.a = document2;
        }
    }

    public static String a(TLRPC.Document document) {
        float min;
        float f;
        int i;
        if (hm.O1()) {
            min = hm.P0();
            f = 0.4f;
        } else {
            Point point = hm.q;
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
        if (s67.K2(document, true) && i2 == 0 && i == 0) {
            i2 = 512;
            i = 512;
        }
        if (i2 == 0) {
            i = (int) f2;
            i2 = hm.L(100.0f) + i;
        }
        int i4 = (int) ((f2 / i2) * i);
        int i5 = (int) f2;
        float f3 = i4;
        if (f3 > f2) {
            i5 = (int) ((f2 / f3) * i5);
            i4 = i5;
        }
        float f4 = i5;
        float f5 = hm.p;
        Locale locale = Locale.US;
        return te4.m((int) (f4 / f5), (int) (i4 / f5), "_");
    }

    public final void b(boolean z, boolean z2, SpannableStringBuilder spannableStringBuilder, String str, View.OnClickListener onClickListener) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        this.F = z2;
        if (z) {
            if (this.w == null) {
                ?? imageView = new ImageView(getContext());
                this.w = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.w.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                this.w.setBackground(brb.K(hm.L(78.0f), 469762048));
                t49 t49Var = this.w;
                if (z2) {
                    t49Var.setImageResource(2131231100);
                } else {
                    t49Var.f(2131624078, 80, 80, null);
                    this.w.setOnClickListener(new l81(this, (byte) 14));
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
            textView2.setMaxWidth(ei5.a(textView2.getText(), this.x.getPaint()));
            TextView textView3 = this.x;
            int i = brb.Zc;
            wqb wqbVar = this.r;
            asb.X(textView3, i, wqbVar);
            this.x.setLineSpacing(hm.L(2.0f), 1.0f);
            if (this.y == null) {
                za2 za2Var = new za2(getContext());
                this.y = za2Var;
                za2Var.setTextAlignment(4);
                this.y.setGravity(17);
                this.y.setTypeface(hm.o());
                this.y.setTextSize(1, 14.0f);
                this.y.setPadding(hm.L(13.0f), hm.L(5.0f), hm.L(13.0f), hm.L(8.0f));
                za2 za2Var2 = this.y;
                int L = hm.L(15.0f);
                za2Var2.setBackground(brb.i0(L, L, L, L, 503316480, 855638016, 855638016));
                s1f.a(this.y);
            }
            this.y.setText(str);
            asb.X(this.y, i, wqbVar);
            this.y.setOnClickListener(onClickListener);
        }
        e();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2) {
        String trim;
        String trim2;
        int i;
        this.I = true;
        if (charSequence == null) {
            trim = null;
        } else {
            trim = charSequence.toString().trim();
        }
        if (TextUtils.isEmpty(trim)) {
            charSequence = nd6.M0(2131747892, null);
        }
        this.b.setText(charSequence);
        if (charSequence2 == null) {
            trim2 = null;
        } else {
            trim2 = charSequence2.toString().trim();
        }
        if (TextUtils.isEmpty(trim2)) {
            charSequence2 = nd6.M0(2131747890, null);
        }
        TextView textView = this.c;
        textView.setText(charSequence2);
        if (textView.getText().length() > 60) {
            i = Math.min((int) (hm.q.x * 0.5f), ei5.a(textView.getText(), textView.getPaint()));
        } else {
            i = (int) (hm.q.x * 0.5f);
        }
        textView.setMaxWidth(i);
    }

    public final void d() {
        AnimatorSet animatorSet = this.G;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.n.setVisibility(0);
        this.h.setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G = animatorSet2;
        animatorSet2.setDuration(420L);
        this.G.setInterpolator(r53.h);
        this.G.addListener(new y7(this));
        AnimatorSet animatorSet3 = this.G;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.n, property, 0.0f, 1.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.n, property2, 0.7f, 1.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.n, property3, 0.7f, 1.0f);
        df0 df0Var = this.n;
        float[] fArr = {-hm.L(24.0f), 0.0f};
        Property property4 = View.TRANSLATION_Y;
        animatorSet3.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(df0Var, property4, fArr), ObjectAnimator.ofFloat(this.h, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.h, property2, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, property3, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, property4, 0.0f, hm.L(24.0f)));
        this.G.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (!this.L) {
            wqb wqbVar = this.r;
            if (wqbVar != null) {
                wqbVar.b(0.0f, this.J + hm.L(4.0f), getMeasuredWidth(), this.K);
            } else {
                brb.q(0.0f, this.J + hm.L(4.0f), getMeasuredWidth(), this.K);
            }
            canvas2 = canvas;
            canvas2.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), hm.L(16.0f), hm.L(16.0f), brb.U0("paintChatActionBackground", wqbVar));
        } else {
            canvas2 = canvas;
        }
        if (!this.s) {
            this.s = true;
            setSticker(this.a);
        }
        super.dispatchDraw(canvas2);
    }

    public final void e() {
        int i;
        removeAllViews();
        if (this.E) {
            addView(this.w, dve.t(78, 78, 49, 20, 9, 20, 9));
            boolean N3 = ye7.t1(this.e).N3();
            TextView textView = this.x;
            if (N3) {
                i = 13;
            } else {
                i = 9;
            }
            addView(textView, dve.t(-2, -2, 49, 20, 0, 20, i));
            if (!N3) {
                za2 za2Var = this.y;
                if ((za2Var != null && !TextUtils.isEmpty(za2Var.getText())) || !this.F) {
                    addView(this.y, dve.t(-2, 30, 49, 20, 2, 20, 13));
                    return;
                }
                return;
            }
            return;
        }
        addView(this.b, dve.t(-2, -2, 1, 20, 6, 20, 6));
        addView(this.c, dve.t(-2, -2, 1, 20, 6, 20, 6));
        addView(this.f, dve.t(112, 112, 1, 16, 10, 16, 16));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == null) {
            iu6 d0 = iu6.d0(this.e);
            TLRPC.Document document = d0.z0;
            d0.p1();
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
        this.H = true;
        boolean z = this.I;
        TextView textView = this.c;
        if (!z) {
            textView.setVisibility(0);
        }
        this.h.setVisibility(0);
        super.onMeasure(i, i2);
        if (getMeasuredHeight() > View.MeasureSpec.getSize(i2) && !this.I) {
            textView.setVisibility(8);
            this.h.setVisibility(8);
        } else {
            if (!this.I) {
                textView.setVisibility(0);
            }
            this.h.setVisibility(0);
        }
        this.H = false;
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.H) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
        this.L = true;
    }

    public void setListener(bb2 bb2Var) {
        this.d = bb2Var;
    }

    public void setSticker(TLRPC.Document document) {
        TLRPC.Document document2;
        if (document == null) {
            return;
        }
        this.s = true;
        this.n.b();
        gjb f = sq3.f(document, brb.cd, 1.0f, null);
        if (f != null) {
            this.h.q(ep5.b(document), a(document), f, document);
            document2 = document;
        } else {
            document2 = document;
            this.h.j(ep5.b(document), a(document), ep5.c(ad4.w(document.thumbs, 90, false, null, false), document), null, 0, document2);
        }
        this.h.setOnClickListener(new tc1(this, document2, (byte) 17));
    }

    @Override
    public final void updateColors() {
        wqb wqbVar = this.r;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(brb.v0(brb.Zc, wqbVar));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(brb.v0(brb.Zc, wqbVar));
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
        this.n.b();
        this.h.j(ep5.g(str), "256_256", null, null, 0, null);
    }
}
