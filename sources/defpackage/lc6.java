package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class lc6 extends FrameLayout {
    public final qza a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public lc6(Context context, ule uleVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        qza qzaVar = new qza(context);
        this.a = qzaVar;
        qzaVar.setPadding(nm.M(18.0f), nm.M(13.0f), nm.M(50.0f), nm.M(13.0f));
        qzaVar.setTextSize(1, 16.0f);
        qzaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        qzaVar.setSingleLine(true);
        ane.X(qzaVar, yle.A6, uleVar);
        qzaVar.r = false;
        frameLayout.addView(qzaVar, euh.e(-2, -2, 17));
        int M = nm.M(8.0f);
        int i = yle.Y6;
        int u0 = yle.u0(i, uleVar);
        int i2 = yle.c6;
        int p = so2.p(yle.u0(i2, uleVar), 76);
        qw9 h0 = yle.h0(M, M, M, M, u0, p, p);
        wme M2 = ane.M(i);
        wme g = ane.g(i2, 76);
        frameLayout.setBackground(h0);
        ane.j(frameLayout, h0, M2, g, uleVar);
        addView(frameLayout, euh.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final lc6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lc6 lc6Var = this.b;
                switch (b) {
                    case 0:
                        nm.g(lc6Var.d);
                        return;
                    default:
                        nm.g(lc6Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231795);
        ane.s(imageView, yle.d5, uleVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        int M3 = nm.M(20.0f);
        int p2 = so2.p(yle.u0(i2, uleVar), 76);
        imageView.setBackground(yle.h0(M3, M3, M3, M3, 0, p2, p2));
        addView(imageView, euh.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final lc6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lc6 lc6Var = this.b;
                switch (b) {
                    case 0:
                        nm.g(lc6Var.d);
                        return;
                    default:
                        nm.g(lc6Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = nm.M(18.0f);
        int M2 = nm.M(14.0f);
        int M3 = nm.M(14.0f);
        int M4 = nm.M(18.0f);
        qza qzaVar = this.a;
        qzaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new pke(obj, 0), 0, spannableStringBuilder.length(), 33);
        qzaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new ko3(runnable, (byte) 6));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = h50.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
