package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class gz5 extends yx0 {
    public boolean h1;

    public gz5(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout i = mm9.i(context, 1);
        this.N = i;
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(45.0f));
        i.addView(ne0Var, uxe.t(90, 90, 49, 0, 29, 0, 0));
        ne0Var.g(chat, new bc0(chat));
        TextView textView = new TextView(context);
        yo8.v(textView, 1, 18.0f);
        aub.X(textView, ctb.j5, null);
        textView.setGravity(1);
        TextView m = yo8.m(i, textView, uxe.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        aub.X(m, ctb.r5, null);
        m.setGravity(1);
        i.addView(m, uxe.t(-2, -2, 49, 30, 8, 30, 0));
        yd2 g1 = fg7.s1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i2 = g1.b.participants_count;
            if (i2 == 0) {
                m.setText(ve6.M0(2131747909, null));
            } else {
                m.setText(ve6.G(i2, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(ve6.M0(2131747909, null));
        }
        ?? frameLayout = new FrameLayout(context);
        View view = new View(context);
        frameLayout.a = view;
        view.setBackground(usb.f(ctb.Fi, 4.0f));
        frameLayout.addView(view, uxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        of4.x(textView2, ctb.Ji, null, 1, 14.0f);
        frameLayout.addView(textView2, uxe.e(-2, -2, 17));
        frameLayout.setBackground(null);
        if (ae2.W(chat)) {
            frameLayout.setText(ve6.M0(2131743119, null));
        } else {
            frameLayout.setText(ve6.M0(2131743009, null));
        }
        view.setOnClickListener(new td5(this, (byte) 13));
        i.addView((View) frameLayout, uxe.t(-1, 50, 51, 0, 30, 0, 0));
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
