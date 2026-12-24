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
public final class jw9 extends k11 {
    public final int R1;
    public final kyc S1;
    public suc T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final l1a W1;
    public final FrameLayout X1;
    public final v04 Y1;
    public final f81 Z1;
    public boolean a2;
    public int b2;
    public TL_iv.RichMessage c2;

    public jw9(int i, h8c h8cVar, kyc kycVar, Context context) {
        super(context, (e) null, true, false, h8cVar);
        this.R1 = i;
        this.S1 = kycVar;
        int i2 = l8c.U6;
        p0(i2);
        H(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131754013, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        int i3 = l8c.A6;
        n9c.X(textView, i3, h8cVar);
        textView.setGravity(19);
        frameLayout.addView(textView, mgf.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.B1 = cn.M(-8.0f);
        ImageView l = rl4.l(context, 2131231278);
        l.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(l, i3, h8cVar, PorterDuff.Mode.SRC_IN);
        anf.a(l);
        l.setOnClickListener(new View.OnClickListener(this) {
            public final jw9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jw9 jw9Var = this.b;
                switch (b) {
                    case 0:
                        jw9Var.dismiss();
                        return;
                    default:
                        v04 v04Var = jw9Var.Y1;
                        if (!jw9Var.a2) {
                            TL_iv.RichMessage richMessage = jw9Var.c2;
                            if (richMessage != null) {
                                kyc kycVar2 = jw9Var.S1;
                                if (kycVar2 != null) {
                                    kycVar2.a(richMessage);
                                }
                                jw9Var.dismiss();
                                return;
                            }
                            String trim = v04Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                jw9Var.a2 = true;
                                jw9Var.Z1.setLoading(true);
                                TLMethod_messages_composeRichMessageWithAI tLMethod_messages_composeRichMessageWithAI = new TLMethod_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tLMethod_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                jw9Var.b2 = ConnectionsManager.getInstance(jw9Var.R1).sendRequest(tLMethod_messages_composeRichMessageWithAI, new uk5(jw9Var, (byte) 25));
                                cn.x1(v04Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(l, mgf.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V1 = frameLayout2;
        l1a l1aVar = new l1a(i, h8cVar, context);
        this.W1 = l1aVar;
        l1aVar.setPadding(cn.M(14.0f), cn.M(12.0f), cn.M(14.0f), cn.M(12.0f));
        int M = cn.M(12.0f);
        int i4 = l8c.X5;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i4, h8cVar));
        j9c M2 = n9c.M(i4);
        l1aVar.setBackground(Z);
        n9c.j(l1aVar, Z, M2, null, h8cVar);
        frameLayout2.addView(l1aVar, mgf.c(-2.0f, -1));
        frameLayout2.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        v04 v04Var = new v04(context, xo6.M0(2131754011, null), true, false, pq7.v1(i).r4.j0.f(), h8cVar);
        this.Y1 = v04Var;
        u04 u04Var = v04Var.d;
        u04Var.setImeOptions(6);
        u04Var.setMaxLines(5);
        ShapeDrawable Z2 = l8c.Z(cn.M(20.0f), l8c.u0(i4, h8cVar));
        j9c M3 = n9c.M(i4);
        v04Var.setBackground(Z2);
        n9c.j(v04Var, Z2, M3, null, h8cVar);
        u04Var.addTextChangedListener(new iw9(this));
        frameLayout3.addView(v04Var, mgf.c(-2.0f, -1));
        frameLayout3.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        f81 g = xyb.g(24, h8cVar, context, true);
        this.Z1 = g;
        g.i(xo6.M0(2131754012, null), false, true);
        g.setOnClickListener(new View.OnClickListener(this) {
            public final jw9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jw9 jw9Var = this.b;
                switch (b) {
                    case 0:
                        jw9Var.dismiss();
                        return;
                    default:
                        v04 v04Var2 = jw9Var.Y1;
                        if (!jw9Var.a2) {
                            TL_iv.RichMessage richMessage = jw9Var.c2;
                            if (richMessage != null) {
                                kyc kycVar2 = jw9Var.S1;
                                if (kycVar2 != null) {
                                    kycVar2.a(richMessage);
                                }
                                jw9Var.dismiss();
                                return;
                            }
                            String trim = v04Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                jw9Var.a2 = true;
                                jw9Var.Z1.setLoading(true);
                                TLMethod_messages_composeRichMessageWithAI tLMethod_messages_composeRichMessageWithAI = new TLMethod_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tLMethod_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                jw9Var.b2 = ConnectionsManager.getInstance(jw9Var.R1).sendRequest(tLMethod_messages_composeRichMessageWithAI, new uk5(jw9Var, (byte) 25));
                                cn.x1(v04Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(g, mgf.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) g.getLayoutParams()).leftMargin += this.v0;
        ((ViewGroup.MarginLayoutParams) g.getLayoutParams()).rightMargin += this.v0;
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        uo9 uo9Var = this.m1;
        int i5 = this.v0;
        uo9Var.setPadding(i5, 0, i5, cn.M(72.0f));
        this.m1.setClipToPadding(false);
        this.T1.O(false);
        U0();
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.R1, 0, true, new mz8(this, (byte) 13), this.K0);
        this.T1 = sucVar;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131754013, null);
    }

    public final void U0() {
        TL_iv.RichMessage richMessage = this.c2;
        f81 f81Var = this.Z1;
        if (richMessage != null) {
            f81Var.setEnabled(true);
        } else {
            f81Var.setEnabled(!TextUtils.isEmpty(this.Y1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.b2 != 0) {
            ConnectionsManager.getInstance(this.R1).cancelRequest(this.b2, true);
            this.b2 = 0;
        }
        cn.x1(this.Y1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        cn.h3(new h99(this, (byte) 27), 200L);
    }
}
