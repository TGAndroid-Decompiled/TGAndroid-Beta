package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_translateText;
public final class gpc extends k11 {
    public ImageView R1;
    public FrameLayout S1;
    public f81 T1;
    public CharSequence U1;
    public boolean V1;
    public CharSequence W1;
    public o04 X1;
    public String Y1;
    public String Z1;
    public int a2;
    public String[] b2;
    public String[] c2;
    public suc d2;
    public boolean e2;
    public int f2;
    public int g2;
    public int h2;

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, true, new yoc(this, (byte) 0), this.K0);
        this.d2 = sucVar;
        sucVar.r = false;
        return sucVar;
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
        imageView.setScaleX(cn.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(cn.V1(0.6f, 1.0f, f2));
    }

    public final void U0(g76 g76Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = l8c.y8;
        int i2 = l8c.z8;
        c8 c8Var = new c8(1, this.K0, getContext(), false, false);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(l8c.u0(i, this.K0), l8c.u0(i2, this.K0));
        c8Var.setSelectorColor(l8c.q1(0.12f, l8c.u0(i, this.K0)));
        c8Var.setOnClickListener(new p(g76Var, z, runnable, (byte) 1));
        linearLayout.addView(c8Var, mgf.o(-1, -2));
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
        tL_textWithEntities.entities = x57.e0(this.a).Z(charSequenceArr, true, true);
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
        spannableStringBuilder.append((CharSequence) xo6.M0(2131748415, null));
        spannableStringBuilder.setSpan(new go6(null, cn.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.W1 = spannableStringBuilder;
        this.V1 = true;
        TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
        tLMethod_messages_translateText.to_lang = this.Z1;
        tLMethod_messages_translateText.flags |= 2;
        tLMethod_messages_translateText.text.add(tL_textWithEntities);
        int i = this.a2;
        if (i != 1) {
            tLMethod_messages_translateText.tone = this.b2[i];
        }
        this.f2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_translateText, new oc((byte) 0), new yoc(this, (byte) 1));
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
    public final void l0() {
        FrameLayout frameLayout = this.S1;
        try {
            super.l0();
            int u0 = l8c.u0(l8c.U6, this.K0);
            if (u0 != this.h2) {
                this.h2 = u0;
                o0(u0);
            }
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && u0 != this.g2) {
                this.g2 = u0;
                ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{l8c.q1(0.0f, u0), u0, u0});
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        f81 f81Var = this.T1;
        super.show();
        g11 g11Var = this.n1;
        if (g11Var != null) {
            g11Var.setTitle("Translate");
        }
        this.d2.O(false);
        W0();
        if (this.X1 != null) {
            f81Var.setText("Use This Translation");
            f81Var.setOnClickListener(new xoc(this, (byte) 3));
        }
    }
}
