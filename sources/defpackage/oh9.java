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
public final class oh9 extends nz0 {
    public final int S1;
    public final rfc T1;
    public ncc U1;
    public final FrameLayout V1;
    public final FrameLayout W1;
    public final rm9 X1;
    public final FrameLayout Y1;
    public final iv3 Z1;
    public final c61 a2;
    public boolean b2;
    public int c2;
    public TL_iv.RichMessage d2;

    public oh9(int i, wqb wqbVar, rfc rfcVar, Context context) {
        super(context, null, true, false, wqbVar);
        this.S1 = i;
        this.T1 = rfcVar;
        int i2 = brb.a7;
        u0(i2);
        L(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131754021, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        int i3 = brb.G6;
        asb.X(textView, i3, wqbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, dve.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.C1 = hm.L(-8.0f);
        ImageView k = te4.k(context, 2131231273);
        k.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(k, i3, wqbVar, PorterDuff.Mode.SRC_IN);
        s1f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final oh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oh9 oh9Var = this.b;
                switch (b) {
                    case 0:
                        oh9Var.dismiss();
                        return;
                    default:
                        iv3 iv3Var = oh9Var.Z1;
                        if (!oh9Var.b2) {
                            TL_iv.RichMessage richMessage = oh9Var.d2;
                            if (richMessage != null) {
                                rfc rfcVar2 = oh9Var.T1;
                                if (rfcVar2 != null) {
                                    rfcVar2.a(richMessage);
                                }
                                oh9Var.dismiss();
                                return;
                            }
                            String trim = iv3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                oh9Var.b2 = true;
                                oh9Var.a2.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                oh9Var.c2 = ConnectionsManager.getInstance(oh9Var.S1).sendRequest(tL_messages_composeRichMessageWithAI, new o35(oh9Var, (byte) 26));
                                hm.t1(iv3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, dve.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W1 = frameLayout2;
        rm9 rm9Var = new rm9(i, wqbVar, context);
        this.X1 = rm9Var;
        rm9Var.setPadding(hm.L(14.0f), hm.L(12.0f), hm.L(14.0f), hm.L(12.0f));
        int L = hm.L(12.0f);
        int i4 = brb.d6;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i4, wqbVar));
        wrb M = asb.M(i4);
        rm9Var.setBackground(b0);
        asb.j(rm9Var, b0, M, null, wqbVar);
        frameLayout2.addView(rm9Var, dve.c(-2.0f, -1));
        frameLayout2.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Y1 = frameLayout3;
        iv3 iv3Var = new iv3(context, nd6.M0(2131754019, null), true, false, ye7.t1(i).m4.c0.f(), wqbVar);
        this.Z1 = iv3Var;
        hv3 hv3Var = iv3Var.d;
        hv3Var.setImeOptions(6);
        hv3Var.setMaxLines(5);
        ShapeDrawable b02 = brb.b0(hm.L(20.0f), brb.v0(i4, wqbVar));
        wrb M2 = asb.M(i4);
        iv3Var.setBackground(b02);
        asb.j(iv3Var, b02, M2, null, wqbVar);
        hv3Var.addTextChangedListener(new nh9(this));
        frameLayout3.addView(iv3Var, dve.c(-2.0f, -1));
        frameLayout3.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        c61 i5 = yqb.i(24, wqbVar, context, true);
        this.a2 = i5;
        i5.i(nd6.M0(2131754020, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final oh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oh9 oh9Var = this.b;
                switch (b) {
                    case 0:
                        oh9Var.dismiss();
                        return;
                    default:
                        iv3 iv3Var2 = oh9Var.Z1;
                        if (!oh9Var.b2) {
                            TL_iv.RichMessage richMessage = oh9Var.d2;
                            if (richMessage != null) {
                                rfc rfcVar2 = oh9Var.T1;
                                if (rfcVar2 != null) {
                                    rfcVar2.a(richMessage);
                                }
                                oh9Var.dismiss();
                                return;
                            }
                            String trim = iv3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                oh9Var.b2 = true;
                                oh9Var.a2.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                oh9Var.c2 = ConnectionsManager.getInstance(oh9Var.S1).sendRequest(tL_messages_composeRichMessageWithAI, new o35(oh9Var, (byte) 26));
                                hm.t1(iv3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, dve.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.u0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.u0;
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        u99 u99Var = this.n1;
        int i6 = this.u0;
        u99Var.setPadding(i6, 0, i6, hm.L(72.0f));
        this.n1.setClipToPadding(false);
        this.U1.O(false);
        Z0();
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.S1, 0, true, new tl8(this, (byte) 11), this.J0);
        this.U1 = nccVar;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131754021, null);
    }

    public final void Z0() {
        TL_iv.RichMessage richMessage = this.d2;
        c61 c61Var = this.a2;
        if (richMessage != null) {
            c61Var.setEnabled(true);
        } else {
            c61Var.setEnabled(!TextUtils.isEmpty(this.Z1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.c2 != 0) {
            ConnectionsManager.getInstance(this.S1).cancelRequest(this.c2, true);
            this.c2 = 0;
        }
        hm.t1(this.Z1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        hm.d3(new j89(this, (byte) 6), 200L);
    }
}
