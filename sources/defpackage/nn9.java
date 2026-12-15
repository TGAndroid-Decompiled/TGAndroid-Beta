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
public final class nn9 extends wz0 {
    public final int O1;
    public final qmc P1;
    public kjc Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final rs9 T1;
    public final FrameLayout U1;
    public final xw3 V1;
    public final o61 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public nn9(int i, rxb rxbVar, qmc qmcVar, Context context) {
        super(context, null, true, false, rxbVar);
        this.O1 = i;
        this.P1 = qmcVar;
        int i2 = vxb.U6;
        p0(i2);
        I(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i3 = vxb.A6;
        xyb.X(textView, i3, rxbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, x2f.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = bm.M(-8.0f);
        ImageView k = go4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        xyb.s(k, i3, rxbVar, PorterDuff.Mode.SRC_IN);
        h9f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final nn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nn9 nn9Var = this.b;
                switch (b) {
                    case 0:
                        nn9Var.dismiss();
                        return;
                    default:
                        xw3 xw3Var = nn9Var.V1;
                        if (!nn9Var.X1) {
                            TL_iv.RichMessage richMessage = nn9Var.Z1;
                            if (richMessage != null) {
                                qmc qmcVar2 = nn9Var.P1;
                                if (qmcVar2 != null) {
                                    qmcVar2.a(richMessage);
                                }
                                nn9Var.dismiss();
                                return;
                            }
                            String trim = xw3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                nn9Var.X1 = true;
                                nn9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                nn9Var.Y1 = ConnectionsManager.getInstance(nn9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new p75(nn9Var, (byte) 27));
                                bm.w1(xw3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, x2f.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        rs9 rs9Var = new rs9(i, rxbVar, context);
        this.T1 = rs9Var;
        rs9Var.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
        int M = bm.M(12.0f);
        int i4 = vxb.X5;
        ShapeDrawable Y = vxb.Y(M, vxb.u0(i4, rxbVar));
        tyb M2 = xyb.M(i4);
        rs9Var.setBackground(Y);
        xyb.j(rs9Var, Y, M2, null, rxbVar);
        frameLayout2.addView(rs9Var, x2f.c(-2.0f, -1));
        frameLayout2.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        xw3 xw3Var = new xw3(context, fi6.M0(2131754043, null), true, false, ij7.s1(i).n4.e0.f(), rxbVar);
        this.V1 = xw3Var;
        ww3 ww3Var = xw3Var.d;
        ww3Var.setImeOptions(6);
        ww3Var.setMaxLines(5);
        ShapeDrawable Y2 = vxb.Y(bm.M(20.0f), vxb.u0(i4, rxbVar));
        tyb M3 = xyb.M(i4);
        xw3Var.setBackground(Y2);
        xyb.j(xw3Var, Y2, M3, null, rxbVar);
        ww3Var.addTextChangedListener(new mn9(this));
        frameLayout3.addView(xw3Var, x2f.c(-2.0f, -1));
        frameLayout3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        o61 i5 = c4c.i(24, rxbVar, context, true);
        this.W1 = i5;
        i5.i(fi6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final nn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nn9 nn9Var = this.b;
                switch (b) {
                    case 0:
                        nn9Var.dismiss();
                        return;
                    default:
                        xw3 xw3Var2 = nn9Var.V1;
                        if (!nn9Var.X1) {
                            TL_iv.RichMessage richMessage = nn9Var.Z1;
                            if (richMessage != null) {
                                qmc qmcVar2 = nn9Var.P1;
                                if (qmcVar2 != null) {
                                    qmcVar2.a(richMessage);
                                }
                                nn9Var.dismiss();
                                return;
                            }
                            String trim = xw3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                nn9Var.X1 = true;
                                nn9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                nn9Var.Y1 = ConnectionsManager.getInstance(nn9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new p75(nn9Var, (byte) 27));
                                bm.w1(xw3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, x2f.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.s0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.s0;
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        ag9 ag9Var = this.j1;
        int i6 = this.s0;
        ag9Var.setPadding(i6, 0, i6, bm.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        T0();
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(ag9Var, getContext(), this.O1, 0, true, new cr8(this, (byte) 13), this.H0);
        this.Q1 = kjcVar;
        return kjcVar;
    }

    @Override
    public final CharSequence E0() {
        return fi6.M0(2131754045, null);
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
        bm.g3(new f49(this, (byte) 20), 200L);
    }
}
