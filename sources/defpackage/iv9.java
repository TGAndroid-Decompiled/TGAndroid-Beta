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
public final class iv9 extends j11 {
    public final int R1;
    public final cxc S1;
    public jtc T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final k0a W1;
    public final FrameLayout X1;
    public final t04 Y1;
    public final d81 Z1;
    public boolean a2;
    public int b2;
    public TL_iv.RichMessage c2;

    public iv9(int i, z6c z6cVar, cxc cxcVar, Context context) {
        super(context, (e) null, true, false, z6cVar);
        this.R1 = i;
        this.S1 = cxcVar;
        int i2 = d7c.U6;
        p0(i2);
        H(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131754013, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        int i3 = d7c.A6;
        f8c.X(textView, i3, z6cVar);
        textView.setGravity(19);
        frameLayout.addView(textView, eff.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.B1 = cn.M(-8.0f);
        ImageView l = pl4.l(context, 2131231278);
        l.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(l, i3, z6cVar, PorterDuff.Mode.SRC_IN);
        slf.a(l);
        l.setOnClickListener(new View.OnClickListener(this) {
            public final iv9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iv9 iv9Var = this.b;
                switch (b) {
                    case 0:
                        iv9Var.dismiss();
                        return;
                    default:
                        t04 t04Var = iv9Var.Y1;
                        if (!iv9Var.a2) {
                            TL_iv.RichMessage richMessage = iv9Var.c2;
                            if (richMessage != null) {
                                cxc cxcVar2 = iv9Var.S1;
                                if (cxcVar2 != null) {
                                    cxcVar2.a(richMessage);
                                }
                                iv9Var.dismiss();
                                return;
                            }
                            String trim = t04Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                iv9Var.a2 = true;
                                iv9Var.Z1.setLoading(true);
                                TLMethod_messages_composeRichMessageWithAI tLMethod_messages_composeRichMessageWithAI = new TLMethod_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tLMethod_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                iv9Var.b2 = ConnectionsManager.getInstance(iv9Var.R1).sendRequest(tLMethod_messages_composeRichMessageWithAI, new qk5(iv9Var, (byte) 25));
                                cn.x1(t04Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(l, eff.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V1 = frameLayout2;
        k0a k0aVar = new k0a(i, z6cVar, context);
        this.W1 = k0aVar;
        k0aVar.setPadding(cn.M(14.0f), cn.M(12.0f), cn.M(14.0f), cn.M(12.0f));
        int M = cn.M(12.0f);
        int i4 = d7c.X5;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i4, z6cVar));
        b8c M2 = f8c.M(i4);
        k0aVar.setBackground(Z);
        f8c.j(k0aVar, Z, M2, null, z6cVar);
        frameLayout2.addView(k0aVar, eff.c(-2.0f, -1));
        frameLayout2.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        t04 t04Var = new t04(context, uo6.M0(2131754011, null), true, false, cq7.w1(i).r4.j0.f(), z6cVar);
        this.Y1 = t04Var;
        s04 s04Var = t04Var.d;
        s04Var.setImeOptions(6);
        s04Var.setMaxLines(5);
        ShapeDrawable Z2 = d7c.Z(cn.M(20.0f), d7c.u0(i4, z6cVar));
        b8c M3 = f8c.M(i4);
        t04Var.setBackground(Z2);
        f8c.j(t04Var, Z2, M3, null, z6cVar);
        s04Var.addTextChangedListener(new hv9(this));
        frameLayout3.addView(t04Var, eff.c(-2.0f, -1));
        frameLayout3.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        d81 g = bxb.g(24, z6cVar, context, true);
        this.Z1 = g;
        g.i(uo6.M0(2131754012, null), false, true);
        g.setOnClickListener(new View.OnClickListener(this) {
            public final iv9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iv9 iv9Var = this.b;
                switch (b) {
                    case 0:
                        iv9Var.dismiss();
                        return;
                    default:
                        t04 t04Var2 = iv9Var.Y1;
                        if (!iv9Var.a2) {
                            TL_iv.RichMessage richMessage = iv9Var.c2;
                            if (richMessage != null) {
                                cxc cxcVar2 = iv9Var.S1;
                                if (cxcVar2 != null) {
                                    cxcVar2.a(richMessage);
                                }
                                iv9Var.dismiss();
                                return;
                            }
                            String trim = t04Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                iv9Var.a2 = true;
                                iv9Var.Z1.setLoading(true);
                                TLMethod_messages_composeRichMessageWithAI tLMethod_messages_composeRichMessageWithAI = new TLMethod_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tLMethod_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                iv9Var.b2 = ConnectionsManager.getInstance(iv9Var.R1).sendRequest(tLMethod_messages_composeRichMessageWithAI, new qk5(iv9Var, (byte) 25));
                                cn.x1(t04Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(g, eff.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) g.getLayoutParams()).leftMargin += this.v0;
        ((ViewGroup.MarginLayoutParams) g.getLayoutParams()).rightMargin += this.v0;
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.m1.setItemAnimator(rh3Var);
        un9 un9Var = this.m1;
        int i5 = this.v0;
        un9Var.setPadding(i5, 0, i5, cn.M(72.0f));
        this.m1.setClipToPadding(false);
        this.T1.O(false);
        U0();
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.R1, 0, true, new my8(this, (byte) 13), this.K0);
        this.T1 = jtcVar;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131754013, null);
    }

    public final void U0() {
        TL_iv.RichMessage richMessage = this.c2;
        d81 d81Var = this.Z1;
        if (richMessage != null) {
            d81Var.setEnabled(true);
        } else {
            d81Var.setEnabled(!TextUtils.isEmpty(this.Y1.d.getText().toString().trim()));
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
        cn.h3(new s69(this, (byte) 29), 200L);
    }
}
