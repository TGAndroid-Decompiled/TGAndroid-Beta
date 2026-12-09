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
public final class m5c extends gf9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final p5c r;

    public m5c(p5c p5cVar) {
        this.r = p5cVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.b() >= this.f && ig9Var.b() < this.h) {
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
    public final void t(ig9 ig9Var, int i) {
        View view = ig9Var.a;
        int i2 = this.e;
        p5c p5cVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(p5cVar.F);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            ni5 ni5Var = (ni5) view;
            TLRPC.Chat chat = (TLRPC.Chat) p5cVar.f.get(i - this.f);
            String str = (String) p5cVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            ni5Var.e(chat, str2, str, z);
            ni5Var.c(p5cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        String M0;
        ni5 ni5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        ni5Var = new ni5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        ni5Var = new f54(viewGroup.getContext(), bm.M(12.0f));
                    }
                } else {
                    zk5 zk5Var = new zk5(viewGroup.getContext(), nwb.L6, 21, 8, false, null);
                    zk5Var.setHeight(54);
                    zk5Var.setText(kh6.M0(2131748948, null));
                    ni5Var = zk5Var;
                }
            } else {
                View skaVar = new ska(viewGroup.getContext(), (op9) null);
                Drawable X0 = nwb.X0(viewGroup.getContext(), 2131231235, nwb.b7);
                int i2 = nwb.a7;
                ColorDrawable colorDrawable = new ColorDrawable(nwb.x0(null, i2, false));
                zo2 zo2Var = new zo2(colorDrawable, X0);
                zo2Var.x = true;
                skaVar.setBackground(zo2Var);
                lxb.x(skaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                ni5Var = skaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = nwb.m9;
            lxb.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            bh4.w(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, k1f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            lxb.X(textView2, nwb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, k1f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(bm.M(12.0f));
            textPaint.setTypeface(bm.o());
            m91 m91Var = new m91(context, new Paint(1), textPaint);
            m91Var.setWillNotDraw(false);
            m91Var.addView(imageView, k1f.e(-2, -2, 1));
            frameLayout.addView(m91Var, k1f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(kh6.M0(2131743627, null));
            imageView.setImageResource(2131231240);
            p5c p5cVar = this.r;
            p5cVar.y = frameLayout;
            int i4 = p5cVar.H;
            if (i4 == 0) {
                M0 = kh6.M0(2131743624, null);
            } else if (i4 == 1) {
                M0 = kh6.M0(2131743625, null);
            } else {
                M0 = kh6.M0(2131743626, null);
            }
            p5cVar.y.setMessageText(M0);
            uf9 uf9Var = new uf9(-1, -2);
            ((ViewGroup.MarginLayoutParams) uf9Var).bottomMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) uf9Var).topMargin = bm.M(23.0f);
            p5cVar.y.setLayoutParams(uf9Var);
            ni5Var = frameLayout;
        }
        return new ig9(ni5Var);
    }
}
