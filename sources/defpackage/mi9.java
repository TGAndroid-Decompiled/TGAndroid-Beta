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
public final class mi9 extends oy0 {
    public final int S1;
    public final ngc T1;
    public jdc U1;
    public final FrameLayout V1;
    public final FrameLayout W1;
    public final on9 X1;
    public final FrameLayout Y1;
    public final nu3 Z1;
    public final d51 a2;
    public boolean b2;
    public int c2;
    public TL_iv.RichMessage d2;

    public mi9(int i, trb trbVar, ngc ngcVar, Context context) {
        super(context, null, true, false, trbVar);
        this.S1 = i;
        this.T1 = ngcVar;
        int i2 = xrb.a7;
        u0(i2);
        L(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        int i3 = xrb.G6;
        vsb.X(textView, i3, trbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, rwe.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.C1 = hl.M(-8.0f);
        ImageView k = se4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(k, i3, trbVar, PorterDuff.Mode.SRC_IN);
        c3f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final mi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mi9 mi9Var = this.b;
                switch (b) {
                    case 0:
                        mi9Var.dismiss();
                        return;
                    default:
                        nu3 nu3Var = mi9Var.Z1;
                        if (!mi9Var.b2) {
                            TL_iv.RichMessage richMessage = mi9Var.d2;
                            if (richMessage != null) {
                                ngc ngcVar2 = mi9Var.T1;
                                if (ngcVar2 != null) {
                                    ngcVar2.a(richMessage);
                                }
                                mi9Var.dismiss();
                                return;
                            }
                            String trim = nu3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                mi9Var.b2 = true;
                                mi9Var.a2.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                mi9Var.c2 = ConnectionsManager.getInstance(mi9Var.S1).sendRequest(tL_messages_composeRichMessageWithAI, new o35(mi9Var, (byte) 26));
                                hl.u1(nu3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, rwe.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W1 = frameLayout2;
        on9 on9Var = new on9(i, trbVar, context);
        this.X1 = on9Var;
        on9Var.setPadding(hl.M(14.0f), hl.M(12.0f), hl.M(14.0f), hl.M(12.0f));
        int M = hl.M(12.0f);
        int i4 = xrb.d6;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i4, trbVar));
        rsb M2 = vsb.M(i4);
        on9Var.setBackground(b0);
        vsb.j(on9Var, b0, M2, null, trbVar);
        frameLayout2.addView(on9Var, rwe.c(-2.0f, -1));
        frameLayout2.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Y1 = frameLayout3;
        nu3 nu3Var = new nu3(context, xd6.M0(2131754043, null), true, false, ef7.s1(i).l4.c0.f(), trbVar);
        this.Z1 = nu3Var;
        mu3 mu3Var = nu3Var.d;
        mu3Var.setImeOptions(6);
        mu3Var.setMaxLines(5);
        ShapeDrawable b02 = xrb.b0(hl.M(20.0f), xrb.v0(i4, trbVar));
        rsb M3 = vsb.M(i4);
        nu3Var.setBackground(b02);
        vsb.j(nu3Var, b02, M3, null, trbVar);
        mu3Var.addTextChangedListener(new li9(this));
        frameLayout3.addView(nu3Var, rwe.c(-2.0f, -1));
        frameLayout3.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        d51 i5 = irb.i(24, trbVar, context, true);
        this.a2 = i5;
        i5.i(xd6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final mi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mi9 mi9Var = this.b;
                switch (b) {
                    case 0:
                        mi9Var.dismiss();
                        return;
                    default:
                        nu3 nu3Var2 = mi9Var.Z1;
                        if (!mi9Var.b2) {
                            TL_iv.RichMessage richMessage = mi9Var.d2;
                            if (richMessage != null) {
                                ngc ngcVar2 = mi9Var.T1;
                                if (ngcVar2 != null) {
                                    ngcVar2.a(richMessage);
                                }
                                mi9Var.dismiss();
                                return;
                            }
                            String trim = nu3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                mi9Var.b2 = true;
                                mi9Var.a2.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                mi9Var.c2 = ConnectionsManager.getInstance(mi9Var.S1).sendRequest(tL_messages_composeRichMessageWithAI, new o35(mi9Var, (byte) 26));
                                hl.u1(nu3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, rwe.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.u0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.u0;
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.n1.setItemAnimator(lc3Var);
        ra9 ra9Var = this.n1;
        int i6 = this.u0;
        ra9Var.setPadding(i6, 0, i6, hl.M(72.0f));
        this.n1.setClipToPadding(false);
        this.U1.O(false);
        Z0();
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.S1, 0, true, new wl8(this, (byte) 12), this.J0);
        this.U1 = jdcVar;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131754045, null);
    }

    public final void Z0() {
        TL_iv.RichMessage richMessage = this.d2;
        d51 d51Var = this.a2;
        if (richMessage != null) {
            d51Var.setEnabled(true);
        } else {
            d51Var.setEnabled(!TextUtils.isEmpty(this.Z1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.c2 != 0) {
            ConnectionsManager.getInstance(this.S1).cancelRequest(this.c2, true);
            this.c2 = 0;
        }
        hl.u1(this.Z1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        hl.e3(new j99(this, (byte) 5), 200L);
    }
}
