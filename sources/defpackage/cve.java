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
public final class cve extends bh9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final eve r;

    public cve(eve eveVar) {
        this.r = eveVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.b() >= this.f && ci9Var.b() < this.h) {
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
    public final void t(ci9 ci9Var, int i) {
        View view = ci9Var.a;
        int i2 = this.e;
        eve eveVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(eveVar.I);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            sj5 sj5Var = (sj5) view;
            bxb bxbVar = (bxb) eveVar.f.get(i - this.f);
            String str = (String) eveVar.h.get(i - this.f);
            String str2 = bxbVar.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            sj5Var.e(bxbVar, str2, str, z);
            sj5Var.c(eveVar.x.contains(Long.valueOf(bxbVar.id)), false);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        String M0;
        sj5 sj5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        sj5Var = new sj5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        sj5Var = new z54(viewGroup.getContext(), nm.M(12.0f));
                    }
                } else {
                    bm5 bm5Var = new bm5(viewGroup.getContext(), yle.F6, 21, 8, false, null);
                    bm5Var.setHeight(54);
                    bm5Var.setText(fj6.M0(2131748852, null));
                    sj5Var = bm5Var;
                }
            } else {
                View tmaVar = new tma(viewGroup.getContext(), (y69) null);
                Drawable Y0 = yle.Y0(viewGroup.getContext(), 2131231238, yle.V6);
                int i2 = yle.U6;
                ColorDrawable colorDrawable = new ColorDrawable(yle.v0(null, i2, false));
                wo2 wo2Var = new wo2(colorDrawable, Y0);
                wo2Var.x = true;
                tmaVar.setBackground(wo2Var);
                ane.x(tmaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                sj5Var = tmaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = yle.g9;
            ane.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            sh4.w(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, euh.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            ane.X(textView2, yle.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, euh.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(nm.M(12.0f));
            textPaint.setTypeface(nm.o());
            v91 v91Var = new v91(context, new Paint(1), textPaint);
            v91Var.setWillNotDraw(false);
            v91Var.addView(imageView, euh.e(-2, -2, 1));
            frameLayout.addView(v91Var, euh.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(fj6.M0(2131743454, null));
            imageView.setImageResource(2131231243);
            eve eveVar = this.r;
            eveVar.y = frameLayout;
            int i4 = eveVar.K;
            if (i4 == 0) {
                M0 = fj6.M0(2131743451, null);
            } else if (i4 == 1) {
                M0 = fj6.M0(2131743452, null);
            } else {
                M0 = fj6.M0(2131743453, null);
            }
            eveVar.y.setMessageText(M0);
            oh9 oh9Var = new oh9(-1, -2);
            ((ViewGroup.MarginLayoutParams) oh9Var).bottomMargin = nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) oh9Var).topMargin = nm.M(23.0f);
            eveVar.y.setLayoutParams(oh9Var);
            sj5Var = frameLayout;
        }
        return new ci9(sj5Var);
    }
}
