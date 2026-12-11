package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;
public final class jm9 extends wz0 {
    public final int O1;
    public final xkc P1;
    public rhc Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final mr9 T1;
    public final FrameLayout U1;
    public final jw3 V1;
    public final l61 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public jm9(int i, ewb ewbVar, xkc xkcVar, Context context) {
        super(context, null, true, false, ewbVar);
        this.O1 = i;
        this.P1 = xkcVar;
        int i2 = jwb.a7;
        p0(i2);
        H(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        int i3 = jwb.G6;
        hxb.X(textView, i3, ewbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, b1f.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = am.M(-8.0f);
        ImageView k = ah4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(k, i3, ewbVar, PorterDuff.Mode.SRC_IN);
        n7f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final jm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jm9 jm9Var = this.b;
                switch (b) {
                    case 0:
                        jm9Var.dismiss();
                        return;
                    default:
                        jw3 jw3Var = jm9Var.V1;
                        if (!jm9Var.X1) {
                            TL_iv.RichMessage richMessage = jm9Var.Z1;
                            if (richMessage != null) {
                                xkc xkcVar2 = jm9Var.P1;
                                if (xkcVar2 != null) {
                                    xkcVar2.a(richMessage);
                                }
                                jm9Var.dismiss();
                                return;
                            }
                            String trim = jw3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                jm9Var.X1 = true;
                                jm9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                jm9Var.Y1 = ConnectionsManager.getInstance(jm9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new z65(jm9Var, (byte) 27));
                                am.w1(jw3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, b1f.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        mr9 mr9Var = new mr9(i, ewbVar, context);
        this.T1 = mr9Var;
        mr9Var.setPadding(am.M(14.0f), am.M(12.0f), am.M(14.0f), am.M(12.0f));
        int M = am.M(12.0f);
        int i4 = jwb.d6;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i4, ewbVar));
        dxb M2 = hxb.M(i4);
        mr9Var.setBackground(b0);
        hxb.j(mr9Var, b0, M2, null, ewbVar);
        frameLayout2.addView(mr9Var, b1f.c(-2.0f, -1));
        frameLayout2.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        jw3 jw3Var = new jw3(context, jh6.M0(2131754043, null), true, false, li7.s1(i).n4.e0.f(), ewbVar);
        this.V1 = jw3Var;
        iw3 iw3Var = jw3Var.d;
        iw3Var.setImeOptions(6);
        iw3Var.setMaxLines(5);
        ShapeDrawable b02 = jwb.b0(am.M(20.0f), jwb.w0(i4, ewbVar));
        dxb M3 = hxb.M(i4);
        jw3Var.setBackground(b02);
        hxb.j(jw3Var, b02, M3, null, ewbVar);
        iw3Var.addTextChangedListener(new im9(this));
        frameLayout3.addView(jw3Var, b1f.c(-2.0f, -1));
        frameLayout3.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        l61 i5 = gwb.i(24, ewbVar, context, true);
        this.W1 = i5;
        i5.i(jh6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final jm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jm9 jm9Var = this.b;
                switch (b) {
                    case 0:
                        jm9Var.dismiss();
                        return;
                    default:
                        jw3 jw3Var2 = jm9Var.V1;
                        if (!jm9Var.X1) {
                            TL_iv.RichMessage richMessage = jm9Var.Z1;
                            if (richMessage != null) {
                                xkc xkcVar2 = jm9Var.P1;
                                if (xkcVar2 != null) {
                                    xkcVar2.a(richMessage);
                                }
                                jm9Var.dismiss();
                                return;
                            }
                            String trim = jw3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                jm9Var.X1 = true;
                                jm9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                jm9Var.Y1 = ConnectionsManager.getInstance(jm9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new z65(jm9Var, (byte) 27));
                                am.w1(jw3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, b1f.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.s0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.s0;
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.j1.setItemAnimator(he3Var);
        ye9 ye9Var = this.j1;
        int i6 = this.s0;
        ye9Var.setPadding(i6, 0, i6, am.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        T0();
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.O1, 0, true, new cq8(this, (byte) 13), this.H0);
        this.Q1 = rhcVar;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131754045, null);
    }

    public final void T0() {
        TL_iv.RichMessage richMessage = this.Z1;
        l61 l61Var = this.W1;
        if (richMessage != null) {
            l61Var.setEnabled(true);
        } else {
            l61Var.setEnabled(!TextUtils.isEmpty(this.V1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.Y1 != 0) {
            ConnectionsManager.getInstance(this.O1).cancelRequest(this.Y1, true);
            this.Y1 = 0;
        }
        am.w1(this.V1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        am.g3(new b59(this, (byte) 17), 200L);
    }
}
