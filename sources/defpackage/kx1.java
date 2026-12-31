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
public final class kx1 extends pba {
    public final ChatActivityEnterView I;

    public kx1(ChatActivityEnterView chatActivityEnterView, final Context context, final wu1 wu1Var, gg7 gg7Var, final boolean z, bnc bncVar, khd khdVar, final cg cgVar, wue wueVar) {
        super(context);
        int width;
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new ep((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = bncVar;
        this.t = khdVar;
        ju5 ju5Var = new ju5((byte) 27, context, this);
        this.u = ju5Var;
        ju5Var.setLayoutParams(g2i.c(-2.0f, -2));
        setContentView(ju5Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232598).mutate();
        bwe.x(ju5Var, mutate, ave.A8, wueVar, PorterDuff.Mode.MULTIPLY);
        ju5Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        ju5Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = pm.M(450.0f);
        if (wu1Var == null) {
            width = pm.q.x;
        } else {
            width = wu1Var.q1.getWidth();
        }
        int i = (int) (width * 0.75f);
        lba lbaVar = new lba(context, i, M);
        this.p = lbaVar;
        lbaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        bwe.X(textView, ave.g5, wueVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(rf6.M0(2131745123, null));
        textView.setTypeface(pm.o(), 1);
        int M2 = pm.M(18.0f);
        textView.setPadding(M2, pm.M(12.0f), M2, pm.M(12.0f));
        lbaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<tuc> arrayList = khdVar.peers;
        rb9 rb9Var = new rb9(context, null);
        this.w = rb9Var;
        l86 l86Var = new l86();
        this.x = l86Var;
        rb9Var.setLayoutManager(l86Var);
        rb9Var.setAdapter(new mba(wueVar, arrayList, gg7Var, i, bncVar));
        rb9Var.l(new q87(this, (byte) 28));
        rb9Var.setOnItemClickListener(new fb9(arrayList, context, wu1Var, z, cgVar) {
            public final List b;
            public final Context c;
            public final wu1 d;
            public final cg e;

            {
                this.e = cgVar;
            }

            @Override
            public final void f(int i2, View view) {
                kx1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        rb9Var.setOverScrollMode(2);
        frameLayout.addView(rb9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(2131231246);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, g2i.c(4.0f, -1));
        lbaVar.addView(frameLayout, g2i.c(-2.0f, -1));
        ju5Var.addView(lbaVar);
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
            l(new ata[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ata) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
