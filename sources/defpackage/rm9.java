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
public final class rm9 extends wz0 {
    public final int O1;
    public final glc P1;
    public bic Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final tr9 T1;
    public final FrameLayout U1;
    public final lw3 V1;
    public final l61 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public rm9(int i, iwb iwbVar, glc glcVar, Context context) {
        super(context, null, true, false, iwbVar);
        this.O1 = i;
        this.P1 = glcVar;
        int i2 = nwb.a7;
        p0(i2);
        I(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i3 = nwb.G6;
        lxb.X(textView, i3, iwbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, k1f.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = bm.M(-8.0f);
        ImageView k = bh4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        lxb.s(k, i3, iwbVar, PorterDuff.Mode.SRC_IN);
        w7f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final rm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rm9 rm9Var = this.b;
                switch (b) {
                    case 0:
                        rm9Var.dismiss();
                        return;
                    default:
                        lw3 lw3Var = rm9Var.V1;
                        if (!rm9Var.X1) {
                            TL_iv.RichMessage richMessage = rm9Var.Z1;
                            if (richMessage != null) {
                                glc glcVar2 = rm9Var.P1;
                                if (glcVar2 != null) {
                                    glcVar2.a(richMessage);
                                }
                                rm9Var.dismiss();
                                return;
                            }
                            String trim = lw3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                rm9Var.X1 = true;
                                rm9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                rm9Var.Y1 = ConnectionsManager.getInstance(rm9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new z65(rm9Var, (byte) 27));
                                bm.w1(lw3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, k1f.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        tr9 tr9Var = new tr9(i, iwbVar, context);
        this.T1 = tr9Var;
        tr9Var.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
        int M = bm.M(12.0f);
        int i4 = nwb.d6;
        ShapeDrawable b0 = nwb.b0(M, nwb.w0(i4, iwbVar));
        hxb M2 = lxb.M(i4);
        tr9Var.setBackground(b0);
        lxb.j(tr9Var, b0, M2, null, iwbVar);
        frameLayout2.addView(tr9Var, k1f.c(-2.0f, -1));
        frameLayout2.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        lw3 lw3Var = new lw3(context, kh6.M0(2131754043, null), true, false, xi7.s1(i).n4.e0.f(), iwbVar);
        this.V1 = lw3Var;
        kw3 kw3Var = lw3Var.d;
        kw3Var.setImeOptions(6);
        kw3Var.setMaxLines(5);
        ShapeDrawable b02 = nwb.b0(bm.M(20.0f), nwb.w0(i4, iwbVar));
        hxb M3 = lxb.M(i4);
        lw3Var.setBackground(b02);
        lxb.j(lw3Var, b02, M3, null, iwbVar);
        kw3Var.addTextChangedListener(new qm9(this));
        frameLayout3.addView(lw3Var, k1f.c(-2.0f, -1));
        frameLayout3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        l61 i5 = kwb.i(24, iwbVar, context, true);
        this.W1 = i5;
        i5.i(kh6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final rm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rm9 rm9Var = this.b;
                switch (b) {
                    case 0:
                        rm9Var.dismiss();
                        return;
                    default:
                        lw3 lw3Var2 = rm9Var.V1;
                        if (!rm9Var.X1) {
                            TL_iv.RichMessage richMessage = rm9Var.Z1;
                            if (richMessage != null) {
                                glc glcVar2 = rm9Var.P1;
                                if (glcVar2 != null) {
                                    glcVar2.a(richMessage);
                                }
                                rm9Var.dismiss();
                                return;
                            }
                            String trim = lw3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                rm9Var.X1 = true;
                                rm9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                rm9Var.Y1 = ConnectionsManager.getInstance(rm9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new z65(rm9Var, (byte) 27));
                                bm.w1(lw3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, k1f.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.s0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.s0;
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        hf9 hf9Var = this.j1;
        int i6 = this.s0;
        hf9Var.setPadding(i6, 0, i6, bm.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        T0();
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.O1, 0, true, new mq8(this, (byte) 13), this.H0);
        this.Q1 = bicVar;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131754045, null);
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
        bm.w1(this.V1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        bm.g3(new o39(this, (byte) 19), 200L);
    }
}
