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
public final class ngc extends tn9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final qgc r;

    public ngc(qgc qgcVar) {
        this.r = qgcVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.b() >= this.f && vo9Var.b() < this.h) {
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
    public final void t(vo9 vo9Var, int i) {
        View view = vo9Var.a;
        int i2 = this.e;
        qgc qgcVar = this.r;
        if (i >= i2 && i2 > 0) {
            view.setAlpha(qgcVar.I);
        } else {
            view.setAlpha(1.0f);
        }
        if (d(i) == 4) {
            ip5 ip5Var = (ip5) view;
            TLRPC.Chat chat = (TLRPC.Chat) qgcVar.f.get(i - this.f);
            String str = (String) qgcVar.h.get(i - this.f);
            String str2 = chat.title;
            boolean z = true;
            if (i == this.h - 1) {
                z = false;
            }
            ip5Var.e(chat, str2, str, z);
            ip5Var.c(qgcVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        String M0;
        ip5 ip5Var;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        ip5Var = new ip5(viewGroup.getContext(), 1, 0, false);
                    } else {
                        ip5Var = new s94(viewGroup.getContext(), cn.M(12.0f));
                    }
                } else {
                    tr5 tr5Var = new tr5(viewGroup.getContext(), d7c.F6, 21, 8, false, null);
                    tr5Var.setHeight(54);
                    tr5Var.setText(uo6.M0(2131748852, null));
                    ip5Var = tr5Var;
                }
            } else {
                View quaVar = new qua(viewGroup.getContext(), (hd9) null);
                Drawable Y0 = d7c.Y0(viewGroup.getContext(), 2131231238, d7c.V6);
                int i2 = d7c.U6;
                ColorDrawable colorDrawable = new ColorDrawable(d7c.v0(null, i2, false));
                qr2 qr2Var = new qr2(colorDrawable, Y0);
                qr2Var.x = true;
                quaVar.setBackground(qr2Var);
                f8c.x(quaVar, colorDrawable, i2, null, PorterDuff.Mode.SRC_IN);
                ip5Var = quaVar;
            }
        } else {
            Context context = viewGroup.getContext();
            ?? frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            int i3 = d7c.g9;
            f8c.s(imageView, i3, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            pl4.w(textView, i3, null, 1, 20.0f);
            textView.setGravity(17);
            frameLayout.addView(textView, eff.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.a = textView2;
            f8c.X(textView2, d7c.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            frameLayout.addView(textView2, eff.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(cn.M(12.0f));
            textPaint.setTypeface(cn.o());
            db1 db1Var = new db1(context, new Paint(1), textPaint);
            db1Var.setWillNotDraw(false);
            db1Var.addView(imageView, eff.e(-2, -2, 1));
            frameLayout.addView(db1Var, eff.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(uo6.M0(2131743488, null));
            imageView.setImageResource(2131231243);
            qgc qgcVar = this.r;
            qgcVar.y = frameLayout;
            int i4 = qgcVar.K;
            if (i4 == 0) {
                M0 = uo6.M0(2131743485, null);
            } else if (i4 == 1) {
                M0 = uo6.M0(2131743486, null);
            } else {
                M0 = uo6.M0(2131743487, null);
            }
            qgcVar.y.setMessageText(M0);
            ho9 ho9Var = new ho9(-1, -2);
            ((ViewGroup.MarginLayoutParams) ho9Var).bottomMargin = cn.M(16.0f);
            ((ViewGroup.MarginLayoutParams) ho9Var).topMargin = cn.M(23.0f);
            qgcVar.y.setLayoutParams(ho9Var);
            ip5Var = frameLayout;
        }
        return new vo9(ip5Var);
    }
}
