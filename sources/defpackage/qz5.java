package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class qz5 extends sy0 {
    public boolean k1;

    public qz5(Context context, iqb iqbVar) {
        super(context, true);
        this.x0 = false;
        this.w0 = false;
        LinearLayout j = dd8.j(context, 1);
        this.Q = j;
        wf0 wf0Var = new wf0(context);
        wf0Var.setRoundRadius(pm.M(45.0f));
        j.addView(wf0Var, g2i.t(90, 90, 49, 0, 29, 0, 0));
        wf0Var.g(iqbVar, new nd0(iqbVar));
        TextView textView = new TextView(context);
        qp8.w(textView, 1, 18.0f);
        bwe.X(textView, ave.d5, null);
        textView.setGravity(1);
        TextView l = dd8.l(j, textView, g2i.t(-2, -2, 49, 17, 24, 17, 0), context);
        l.setTextSize(1, 14.0f);
        bwe.X(l, ave.l5, null);
        l.setGravity(1);
        j.addView(l, g2i.t(-2, -2, 49, 30, 8, 30, 0));
        ed2 i1 = gg7.w1(l5.a(this.a).a).i1(iqbVar.id, false, null);
        if (i1 != null) {
            if (TextUtils.isEmpty(i1.b.title)) {
                textView.setText(iqbVar.title);
            } else {
                textView.setText(i1.b.title);
            }
            int i = i1.b.participants_count;
            if (i == 0) {
                l.setText(rf6.M0(2131747722, null));
            } else {
                l.setText(rf6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(iqbVar.title);
            l.setText(rf6.M0(2131747722, null));
        }
        ?? frameLayout = new FrameLayout(context);
        View view = new View(context);
        frameLayout.a = view;
        view.setBackground(sue.f(ave.xi, 4.0f));
        frameLayout.addView(view, g2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        of4.x(textView2, ave.Bi, null, 1, 14.0f);
        frameLayout.addView(textView2, g2i.e(-2, -2, 17));
        frameLayout.setBackground(null);
        if (gd2.W(iqbVar)) {
            frameLayout.setText(rf6.M0(2131742883, null));
        } else {
            frameLayout.setText(rf6.M0(2131742773, null));
        }
        view.setOnClickListener(new c15(this, (byte) 19));
        j.addView((View) frameLayout, g2i.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override
    public final void C() {
        super.C();
        if (this.k1) {
            y0();
        }
    }

    public abstract void y0();
}
