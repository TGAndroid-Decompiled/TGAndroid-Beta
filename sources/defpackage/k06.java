package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class k06 extends ly0 {
    public boolean h1;

    public k06(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout i = io9.i(context, 1);
        this.N = i;
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(45.0f));
        i.addView(bf0Var, j0f.t(90, 90, 49, 0, 29, 0, 0));
        bf0Var.g(chat, new pc0(chat));
        TextView textView = new TextView(context);
        xq8.v(textView, 1, 18.0f);
        jwb.X(textView, lvb.j5, null);
        textView.setGravity(1);
        TextView m = xq8.m(i, textView, j0f.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        jwb.X(m, lvb.r5, null);
        m.setGravity(1);
        i.addView(m, j0f.t(-2, -2, 49, 30, 8, 30, 0));
        le2 g1 = kh7.s1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i2 = g1.b.participants_count;
            if (i2 == 0) {
                m.setText(ag6.M0(2131747864, null));
            } else {
                m.setText(ag6.G(i2, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(ag6.M0(2131747864, null));
        }
        ?? frameLayout = new FrameLayout(context);
        View view = new View(context);
        frameLayout.a = view;
        view.setBackground(dvb.f(lvb.Fi, 4.0f));
        frameLayout.addView(view, j0f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        tg4.x(textView2, lvb.Ji, null, 1, 14.0f);
        frameLayout.addView(textView2, j0f.e(-2, -2, 17));
        frameLayout.setBackground(null);
        if (ne2.W(chat)) {
            frameLayout.setText(ag6.M0(2131743068, null));
        } else {
            frameLayout.setText(ag6.M0(2131742958, null));
        }
        view.setOnClickListener(new ve5(this, (byte) 13));
        i.addView((View) frameLayout, j0f.t(-1, 50, 51, 0, 30, 0, 0));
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
