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
public abstract class nb2 extends LinearLayout implements evb {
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
    public mb2 d;
    public final int e;
    public final FrameLayout f;
    public bf0 h;
    public bf0 n;
    public final hvb r;
    public boolean s;
    public x89 w;
    public TextView x;
    public kb2 y;

    public nb2(Context context, int i, TLRPC.Document document, hvb hvbVar) {
        super(context);
        setOrientation(1);
        this.e = i;
        this.r = hvbVar;
        setPadding(0, pl.M(8.0f), 0, 0);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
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
        bf0 bf0Var = new bf0(context);
        this.h = bf0Var;
        bf0Var.getImageReceiver().S0 = true;
        frameLayout.addView(this.h, j0f.c(112.0f, 112));
        x6f.a(this.h);
        bf0 bf0Var2 = new bf0(context);
        this.n = bf0Var2;
        bf0Var2.getImageReceiver().S0 = true;
        frameLayout.addView(this.n, j0f.c(112.0f, 112));
        this.n.setVisibility(8);
        this.n.setAlpha(0.0f);
        x6f.a(this.n);
        e();
        updateColors();
        String M0 = ag6.M0(2131747871, null);
        String M02 = ag6.M0(2131747869, null);
        textView.setText(M0);
        textView2.setText(M02);
        textView2.setMaxWidth(ok5.a(textView2.getText(), textView2.getPaint()));
        this.h.setContentDescription(textView2.getText());
        this.a = document;
        if (document == null) {
            sw6 d0 = sw6.d0(i);
            TLRPC.Document document2 = d0.z0;
            d0.p1();
            this.a = document2;
        }
    }

    public static String a(TLRPC.Document document) {
        float min;
        float f;
        int i;
        if (pl.Q1()) {
            min = pl.Q0();
            f = 0.4f;
        } else {
            Point point = pl.q;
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
        if (e97.L2(document, true) && i2 == 0 && i == 0) {
            i2 = 512;
            i = 512;
        }
        if (i2 == 0) {
            i = (int) f2;
            i2 = pl.M(100.0f) + i;
        }
        int i4 = (int) ((f2 / i2) * i);
        int i5 = (int) f2;
        float f3 = i4;
        if (f3 > f2) {
            i5 = (int) ((f2 / f3) * i5);
            i4 = i5;
        }
        float f4 = i5;
        float f5 = pl.p;
        Locale locale = Locale.US;
        return tg4.n((int) (f4 / f5), (int) (i4 / f5), "_");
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
                this.w.setBackground(lvb.K(pl.M(78.0f), 469762048));
                x89 x89Var = this.w;
                if (z2) {
                    x89Var.setImageResource(2131231102);
                } else {
                    x89Var.f(2131624078, 80, 80, null);
                    this.w.setOnClickListener(new s91(this, (byte) 13));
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
            textView2.setMaxWidth(ok5.a(textView2.getText(), this.x.getPaint()));
            TextView textView3 = this.x;
            int i = lvb.Zc;
            hvb hvbVar = this.r;
            jwb.X(textView3, i, hvbVar);
            this.x.setLineSpacing(pl.M(2.0f), 1.0f);
            if (this.y == null) {
                kb2 kb2Var = new kb2(getContext());
                this.y = kb2Var;
                kb2Var.setTextAlignment(4);
                this.y.setGravity(17);
                this.y.setTypeface(pl.o());
                this.y.setTextSize(1, 14.0f);
                this.y.setPadding(pl.M(13.0f), pl.M(5.0f), pl.M(13.0f), pl.M(8.0f));
                kb2 kb2Var2 = this.y;
                int M2 = pl.M(15.0f);
                kb2Var2.setBackground(lvb.i0(M2, M2, M2, M2, 503316480, 855638016, 855638016));
                x6f.a(this.y);
            }
            this.y.setText(str);
            jwb.X(this.y, i, hvbVar);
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
            charSequence = ag6.M0(2131747871, null);
        }
        this.b.setText(charSequence);
        if (charSequence2 == null) {
            trim2 = null;
        } else {
            trim2 = charSequence2.toString().trim();
        }
        if (TextUtils.isEmpty(trim2)) {
            charSequence2 = ag6.M0(2131747869, null);
        }
        TextView textView = this.c;
        textView.setText(charSequence2);
        if (textView.getText().length() > 60) {
            i = Math.min((int) (pl.q.x * 0.5f), ok5.a(textView.getText(), textView.getPaint()));
        } else {
            i = (int) (pl.q.x * 0.5f);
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
        this.G.setInterpolator(j63.h);
        this.G.addListener(new z7(this));
        AnimatorSet animatorSet3 = this.G;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.n, property, 0.0f, 1.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.n, property2, 0.7f, 1.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.n, property3, 0.7f, 1.0f);
        bf0 bf0Var = this.n;
        float[] fArr = {-pl.M(24.0f), 0.0f};
        Property property4 = View.TRANSLATION_Y;
        animatorSet3.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(bf0Var, property4, fArr), ObjectAnimator.ofFloat(this.h, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.h, property2, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, property3, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, property4, 0.0f, pl.M(24.0f)));
        this.G.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (!this.L) {
            hvb hvbVar = this.r;
            if (hvbVar != null) {
                hvbVar.c(0.0f, this.J + pl.M(4.0f), getMeasuredWidth(), this.K);
            } else {
                lvb.q(0.0f, this.J + pl.M(4.0f), getMeasuredWidth(), this.K);
            }
            canvas2 = canvas;
            canvas2.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), pl.M(16.0f), pl.M(16.0f), lvb.U0("paintChatActionBackground", hvbVar));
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
            addView(this.w, j0f.t(78, 78, 49, 20, 9, 20, 9));
            boolean N3 = kh7.s1(this.e).N3();
            TextView textView = this.x;
            if (N3) {
                i = 13;
            } else {
                i = 9;
            }
            addView(textView, j0f.t(-2, -2, 49, 20, 0, 20, i));
            if (!N3) {
                kb2 kb2Var = this.y;
                if ((kb2Var != null && !TextUtils.isEmpty(kb2Var.getText())) || !this.F) {
                    addView(this.y, j0f.t(-2, 30, 49, 20, 2, 20, 13));
                    return;
                }
                return;
            }
            return;
        }
        addView(this.b, j0f.t(-2, -2, 1, 20, 6, 20, 6));
        addView(this.c, j0f.t(-2, -2, 1, 20, 6, 20, 6));
        addView(this.f, j0f.t(112, 112, 1, 16, 10, 16, 16));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == null) {
            sw6 d0 = sw6.d0(this.e);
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

    public void setListener(mb2 mb2Var) {
        this.d = mb2Var;
    }

    public void setSticker(TLRPC.Document document) {
        TLRPC.Document document2;
        if (document == null) {
            return;
        }
        this.s = true;
        this.n.b();
        pnb f = nr3.f(document, lvb.cd, 1.0f, null);
        if (f != null) {
            this.h.q(lr5.b(document), a(document), f, document);
            document2 = document;
        } else {
            document2 = document;
            this.h.j(lr5.b(document), a(document), lr5.c(ze4.x(document.thumbs, 90, false, null, false), document), null, 0, document2);
        }
        this.h.setOnClickListener(new sc1(this, document2, (byte) 17));
    }

    @Override
    public final void updateColors() {
        hvb hvbVar = this.r;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(lvb.v0(lvb.Zc, hvbVar));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(lvb.v0(lvb.Zc, hvbVar));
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
        this.h.j(lr5.g(str), "256_256", null, null, 0, null);
    }
}
