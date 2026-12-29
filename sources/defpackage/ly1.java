package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ly1 extends wha {
    public final ChatActivityEnterView I;

    public ly1(ChatActivityEnterView chatActivityEnterView, final Context context, final yv1 yv1Var, mk7 mk7Var, final boolean z, ukc ukcVar, i9d i9dVar, final ag agVar, ule uleVar) {
        super(context);
        int width;
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new cp((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = ukcVar;
        this.t = i9dVar;
        tx5 tx5Var = new tx5((byte) 26, context, this);
        this.u = tx5Var;
        tx5Var.setLayoutParams(euh.c(-2.0f, -2));
        setContentView(tx5Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232598).mutate();
        ane.x(tx5Var, mutate, yle.A8, uleVar, PorterDuff.Mode.MULTIPLY);
        tx5Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        tx5Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = nm.M(450.0f);
        if (yv1Var == null) {
            width = nm.q.x;
        } else {
            width = yv1Var.q1.getWidth();
        }
        int i = (int) (width * 0.75f);
        sha shaVar = new sha(context, i, M);
        this.p = shaVar;
        shaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        ane.X(textView, yle.g5, uleVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(fj6.M0(2131745123, null));
        textView.setTypeface(nm.o(), 1);
        int M2 = nm.M(18.0f);
        textView.setPadding(M2, nm.M(12.0f), M2, nm.M(12.0f));
        shaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<kqc> arrayList = i9dVar.peers;
        ch9 ch9Var = new ch9(context, null);
        this.w = ch9Var;
        xb6 xb6Var = new xb6();
        this.x = xb6Var;
        ch9Var.setLayoutManager(xb6Var);
        ch9Var.setAdapter(new tha(uleVar, arrayList, mk7Var, i, ukcVar));
        ch9Var.l(new xd7(this, (byte) 27));
        ch9Var.setOnItemClickListener(new qg9(arrayList, context, yv1Var, z, agVar) {
            public final List b;
            public final Context c;
            public final yv1 d;
            public final ag e;

            {
                this.e = agVar;
            }

            @Override
            public final void f(int i2, View view) {
                ly1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        ch9Var.setOverScrollMode(2);
        frameLayout.addView(ch9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(2131231246);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, euh.c(4.0f, -1));
        shaVar.addView(frameLayout, euh.c(-2.0f, -1));
        tx5Var.addView(shaVar);
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.A;
        ChatActivityEnterView chatActivityEnterView = this.I;
        if (chatActivityEnterView.u0 != this) {
            super.dismiss();
            return;
        }
        chatActivityEnterView.u0 = null;
        int i = 0;
        if (!this.r) {
            l(new sza[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sza) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
