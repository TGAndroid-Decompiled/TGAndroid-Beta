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
public final class qn9 extends wz0 {
    public final int O1;
    public final xmc P1;
    public rjc Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final us9 T1;
    public final FrameLayout U1;
    public final zw3 V1;
    public final o61 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public qn9(int i, yxb yxbVar, xmc xmcVar, Context context) {
        super(context, null, true, false, yxbVar);
        this.O1 = i;
        this.P1 = xmcVar;
        int i2 = cyb.U6;
        p0(i2);
        I(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(hi6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i3 = cyb.A6;
        ezb.X(textView, i3, yxbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, h3f.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = bm.M(-8.0f);
        ImageView k = io4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(k, i3, yxbVar, PorterDuff.Mode.SRC_IN);
        r9f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final qn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qn9 qn9Var = this.b;
                switch (b) {
                    case 0:
                        qn9Var.dismiss();
                        return;
                    default:
                        zw3 zw3Var = qn9Var.V1;
                        if (!qn9Var.X1) {
                            TL_iv.RichMessage richMessage = qn9Var.Z1;
                            if (richMessage != null) {
                                xmc xmcVar2 = qn9Var.P1;
                                if (xmcVar2 != null) {
                                    xmcVar2.a(richMessage);
                                }
                                qn9Var.dismiss();
                                return;
                            }
                            String trim = zw3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                qn9Var.X1 = true;
                                qn9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                qn9Var.Y1 = ConnectionsManager.getInstance(qn9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new r75(qn9Var, (byte) 27));
                                bm.w1(zw3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, h3f.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        us9 us9Var = new us9(i, yxbVar, context);
        this.T1 = us9Var;
        us9Var.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
        int M = bm.M(12.0f);
        int i4 = cyb.X5;
        ShapeDrawable Y = cyb.Y(M, cyb.u0(i4, yxbVar));
        azb M2 = ezb.M(i4);
        us9Var.setBackground(Y);
        ezb.j(us9Var, Y, M2, null, yxbVar);
        frameLayout2.addView(us9Var, h3f.c(-2.0f, -1));
        frameLayout2.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        zw3 zw3Var = new zw3(context, hi6.M0(2131754043, null), true, false, lj7.s1(i).n4.e0.f(), yxbVar);
        this.V1 = zw3Var;
        yw3 yw3Var = zw3Var.d;
        yw3Var.setImeOptions(6);
        yw3Var.setMaxLines(5);
        ShapeDrawable Y2 = cyb.Y(bm.M(20.0f), cyb.u0(i4, yxbVar));
        azb M3 = ezb.M(i4);
        zw3Var.setBackground(Y2);
        ezb.j(zw3Var, Y2, M3, null, yxbVar);
        yw3Var.addTextChangedListener(new pn9(this));
        frameLayout3.addView(zw3Var, h3f.c(-2.0f, -1));
        frameLayout3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        o61 i5 = j4c.i(24, yxbVar, context, true);
        this.W1 = i5;
        i5.i(hi6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final qn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qn9 qn9Var = this.b;
                switch (b) {
                    case 0:
                        qn9Var.dismiss();
                        return;
                    default:
                        zw3 zw3Var2 = qn9Var.V1;
                        if (!qn9Var.X1) {
                            TL_iv.RichMessage richMessage = qn9Var.Z1;
                            if (richMessage != null) {
                                xmc xmcVar2 = qn9Var.P1;
                                if (xmcVar2 != null) {
                                    xmcVar2.a(richMessage);
                                }
                                qn9Var.dismiss();
                                return;
                            }
                            String trim = zw3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                qn9Var.X1 = true;
                                qn9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                qn9Var.Y1 = ConnectionsManager.getInstance(qn9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new r75(qn9Var, (byte) 27));
                                bm.w1(zw3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, h3f.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.s0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.s0;
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        dg9 dg9Var = this.j1;
        int i6 = this.s0;
        dg9Var.setPadding(i6, 0, i6, bm.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        T0();
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(dg9Var, getContext(), this.O1, 0, true, new fr8(this, (byte) 13), this.H0);
        this.Q1 = rjcVar;
        return rjcVar;
    }

    @Override
    public final CharSequence E0() {
        return hi6.M0(2131754045, null);
    }

    public final void T0() {
        TL_iv.RichMessage richMessage = this.Z1;
        o61 o61Var = this.W1;
        if (richMessage != null) {
            o61Var.setEnabled(true);
        } else {
            o61Var.setEnabled(!TextUtils.isEmpty(this.V1.d.getText().toString().trim()));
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
        bm.g3(new i49(this, (byte) 20), 200L);
    }
}
