package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class s6c extends oy0 {
    public ImageView S1;
    public FrameLayout T1;
    public d51 U1;
    public CharSequence V1;
    public boolean W1;
    public CharSequence X1;
    public cu3 Y1;
    public String Z1;
    public String a2;
    public int b2;
    public String[] c2;
    public String[] d2;
    public ccc e2;
    public boolean f2;
    public int g2;
    public int h2;
    public int i2;

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, true, new l6c(this, (byte) 0), this.J0);
        this.e2 = cccVar;
        cccVar.r = false;
        return cccVar;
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
        imageView.setScaleX(gl.S1(0.6f, 1.0f, f2));
        imageView.setScaleY(gl.S1(0.6f, 1.0f, f2));
    }

    public final void Z0(gv5 gv5Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = pqb.E8;
        int i2 = pqb.F8;
        a8 a8Var = new a8(1, this.J0, getContext(), false, false);
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        a8Var.setText(str);
        a8Var.setChecked(z);
        a8Var.d(pqb.v0(i, this.J0), pqb.v0(i2, this.J0));
        a8Var.setSelectorColor(pqb.p1(0.12f, pqb.v0(i, this.J0)));
        a8Var.setOnClickListener(new q(gv5Var, z, runnable, (byte) 1));
        linearLayout.addView(a8Var, que.o(-1, -2));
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
        tL_textWithEntities.entities = ot6.d0(this.a).Y(charSequenceArr, true, true);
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
        spannableStringBuilder.append((CharSequence) sc6.M0(2131748525, null));
        spannableStringBuilder.setSpan(new cc6(null, gl.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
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
        this.g2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_translateText, new hc((byte) 0), new l6c(this, (byte) 1));
        this.e2.O(true);
    }

    @Override
    public final void e0() {
        super.e0();
        ValueAnimator valueAnimator = this.P0;
        FrameLayout frameLayout = this.T1;
        if (valueAnimator != null) {
            frameLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            frameLayout.setTranslationY(0.0f);
        }
    }

    @Override
    public final void p0() {
        FrameLayout frameLayout = this.T1;
        try {
            super.p0();
            int v0 = pqb.v0(pqb.a7, this.J0);
            if (v0 != this.i2) {
                this.i2 = v0;
                s0(v0);
            }
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && v0 != this.h2) {
                this.h2 = v0;
                ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{pqb.p1(0.0f, v0), v0, v0});
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void show() {
        d51 d51Var = this.U1;
        super.show();
        ky0 ky0Var = this.o1;
        if (ky0Var != null) {
            ky0Var.setTitle("Translate");
        }
        this.e2.O(false);
        b1();
        if (this.Y1 != null) {
            d51Var.setText("Use This Translation");
            d51Var.setOnClickListener(new k6c(this, (byte) 3));
        }
    }
}
