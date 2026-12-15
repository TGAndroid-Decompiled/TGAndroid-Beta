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
public final class tn9 extends wz0 {
    public final int O1;
    public final cnc P1;
    public vjc Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final xs9 T1;
    public final FrameLayout U1;
    public final ax3 V1;
    public final o61 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public tn9(int i, cyb cybVar, cnc cncVar, Context context) {
        super(context, null, true, false, cybVar);
        this.O1 = i;
        this.P1 = cncVar;
        int i2 = gyb.U6;
        p0(i2);
        I(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i3 = gyb.A6;
        izb.X(textView, i3, cybVar);
        textView.setGravity(19);
        frameLayout.addView(textView, l3f.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = bm.M(-8.0f);
        ImageView k = jo4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        izb.s(k, i3, cybVar, PorterDuff.Mode.SRC_IN);
        v9f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final tn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tn9 tn9Var = this.b;
                switch (b) {
                    case 0:
                        tn9Var.dismiss();
                        return;
                    default:
                        ax3 ax3Var = tn9Var.V1;
                        if (!tn9Var.X1) {
                            TL_iv.RichMessage richMessage = tn9Var.Z1;
                            if (richMessage != null) {
                                cnc cncVar2 = tn9Var.P1;
                                if (cncVar2 != null) {
                                    cncVar2.a(richMessage);
                                }
                                tn9Var.dismiss();
                                return;
                            }
                            String trim = ax3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                tn9Var.X1 = true;
                                tn9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                tn9Var.Y1 = ConnectionsManager.getInstance(tn9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new u75(tn9Var, (byte) 27));
                                bm.w1(ax3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, l3f.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        xs9 xs9Var = new xs9(i, cybVar, context);
        this.T1 = xs9Var;
        xs9Var.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
        int M = bm.M(12.0f);
        int i4 = gyb.X5;
        ShapeDrawable Y = gyb.Y(M, gyb.u0(i4, cybVar));
        ezb M2 = izb.M(i4);
        xs9Var.setBackground(Y);
        izb.j(xs9Var, Y, M2, null, cybVar);
        frameLayout2.addView(xs9Var, l3f.c(-2.0f, -1));
        frameLayout2.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        ax3 ax3Var = new ax3(context, ki6.M0(2131754043, null), true, false, oj7.s1(i).n4.e0.f(), cybVar);
        this.V1 = ax3Var;
        zw3 zw3Var = ax3Var.d;
        zw3Var.setImeOptions(6);
        zw3Var.setMaxLines(5);
        ShapeDrawable Y2 = gyb.Y(bm.M(20.0f), gyb.u0(i4, cybVar));
        ezb M3 = izb.M(i4);
        ax3Var.setBackground(Y2);
        izb.j(ax3Var, Y2, M3, null, cybVar);
        zw3Var.addTextChangedListener(new sn9(this));
        frameLayout3.addView(ax3Var, l3f.c(-2.0f, -1));
        frameLayout3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        o61 i5 = n4c.i(24, cybVar, context, true);
        this.W1 = i5;
        i5.i(ki6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final tn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tn9 tn9Var = this.b;
                switch (b) {
                    case 0:
                        tn9Var.dismiss();
                        return;
                    default:
                        ax3 ax3Var2 = tn9Var.V1;
                        if (!tn9Var.X1) {
                            TL_iv.RichMessage richMessage = tn9Var.Z1;
                            if (richMessage != null) {
                                cnc cncVar2 = tn9Var.P1;
                                if (cncVar2 != null) {
                                    cncVar2.a(richMessage);
                                }
                                tn9Var.dismiss();
                                return;
                            }
                            String trim = ax3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                tn9Var.X1 = true;
                                tn9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                tn9Var.Y1 = ConnectionsManager.getInstance(tn9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new u75(tn9Var, (byte) 27));
                                bm.w1(ax3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, l3f.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.s0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.s0;
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        gg9 gg9Var = this.j1;
        int i6 = this.s0;
        gg9Var.setPadding(i6, 0, i6, bm.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        T0();
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.O1, 0, true, new ir8(this, (byte) 13), this.H0);
        this.Q1 = vjcVar;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        return ki6.M0(2131754045, null);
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
        bm.g3(new j49(this, (byte) 21), 200L);
    }
}
