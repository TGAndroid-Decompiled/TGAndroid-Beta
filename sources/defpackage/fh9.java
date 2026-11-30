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
public final class fh9 extends oy0 {
    public final int S1;
    public final gfc T1;
    public ccc U1;
    public final FrameLayout V1;
    public final FrameLayout W1;
    public final hm9 X1;
    public final FrameLayout Y1;
    public final ju3 Z1;
    public final d51 a2;
    public boolean b2;
    public int c2;
    public TL_iv.RichMessage d2;

    public fh9(int i, kqb kqbVar, gfc gfcVar, Context context) {
        super(context, null, true, false, kqbVar);
        this.S1 = i;
        this.T1 = gfcVar;
        int i2 = pqb.a7;
        t0(i2);
        L(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i3 = pqb.G6;
        nrb.X(textView, i3, kqbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, que.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.C1 = gl.M(-8.0f);
        ImageView k = me4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(k, i3, kqbVar, PorterDuff.Mode.SRC_IN);
        g1f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final fh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fh9 fh9Var = this.b;
                switch (b) {
                    case 0:
                        fh9Var.dismiss();
                        return;
                    default:
                        ju3 ju3Var = fh9Var.Z1;
                        if (!fh9Var.b2) {
                            TL_iv.RichMessage richMessage = fh9Var.d2;
                            if (richMessage != null) {
                                gfc gfcVar2 = fh9Var.T1;
                                if (gfcVar2 != null) {
                                    gfcVar2.a(richMessage);
                                }
                                fh9Var.dismiss();
                                return;
                            }
                            String trim = ju3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                fh9Var.b2 = true;
                                fh9Var.a2.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                fh9Var.c2 = ConnectionsManager.getInstance(fh9Var.S1).sendRequest(tL_messages_composeRichMessageWithAI, new t25(fh9Var, (byte) 26));
                                gl.u1(ju3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, que.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W1 = frameLayout2;
        hm9 hm9Var = new hm9(i, kqbVar, context);
        this.X1 = hm9Var;
        hm9Var.setPadding(gl.M(14.0f), gl.M(12.0f), gl.M(14.0f), gl.M(12.0f));
        int M = gl.M(12.0f);
        int i4 = pqb.d6;
        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i4, kqbVar));
        jrb M2 = nrb.M(i4);
        hm9Var.setBackground(b0);
        nrb.j(hm9Var, b0, M2, null, kqbVar);
        frameLayout2.addView(hm9Var, que.c(-2.0f, -1));
        frameLayout2.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Y1 = frameLayout3;
        ju3 ju3Var = new ju3(context, sc6.M0(2131754043, null), true, false, ce7.s1(i).l4.c0.f(), kqbVar);
        this.Z1 = ju3Var;
        iu3 iu3Var = ju3Var.d;
        iu3Var.setImeOptions(6);
        iu3Var.setMaxLines(5);
        ShapeDrawable b02 = pqb.b0(gl.M(20.0f), pqb.v0(i4, kqbVar));
        jrb M3 = nrb.M(i4);
        ju3Var.setBackground(b02);
        nrb.j(ju3Var, b02, M3, null, kqbVar);
        iu3Var.addTextChangedListener(new eh9(this));
        frameLayout3.addView(ju3Var, que.c(-2.0f, -1));
        frameLayout3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        d51 i5 = mqb.i(24, kqbVar, context, true);
        this.a2 = i5;
        i5.i(sc6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final fh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fh9 fh9Var = this.b;
                switch (b) {
                    case 0:
                        fh9Var.dismiss();
                        return;
                    default:
                        ju3 ju3Var2 = fh9Var.Z1;
                        if (!fh9Var.b2) {
                            TL_iv.RichMessage richMessage = fh9Var.d2;
                            if (richMessage != null) {
                                gfc gfcVar2 = fh9Var.T1;
                                if (gfcVar2 != null) {
                                    gfcVar2.a(richMessage);
                                }
                                fh9Var.dismiss();
                                return;
                            }
                            String trim = ju3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                fh9Var.b2 = true;
                                fh9Var.a2.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                fh9Var.c2 = ConnectionsManager.getInstance(fh9Var.S1).sendRequest(tL_messages_composeRichMessageWithAI, new t25(fh9Var, (byte) 26));
                                gl.u1(ju3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, que.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.u0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.u0;
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        l99 l99Var = this.n1;
        int i6 = this.u0;
        l99Var.setPadding(i6, 0, i6, gl.M(72.0f));
        this.n1.setClipToPadding(false);
        this.U1.O(false);
        Z0();
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.S1, 0, true, new jl8(this, (byte) 11), this.J0);
        this.U1 = cccVar;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131754045, null);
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
        gl.u1(this.Z1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new d89(this, (byte) 5), 200L);
    }
}
