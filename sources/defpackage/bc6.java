package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class bc6 extends FrameLayout {
    public final kza a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public bc6(Context context, yxb yxbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        kza kzaVar = new kza(context);
        this.a = kzaVar;
        kzaVar.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(50.0f), bm.M(13.0f));
        kzaVar.setTextSize(1, 16.0f);
        kzaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        kzaVar.setSingleLine(true);
        ezb.X(kzaVar, cyb.A6, yxbVar);
        kzaVar.r = false;
        frameLayout.addView(kzaVar, h3f.e(-2, -2, 17));
        int M = bm.M(8.0f);
        int i = cyb.Y6;
        int u0 = cyb.u0(i, yxbVar);
        int i2 = cyb.c6;
        int o = hp2.o(cyb.u0(i2, yxbVar), 76);
        wv9 g0 = cyb.g0(M, M, M, M, u0, o, o);
        azb M2 = ezb.M(i);
        azb g = ezb.g(i2, 76);
        frameLayout.setBackground(g0);
        ezb.j(frameLayout, g0, M2, g, yxbVar);
        addView(frameLayout, h3f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final bc6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bc6 bc6Var = this.b;
                switch (b) {
                    case 0:
                        bm.g(bc6Var.d);
                        return;
                    default:
                        bm.g(bc6Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231790);
        ezb.s(imageView, cyb.d5, yxbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        int M3 = bm.M(20.0f);
        int o2 = hp2.o(cyb.u0(i2, yxbVar), 76);
        imageView.setBackground(cyb.g0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, h3f.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final bc6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bc6 bc6Var = this.b;
                switch (b) {
                    case 0:
                        bm.g(bc6Var.d);
                        return;
                    default:
                        bm.g(bc6Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = bm.M(18.0f);
        int M2 = bm.M(14.0f);
        int M3 = bm.M(14.0f);
        int M4 = bm.M(18.0f);
        kza kzaVar = this.a;
        kzaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new wwb(obj, 0), 0, spannableStringBuilder.length(), 33);
        kzaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new xn3(runnable, (byte) 5));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = o40.j("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
