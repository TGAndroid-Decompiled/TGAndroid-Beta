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
public final class gk9 extends mz0 {
    public final int O1;
    public final qic P1;
    public lfc Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final jp9 T1;
    public final FrameLayout U1;
    public final cw3 V1;
    public final b61 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public gk9(int i, stb stbVar, qic qicVar, Context context) {
        super(context, null, true, false, stbVar);
        this.O1 = i;
        this.P1 = qicVar;
        int i2 = wtb.a7;
        p0(i2);
        I(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        int i3 = wtb.G6;
        uub.X(textView, i3, stbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, sye.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = pl.M(-8.0f);
        ImageView k = en4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(k, i3, stbVar, PorterDuff.Mode.SRC_IN);
        d5f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final gk9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gk9 gk9Var = this.b;
                switch (b) {
                    case 0:
                        gk9Var.dismiss();
                        return;
                    default:
                        cw3 cw3Var = gk9Var.V1;
                        if (!gk9Var.X1) {
                            TL_iv.RichMessage richMessage = gk9Var.Z1;
                            if (richMessage != null) {
                                qic qicVar2 = gk9Var.P1;
                                if (qicVar2 != null) {
                                    qicVar2.a(richMessage);
                                }
                                gk9Var.dismiss();
                                return;
                            }
                            String trim = cw3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                gk9Var.X1 = true;
                                gk9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                gk9Var.Y1 = ConnectionsManager.getInstance(gk9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new h55(gk9Var, (byte) 26));
                                pl.v1(cw3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, sye.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        jp9 jp9Var = new jp9(i, stbVar, context);
        this.T1 = jp9Var;
        jp9Var.setPadding(pl.M(14.0f), pl.M(12.0f), pl.M(14.0f), pl.M(12.0f));
        int M = pl.M(12.0f);
        int i4 = wtb.d6;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i4, stbVar));
        qub M2 = uub.M(i4);
        jp9Var.setBackground(b0);
        uub.j(jp9Var, b0, M2, null, stbVar);
        frameLayout2.addView(jp9Var, sye.c(-2.0f, -1));
        frameLayout2.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        cw3 cw3Var = new cw3(context, qf6.M0(2131754043, null), true, false, ah7.s1(i).n4.d0.f(), stbVar);
        this.V1 = cw3Var;
        bw3 bw3Var = cw3Var.d;
        bw3Var.setImeOptions(6);
        bw3Var.setMaxLines(5);
        ShapeDrawable b02 = wtb.b0(pl.M(20.0f), wtb.v0(i4, stbVar));
        qub M3 = uub.M(i4);
        cw3Var.setBackground(b02);
        uub.j(cw3Var, b02, M3, null, stbVar);
        bw3Var.addTextChangedListener(new fk9(this));
        frameLayout3.addView(cw3Var, sye.c(-2.0f, -1));
        frameLayout3.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        b61 i5 = zzb.i(24, stbVar, context, true);
        this.W1 = i5;
        i5.i(qf6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final gk9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gk9 gk9Var = this.b;
                switch (b) {
                    case 0:
                        gk9Var.dismiss();
                        return;
                    default:
                        cw3 cw3Var2 = gk9Var.V1;
                        if (!gk9Var.X1) {
                            TL_iv.RichMessage richMessage = gk9Var.Z1;
                            if (richMessage != null) {
                                qic qicVar2 = gk9Var.P1;
                                if (qicVar2 != null) {
                                    qicVar2.a(richMessage);
                                }
                                gk9Var.dismiss();
                                return;
                            }
                            String trim = cw3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                gk9Var.X1 = true;
                                gk9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                gk9Var.Y1 = ConnectionsManager.getInstance(gk9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new h55(gk9Var, (byte) 26));
                                pl.v1(cw3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, sye.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.s0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.s0;
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.j1.setItemAnimator(zd3Var);
        mc9 mc9Var = this.j1;
        int i6 = this.s0;
        mc9Var.setPadding(i6, 0, i6, pl.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        T0();
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.O1, 0, true, new rn8(this, (byte) 12), this.H0);
        this.Q1 = lfcVar;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return qf6.M0(2131754045, null);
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
        pl.f3(new n99(this, (byte) 9), 200L);
    }
}
