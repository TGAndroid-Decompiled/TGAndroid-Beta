package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class nd7 extends LinearLayout implements c6c {
    public ShapeDrawable a;
    public final f6c b;
    public final xf0 c;
    public final ld0 d;
    public final TextView e;
    public final TextView f;

    public nd7(f6c f6cVar, Context context, boolean z) {
        super(context);
        i7c M;
        this.d = new ld0((f6c) null);
        this.b = f6cVar;
        setOrientation(0);
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(28.0f));
        addView(xf0Var, zdf.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = j6c.A6;
        m7c.X(textView, i, f6cVar);
        linearLayout.addView(textView, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = m7c.K(0.5f, i);
        } else {
            M = m7c.M(j6c.t6);
        }
        m7c.Y(textView2, M, f6cVar);
        linearLayout.addView(textView2, zdf.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        xf0 xf0Var = this.c;
        if (i == 0) {
            ShapeDrawable Y = j6c.Y(cm.M(28.0f), j6c.u0(j6c.xi, this.b));
            this.a = Y;
            pq2 pq2Var = new pq2(Y, getContext().getResources().getDrawable(2131231842).mutate());
            pq2Var.s = cm.M(-0.66f);
            pq2Var.w = 0;
            int M = cm.M(20.0f);
            int M2 = cm.M(20.0f);
            pq2Var.e = M;
            pq2Var.f = M2;
            xf0Var.setImageDrawable(pq2Var);
            textView2.setText(on6.a0(null, null, 2131749029, str));
            textView.setText(on6.M0(2131749030, null));
            return;
        }
        ld0 ld0Var = this.d;
        ld0Var.p(chat);
        xf0Var.g(chat, ld0Var);
        StringBuilder l = y40.l(str, "@");
        l.append(dg2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.a0(null, null, 2131749027, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        zm4 zm4Var = new zm4(8);
        zm4Var.f = j6c.v0(null, j6c.uk, false);
        zm4Var.n = false;
        spannableStringBuilder.setSpan(zm4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(on6.M0(2131749028, null));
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
                j6c.A1(j6c.u0(j6c.xi, this.b), shapeDrawable);
                xf0 xf0Var = this.c;
                if (xf0Var != null) {
                    xf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
