package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class o57 extends LinearLayout implements ptb {
    public ShapeDrawable a;
    public final stb b;
    public final bf0 c;
    public final pc0 d;
    public final TextView e;
    public final TextView f;

    public o57(stb stbVar, Context context, boolean z) {
        super(context);
        qub M;
        this.d = new pc0((stb) null);
        this.b = stbVar;
        setOrientation(0);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(28.0f));
        addView(bf0Var, sye.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = wtb.G6;
        uub.X(textView, i, stbVar);
        linearLayout.addView(textView, sye.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = uub.K(0.5f, i);
        } else {
            M = uub.M(wtb.z6);
        }
        uub.Y(textView2, M, stbVar);
        linearLayout.addView(textView2, sye.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        bf0 bf0Var = this.c;
        if (i == 0) {
            ShapeDrawable b0 = wtb.b0(pl.M(28.0f), wtb.v0(wtb.Fi, this.b));
            this.a = b0;
            qo2 qo2Var = new qo2(b0, getContext().getResources().getDrawable(2131231837).mutate());
            qo2Var.s = pl.M(-0.66f);
            qo2Var.w = 0;
            int M = pl.M(20.0f);
            int M2 = pl.M(20.0f);
            qo2Var.e = M;
            qo2Var.f = M2;
            bf0Var.setImageDrawable(qo2Var);
            textView2.setText(qf6.a0(null, null, 2131749090, str));
            textView.setText(qf6.M0(2131749091, null));
            return;
        }
        pc0 pc0Var = this.d;
        pc0Var.p(chat);
        bf0Var.g(chat, pc0Var);
        StringBuilder l = a10.l(str, "@");
        l.append(oe2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.a0(null, null, 2131749088, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        fi4 fi4Var = new fi4(8);
        fi4Var.f = wtb.w0(null, wtb.Ck, false);
        fi4Var.n = false;
        spannableStringBuilder.setSpan(fi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(qf6.M0(2131749089, null));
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
                bf0 bf0Var = this.c;
                if (bf0Var != null) {
                    bf0Var.invalidate();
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
