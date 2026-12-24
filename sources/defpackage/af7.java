package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class af7 extends LinearLayout implements e8c {
    public ShapeDrawable a;
    public final h8c b;
    public final yg0 c;
    public final le0 d;
    public final TextView e;
    public final TextView f;

    public af7(h8c h8cVar, Context context, boolean z) {
        super(context);
        j9c M;
        this.d = new le0((h8c) null);
        this.b = h8cVar;
        setOrientation(0);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(28.0f));
        addView(yg0Var, mgf.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = l8c.A6;
        n9c.X(textView, i, h8cVar);
        linearLayout.addView(textView, mgf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = n9c.K(0.5f, i);
        } else {
            M = n9c.M(l8c.t6);
        }
        n9c.Y(textView2, M, h8cVar);
        linearLayout.addView(textView2, mgf.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        yg0 yg0Var = this.c;
        if (i == 0) {
            ShapeDrawable Z = l8c.Z(cn.M(28.0f), l8c.u0(l8c.xi, this.b));
            this.a = Z;
            sr2 sr2Var = new sr2(Z, getContext().getResources().getDrawable(2131231843).mutate());
            sr2Var.s = cn.M(-0.66f);
            sr2Var.w = 0;
            int M = cn.M(20.0f);
            int M2 = cn.M(20.0f);
            sr2Var.e = M;
            sr2Var.f = M2;
            yg0Var.setImageDrawable(sr2Var);
            textView2.setText(xo6.a0(null, null, 2131748983, str));
            textView.setText(xo6.M0(2131748984, null));
            return;
        }
        le0 le0Var = this.d;
        le0Var.p(chat);
        yg0Var.g(chat, le0Var);
        StringBuilder l = y50.l(str, "@");
        l.append(hh2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.a0(null, null, 2131748981, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        eo4 eo4Var = new eo4(8);
        eo4Var.f = l8c.v0(null, l8c.uk, false);
        eo4Var.n = false;
        spannableStringBuilder.setSpan(eo4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(xo6.M0(2131748982, null));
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
                l8c.B1(l8c.u0(l8c.xi, this.b), shapeDrawable);
                yg0 yg0Var = this.c;
                if (yg0Var != null) {
                    yg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
