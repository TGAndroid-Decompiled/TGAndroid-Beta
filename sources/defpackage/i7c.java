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
public final class i7c extends dg9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final l7c r;

    public i7c(l7c l7cVar) {
        this.r = l7cVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.b() >= this.f && fh9Var.b() < this.h) {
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
    public final void t(fh9 fh9Var, int i) {
        View view = fh9Var.a;
        int i2 = this.e;
        l7c l7cVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(l7cVar.F);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            kj5 kj5Var = (kj5) view;
            TLRPC.Chat chat = (TLRPC.Chat) l7cVar.f.get(i - this.f);
            String str = (String) l7cVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            kj5Var.e(chat, str2, str, z);
            kj5Var.c(l7cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        String M0;
        kj5 kj5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        kj5Var = new kj5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        kj5Var = new u54(viewGroup.getContext(), bm.M(12.0f));
                    }
                } else {
                    wl5 wl5Var = new wl5(viewGroup.getContext(), eyb.F6, 21, 8, false, null);
                    wl5Var.setHeight(54);
                    wl5Var.setText(ii6.M0(2131748931, null));
                    kj5Var = wl5Var;
                }
            } else {
                View amaVar = new ama(viewGroup.getContext(), (qs9) null);
                Drawable W0 = eyb.W0(viewGroup.getContext(), 2131231235, eyb.V6);
                int i2 = eyb.U6;
                ColorDrawable colorDrawable = new ColorDrawable(eyb.v0(null, i2, false));
                lp2 lp2Var = new lp2(colorDrawable, W0);
                lp2Var.x = true;
                amaVar.setBackground(lp2Var);
                gzb.x(amaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                kj5Var = amaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = eyb.g9;
            gzb.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            zu2.s(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, j3f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            gzb.X(textView2, eyb.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, j3f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(bm.M(12.0f));
            textPaint.setTypeface(bm.o());
            p91 p91Var = new p91(context, new Paint(1), textPaint);
            p91Var.setWillNotDraw(false);
            p91Var.addView(imageView, j3f.e(-2, -2, 1));
            frameLayout.addView(p91Var, j3f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(ii6.M0(2131743597, null));
            imageView.setImageResource(2131231240);
            l7c l7cVar = this.r;
            l7cVar.y = frameLayout;
            int i4 = l7cVar.H;
            if (i4 == 0) {
                M0 = ii6.M0(2131743594, null);
            } else if (i4 == 1) {
                M0 = ii6.M0(2131743595, null);
            } else {
                M0 = ii6.M0(2131743596, null);
            }
            l7cVar.y.setMessageText(M0);
            rg9 rg9Var = new rg9(-1, -2);
            ((ViewGroup.MarginLayoutParams) rg9Var).bottomMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) rg9Var).topMargin = bm.M(23.0f);
            l7cVar.y.setLayoutParams(rg9Var);
            kj5Var = frameLayout;
        }
        return new fh9(kj5Var);
    }
}
