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
public final class fk9 extends lz0 {
    public final int O1;
    public final pic P1;
    public kfc Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final ip9 T1;
    public final FrameLayout U1;
    public final bw3 V1;
    public final a61 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public fk9(int i, rtb rtbVar, pic picVar, Context context) {
        super(context, null, true, false, rtbVar);
        this.O1 = i;
        this.P1 = picVar;
        int i2 = wtb.a7;
        p0(i2);
        I(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(of6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        int i3 = wtb.G6;
        uub.X(textView, i3, rtbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, sye.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = ol.M(-8.0f);
        ImageView k = ig4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(k, i3, rtbVar, PorterDuff.Mode.SRC_IN);
        d5f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final fk9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fk9 fk9Var = this.b;
                switch (b) {
                    case 0:
                        fk9Var.dismiss();
                        return;
                    default:
                        bw3 bw3Var = fk9Var.V1;
                        if (!fk9Var.X1) {
                            TL_iv.RichMessage richMessage = fk9Var.Z1;
                            if (richMessage != null) {
                                pic picVar2 = fk9Var.P1;
                                if (picVar2 != null) {
                                    picVar2.a(richMessage);
                                }
                                fk9Var.dismiss();
                                return;
                            }
                            String trim = bw3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                fk9Var.X1 = true;
                                fk9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                fk9Var.Y1 = ConnectionsManager.getInstance(fk9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new f55(fk9Var, (byte) 26));
                                ol.u1(bw3Var.d);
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
        ip9 ip9Var = new ip9(i, rtbVar, context);
        this.T1 = ip9Var;
        ip9Var.setPadding(ol.M(14.0f), ol.M(12.0f), ol.M(14.0f), ol.M(12.0f));
        int M = ol.M(12.0f);
        int i4 = wtb.d6;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i4, rtbVar));
        qub M2 = uub.M(i4);
        ip9Var.setBackground(b0);
        uub.j(ip9Var, b0, M2, null, rtbVar);
        frameLayout2.addView(ip9Var, sye.c(-2.0f, -1));
        frameLayout2.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        bw3 bw3Var = new bw3(context, of6.M0(2131754043, null), true, false, yg7.s1(i).l4.d0.f(), rtbVar);
        this.V1 = bw3Var;
        aw3 aw3Var = bw3Var.d;
        aw3Var.setImeOptions(6);
        aw3Var.setMaxLines(5);
        ShapeDrawable b02 = wtb.b0(ol.M(20.0f), wtb.v0(i4, rtbVar));
        qub M3 = uub.M(i4);
        bw3Var.setBackground(b02);
        uub.j(bw3Var, b02, M3, null, rtbVar);
        aw3Var.addTextChangedListener(new ek9(this));
        frameLayout3.addView(bw3Var, sye.c(-2.0f, -1));
        frameLayout3.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        a61 i5 = ttb.i(24, rtbVar, context, true);
        this.W1 = i5;
        i5.i(of6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final fk9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fk9 fk9Var = this.b;
                switch (b) {
                    case 0:
                        fk9Var.dismiss();
                        return;
                    default:
                        bw3 bw3Var2 = fk9Var.V1;
                        if (!fk9Var.X1) {
                            TL_iv.RichMessage richMessage = fk9Var.Z1;
                            if (richMessage != null) {
                                pic picVar2 = fk9Var.P1;
                                if (picVar2 != null) {
                                    picVar2.a(richMessage);
                                }
                                fk9Var.dismiss();
                                return;
                            }
                            String trim = bw3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                fk9Var.X1 = true;
                                fk9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                fk9Var.Y1 = ConnectionsManager.getInstance(fk9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new f55(fk9Var, (byte) 26));
                                ol.u1(bw3Var2.d);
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
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        lc9 lc9Var = this.j1;
        int i6 = this.s0;
        lc9Var.setPadding(i6, 0, i6, ol.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        T0();
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.O1, 0, true, new qn8(this, (byte) 12), this.H0);
        this.Q1 = kfcVar;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        return of6.M0(2131754045, null);
    }

    public final void T0() {
        TL_iv.RichMessage richMessage = this.Z1;
        a61 a61Var = this.W1;
        if (richMessage != null) {
            a61Var.setEnabled(true);
        } else {
            a61Var.setEnabled(!TextUtils.isEmpty(this.V1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.Y1 != 0) {
            ConnectionsManager.getInstance(this.O1).cancelRequest(this.Y1, true);
            this.Y1 = 0;
        }
        ol.u1(this.V1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        ol.e3(new ta9(this, (byte) 8), 200L);
    }
}
