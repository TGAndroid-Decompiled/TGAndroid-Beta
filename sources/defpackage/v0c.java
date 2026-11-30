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
public final class v0c extends qa9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final y0c r;

    public v0c(y0c y0cVar) {
        this.r = y0cVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.b() >= this.f && ub9Var.b() < this.h) {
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
    public final void t(ub9 ub9Var, int i) {
        View view = ub9Var.a;
        int i2 = this.e;
        y0c y0cVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(y0cVar.F);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            df5 df5Var = (df5) view;
            TLRPC.Chat chat = (TLRPC.Chat) y0cVar.f.get(i - this.f);
            String str = (String) y0cVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            df5Var.e(chat, str2, str, z);
            df5Var.c(y0cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        String M0;
        df5 df5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        df5Var = new df5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        df5Var = new f34(viewGroup.getContext(), hl.M(12.0f));
                    }
                } else {
                    oh5 oh5Var = new oh5(viewGroup.getContext(), xrb.L6, 21, 8, false, null);
                    oh5Var.setHeight(54);
                    oh5Var.setText(xd6.M0(2131748956, null));
                    df5Var = oh5Var;
                }
            } else {
                View kgaVar = new kga(viewGroup.getContext(), (jl9) null);
                Drawable W0 = xrb.W0(viewGroup.getContext(), 2131231235, xrb.b7);
                int i2 = xrb.a7;
                ColorDrawable colorDrawable = new ColorDrawable(xrb.w0(null, i2, false));
                jn2 jn2Var = new jn2(colorDrawable, W0);
                jn2Var.x = true;
                kgaVar.setBackground(jn2Var);
                vsb.x(kgaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                df5Var = kgaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = xrb.m9;
            vsb.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            se4.x(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, rwe.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            vsb.X(textView2, xrb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, rwe.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(hl.M(12.0f));
            textPaint.setTypeface(hl.o());
            c81 c81Var = new c81(context, new Paint(1), textPaint);
            c81Var.setWillNotDraw(false);
            c81Var.addView(imageView, rwe.e(-2, -2, 1));
            frameLayout.addView(c81Var, rwe.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(xd6.M0(2131743686, null));
            imageView.setImageResource(2131231240);
            y0c y0cVar = this.r;
            y0cVar.y = frameLayout;
            int i4 = y0cVar.H;
            if (i4 == 0) {
                M0 = xd6.M0(2131743683, null);
            } else if (i4 == 1) {
                M0 = xd6.M0(2131743684, null);
            } else {
                M0 = xd6.M0(2131743685, null);
            }
            y0cVar.y.setMessageText(M0);
            gb9 gb9Var = new gb9(-1, -2);
            ((ViewGroup.MarginLayoutParams) gb9Var).bottomMargin = hl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) gb9Var).topMargin = hl.M(23.0f);
            y0cVar.y.setLayoutParams(gb9Var);
            df5Var = frameLayout;
        }
        return new ub9(df5Var);
    }
}
