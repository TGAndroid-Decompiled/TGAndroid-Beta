package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class se7 extends LinearLayout implements hrd {
    public ShapeDrawable a;
    public final krd b;
    public final vg0 c;
    public final je0 d;
    public final TextView e;
    public final TextView f;

    public se7(krd krdVar, Context context, boolean z) {
        super(context);
        msd M;
        this.d = new je0((krd) null);
        this.b = krdVar;
        setOrientation(0);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(28.0f));
        addView(vg0Var, tzg.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = ord.A6;
        qsd.X(textView, i, krdVar);
        linearLayout.addView(textView, tzg.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = qsd.K(0.5f, i);
        } else {
            M = qsd.M(ord.t6);
        }
        qsd.Y(textView2, M, krdVar);
        linearLayout.addView(textView2, tzg.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        vg0 vg0Var = this.c;
        if (i == 0) {
            ShapeDrawable Z = ord.Z(an.M(28.0f), ord.u0(ord.xi, this.b));
            this.a = Z;
            kr2 kr2Var = new kr2(Z, getContext().getResources().getDrawable(2131231843).mutate());
            kr2Var.s = an.M(-0.66f);
            kr2Var.w = 0;
            int M = an.M(20.0f);
            int M2 = an.M(20.0f);
            kr2Var.e = M;
            kr2Var.f = M2;
            vg0Var.setImageDrawable(kr2Var);
            textView2.setText(qo6.a0(null, null, 2131748986, str));
            textView.setText(qo6.M0(2131748987, null));
            return;
        }
        je0 je0Var = this.d;
        je0Var.p(chat);
        vg0Var.g(chat, je0Var);
        StringBuilder l = w50.l(str, "@");
        l.append(yg2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.a0(null, null, 2131748984, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        xn4 xn4Var = new xn4(8);
        xn4Var.f = ord.v0(null, ord.uk, false);
        xn4Var.n = false;
        spannableStringBuilder.setSpan(xn4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(qo6.M0(2131748985, null));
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
                ord.B1(ord.u0(ord.xi, this.b), shapeDrawable);
                vg0 vg0Var = this.c;
                if (vg0Var != null) {
                    vg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
