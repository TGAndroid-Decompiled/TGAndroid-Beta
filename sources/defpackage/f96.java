package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class f96 extends i01 {
    public boolean k1;

    public f96(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.x0 = false;
        this.w0 = false;
        LinearLayout j = dg9.j(context, 1);
        this.Q = j;
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(45.0f));
        j.addView(yg0Var, mgf.t(90, 90, 49, 0, 29, 0, 0));
        yg0Var.g(chat, new le0(chat));
        TextView textView = new TextView(context);
        j19.w(textView, 1, 18.0f);
        n9c.X(textView, l8c.d5, null);
        textView.setGravity(1);
        TextView l = dg9.l(j, textView, mgf.t(-2, -2, 49, 17, 24, 17, 0), context);
        l.setTextSize(1, 14.0f);
        n9c.X(l, l8c.l5, null);
        l.setGravity(1);
        j.addView(l, mgf.t(-2, -2, 49, 30, 8, 30, 0));
        fh2 h1 = pq7.v1(k5.a(this.a).a).h1(chat.id, false, null);
        if (h1 != null) {
            if (TextUtils.isEmpty(h1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(h1.b.title);
            }
            int i = h1.b.participants_count;
            if (i == 0) {
                l.setText(xo6.M0(2131747752, null));
            } else {
                l.setText(xo6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            l.setText(xo6.M0(2131747752, null));
        }
        ?? frameLayout = new FrameLayout(context);
        View view = new View(context);
        frameLayout.a = view;
        view.setBackground(d8c.f(l8c.xi, 4.0f));
        frameLayout.addView(view, mgf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        rl4.w(textView2, l8c.Bi, null, 1, 14.0f);
        frameLayout.addView(textView2, mgf.e(-2, -2, 17));
        frameLayout.setBackground(null);
        if (hh2.W(chat)) {
            frameLayout.setText(xo6.M0(2131742917, null));
        } else {
            frameLayout.setText(xo6.M0(2131742807, null));
        }
        view.setOnClickListener(new e95(this, (byte) 18));
        j.addView((View) frameLayout, mgf.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override
    public final void D() {
        super.D();
        if (this.k1) {
            z0();
        }
    }

    public abstract void z0();
}
