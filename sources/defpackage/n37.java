package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class n37 extends LinearLayout implements tqb {
    public ShapeDrawable a;
    public final wqb b;
    public final df0 c;
    public final rc0 d;
    public final TextView e;
    public final TextView f;

    public n37(wqb wqbVar, Context context, boolean z) {
        super(context);
        wrb M;
        this.d = new rc0((wqb) null);
        this.b = wqbVar;
        setOrientation(0);
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(28.0f));
        addView(df0Var, dve.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = brb.G6;
        asb.X(textView, i, wqbVar);
        linearLayout.addView(textView, dve.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = asb.K(0.5f, i);
        } else {
            M = asb.M(brb.z6);
        }
        asb.Y(textView2, M, wqbVar);
        linearLayout.addView(textView2, dve.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        df0 df0Var = this.c;
        if (i == 0) {
            ShapeDrawable b0 = brb.b0(hm.L(28.0f), brb.v0(brb.Fi, this.b));
            this.a = b0;
            go2 go2Var = new go2(b0, getContext().getResources().getDrawable(2131231835).mutate());
            go2Var.s = hm.L(-0.66f);
            go2Var.w = 0;
            int L = hm.L(20.0f);
            int L2 = hm.L(20.0f);
            go2Var.e = L;
            go2Var.f = L2;
            df0Var.setImageDrawable(go2Var);
            textView2.setText(nd6.a0(null, null, 2131749066, str));
            textView.setText(nd6.M0(2131749067, null));
            return;
        }
        rc0 rc0Var = this.d;
        rc0Var.p(chat);
        df0Var.g(chat, rc0Var);
        StringBuilder l = b10.l(str, "@");
        l.append(de2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.a0(null, null, 2131749064, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        pg4 pg4Var = new pg4(8);
        pg4Var.f = brb.w0(null, brb.Ck, false);
        pg4Var.n = false;
        spannableStringBuilder.setSpan(pg4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(nd6.M0(2131749065, null));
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
                brb.A1(brb.v0(brb.Fi, this.b), shapeDrawable);
                df0 df0Var = this.c;
                if (df0Var != null) {
                    df0Var.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
