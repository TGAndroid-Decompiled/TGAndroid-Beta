package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class le7 extends LinearLayout implements w6c {
    public ShapeDrawable a;
    public final z6c b;
    public final yg0 c;
    public final le0 d;
    public final TextView e;
    public final TextView f;

    public le7(z6c z6cVar, Context context, boolean z) {
        super(context);
        b8c M;
        this.d = new le0((z6c) null);
        this.b = z6cVar;
        setOrientation(0);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(28.0f));
        addView(yg0Var, eff.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, eff.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = d7c.A6;
        f8c.X(textView, i, z6cVar);
        linearLayout.addView(textView, eff.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = f8c.K(0.5f, i);
        } else {
            M = f8c.M(d7c.t6);
        }
        f8c.Y(textView2, M, z6cVar);
        linearLayout.addView(textView2, eff.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        yg0 yg0Var = this.c;
        if (i == 0) {
            ShapeDrawable Z = d7c.Z(cn.M(28.0f), d7c.u0(d7c.xi, this.b));
            this.a = Z;
            qr2 qr2Var = new qr2(Z, getContext().getResources().getDrawable(2131231843).mutate());
            qr2Var.s = cn.M(-0.66f);
            qr2Var.w = 0;
            int M = cn.M(20.0f);
            int M2 = cn.M(20.0f);
            qr2Var.e = M;
            qr2Var.f = M2;
            yg0Var.setImageDrawable(qr2Var);
            textView2.setText(uo6.a0(null, null, 2131748986, str));
            textView.setText(uo6.M0(2131748987, null));
            return;
        }
        le0 le0Var = this.d;
        le0Var.p(chat);
        yg0Var.g(chat, le0Var);
        StringBuilder l = y50.l(str, "@");
        l.append(fh2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.a0(null, null, 2131748984, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        co4 co4Var = new co4(8);
        co4Var.f = d7c.v0(null, d7c.uk, false);
        co4Var.n = false;
        spannableStringBuilder.setSpan(co4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(uo6.M0(2131748985, null));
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
                d7c.B1(d7c.u0(d7c.xi, this.b), shapeDrawable);
                yg0 yg0Var = this.c;
                if (yg0Var != null) {
                    yg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
