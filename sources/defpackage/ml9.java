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
public final class ml9 extends mz0 {
    public final int O1;
    public final fkc P1;
    public ahc Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final nq9 T1;
    public final FrameLayout U1;
    public final dw3 V1;
    public final b61 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public ml9(int i, hvb hvbVar, fkc fkcVar, Context context) {
        super(context, null, true, false, hvbVar);
        this.O1 = i;
        this.P1 = fkcVar;
        int i2 = lvb.a7;
        p0(i2);
        H(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        int i3 = lvb.G6;
        jwb.X(textView, i3, hvbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, j0f.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = pl.M(-8.0f);
        ImageView k = tg4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(k, i3, hvbVar, PorterDuff.Mode.SRC_IN);
        x6f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final ml9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ml9 ml9Var = this.b;
                switch (b) {
                    case 0:
                        ml9Var.dismiss();
                        return;
                    default:
                        dw3 dw3Var = ml9Var.V1;
                        if (!ml9Var.X1) {
                            TL_iv.RichMessage richMessage = ml9Var.Z1;
                            if (richMessage != null) {
                                fkc fkcVar2 = ml9Var.P1;
                                if (fkcVar2 != null) {
                                    fkcVar2.a(richMessage);
                                }
                                ml9Var.dismiss();
                                return;
                            }
                            String trim = dw3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                ml9Var.X1 = true;
                                ml9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                ml9Var.Y1 = ConnectionsManager.getInstance(ml9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new p55(ml9Var, (byte) 28));
                                pl.v1(dw3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, j0f.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        nq9 nq9Var = new nq9(i, hvbVar, context);
        this.T1 = nq9Var;
        nq9Var.setPadding(pl.M(14.0f), pl.M(12.0f), pl.M(14.0f), pl.M(12.0f));
        int M = pl.M(12.0f);
        int i4 = lvb.d6;
        ShapeDrawable b0 = lvb.b0(M, lvb.v0(i4, hvbVar));
        fwb M2 = jwb.M(i4);
        nq9Var.setBackground(b0);
        jwb.j(nq9Var, b0, M2, null, hvbVar);
        frameLayout2.addView(nq9Var, j0f.c(-2.0f, -1));
        frameLayout2.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        dw3 dw3Var = new dw3(context, ag6.M0(2131754043, null), true, false, kh7.s1(i).n4.e0.f(), hvbVar);
        this.V1 = dw3Var;
        cw3 cw3Var = dw3Var.d;
        cw3Var.setImeOptions(6);
        cw3Var.setMaxLines(5);
        ShapeDrawable b02 = lvb.b0(pl.M(20.0f), lvb.v0(i4, hvbVar));
        fwb M3 = jwb.M(i4);
        dw3Var.setBackground(b02);
        jwb.j(dw3Var, b02, M3, null, hvbVar);
        cw3Var.addTextChangedListener(new ll9(this));
        frameLayout3.addView(dw3Var, j0f.c(-2.0f, -1));
        frameLayout3.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        b61 i5 = wub.i(24, hvbVar, context, true);
        this.W1 = i5;
        i5.i(ag6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final ml9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ml9 ml9Var = this.b;
                switch (b) {
                    case 0:
                        ml9Var.dismiss();
                        return;
                    default:
                        dw3 dw3Var2 = ml9Var.V1;
                        if (!ml9Var.X1) {
                            TL_iv.RichMessage richMessage = ml9Var.Z1;
                            if (richMessage != null) {
                                fkc fkcVar2 = ml9Var.P1;
                                if (fkcVar2 != null) {
                                    fkcVar2.a(richMessage);
                                }
                                ml9Var.dismiss();
                                return;
                            }
                            String trim = dw3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                ml9Var.X1 = true;
                                ml9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                ml9Var.Y1 = ConnectionsManager.getInstance(ml9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new p55(ml9Var, (byte) 28));
                                pl.v1(dw3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, j0f.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.s0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.s0;
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        td9 td9Var = this.j1;
        int i6 = this.s0;
        td9Var.setPadding(i6, 0, i6, pl.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        T0();
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.O1, 0, true, new zo8(this, (byte) 13), this.H0);
        this.Q1 = ahcVar;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return ag6.M0(2131754045, null);
    }

    public final void T0() {
        TL_iv.RichMessage richMessage = this.Z1;
        b61 b61Var = this.W1;
        if (richMessage != null) {
            b61Var.setEnabled(true);
        } else {
            b61Var.setEnabled(!TextUtils.isEmpty(this.V1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.Y1 != 0) {
            ConnectionsManager.getInstance(this.O1).cancelRequest(this.Y1, true);
            this.Y1 = 0;
        }
        pl.v1(this.V1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        pl.f3(new l79(this, (byte) 13), 200L);
    }
}
