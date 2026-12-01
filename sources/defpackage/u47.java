package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class u47 extends LinearLayout implements vsb {
    public ShapeDrawable a;
    public final ysb b;
    public final ne0 c;
    public final bc0 d;
    public final TextView e;
    public final TextView f;

    public u47(ysb ysbVar, Context context, boolean z) {
        super(context);
        wtb M;
        this.d = new bc0((ysb) null);
        this.b = ysbVar;
        setOrientation(0);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(28.0f));
        addView(ne0Var, uxe.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, uxe.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = ctb.G6;
        aub.X(textView, i, ysbVar);
        linearLayout.addView(textView, uxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = aub.K(0.5f, i);
        } else {
            M = aub.M(ctb.z6);
        }
        aub.Y(textView2, M, ysbVar);
        linearLayout.addView(textView2, uxe.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        ne0 ne0Var = this.c;
        if (i == 0) {
            ShapeDrawable b0 = ctb.b0(gl.M(28.0f), ctb.v0(ctb.Fi, this.b));
            this.a = b0;
            co2 co2Var = new co2(b0, getContext().getResources().getDrawable(2131231837).mutate());
            co2Var.s = gl.M(-0.66f);
            co2Var.w = 0;
            int M = gl.M(20.0f);
            int M2 = gl.M(20.0f);
            co2Var.e = M;
            co2Var.f = M2;
            ne0Var.setImageDrawable(co2Var);
            textView2.setText(ve6.a0(null, null, 2131749090, str));
            textView.setText(ve6.M0(2131749091, null));
            return;
        }
        bc0 bc0Var = this.d;
        bc0Var.p(chat);
        ne0Var.g(chat, bc0Var);
        StringBuilder l = m00.l(str, "@");
        l.append(ae2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.a0(null, null, 2131749088, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        kh4 kh4Var = new kh4(8);
        kh4Var.f = ctb.w0(null, ctb.Ck, false);
        kh4Var.n = false;
        spannableStringBuilder.setSpan(kh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(ve6.M0(2131749089, null));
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
                ctb.A1(ctb.v0(ctb.Fi, this.b), shapeDrawable);
                ne0 ne0Var = this.c;
                if (ne0Var != null) {
                    ne0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
