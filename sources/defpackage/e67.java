package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class e67 extends LinearLayout implements kvb {
    public ShapeDrawable a;
    public final nvb b;
    public final gf0 c;
    public final uc0 d;
    public final TextView e;
    public final TextView f;

    public e67(nvb nvbVar, Context context, boolean z) {
        super(context);
        mwb M;
        this.d = new uc0((nvb) null);
        this.b = nvbVar;
        setOrientation(0);
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(28.0f));
        addView(gf0Var, n0f.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = svb.G6;
        qwb.X(textView, i, nvbVar);
        linearLayout.addView(textView, n0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = qwb.K(0.5f, i);
        } else {
            M = qwb.M(svb.z6);
        }
        qwb.Y(textView2, M, nvbVar);
        linearLayout.addView(textView2, n0f.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        gf0 gf0Var = this.c;
        if (i == 0) {
            ShapeDrawable b0 = svb.b0(ul.M(28.0f), svb.w0(svb.Di, this.b));
            this.a = b0;
            uo2 uo2Var = new uo2(b0, getContext().getResources().getDrawable(2131231837).mutate());
            uo2Var.s = ul.M(-0.66f);
            uo2Var.w = 0;
            int M = ul.M(20.0f);
            int M2 = ul.M(20.0f);
            uo2Var.e = M;
            uo2Var.f = M2;
            gf0Var.setImageDrawable(uo2Var);
            textView2.setText(fg6.a0(null, null, 2131749091, str));
            textView.setText(fg6.M0(2131749092, null));
            return;
        }
        uc0 uc0Var = this.d;
        uc0Var.p(chat);
        gf0Var.g(chat, uc0Var);
        StringBuilder l = f10.l(str, "@");
        l.append(se2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.a0(null, null, 2131749089, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        ti4 ti4Var = new ti4(8);
        ti4Var.f = svb.x0(null, svb.Ak, false);
        ti4Var.n = false;
        spannableStringBuilder.setSpan(ti4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(fg6.M0(2131749090, null));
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
                svb.C1(svb.w0(svb.Di, this.b), shapeDrawable);
                gf0 gf0Var = this.c;
                if (gf0Var != null) {
                    gf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
