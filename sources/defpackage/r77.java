package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class r77 extends LinearLayout implements oxb {
    public ShapeDrawable a;
    public final rxb b;
    public final mf0 c;
    public final ad0 d;
    public final TextView e;
    public final TextView f;

    public r77(rxb rxbVar, Context context, boolean z) {
        super(context);
        tyb M;
        this.d = new ad0((rxb) null);
        this.b = rxbVar;
        setOrientation(0);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        addView(mf0Var, x2f.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, x2f.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = vxb.A6;
        xyb.X(textView, i, rxbVar);
        linearLayout.addView(textView, x2f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = xyb.K(0.5f, i);
        } else {
            M = xyb.M(vxb.t6);
        }
        xyb.Y(textView2, M, rxbVar);
        linearLayout.addView(textView2, x2f.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        mf0 mf0Var = this.c;
        if (i == 0) {
            ShapeDrawable Y = vxb.Y(bm.M(28.0f), vxb.u0(vxb.xi, this.b));
            this.a = Y;
            lp2 lp2Var = new lp2(Y, getContext().getResources().getDrawable(2131231838).mutate());
            lp2Var.s = bm.M(-0.66f);
            lp2Var.w = 0;
            int M = bm.M(20.0f);
            int M2 = bm.M(20.0f);
            lp2Var.e = M;
            lp2Var.f = M2;
            mf0Var.setImageDrawable(lp2Var);
            textView2.setText(fi6.a0(null, null, 2131749065, str));
            textView.setText(fi6.M0(2131749066, null));
            return;
        }
        ad0 ad0Var = this.d;
        ad0Var.p(chat);
        mf0Var.g(chat, ad0Var);
        StringBuilder m = o40.m(str, "@");
        m.append(bf2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.a0(null, null, 2131749063, m.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        ij4 ij4Var = new ij4(8);
        ij4Var.f = vxb.v0(null, vxb.uk, false);
        ij4Var.n = false;
        spannableStringBuilder.setSpan(ij4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(fi6.M0(2131749064, null));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.a;
            if (shapeDrawable != null) {
                vxb.A1(vxb.u0(vxb.xi, this.b), shapeDrawable);
                mf0 mf0Var = this.c;
                if (mf0Var != null) {
                    mf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
