package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class c96 extends h01 {
    public boolean k1;

    public c96(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.x0 = false;
        this.w0 = false;
        LinearLayout j = hd9.j(context, 1);
        this.Q = j;
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(45.0f));
        j.addView(yg0Var, eff.t(90, 90, 49, 0, 29, 0, 0));
        yg0Var.g(chat, new le0(chat));
        TextView textView = new TextView(context);
        k09.w(textView, 1, 18.0f);
        f8c.X(textView, d7c.d5, null);
        textView.setGravity(1);
        TextView l = hd9.l(j, textView, eff.t(-2, -2, 49, 17, 24, 17, 0), context);
        l.setTextSize(1, 14.0f);
        f8c.X(l, d7c.l5, null);
        l.setGravity(1);
        j.addView(l, eff.t(-2, -2, 49, 30, 8, 30, 0));
        dh2 i1 = cq7.w1(k5.a(this.a).a).i1(chat.id, false, null);
        if (i1 != null) {
            if (TextUtils.isEmpty(i1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(i1.b.title);
            }
            int i = i1.b.participants_count;
            if (i == 0) {
                l.setText(uo6.M0(2131747755, null));
            } else {
                l.setText(uo6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            l.setText(uo6.M0(2131747755, null));
        }
        ?? frameLayout = new FrameLayout(context);
        View view = new View(context);
        frameLayout.a = view;
        view.setBackground(v6c.f(d7c.xi, 4.0f));
        frameLayout.addView(view, eff.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        pl4.w(textView2, d7c.Bi, null, 1, 14.0f);
        frameLayout.addView(textView2, eff.e(-2, -2, 17));
        frameLayout.setBackground(null);
        if (fh2.W(chat)) {
            frameLayout.setText(uo6.M0(2131742920, null));
        } else {
            frameLayout.setText(uo6.M0(2131742810, null));
        }
        view.setOnClickListener(new w75(this, (byte) 19));
        j.addView((View) frameLayout, eff.t(-1, 50, 51, 0, 30, 0, 0));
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
