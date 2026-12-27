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
public final class a1e extends no9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final d1e r;

    public a1e(d1e d1eVar) {
        this.r = d1eVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.b() >= this.f && pp9Var.b() < this.h) {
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
    public final void t(pp9 pp9Var, int i) {
        View view = pp9Var.a;
        int i2 = this.e;
        d1e d1eVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(d1eVar.I);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            dp5 dp5Var = (dp5) view;
            TLRPC.Chat chat = (TLRPC.Chat) d1eVar.f.get(i - this.f);
            String str = (String) d1eVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            dp5Var.e(chat, str2, str, z);
            dp5Var.c(d1eVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        String M0;
        dp5 dp5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        dp5Var = new dp5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        dp5Var = new o94(viewGroup.getContext(), an.M(12.0f));
                    }
                } else {
                    or5 or5Var = new or5(viewGroup.getContext(), ord.F6, 21, 8, false, null);
                    or5Var.setHeight(54);
                    or5Var.setText(qo6.M0(2131748852, null));
                    dp5Var = or5Var;
                }
            } else {
                View ivaVar = new iva(viewGroup.getContext(), (de9) null);
                Drawable Y0 = ord.Y0(viewGroup.getContext(), 2131231238, ord.V6);
                int i2 = ord.U6;
                ColorDrawable colorDrawable = new ColorDrawable(ord.v0(null, i2, false));
                kr2 kr2Var = new kr2(colorDrawable, Y0);
                kr2Var.x = true;
                ivaVar.setBackground(kr2Var);
                qsd.x(ivaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                dp5Var = ivaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = ord.g9;
            qsd.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            kl4.w(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, tzg.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            qsd.X(textView2, ord.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, tzg.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(an.M(12.0f));
            textPaint.setTypeface(an.o());
            za1 za1Var = new za1(context, new Paint(1), textPaint);
            za1Var.setWillNotDraw(false);
            za1Var.addView(imageView, tzg.e(-2, -2, 1));
            frameLayout.addView(za1Var, tzg.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(qo6.M0(2131743488, null));
            imageView.setImageResource(2131231243);
            d1e d1eVar = this.r;
            d1eVar.y = frameLayout;
            int i4 = d1eVar.K;
            if (i4 == 0) {
                M0 = qo6.M0(2131743485, null);
            } else if (i4 == 1) {
                M0 = qo6.M0(2131743486, null);
            } else {
                M0 = qo6.M0(2131743487, null);
            }
            d1eVar.y.setMessageText(M0);
            bp9 bp9Var = new bp9(-1, -2);
            ((ViewGroup.MarginLayoutParams) bp9Var).bottomMargin = an.M(16.0f);
            ((ViewGroup.MarginLayoutParams) bp9Var).topMargin = an.M(23.0f);
            d1eVar.y.setLayoutParams(bp9Var);
            dp5Var = frameLayout;
        }
        return new pp9(dp5Var);
    }
}
