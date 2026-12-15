package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class s26 extends vy0 {
    public boolean h1;

    public s26(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout i = ss9.i(context, 1);
        this.N = i;
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(45.0f));
        i.addView(mf0Var, l3f.t(90, 90, 49, 0, 29, 0, 0));
        mf0Var.g(chat, new ad0(chat));
        TextView textView = new TextView(context);
        ft8.w(textView, 1, 18.0f);
        izb.X(textView, gyb.d5, null);
        textView.setGravity(1);
        TextView m = ft8.m(i, textView, l3f.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        izb.X(m, gyb.l5, null);
        m.setGravity(1);
        i.addView(m, l3f.t(-2, -2, 49, 30, 8, 30, 0));
        ze2 g1 = oj7.s1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i2 = g1.b.participants_count;
            if (i2 == 0) {
                m.setText(ki6.M0(2131747832, null));
            } else {
                m.setText(ki6.G(i2, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(ki6.M0(2131747832, null));
        }
        ?? frameLayout = new FrameLayout(context);
        View view = new View(context);
        frameLayout.a = view;
        view.setBackground(yxb.f(gyb.xi, 4.0f));
        frameLayout.addView(view, l3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        zu2.s(textView2, gyb.Bi, null, 1, 14.0f);
        frameLayout.addView(textView2, l3f.e(-2, -2, 17));
        frameLayout.setBackground(null);
        if (bf2.W(chat)) {
            frameLayout.setText(ki6.M0(2131743029, null));
        } else {
            frameLayout.setText(ki6.M0(2131742919, null));
        }
        view.setOnClickListener(new tg5(this, (byte) 16));
        i.addView((View) frameLayout, l3f.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override
    public final void F() {
        super.F();
        if (this.h1) {
            y0();
        }
    }

    public abstract void y0();
}
