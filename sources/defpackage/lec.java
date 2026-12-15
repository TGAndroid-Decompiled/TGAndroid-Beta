package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class lec extends wz0 {
    public ImageView O1;
    public FrameLayout P1;
    public o61 Q1;
    public CharSequence R1;
    public boolean S1;
    public CharSequence T1;
    public tw3 U1;
    public String V1;
    public String W1;
    public int X1;
    public String[] Y1;
    public String[] Z1;
    public vjc a2;
    public boolean b2;
    public int c2;
    public int d2;
    public int e2;

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.a, 0, true, new eec(this, (byte) 0), this.H0);
        this.a2 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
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
        imageView.setScaleX(bm.U1(0.6f, 1.0f, f2));
        imageView.setScaleY(bm.U1(0.6f, 1.0f, f2));
    }

    public final void T0(v06 v06Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = gyb.y8;
        int i2 = gyb.z8;
        c8 c8Var = new c8(1, this.H0, getContext(), false, false);
        c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(gyb.u0(i, this.H0), gyb.u0(i2, this.H0));
        c8Var.setSelectorColor(gyb.p1(0.12f, gyb.u0(i, this.H0)));
        c8Var.setOnClickListener(new q(v06Var, z, runnable, (byte) 1));
        linearLayout.addView(c8Var, l3f.o(-1, -2));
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
        tL_textWithEntities.entities = sy6.d0(this.a).Y(charSequenceArr, true, true);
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
        spannableStringBuilder.append((CharSequence) ki6.M0(2131748497, null));
        spannableStringBuilder.setSpan(new th6(null, bm.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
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
        this.c2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_translateText, new tc((byte) 0), new eec(this, (byte) 1));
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
            int u0 = gyb.u0(gyb.U6, this.H0);
            if (u0 != this.e2) {
                this.e2 = u0;
                o0(u0);
            }
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && u0 != this.d2) {
                this.d2 = u0;
                ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{gyb.p1(0.0f, u0), u0, u0});
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void show() {
        o61 o61Var = this.Q1;
        super.show();
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle("Translate");
        }
        this.a2.O(false);
        V0();
        if (this.U1 != null) {
            o61Var.setText("Use This Translation");
            o61Var.setOnClickListener(new dec(this, (byte) 3));
        }
    }
}
