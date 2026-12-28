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
public final class ky1 extends dga {
    public final ChatActivityEnterView I;

    public ky1(ChatActivityEnterView chatActivityEnterView, final Context context, final yv1 yv1Var, gj7 gj7Var, final boolean z, cic cicVar, o6d o6dVar, final ag agVar, wie wieVar) {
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
        this.s = cicVar;
        this.t = o6dVar;
        sx5 sx5Var = new sx5((byte) 26, context, this);
        this.u = sx5Var;
        sx5Var.setLayoutParams(nqh.c(-2.0f, -2));
        setContentView(sx5Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(2131232598).mutate();
        cke.x(sx5Var, mutate, aje.A8, wieVar, PorterDuff.Mode.MULTIPLY);
        sx5Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        sx5Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int M = nm.M(450.0f);
        if (yv1Var == null) {
            width = nm.q.x;
        } else {
            width = yv1Var.q1.getWidth();
        }
        int i = (int) (width * 0.75f);
        zfa zfaVar = new zfa(context, i, M);
        this.p = zfaVar;
        zfaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        cke.X(textView, aje.g5, wieVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131745156, null));
        textView.setTypeface(nm.o(), 1);
        int M2 = nm.M(18.0f);
        textView.setPadding(M2, nm.M(12.0f), M2, nm.M(12.0f));
        zfaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<snc> arrayList = o6dVar.peers;
        kf9 kf9Var = new kf9(context, null);
        this.w = kf9Var;
        tb6 tb6Var = new tb6();
        this.x = tb6Var;
        kf9Var.setLayoutManager(tb6Var);
        kf9Var.setAdapter(new aga(wieVar, arrayList, gj7Var, i, cicVar));
        kf9Var.l(new rc7(this, (byte) 27));
        kf9Var.setOnItemClickListener(new ye9(arrayList, context, yv1Var, z, agVar) {
            public final List b;
            public final Context c;
            public final yv1 d;
            public final ag e;

            {
                this.e = agVar;
            }

            @Override
            public final void f(int i2, View view) {
                ky1.this.k(this.b, this.c, this.d, this.e, view, i2);
            }
        });
        kf9Var.setOverScrollMode(2);
        frameLayout.addView(kf9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(2131231246);
        drawable.setAlpha(153);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, nqh.c(4.0f, -1));
        zfaVar.addView(frameLayout, nqh.c(-2.0f, -1));
        sx5Var.addView(zfaVar);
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
            l(new xxa[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xxa) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
