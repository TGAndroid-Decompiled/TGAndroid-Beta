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
public final class qj9 extends zy0 {
    public final int O1;
    public final shc P1;
    public oec Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final ro9 T1;
    public final FrameLayout U1;
    public final iv3 V1;
    public final o51 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public qj9(int i, ysb ysbVar, shc shcVar, Context context) {
        super(context, null, true, false, ysbVar);
        this.O1 = i;
        this.P1 = shcVar;
        int i2 = ctb.a7;
        p0(i2);
        I(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i3 = ctb.G6;
        aub.X(textView, i3, ysbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, uxe.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = gl.M(-8.0f);
        ImageView k = of4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        aub.s(k, i3, ysbVar, PorterDuff.Mode.SRC_IN);
        f4f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final qj9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qj9 qj9Var = this.b;
                switch (b) {
                    case 0:
                        qj9Var.dismiss();
                        return;
                    default:
                        iv3 iv3Var = qj9Var.V1;
                        if (!qj9Var.X1) {
                            TL_iv.RichMessage richMessage = qj9Var.Z1;
                            if (richMessage != null) {
                                shc shcVar2 = qj9Var.P1;
                                if (shcVar2 != null) {
                                    shcVar2.a(richMessage);
                                }
                                qj9Var.dismiss();
                                return;
                            }
                            String trim = iv3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                qj9Var.X1 = true;
                                qj9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                qj9Var.Y1 = ConnectionsManager.getInstance(qj9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new m45(qj9Var, (byte) 26));
                                gl.u1(iv3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, uxe.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        ro9 ro9Var = new ro9(i, ysbVar, context);
        this.T1 = ro9Var;
        ro9Var.setPadding(gl.M(14.0f), gl.M(12.0f), gl.M(14.0f), gl.M(12.0f));
        int M = gl.M(12.0f);
        int i4 = ctb.d6;
        ShapeDrawable b0 = ctb.b0(M, ctb.v0(i4, ysbVar));
        wtb M2 = aub.M(i4);
        ro9Var.setBackground(b0);
        aub.j(ro9Var, b0, M2, null, ysbVar);
        frameLayout2.addView(ro9Var, uxe.c(-2.0f, -1));
        frameLayout2.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        iv3 iv3Var = new iv3(context, ve6.M0(2131754043, null), true, false, fg7.s1(i).l4.c0.f(), ysbVar);
        this.V1 = iv3Var;
        hv3 hv3Var = iv3Var.d;
        hv3Var.setImeOptions(6);
        hv3Var.setMaxLines(5);
        ShapeDrawable b02 = ctb.b0(gl.M(20.0f), ctb.v0(i4, ysbVar));
        wtb M3 = aub.M(i4);
        iv3Var.setBackground(b02);
        aub.j(iv3Var, b02, M3, null, ysbVar);
        hv3Var.addTextChangedListener(new pj9(this));
        frameLayout3.addView(iv3Var, uxe.c(-2.0f, -1));
        frameLayout3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        o51 i5 = nsb.i(24, ysbVar, context, true);
        this.W1 = i5;
        i5.i(ve6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final qj9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qj9 qj9Var = this.b;
                switch (b) {
                    case 0:
                        qj9Var.dismiss();
                        return;
                    default:
                        iv3 iv3Var2 = qj9Var.V1;
                        if (!qj9Var.X1) {
                            TL_iv.RichMessage richMessage = qj9Var.Z1;
                            if (richMessage != null) {
                                shc shcVar2 = qj9Var.P1;
                                if (shcVar2 != null) {
                                    shcVar2.a(richMessage);
                                }
                                qj9Var.dismiss();
                                return;
                            }
                            String trim = iv3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                qj9Var.X1 = true;
                                qj9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                qj9Var.Y1 = ConnectionsManager.getInstance(qj9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new m45(qj9Var, (byte) 26));
                                gl.u1(iv3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, uxe.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.s0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.s0;
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        tb9 tb9Var = this.j1;
        int i6 = this.s0;
        tb9Var.setPadding(i6, 0, i6, gl.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        T0();
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(tb9Var, getContext(), this.O1, 0, true, new bn8(this, (byte) 12), this.H0);
        this.Q1 = oecVar;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        return ve6.M0(2131754045, null);
    }

    public final void T0() {
        TL_iv.RichMessage richMessage = this.Z1;
        o51 o51Var = this.W1;
        if (richMessage != null) {
            o51Var.setEnabled(true);
        } else {
            o51Var.setEnabled(!TextUtils.isEmpty(this.V1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.Y1 != 0) {
            ConnectionsManager.getInstance(this.O1).cancelRequest(this.Y1, true);
            this.Y1 = 0;
        }
        gl.u1(this.V1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new ba9(this, (byte) 7), 200L);
    }
}
