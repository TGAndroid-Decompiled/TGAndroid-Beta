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
public final class nj9 extends zy0 {
    public final int O1;
    public final phc P1;
    public lec Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final oo9 T1;
    public final FrameLayout U1;
    public final hv3 V1;
    public final o51 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public nj9(int i, vsb vsbVar, phc phcVar, Context context) {
        super(context, null, true, false, vsbVar);
        this.O1 = i;
        this.P1 = phcVar;
        int i2 = zsb.a7;
        p0(i2);
        I(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i3 = zsb.G6;
        xtb.X(textView, i3, vsbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, rxe.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = gl.M(-8.0f);
        ImageView k = nf4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        xtb.s(k, i3, vsbVar, PorterDuff.Mode.SRC_IN);
        c4f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final nj9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nj9 nj9Var = this.b;
                switch (b) {
                    case 0:
                        nj9Var.dismiss();
                        return;
                    default:
                        hv3 hv3Var = nj9Var.V1;
                        if (!nj9Var.X1) {
                            TL_iv.RichMessage richMessage = nj9Var.Z1;
                            if (richMessage != null) {
                                phc phcVar2 = nj9Var.P1;
                                if (phcVar2 != null) {
                                    phcVar2.a(richMessage);
                                }
                                nj9Var.dismiss();
                                return;
                            }
                            String trim = hv3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                nj9Var.X1 = true;
                                nj9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                nj9Var.Y1 = ConnectionsManager.getInstance(nj9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new l45(nj9Var, (byte) 26));
                                gl.u1(hv3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, rxe.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        oo9 oo9Var = new oo9(i, vsbVar, context);
        this.T1 = oo9Var;
        oo9Var.setPadding(gl.M(14.0f), gl.M(12.0f), gl.M(14.0f), gl.M(12.0f));
        int M = gl.M(12.0f);
        int i4 = zsb.d6;
        ShapeDrawable b0 = zsb.b0(M, zsb.v0(i4, vsbVar));
        ttb M2 = xtb.M(i4);
        oo9Var.setBackground(b0);
        xtb.j(oo9Var, b0, M2, null, vsbVar);
        frameLayout2.addView(oo9Var, rxe.c(-2.0f, -1));
        frameLayout2.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        hv3 hv3Var = new hv3(context, ue6.M0(2131754043, null), true, false, fg7.s1(i).l4.c0.f(), vsbVar);
        this.V1 = hv3Var;
        gv3 gv3Var = hv3Var.d;
        gv3Var.setImeOptions(6);
        gv3Var.setMaxLines(5);
        ShapeDrawable b02 = zsb.b0(gl.M(20.0f), zsb.v0(i4, vsbVar));
        ttb M3 = xtb.M(i4);
        hv3Var.setBackground(b02);
        xtb.j(hv3Var, b02, M3, null, vsbVar);
        gv3Var.addTextChangedListener(new mj9(this));
        frameLayout3.addView(hv3Var, rxe.c(-2.0f, -1));
        frameLayout3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        o51 i5 = ksb.i(24, vsbVar, context, true);
        this.W1 = i5;
        i5.i(ue6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final nj9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nj9 nj9Var = this.b;
                switch (b) {
                    case 0:
                        nj9Var.dismiss();
                        return;
                    default:
                        hv3 hv3Var2 = nj9Var.V1;
                        if (!nj9Var.X1) {
                            TL_iv.RichMessage richMessage = nj9Var.Z1;
                            if (richMessage != null) {
                                phc phcVar2 = nj9Var.P1;
                                if (phcVar2 != null) {
                                    phcVar2.a(richMessage);
                                }
                                nj9Var.dismiss();
                                return;
                            }
                            String trim = hv3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                nj9Var.X1 = true;
                                nj9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                nj9Var.Y1 = ConnectionsManager.getInstance(nj9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new l45(nj9Var, (byte) 26));
                                gl.u1(hv3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, rxe.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.s0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.s0;
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        qb9 qb9Var = this.j1;
        int i6 = this.s0;
        qb9Var.setPadding(i6, 0, i6, gl.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        T0();
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        lec lecVar = new lec(qb9Var, getContext(), this.O1, 0, true, new ym8(this, (byte) 12), this.H0);
        this.Q1 = lecVar;
        return lecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131754045, null);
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
        gl.e3(new r89(this, (byte) 9), 200L);
    }
}
