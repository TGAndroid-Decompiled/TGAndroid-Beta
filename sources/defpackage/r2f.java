package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class r2f extends d01 {
    public ImageView R1;
    public FrameLayout S1;
    public w61 T1;
    public CharSequence U1;
    public boolean V1;
    public CharSequence W1;
    public ix3 X1;
    public String Y1;
    public String Z1;
    public int a2;
    public String[] b2;
    public String[] c2;
    public f8f d2;
    public boolean e2;
    public int f2;
    public int g2;
    public int h2;

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new k2f(this, (byte) 0), this.K0);
        this.d2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return "Translate";
    }

    @Override
    public final void H0(float f) {
        ImageView imageView = this.R1;
        float f2 = 1.0f - f;
        imageView.setAlpha(f2);
        imageView.setScaleX(nm.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(nm.V1(0.6f, 1.0f, f2));
    }

    public final void U0(h16 h16Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = yle.y8;
        int i2 = yle.z8;
        a8 a8Var = new a8(1, this.K0, getContext(), false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setText(str);
        a8Var.setChecked(z);
        a8Var.d(yle.u0(i, this.K0), yle.u0(i2, this.K0));
        a8Var.setSelectorColor(yle.q1(0.12f, yle.u0(i, this.K0)));
        a8Var.setOnClickListener(new o(h16Var, z, runnable, (byte) 1));
        linearLayout.addView(a8Var, euh.o(-1, -2));
    }

    public final void V0() {
        if (this.f2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.f2, true);
            this.f2 = -1;
        }
    }

    public final void W0() {
        String charSequence;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {this.U1};
        tL_textWithEntities.entities = zz6.e0(this.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        if (this.X1 != null) {
            this.T1.setLoading(true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) fj6.M0(2131748415, null));
        spannableStringBuilder.setSpan(new xh6(null, nm.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.W1 = spannableStringBuilder;
        this.V1 = true;
        z6e z6eVar = new z6e();
        z6eVar.to_lang = this.Z1;
        z6eVar.flags |= 2;
        z6eVar.text.add(tL_textWithEntities);
        int i = this.a2;
        if (i != 1) {
            z6eVar.tone = this.b2[i];
        }
        this.f2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(z6eVar, new lc((byte) 0), new k2f(this, (byte) 1));
        this.d2.O(true);
    }

    @Override
    public final void c0() {
        super.c0();
        ValueAnimator valueAnimator = this.Q0;
        FrameLayout frameLayout = this.S1;
        if (valueAnimator != null) {
            frameLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            frameLayout.setTranslationY(0.0f);
        }
    }

    @Override
    public final void m0() {
        FrameLayout frameLayout = this.S1;
        try {
            super.m0();
            int u0 = yle.u0(yle.U6, this.K0);
            if (u0 != this.h2) {
                this.h2 = u0;
                p0(u0);
            }
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && u0 != this.g2) {
                this.g2 = u0;
                ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{yle.q1(0.0f, u0), u0, u0});
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void show() {
        w61 w61Var = this.T1;
        super.show();
        a01 a01Var = this.n1;
        if (a01Var != null) {
            a01Var.setTitle("Translate");
        }
        this.d2.O(false);
        W0();
        if (this.X1 != null) {
            w61Var.setText("Use This Translation");
            w61Var.setOnClickListener(new j2f(this, (byte) 3));
        }
    }
}
