package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class i77 extends LinearLayout implements fwb {
    public ShapeDrawable a;
    public final iwb b;
    public final lf0 c;
    public final zc0 d;
    public final TextView e;
    public final TextView f;

    public i77(iwb iwbVar, Context context, boolean z) {
        super(context);
        hxb M;
        this.d = new zc0((iwb) null);
        this.b = iwbVar;
        setOrientation(0);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(28.0f));
        addView(lf0Var, k1f.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = nwb.G6;
        lxb.X(textView, i, iwbVar);
        linearLayout.addView(textView, k1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = lxb.K(0.5f, i);
        } else {
            M = lxb.M(nwb.z6);
        }
        lxb.Y(textView2, M, iwbVar);
        linearLayout.addView(textView2, k1f.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        lf0 lf0Var = this.c;
        if (i == 0) {
            ShapeDrawable b0 = nwb.b0(bm.M(28.0f), nwb.w0(nwb.Di, this.b));
            this.a = b0;
            zo2 zo2Var = new zo2(b0, getContext().getResources().getDrawable(2131231838).mutate());
            zo2Var.s = bm.M(-0.66f);
            zo2Var.w = 0;
            int M = bm.M(20.0f);
            int M2 = bm.M(20.0f);
            zo2Var.e = M;
            zo2Var.f = M2;
            lf0Var.setImageDrawable(zo2Var);
            textView2.setText(kh6.a0(null, null, 2131749082, str));
            textView.setText(kh6.M0(2131749083, null));
            return;
        }
        zc0 zc0Var = this.d;
        zc0Var.p(chat);
        lf0Var.g(chat, zc0Var);
        StringBuilder l = k10.l(str, "@");
        l.append(we2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.a0(null, null, 2131749080, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        xi4 xi4Var = new xi4(8);
        xi4Var.f = nwb.x0(null, nwb.Ak, false);
        xi4Var.n = false;
        spannableStringBuilder.setSpan(xi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(kh6.M0(2131749081, null));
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
                nwb.C1(nwb.w0(nwb.Di, this.b), shapeDrawable);
                lf0 lf0Var = this.c;
                if (lf0Var != null) {
                    lf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
