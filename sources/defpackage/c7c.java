package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class c7c extends nz0 {
    public ImageView S1;
    public FrameLayout T1;
    public c61 U1;
    public CharSequence V1;
    public boolean W1;
    public CharSequence X1;
    public bv3 Y1;
    public String Z1;
    public String a2;
    public int b2;
    public String[] c2;
    public String[] d2;
    public ncc e2;
    public boolean f2;
    public int g2;
    public int h2;
    public int i2;

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new v6c(this, (byte) 0), this.J0);
        this.e2 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return "Translate";
    }

    @Override
    public final void M0(float f) {
        ImageView imageView = this.S1;
        float f2 = 1.0f - f;
        imageView.setAlpha(f2);
        imageView.setScaleX(hm.R1(0.6f, 1.0f, f2));
        imageView.setScaleY(hm.R1(0.6f, 1.0f, f2));
    }

    public final void Z0(bw5 bw5Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = brb.E8;
        int i2 = brb.F8;
        a8 a8Var = new a8(1, this.J0, getContext(), false, false);
        a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        a8Var.setText(str);
        a8Var.setChecked(z);
        a8Var.d(brb.v0(i, this.J0), brb.v0(i2, this.J0));
        a8Var.setSelectorColor(brb.p1(0.12f, brb.v0(i, this.J0)));
        a8Var.setOnClickListener(new q(bw5Var, z, runnable, (byte) 1));
        linearLayout.addView(a8Var, dve.o(-1, -2));
    }

    public final void a1() {
        if (this.g2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.g2, true);
            this.g2 = -1;
        }
    }

    public final void b1() {
        String charSequence;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {this.V1};
        tL_textWithEntities.entities = iu6.d0(this.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        if (this.Y1 != null) {
            this.U1.setLoading(true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) nd6.M0(2131748501, null));
        spannableStringBuilder.setSpan(new xc6(null, hm.L(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.X1 = spannableStringBuilder;
        this.W1 = true;
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.to_lang = this.a2;
        tL_messages_translateText.flags |= 2;
        tL_messages_translateText.text.add(tL_textWithEntities);
        int i = this.b2;
        if (i != 1) {
            tL_messages_translateText.flags |= 4;
            tL_messages_translateText.tone = this.c2[i];
        }
        this.g2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_translateText, new lc((byte) 0), new v6c(this, (byte) 1));
        this.e2.O(true);
    }

    @Override
    public final void f0() {
        super.f0();
        ValueAnimator valueAnimator = this.P0;
        FrameLayout frameLayout = this.T1;
        if (valueAnimator != null) {
            frameLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            frameLayout.setTranslationY(0.0f);
        }
    }

    @Override
    public final void q0() {
        FrameLayout frameLayout = this.T1;
        try {
            super.q0();
            int v0 = brb.v0(brb.a7, this.J0);
            if (v0 != this.i2) {
                this.i2 = v0;
                t0(v0);
            }
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && v0 != this.h2) {
                this.h2 = v0;
                ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{brb.p1(0.0f, v0), v0, v0});
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void show() {
        c61 c61Var = this.U1;
        super.show();
        jz0 jz0Var = this.o1;
        if (jz0Var != null) {
            jz0Var.setTitle("Translate");
        }
        this.e2.O(false);
        b1();
        if (this.Y1 != null) {
            c61Var.setText("Use This Translation");
            c61Var.setOnClickListener(new u6c(this, (byte) 3));
        }
    }
}
