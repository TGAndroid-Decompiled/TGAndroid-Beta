package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class bnc extends k01 {
    public ImageView R1;
    public FrameLayout S1;
    public f71 T1;
    public CharSequence U1;
    public boolean V1;
    public CharSequence W1;
    public gz3 X1;
    public String Y1;
    public String Z1;
    public int a2;
    public String[] b2;
    public String[] c2;
    public ksc d2;
    public boolean e2;
    public int f2;
    public int g2;
    public int h2;

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, true, new umc(this, (byte) 0), this.K0);
        this.d2 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return "Translate";
    }

    @Override
    public final void G0(float f) {
        ImageView imageView = this.R1;
        float f2 = 1.0f - f;
        imageView.setAlpha(f2);
        imageView.setScaleX(cm.U1(0.6f, 1.0f, f2));
        imageView.setScaleY(cm.U1(0.6f, 1.0f, f2));
    }

    public final void T0(y56 y56Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = j6c.y8;
        int i2 = j6c.z8;
        c8 c8Var = new c8(1, this.K0, getContext(), false, false);
        c8Var.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(j6c.u0(i, this.K0), j6c.u0(i2, this.K0));
        c8Var.setSelectorColor(j6c.p1(0.12f, j6c.u0(i, this.K0)));
        c8Var.setOnClickListener(new p(y56Var, z, runnable, (byte) 1));
        linearLayout.addView(c8Var, zdf.o(-1, -2));
    }

    public final void U0() {
        if (this.f2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.f2, true);
            this.f2 = -1;
        }
    }

    public final void V0() {
        String charSequence;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {this.U1};
        tL_textWithEntities.entities = l47.d0(this.a).Y(charSequenceArr, true, true);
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
        spannableStringBuilder.append((CharSequence) on6.M0(2131748461, null));
        spannableStringBuilder.setSpan(new xm6(null, cm.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.W1 = spannableStringBuilder;
        this.V1 = true;
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.to_lang = this.Z1;
        tL_messages_translateText.flags |= 2;
        tL_messages_translateText.text.add(tL_textWithEntities);
        int i = this.a2;
        if (i != 1) {
            tL_messages_translateText.flags |= 4;
            tL_messages_translateText.tone = this.b2[i];
        }
        this.f2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_translateText, new tc((byte) 0), new umc(this, (byte) 1));
        this.d2.O(true);
    }

    @Override
    public final void a0() {
        super.a0();
        ValueAnimator valueAnimator = this.Q0;
        FrameLayout frameLayout = this.S1;
        if (valueAnimator != null) {
            frameLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            frameLayout.setTranslationY(0.0f);
        }
    }

    @Override
    public final void k0() {
        FrameLayout frameLayout = this.S1;
        try {
            super.k0();
            int u0 = j6c.u0(j6c.U6, this.K0);
            if (u0 != this.h2) {
                this.h2 = u0;
                n0(u0);
            }
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && u0 != this.g2) {
                this.g2 = u0;
                ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{j6c.p1(0.0f, u0), u0, u0});
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void show() {
        f71 f71Var = this.T1;
        super.show();
        g01 g01Var = this.n1;
        if (g01Var != null) {
            g01Var.setTitle("Translate");
        }
        this.d2.O(false);
        V0();
        if (this.X1 != null) {
            f71Var.setText("Use This Translation");
            f71Var.setOnClickListener(new tmc(this, (byte) 3));
        }
    }
}
