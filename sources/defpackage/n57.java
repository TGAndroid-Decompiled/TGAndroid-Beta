package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class n57 extends LinearLayout implements ptb {
    public ShapeDrawable a;
    public final stb b;
    public final af0 c;
    public final oc0 d;
    public final TextView e;
    public final TextView f;

    public n57(stb stbVar, Context context, boolean z) {
        super(context);
        rub M;
        this.d = new oc0((stb) null);
        this.b = stbVar;
        setOrientation(0);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(28.0f));
        addView(af0Var, tye.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tye.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = xtb.G6;
        vub.X(textView, i, stbVar);
        linearLayout.addView(textView, tye.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = vub.K(0.5f, i);
        } else {
            M = vub.M(xtb.z6);
        }
        vub.Y(textView2, M, stbVar);
        linearLayout.addView(textView2, tye.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        af0 af0Var = this.c;
        if (i == 0) {
            ShapeDrawable b0 = xtb.b0(ol.M(28.0f), xtb.v0(xtb.Fi, this.b));
            this.a = b0;
            po2 po2Var = new po2(b0, getContext().getResources().getDrawable(2131231837).mutate());
            po2Var.s = ol.M(-0.66f);
            po2Var.w = 0;
            int M = ol.M(20.0f);
            int M2 = ol.M(20.0f);
            po2Var.e = M;
            po2Var.f = M2;
            af0Var.setImageDrawable(po2Var);
            textView2.setText(pf6.a0(null, null, 2131749090, str));
            textView.setText(pf6.M0(2131749091, null));
            return;
        }
        oc0 oc0Var = this.d;
        oc0Var.p(chat);
        af0Var.g(chat, oc0Var);
        StringBuilder l = z00.l(str, "@");
        l.append(ne2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.a0(null, null, 2131749088, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        fi4 fi4Var = new fi4(8);
        fi4Var.f = xtb.w0(null, xtb.Ck, false);
        fi4Var.n = false;
        spannableStringBuilder.setSpan(fi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(pf6.M0(2131749089, null));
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
                xtb.A1(xtb.v0(xtb.Fi, this.b), shapeDrawable);
                af0 af0Var = this.c;
                if (af0Var != null) {
                    af0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
