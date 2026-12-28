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
public final class bse extends jf9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final dse r;

    public bse(dse dseVar) {
        this.r = dseVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.b() >= this.f && kg9Var.b() < this.h) {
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
    public final void t(kg9 kg9Var, int i) {
        View view = kg9Var.a;
        int i2 = this.e;
        dse dseVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(dseVar.I);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            qj5 qj5Var = (qj5) view;
            tub tubVar = (tub) dseVar.f.get(i - this.f);
            String str = (String) dseVar.h.get(i - this.f);
            String str2 = tubVar.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            qj5Var.e(tubVar, str2, str, z);
            qj5Var.c(dseVar.x.contains(Long.valueOf(tubVar.id)), false);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        String M0;
        qj5 qj5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        qj5Var = new qj5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        qj5Var = new y54(viewGroup.getContext(), nm.M(12.0f));
                    }
                } else {
                    zl5 zl5Var = new zl5(viewGroup.getContext(), aje.F6, 21, 8, false, null);
                    zl5Var.setHeight(54);
                    zl5Var.setText(ki6.M0(2131748852, null));
                    qj5Var = zl5Var;
                }
            } else {
                View ykaVar = new yka(viewGroup.getContext(), (g59) null);
                Drawable Y0 = aje.Y0(viewGroup.getContext(), 2131231238, aje.V6);
                int i2 = aje.U6;
                ColorDrawable colorDrawable = new ColorDrawable(aje.v0(null, i2, false));
                vo2 vo2Var = new vo2(colorDrawable, Y0);
                vo2Var.x = true;
                ykaVar.setBackground(vo2Var);
                cke.x(ykaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                qj5Var = ykaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = aje.g9;
            cke.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            rh4.w(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, nqh.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            cke.X(textView2, aje.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, nqh.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(nm.M(12.0f));
            textPaint.setTypeface(nm.o());
            u91 u91Var = new u91(context, new Paint(1), textPaint);
            u91Var.setWillNotDraw(false);
            u91Var.addView(imageView, nqh.e(-2, -2, 1));
            frameLayout.addView(u91Var, nqh.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(ki6.M0(2131743488, null));
            imageView.setImageResource(2131231243);
            dse dseVar = this.r;
            dseVar.y = frameLayout;
            int i4 = dseVar.K;
            if (i4 == 0) {
                M0 = ki6.M0(2131743485, null);
            } else if (i4 == 1) {
                M0 = ki6.M0(2131743486, null);
            } else {
                M0 = ki6.M0(2131743487, null);
            }
            dseVar.y.setMessageText(M0);
            wf9 wf9Var = new wf9(-1, -2);
            ((ViewGroup.MarginLayoutParams) wf9Var).bottomMargin = nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) wf9Var).topMargin = nm.M(23.0f);
            dseVar.y.setLayoutParams(wf9Var);
            qj5Var = frameLayout;
        }
        return new kg9(qj5Var);
    }
}
