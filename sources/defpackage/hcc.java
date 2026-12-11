package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class hcc extends wz0 {
    public ImageView O1;
    public FrameLayout P1;
    public l61 Q1;
    public CharSequence R1;
    public boolean S1;
    public CharSequence T1;
    public cw3 U1;
    public String V1;
    public String W1;
    public int X1;
    public String[] Y1;
    public String[] Z1;
    public rhc a2;
    public boolean b2;
    public int c2;
    public int d2;
    public int e2;

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, true, new acc(this, (byte) 0), this.H0);
        this.a2 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return "Translate";
    }

    @Override
    public final void G0(float f) {
        ImageView imageView = this.O1;
        float f2 = 1.0f - f;
        imageView.setAlpha(f2);
        imageView.setScaleX(am.U1(0.6f, 1.0f, f2));
        imageView.setScaleY(am.U1(0.6f, 1.0f, f2));
    }

    public final void T0(uz5 uz5Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = jwb.E8;
        int i2 = jwb.F8;
        c8 c8Var = new c8(1, this.H0, getContext(), false, false);
        c8Var.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(jwb.w0(i, this.H0), jwb.w0(i2, this.H0));
        c8Var.setSelectorColor(jwb.r1(0.12f, jwb.w0(i, this.H0)));
        c8Var.setOnClickListener(new q(uz5Var, z, runnable, (byte) 1));
        linearLayout.addView(c8Var, b1f.o(-1, -2));
    }

    public final void U0() {
        if (this.c2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
            this.c2 = -1;
        }
    }

    public final void V0() {
        String charSequence;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {this.R1};
        tL_textWithEntities.entities = rx6.d0(this.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        if (this.U1 != null) {
            this.Q1.setLoading(true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) jh6.M0(2131748506, null));
        spannableStringBuilder.setSpan(new sg6(null, am.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.T1 = spannableStringBuilder;
        this.S1 = true;
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.to_lang = this.W1;
        tL_messages_translateText.flags |= 2;
        tL_messages_translateText.text.add(tL_textWithEntities);
        int i = this.X1;
        if (i != 1) {
            tL_messages_translateText.flags |= 4;
            tL_messages_translateText.tone = this.Y1[i];
        }
        this.c2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_translateText, new sc((byte) 0), new acc(this, (byte) 1));
        this.a2.O(true);
    }

    @Override
    public final void b0() {
        super.b0();
        ValueAnimator valueAnimator = this.N0;
        FrameLayout frameLayout = this.P1;
        if (valueAnimator != null) {
            frameLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            frameLayout.setTranslationY(0.0f);
        }
    }

    @Override
    public final void l0() {
        FrameLayout frameLayout = this.P1;
        try {
            super.l0();
            int w0 = jwb.w0(jwb.a7, this.H0);
            if (w0 != this.e2) {
                this.e2 = w0;
                o0(w0);
            }
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && w0 != this.d2) {
                this.d2 = w0;
                ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{jwb.r1(0.0f, w0), w0, w0});
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        l61 l61Var = this.Q1;
        super.show();
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle("Translate");
        }
        this.a2.O(false);
        V0();
        if (this.U1 != null) {
            l61Var.setText("Use This Translation");
            l61Var.setOnClickListener(new zbc(this, (byte) 3));
        }
    }
}
