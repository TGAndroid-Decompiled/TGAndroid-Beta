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
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tlgen.TLMethod_messages_composeRichMessageWithAI;
import org.telegram.ui.ActionBar.e;
public final class pp9 extends sz0 {
    public final int O1;
    public final cqc P1;
    public jmc Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final su9 T1;
    public final FrameLayout U1;
    public final bx3 V1;
    public final l61 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public pp9(int i, k0c k0cVar, cqc cqcVar, Context context) {
        super(context, (e) null, true, false, k0cVar);
        this.O1 = i;
        this.P1 = cqcVar;
        int i2 = p0c.U6;
        q0(i2);
        H(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i3 = p0c.A6;
        r1c.X(textView, i3, k0cVar);
        textView.setGravity(19);
        frameLayout.addView(textView, n6f.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = bm.M(-8.0f);
        ImageView k = ho4.k(context, 2131231277);
        k.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(k, i3, k0cVar, PorterDuff.Mode.SRC_IN);
        bdf.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final pp9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pp9 pp9Var = this.b;
                switch (b) {
                    case 0:
                        pp9Var.dismiss();
                        return;
                    default:
                        bx3 bx3Var = pp9Var.V1;
                        if (!pp9Var.X1) {
                            TL_iv.RichMessage richMessage = pp9Var.Z1;
                            if (richMessage != null) {
                                cqc cqcVar2 = pp9Var.P1;
                                if (cqcVar2 != null) {
                                    cqcVar2.a(richMessage);
                                }
                                pp9Var.dismiss();
                                return;
                            }
                            String trim = bx3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                pp9Var.X1 = true;
                                pp9Var.W1.setLoading(true);
                                TLMethod_messages_composeRichMessageWithAI tLMethod_messages_composeRichMessageWithAI = new TLMethod_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tLMethod_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                pp9Var.Y1 = ConnectionsManager.getInstance(pp9Var.O1).sendRequest(tLMethod_messages_composeRichMessageWithAI, new ef5(pp9Var, (byte) 25));
                                bm.x1(bx3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, n6f.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        su9 su9Var = new su9(i, k0cVar, context);
        this.T1 = su9Var;
        su9Var.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
        int M = bm.M(12.0f);
        int i4 = p0c.X5;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i4, k0cVar));
        n1c M2 = r1c.M(i4);
        su9Var.setBackground(Z);
        r1c.j(su9Var, Z, M2, null, k0cVar);
        frameLayout2.addView(su9Var, n6f.c(-2.0f, -1));
        frameLayout2.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        bx3 bx3Var = new bx3(context, wi6.M0(2131754043, null), true, false, pk7.u1(i).n4.j0.f(), k0cVar);
        this.V1 = bx3Var;
        ax3 ax3Var = bx3Var.d;
        ax3Var.setImeOptions(6);
        ax3Var.setMaxLines(5);
        ShapeDrawable Z2 = p0c.Z(bm.M(20.0f), p0c.u0(i4, k0cVar));
        n1c M3 = r1c.M(i4);
        bx3Var.setBackground(Z2);
        r1c.j(bx3Var, Z2, M3, null, k0cVar);
        ax3Var.addTextChangedListener(new op9(this));
        frameLayout3.addView(bx3Var, n6f.c(-2.0f, -1));
        frameLayout3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        l61 i5 = m0c.i(24, k0cVar, context, true);
        this.W1 = i5;
        i5.i(wi6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final pp9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pp9 pp9Var = this.b;
                switch (b) {
                    case 0:
                        pp9Var.dismiss();
                        return;
                    default:
                        bx3 bx3Var2 = pp9Var.V1;
                        if (!pp9Var.X1) {
                            TL_iv.RichMessage richMessage = pp9Var.Z1;
                            if (richMessage != null) {
                                cqc cqcVar2 = pp9Var.P1;
                                if (cqcVar2 != null) {
                                    cqcVar2.a(richMessage);
                                }
                                pp9Var.dismiss();
                                return;
                            }
                            String trim = bx3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                pp9Var.X1 = true;
                                pp9Var.W1.setLoading(true);
                                TLMethod_messages_composeRichMessageWithAI tLMethod_messages_composeRichMessageWithAI = new TLMethod_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tLMethod_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                pp9Var.Y1 = ConnectionsManager.getInstance(pp9Var.O1).sendRequest(tLMethod_messages_composeRichMessageWithAI, new ef5(pp9Var, (byte) 25));
                                bm.x1(bx3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, n6f.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.s0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.s0;
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        bi9 bi9Var = this.j1;
        int i6 = this.s0;
        bi9Var.setPadding(i6, 0, i6, bm.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        U0();
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.O1, 0, true, new ys8(this, (byte) 13), this.H0);
        this.Q1 = jmcVar;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131754045, null);
    }

    public final void U0() {
        TL_iv.RichMessage richMessage = this.Z1;
        l61 l61Var = this.W1;
        if (richMessage != null) {
            l61Var.setEnabled(true);
        } else {
            l61Var.setEnabled(!TextUtils.isEmpty(this.V1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.Y1 != 0) {
            ConnectionsManager.getInstance(this.O1).cancelRequest(this.Y1, true);
            this.Y1 = 0;
        }
        bm.x1(this.V1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        bm.h3(new j69(this, (byte) 20), 200L);
    }
}
