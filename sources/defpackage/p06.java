package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class p06 extends qy0 {
    public boolean h1;

    public p06(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout j = to9.j(context, 1);
        this.N = j;
        gf0 gf0Var = new gf0(context);
        gf0Var.setRoundRadius(ul.M(45.0f));
        j.addView(gf0Var, n0f.t(90, 90, 49, 0, 29, 0, 0));
        gf0Var.g(chat, new uc0(chat));
        TextView textView = new TextView(context);
        er8.v(textView, 1, 18.0f);
        qwb.X(textView, svb.j5, null);
        textView.setGravity(1);
        TextView m = er8.m(j, textView, n0f.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        qwb.X(m, svb.r5, null);
        m.setGravity(1);
        j.addView(m, n0f.t(-2, -2, 49, 30, 8, 30, 0));
        qe2 g1 = qh7.s1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i = g1.b.participants_count;
            if (i == 0) {
                m.setText(fg6.M0(2131747865, null));
            } else {
                m.setText(fg6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(fg6.M0(2131747865, null));
        }
        ?? frameLayout = new FrameLayout(context);
        View view = new View(context);
        frameLayout.a = view;
        view.setBackground(jvb.f(svb.Di, 4.0f));
        frameLayout.addView(view, n0f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        xg4.w(textView2, svb.Hi, null, 1, 14.0f);
        frameLayout.addView(textView2, n0f.e(-2, -2, 17));
        frameLayout.setBackground(null);
        if (se2.W(chat)) {
            frameLayout.setText(fg6.M0(2131743069, null));
        } else {
            frameLayout.setText(fg6.M0(2131742959, null));
        }
        view.setOnClickListener(new bf5(this, (byte) 13));
        j.addView((View) frameLayout, n0f.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override
    public final void E() {
        super.E();
        if (this.h1) {
            y0();
        }
    }

    public abstract void y0();
}
