package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class s4c extends be9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final v4c r;

    public s4c(v4c v4cVar) {
        this.r = v4cVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.b() >= this.f && ef9Var.b() < this.h) {
            return true;
        }
        return false;
    }

    public final void E() {
        this.e = -1;
        this.f = -1;
        this.h = -1;
        this.n = -1;
        this.c = 2;
        this.d = true;
        ArrayList arrayList = this.r.f;
        if (!arrayList.isEmpty()) {
            int i = this.c;
            int i2 = i + 1;
            this.e = i;
            int i3 = i + 2;
            this.c = i3;
            this.f = i2;
            int size = (arrayList.size() - 1) + i3;
            this.h = size;
            this.c = size + 1;
            this.n = size;
        }
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == this.d) {
            return 2;
        }
        if (i == this.e) {
            return 3;
        }
        if (i == this.n) {
            return 5;
        }
        return 4;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        View view = ef9Var.a;
        int i2 = this.e;
        v4c v4cVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(v4cVar.F);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            jh5 jh5Var = (jh5) view;
            TLRPC.Chat chat = (TLRPC.Chat) v4cVar.f.get(i - this.f);
            String str = (String) v4cVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            jh5Var.e(chat, str2, str, z);
            jh5Var.c(v4cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        String M0;
        jh5 jh5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        jh5Var = new jh5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        jh5Var = new b54(viewGroup.getContext(), ul.M(12.0f));
                    }
                } else {
                    vj5 vj5Var = new vj5(viewGroup.getContext(), svb.L6, 21, 8, false, null);
                    vj5Var.setHeight(54);
                    vj5Var.setText(fg6.M0(2131748957, null));
                    jh5Var = vj5Var;
                }
            } else {
                View xjaVar = new xja(viewGroup.getContext(), (to9) null);
                Drawable X0 = svb.X0(viewGroup.getContext(), 2131231235, svb.b7);
                int i2 = svb.a7;
                ColorDrawable colorDrawable = new ColorDrawable(svb.x0(null, i2, false));
                uo2 uo2Var = new uo2(colorDrawable, X0);
                uo2Var.x = true;
                xjaVar.setBackground(uo2Var);
                qwb.x(xjaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                jh5Var = xjaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = svb.m9;
            qwb.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            xg4.w(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, n0f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            qwb.X(textView2, svb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, n0f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(ul.M(12.0f));
            textPaint.setTypeface(ul.o());
            g91 g91Var = new g91(context, new Paint(1), textPaint);
            g91Var.setWillNotDraw(false);
            g91Var.addView(imageView, n0f.e(-2, -2, 1));
            frameLayout.addView(g91Var, n0f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(fg6.M0(2131743636, null));
            imageView.setImageResource(2131231240);
            v4c v4cVar = this.r;
            v4cVar.y = frameLayout;
            int i4 = v4cVar.H;
            if (i4 == 0) {
                M0 = fg6.M0(2131743633, null);
            } else if (i4 == 1) {
                M0 = fg6.M0(2131743634, null);
            } else {
                M0 = fg6.M0(2131743635, null);
            }
            v4cVar.y.setMessageText(M0);
            qe9 qe9Var = new qe9(-1, -2);
            ((ViewGroup.MarginLayoutParams) qe9Var).bottomMargin = ul.M(16.0f);
            ((ViewGroup.MarginLayoutParams) qe9Var).topMargin = ul.M(23.0f);
            v4cVar.y.setLayoutParams(qe9Var);
            jh5Var = frameLayout;
        }
        return new ef9(jh5Var);
    }
}
