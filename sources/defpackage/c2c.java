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
public final class c2c extends sb9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final f2c r;

    public c2c(f2c f2cVar) {
        this.r = f2cVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.b() >= this.f && yc9Var.b() < this.h) {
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
    public final void t(yc9 yc9Var, int i) {
        View view = yc9Var.a;
        int i2 = this.e;
        f2c f2cVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(f2cVar.F);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            bg5 bg5Var = (bg5) view;
            TLRPC.Chat chat = (TLRPC.Chat) f2cVar.f.get(i - this.f);
            String str = (String) f2cVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            bg5Var.e(chat, str2, str, z);
            bg5Var.c(f2cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        String M0;
        bg5 bg5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        bg5Var = new bg5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        bg5Var = new c44(viewGroup.getContext(), gl.M(12.0f));
                    }
                } else {
                    mi5 mi5Var = new mi5(viewGroup.getContext(), ctb.L6, 21, 8, false, null);
                    mi5Var.setHeight(54);
                    mi5Var.setText(ve6.M0(2131748956, null));
                    bg5Var = mi5Var;
                }
            } else {
                View ohaVar = new oha(viewGroup.getContext(), (mm9) null);
                Drawable W0 = ctb.W0(viewGroup.getContext(), 2131231235, ctb.b7);
                int i2 = ctb.a7;
                ColorDrawable colorDrawable = new ColorDrawable(ctb.w0(null, i2, false));
                co2 co2Var = new co2(colorDrawable, W0);
                co2Var.x = true;
                ohaVar.setBackground(co2Var);
                aub.x(ohaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                bg5Var = ohaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = ctb.m9;
            aub.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            of4.x(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, uxe.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            aub.X(textView2, ctb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, uxe.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(gl.M(12.0f));
            textPaint.setTypeface(gl.o());
            o81 o81Var = new o81(context, new Paint(1), textPaint);
            o81Var.setWillNotDraw(false);
            o81Var.addView(imageView, uxe.e(-2, -2, 1));
            frameLayout.addView(o81Var, uxe.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(ve6.M0(2131743686, null));
            imageView.setImageResource(2131231240);
            f2c f2cVar = this.r;
            f2cVar.y = frameLayout;
            int i4 = f2cVar.H;
            if (i4 == 0) {
                M0 = ve6.M0(2131743683, null);
            } else if (i4 == 1) {
                M0 = ve6.M0(2131743684, null);
            } else {
                M0 = ve6.M0(2131743685, null);
            }
            f2cVar.y.setMessageText(M0);
            kc9 kc9Var = new kc9(-1, -2);
            ((ViewGroup.MarginLayoutParams) kc9Var).bottomMargin = gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) kc9Var).topMargin = gl.M(23.0f);
            f2cVar.y.setLayoutParams(kc9Var);
            bg5Var = frameLayout;
        }
        return new yc9(bg5Var);
    }
}
