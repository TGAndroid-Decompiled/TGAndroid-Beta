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
public final class ozb extends k99 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final rzb r;

    public ozb(rzb rzbVar) {
        this.r = rzbVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.b() >= this.f && na9Var.b() < this.h) {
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
    public final void t(na9 na9Var, int i) {
        View view = na9Var.a;
        int i2 = this.e;
        rzb rzbVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(rzbVar.F);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            zd5 zd5Var = (zd5) view;
            TLRPC.Chat chat = (TLRPC.Chat) rzbVar.f.get(i - this.f);
            String str = (String) rzbVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            zd5Var.e(chat, str2, str, z);
            zd5Var.c(rzbVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        String M0;
        zd5 zd5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        zd5Var = new zd5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        zd5Var = new c34(viewGroup.getContext(), gl.M(12.0f));
                    }
                } else {
                    kg5 kg5Var = new kg5(viewGroup.getContext(), pqb.L6, 21, 8, false, null);
                    kg5Var.setHeight(54);
                    kg5Var.setText(sc6.M0(2131748956, null));
                    zd5Var = kg5Var;
                }
            } else {
                View efaVar = new efa(viewGroup.getContext(), (ck9) null);
                Drawable W0 = pqb.W0(viewGroup.getContext(), 2131231235, pqb.b7);
                int i2 = pqb.a7;
                ColorDrawable colorDrawable = new ColorDrawable(pqb.w0(null, i2, false));
                in2 in2Var = new in2(colorDrawable, W0);
                in2Var.x = true;
                efaVar.setBackground(in2Var);
                nrb.x(efaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                zd5Var = efaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = pqb.m9;
            nrb.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            me4.w(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, que.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            nrb.X(textView2, pqb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, que.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(gl.M(12.0f));
            textPaint.setTypeface(gl.o());
            c81 c81Var = new c81(context, new Paint(1), textPaint);
            c81Var.setWillNotDraw(false);
            c81Var.addView(imageView, que.e(-2, -2, 1));
            frameLayout.addView(c81Var, que.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(sc6.M0(2131743686, null));
            imageView.setImageResource(2131231240);
            rzb rzbVar = this.r;
            rzbVar.y = frameLayout;
            int i4 = rzbVar.H;
            if (i4 == 0) {
                M0 = sc6.M0(2131743683, null);
            } else if (i4 == 1) {
                M0 = sc6.M0(2131743684, null);
            } else {
                M0 = sc6.M0(2131743685, null);
            }
            rzbVar.y.setMessageText(M0);
            z99 z99Var = new z99(-1, -2);
            ((ViewGroup.MarginLayoutParams) z99Var).bottomMargin = gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) z99Var).topMargin = gl.M(23.0f);
            rzbVar.y.setLayoutParams(z99Var);
            zd5Var = frameLayout;
        }
        return new na9(zd5Var);
    }
}
