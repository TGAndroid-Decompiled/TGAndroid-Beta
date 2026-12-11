package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class r16 extends vy0 {
    public boolean h1;

    public r16(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout j = gp9.j(context, 1);
        this.N = j;
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(am.M(45.0f));
        j.addView(lf0Var, b1f.t(90, 90, 49, 0, 29, 0, 0));
        lf0Var.g(chat, new zc0(chat));
        TextView textView = new TextView(context);
        zr8.v(textView, 1, 18.0f);
        hxb.X(textView, jwb.j5, null);
        textView.setGravity(1);
        TextView m = zr8.m(j, textView, b1f.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        hxb.X(m, jwb.r5, null);
        m.setGravity(1);
        j.addView(m, b1f.t(-2, -2, 49, 30, 8, 30, 0));
        te2 g1 = li7.s1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i = g1.b.participants_count;
            if (i == 0) {
                m.setText(jh6.M0(2131747848, null));
            } else {
                m.setText(jh6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(jh6.M0(2131747848, null));
        }
        ?? frameLayout = new FrameLayout(context);
        View view = new View(context);
        frameLayout.a = view;
        view.setBackground(awb.f(jwb.Di, 4.0f));
        frameLayout.addView(view, b1f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        ah4.w(textView2, jwb.Hi, null, 1, 14.0f);
        frameLayout.addView(textView2, b1f.e(-2, -2, 17));
        frameLayout.setBackground(null);
        if (ve2.W(chat)) {
            frameLayout.setText(jh6.M0(2131743046, null));
        } else {
            frameLayout.setText(jh6.M0(2131742936, null));
        }
        view.setOnClickListener(new tf5(this, (byte) 16));
        j.addView((View) frameLayout, b1f.t(-1, 50, 51, 0, 30, 0, 0));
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
