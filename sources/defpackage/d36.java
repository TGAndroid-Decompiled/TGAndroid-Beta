package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class d36 extends ry0 {
    public boolean h1;

    public d36(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout i = nu9.i(context, 1);
        this.N = i;
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(45.0f));
        i.addView(mf0Var, o6f.t(90, 90, 49, 0, 29, 0, 0));
        mf0Var.g(chat, new ad0(chat));
        TextView textView = new TextView(context);
        vu8.w(textView, 1, 18.0f);
        r1c.X(textView, p0c.d5, null);
        textView.setGravity(1);
        TextView j = nu9.j(i, textView, o6f.t(-2, -2, 49, 17, 24, 17, 0), context);
        j.setTextSize(1, 14.0f);
        r1c.X(j, p0c.l5, null);
        j.setGravity(1);
        i.addView(j, o6f.t(-2, -2, 49, 30, 8, 30, 0));
        ze2 g1 = pk7.u1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i2 = g1.b.participants_count;
            if (i2 == 0) {
                j.setText(wi6.M0(2131747783, null));
            } else {
                j.setText(wi6.G(i2, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            j.setText(wi6.M0(2131747783, null));
        }
        ?? frameLayout = new FrameLayout(context);
        View view = new View(context);
        frameLayout.a = view;
        view.setBackground(g0c.f(p0c.xi, 4.0f));
        frameLayout.addView(view, o6f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        xu2.s(textView2, p0c.Bi, null, 1, 14.0f);
        frameLayout.addView(textView2, o6f.e(-2, -2, 17));
        frameLayout.setBackground(null);
        if (bf2.W(chat)) {
            frameLayout.setText(wi6.M0(2131742948, null));
        } else {
            frameLayout.setText(wi6.M0(2131742838, null));
        }
        view.setOnClickListener(new uf5(this, (byte) 17));
        i.addView((View) frameLayout, o6f.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override
    public final void E() {
        super.E();
        if (this.h1) {
            z0();
        }
    }

    public abstract void z0();
}
