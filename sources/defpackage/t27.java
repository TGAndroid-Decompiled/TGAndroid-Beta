package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class t27 extends LinearLayout implements hqb {
    public ShapeDrawable a;
    public final kqb b;
    public final de0 c;
    public final rb0 d;
    public final TextView e;
    public final TextView f;

    public t27(kqb kqbVar, Context context, boolean z) {
        super(context);
        jrb M;
        this.d = new rb0((kqb) null);
        this.b = kqbVar;
        setOrientation(0);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(gl.M(28.0f));
        addView(de0Var, que.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, que.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = pqb.G6;
        nrb.X(textView, i, kqbVar);
        linearLayout.addView(textView, que.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = nrb.K(0.5f, i);
        } else {
            M = nrb.M(pqb.z6);
        }
        nrb.Y(textView2, M, kqbVar);
        linearLayout.addView(textView2, que.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        de0 de0Var = this.c;
        if (i == 0) {
            ShapeDrawable b0 = pqb.b0(gl.M(28.0f), pqb.v0(pqb.Fi, this.b));
            this.a = b0;
            in2 in2Var = new in2(b0, getContext().getResources().getDrawable(2131231837).mutate());
            in2Var.s = gl.M(-0.66f);
            in2Var.w = 0;
            int M = gl.M(20.0f);
            int M2 = gl.M(20.0f);
            in2Var.e = M;
            in2Var.f = M2;
            de0Var.setImageDrawable(in2Var);
            textView2.setText(sc6.a0(null, null, 2131749090, str));
            textView.setText(sc6.M0(2131749091, null));
            return;
        }
        rb0 rb0Var = this.d;
        rb0Var.p(chat);
        de0Var.g(chat, rb0Var);
        StringBuilder l = b00.l(str, "@");
        l.append(fd2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.a0(null, null, 2131749088, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        ig4 ig4Var = new ig4(8);
        ig4Var.f = pqb.w0(null, pqb.Ck, false);
        ig4Var.n = false;
        spannableStringBuilder.setSpan(ig4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(sc6.M0(2131749089, null));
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
                pqb.A1(pqb.v0(pqb.Fi, this.b), shapeDrawable);
                de0 de0Var = this.c;
                if (de0Var != null) {
                    de0Var.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
