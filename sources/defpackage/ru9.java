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
public final class ru9 extends k01 {
    public final int R1;
    public final yvc S1;
    public ksc T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final uz9 W1;
    public final FrameLayout X1;
    public final nz3 Y1;
    public final f71 Z1;
    public boolean a2;
    public int b2;
    public TL_iv.RichMessage c2;

    public ru9(int i, f6c f6cVar, yvc yvcVar, Context context) {
        super(context, null, true, false, f6cVar);
        this.R1 = i;
        this.S1 = yvcVar;
        int i2 = j6c.U6;
        o0(i2);
        G(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        int i3 = j6c.A6;
        m7c.X(textView, i3, f6cVar);
        textView.setGravity(19);
        frameLayout.addView(textView, zdf.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.B1 = cm.M(-8.0f);
        ImageView l = nk4.l(context, 2131231277);
        l.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(l, i3, f6cVar, PorterDuff.Mode.SRC_IN);
        nkf.a(l);
        l.setOnClickListener(new View.OnClickListener(this) {
            public final ru9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ru9 ru9Var = this.b;
                switch (b) {
                    case 0:
                        ru9Var.dismiss();
                        return;
                    default:
                        nz3 nz3Var = ru9Var.Y1;
                        if (!ru9Var.a2) {
                            TL_iv.RichMessage richMessage = ru9Var.c2;
                            if (richMessage != null) {
                                yvc yvcVar2 = ru9Var.S1;
                                if (yvcVar2 != null) {
                                    yvcVar2.a(richMessage);
                                }
                                ru9Var.dismiss();
                                return;
                            }
                            String trim = nz3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                ru9Var.a2 = true;
                                ru9Var.Z1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                ru9Var.b2 = ConnectionsManager.getInstance(ru9Var.R1).sendRequest(tL_messages_composeRichMessageWithAI, new ic5(ru9Var, (byte) 27));
                                cm.w1(nz3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(l, zdf.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V1 = frameLayout2;
        uz9 uz9Var = new uz9(i, f6cVar, context);
        this.W1 = uz9Var;
        uz9Var.setPadding(cm.M(14.0f), cm.M(12.0f), cm.M(14.0f), cm.M(12.0f));
        int M = cm.M(12.0f);
        int i4 = j6c.X5;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i4, f6cVar));
        i7c M2 = m7c.M(i4);
        uz9Var.setBackground(Y);
        m7c.j(uz9Var, Y, M2, null, f6cVar);
        frameLayout2.addView(uz9Var, zdf.c(-2.0f, -1));
        frameLayout2.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        nz3 nz3Var = new nz3(context, on6.M0(2131754043, null), true, false, ep7.s1(i).q4.f0.f(), f6cVar);
        this.Y1 = nz3Var;
        mz3 mz3Var = nz3Var.d;
        mz3Var.setImeOptions(6);
        mz3Var.setMaxLines(5);
        ShapeDrawable Y2 = j6c.Y(cm.M(20.0f), j6c.u0(i4, f6cVar));
        i7c M3 = m7c.M(i4);
        nz3Var.setBackground(Y2);
        m7c.j(nz3Var, Y2, M3, null, f6cVar);
        mz3Var.addTextChangedListener(new qu9(this));
        frameLayout3.addView(nz3Var, zdf.c(-2.0f, -1));
        frameLayout3.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        f71 f = cyb.f(24, f6cVar, context, true);
        this.Z1 = f;
        f.i(on6.M0(2131754044, null), false, true);
        f.setOnClickListener(new View.OnClickListener(this) {
            public final ru9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ru9 ru9Var = this.b;
                switch (b) {
                    case 0:
                        ru9Var.dismiss();
                        return;
                    default:
                        nz3 nz3Var2 = ru9Var.Y1;
                        if (!ru9Var.a2) {
                            TL_iv.RichMessage richMessage = ru9Var.c2;
                            if (richMessage != null) {
                                yvc yvcVar2 = ru9Var.S1;
                                if (yvcVar2 != null) {
                                    yvcVar2.a(richMessage);
                                }
                                ru9Var.dismiss();
                                return;
                            }
                            String trim = nz3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                ru9Var.a2 = true;
                                ru9Var.Z1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                ru9Var.b2 = ConnectionsManager.getInstance(ru9Var.R1).sendRequest(tL_messages_composeRichMessageWithAI, new ic5(ru9Var, (byte) 27));
                                cm.w1(nz3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(f, zdf.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) f.getLayoutParams()).leftMargin += this.v0;
        ((ViewGroup.MarginLayoutParams) f.getLayoutParams()).rightMargin += this.v0;
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        bn9 bn9Var = this.m1;
        int i5 = this.v0;
        bn9Var.setPadding(i5, 0, i5, cm.M(72.0f));
        this.m1.setClipToPadding(false);
        this.T1.O(false);
        T0();
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.R1, 0, true, new zx8(this, (byte) 13), this.K0);
        this.T1 = kscVar;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131754045, null);
    }

    public final void T0() {
        TL_iv.RichMessage richMessage = this.c2;
        f71 f71Var = this.Z1;
        if (richMessage != null) {
            f71Var.setEnabled(true);
        } else {
            f71Var.setEnabled(!TextUtils.isEmpty(this.Y1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.b2 != 0) {
            ConnectionsManager.getInstance(this.R1).cancelRequest(this.b2, true);
            this.b2 = 0;
        }
        cm.w1(this.Y1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        cm.g3(new bb9(this, (byte) 22), 200L);
    }
}
