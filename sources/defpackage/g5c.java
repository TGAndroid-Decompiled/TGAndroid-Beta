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
public final class g5c extends xe9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final j5c r;

    public g5c(j5c j5cVar) {
        this.r = j5cVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.b() >= this.f && zf9Var.b() < this.h) {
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
    public final void t(zf9 zf9Var, int i) {
        View view = zf9Var.a;
        int i2 = this.e;
        j5c j5cVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(j5cVar.F);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            mi5 mi5Var = (mi5) view;
            TLRPC.Chat chat = (TLRPC.Chat) j5cVar.f.get(i - this.f);
            String str = (String) j5cVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            mi5Var.e(chat, str2, str, z);
            mi5Var.c(j5cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        String M0;
        mi5 mi5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        mi5Var = new mi5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        mi5Var = new d54(viewGroup.getContext(), am.M(12.0f));
                    }
                } else {
                    yk5 yk5Var = new yk5(viewGroup.getContext(), jwb.L6, 21, 8, false, null);
                    yk5Var.setHeight(54);
                    yk5Var.setText(jh6.M0(2131748940, null));
                    mi5Var = yk5Var;
                }
            } else {
                View mkaVar = new mka(viewGroup.getContext(), (gp9) null);
                Drawable X0 = jwb.X0(viewGroup.getContext(), 2131231235, jwb.b7);
                int i2 = jwb.a7;
                ColorDrawable colorDrawable = new ColorDrawable(jwb.x0(null, i2, false));
                zo2 zo2Var = new zo2(colorDrawable, X0);
                zo2Var.x = true;
                mkaVar.setBackground(zo2Var);
                hxb.x(mkaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                mi5Var = mkaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = jwb.m9;
            hxb.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            ah4.w(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, b1f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            hxb.X(textView2, jwb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, b1f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(am.M(12.0f));
            textPaint.setTypeface(am.o());
            m91 m91Var = new m91(context, new Paint(1), textPaint);
            m91Var.setWillNotDraw(false);
            m91Var.addView(imageView, b1f.e(-2, -2, 1));
            frameLayout.addView(m91Var, b1f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(jh6.M0(2131743613, null));
            imageView.setImageResource(2131231240);
            j5c j5cVar = this.r;
            j5cVar.y = frameLayout;
            int i4 = j5cVar.H;
            if (i4 == 0) {
                M0 = jh6.M0(2131743610, null);
            } else if (i4 == 1) {
                M0 = jh6.M0(2131743611, null);
            } else {
                M0 = jh6.M0(2131743612, null);
            }
            j5cVar.y.setMessageText(M0);
            lf9 lf9Var = new lf9(-1, -2);
            ((ViewGroup.MarginLayoutParams) lf9Var).bottomMargin = am.M(16.0f);
            ((ViewGroup.MarginLayoutParams) lf9Var).topMargin = am.M(23.0f);
            j5cVar.y.setLayoutParams(lf9Var);
            mi5Var = frameLayout;
        }
        return new zf9(mi5Var);
    }
}
