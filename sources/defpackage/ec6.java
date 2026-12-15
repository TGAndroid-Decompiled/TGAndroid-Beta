package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ec6 extends FrameLayout {
    public final nza a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public ec6(Context context, cyb cybVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        nza nzaVar = new nza(context);
        this.a = nzaVar;
        nzaVar.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(50.0f), bm.M(13.0f));
        nzaVar.setTextSize(1, 16.0f);
        nzaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        nzaVar.setSingleLine(true);
        izb.X(nzaVar, gyb.A6, cybVar);
        nzaVar.r = false;
        frameLayout.addView(nzaVar, l3f.e(-2, -2, 17));
        int M = bm.M(8.0f);
        int i = gyb.Y6;
        int u0 = gyb.u0(i, cybVar);
        int i2 = gyb.c6;
        int o = hp2.o(gyb.u0(i2, cybVar), 76);
        zv9 g0 = gyb.g0(M, M, M, M, u0, o, o);
        ezb M2 = izb.M(i);
        ezb g = izb.g(i2, 76);
        frameLayout.setBackground(g0);
        izb.j(frameLayout, g0, M2, g, cybVar);
        addView(frameLayout, l3f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ec6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ec6 ec6Var = this.b;
                switch (b) {
                    case 0:
                        bm.g(ec6Var.d);
                        return;
                    default:
                        bm.g(ec6Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231790);
        izb.s(imageView, gyb.d5, cybVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        int M3 = bm.M(20.0f);
        int o2 = hp2.o(gyb.u0(i2, cybVar), 76);
        imageView.setBackground(gyb.g0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, l3f.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ec6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ec6 ec6Var = this.b;
                switch (b) {
                    case 0:
                        bm.g(ec6Var.d);
                        return;
                    default:
                        bm.g(ec6Var.d);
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
        nza nzaVar = this.a;
        nzaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new axb(obj, 0), 0, spannableStringBuilder.length(), 33);
        nzaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new xn3(runnable, (byte) 5));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = o40.j("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
