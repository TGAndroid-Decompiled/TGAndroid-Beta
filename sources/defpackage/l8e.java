package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class l8e extends e11 {
    public ImageView R1;
    public FrameLayout S1;
    public z71 T1;
    public CharSequence U1;
    public boolean V1;
    public CharSequence W1;
    public i04 X1;
    public String Y1;
    public String Z1;
    public int a2;
    public String[] b2;
    public String[] c2;
    public wde d2;
    public boolean e2;
    public int f2;
    public int g2;
    public int h2;

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, true, new d8e(this, (byte) 0), this.K0);
        this.d2 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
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
        imageView.setScaleX(an.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(an.V1(0.6f, 1.0f, f2));
    }

    public final void U0(y66 y66Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = ord.y8;
        int i2 = ord.z8;
        c8 c8Var = new c8(1, this.K0, getContext(), false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(ord.u0(i, this.K0), ord.u0(i2, this.K0));
        c8Var.setSelectorColor(ord.q1(0.12f, ord.u0(i, this.K0)));
        c8Var.setOnClickListener(new p(y66Var, z, runnable, (byte) 1));
        linearLayout.addView(c8Var, tzg.o(-1, -2));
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
        tL_textWithEntities.entities = q57.e0(this.a).Z(charSequenceArr, true, true);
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
        spannableStringBuilder.append((CharSequence) qo6.M0(2131748418, null));
        spannableStringBuilder.setSpan(new zn6(null, an.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.W1 = spannableStringBuilder;
        this.V1 = true;
        ecd ecdVar = new ecd();
        ecdVar.to_lang = this.Z1;
        ecdVar.flags |= 2;
        ecdVar.text.add(tL_textWithEntities);
        int i = this.a2;
        if (i != 1) {
            ecdVar.tone = this.b2[i];
        }
        this.f2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(ecdVar, new oc((byte) 0), new d8e(this, (byte) 1));
        this.d2.O(true);
    }

    @Override
    public final void b0() {
        super.b0();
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
            int u0 = ord.u0(ord.U6, this.K0);
            if (u0 != this.h2) {
                this.h2 = u0;
                p0(u0);
            }
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && u0 != this.g2) {
                this.g2 = u0;
                ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{ord.q1(0.0f, u0), u0, u0});
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        z71 z71Var = this.T1;
        super.show();
        a11 a11Var = this.n1;
        if (a11Var != null) {
            a11Var.setTitle("Translate");
        }
        this.d2.O(false);
        W0();
        if (this.X1 != null) {
            z71Var.setText("Use This Translation");
            z71Var.setOnClickListener(new c8e(this, (byte) 3));
        }
    }
}
