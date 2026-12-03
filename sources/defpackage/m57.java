package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class m57 extends LinearLayout implements otb {
    public ShapeDrawable a;
    public final rtb b;
    public final af0 c;
    public final oc0 d;
    public final TextView e;
    public final TextView f;

    public m57(rtb rtbVar, Context context, boolean z) {
        super(context);
        qub M;
        this.d = new oc0((rtb) null);
        this.b = rtbVar;
        setOrientation(0);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(28.0f));
        addView(af0Var, sye.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = wtb.G6;
        uub.X(textView, i, rtbVar);
        linearLayout.addView(textView, sye.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = uub.K(0.5f, i);
        } else {
            M = uub.M(wtb.z6);
        }
        uub.Y(textView2, M, rtbVar);
        linearLayout.addView(textView2, sye.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        af0 af0Var = this.c;
        if (i == 0) {
            ShapeDrawable b0 = wtb.b0(ol.M(28.0f), wtb.v0(wtb.Fi, this.b));
            this.a = b0;
            po2 po2Var = new po2(b0, getContext().getResources().getDrawable(2131231837).mutate());
            po2Var.s = ol.M(-0.66f);
            po2Var.w = 0;
            int M = ol.M(20.0f);
            int M2 = ol.M(20.0f);
            po2Var.e = M;
            po2Var.f = M2;
            af0Var.setImageDrawable(po2Var);
            textView2.setText(of6.a0(null, null, 2131749090, str));
            textView.setText(of6.M0(2131749091, null));
            return;
        }
        oc0 oc0Var = this.d;
        oc0Var.p(chat);
        af0Var.g(chat, oc0Var);
        StringBuilder l = z00.l(str, "@");
        l.append(ne2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.a0(null, null, 2131749088, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        ei4 ei4Var = new ei4(8);
        ei4Var.f = wtb.w0(null, wtb.Ck, false);
        ei4Var.n = false;
        spannableStringBuilder.setSpan(ei4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(of6.M0(2131749089, null));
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
                wtb.A1(wtb.v0(wtb.Fi, this.b), shapeDrawable);
                af0 af0Var = this.c;
                if (af0Var != null) {
                    af0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
