package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class db6 extends FrameLayout {
    public final xxa a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public db6(Context context, ewb ewbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        xxaVar.setPadding(am.M(18.0f), am.M(13.0f), am.M(50.0f), am.M(13.0f));
        xxaVar.setTextSize(1, 16.0f);
        xxaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        xxaVar.setSingleLine(true);
        hxb.X(xxaVar, jwb.G6, ewbVar);
        xxaVar.r = false;
        frameLayout.addView(xxaVar, b1f.e(-2, -2, 17));
        int M = am.M(8.0f);
        int i = jwb.e7;
        int w0 = jwb.w0(i, ewbVar);
        int i2 = jwb.i6;
        int o = vo2.o(jwb.w0(i2, ewbVar), 76);
        pg0 i0 = jwb.i0(M, M, M, M, w0, o, o);
        dxb M2 = hxb.M(i);
        dxb g = hxb.g(i2, 76);
        frameLayout.setBackground(i0);
        hxb.j(frameLayout, i0, M2, g, ewbVar);
        addView(frameLayout, b1f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final db6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                db6 db6Var = this.b;
                switch (b) {
                    case 0:
                        am.g(db6Var.d);
                        return;
                    default:
                        am.g(db6Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231790);
        hxb.s(imageView, jwb.j5, ewbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        int M3 = am.M(20.0f);
        int o2 = vo2.o(jwb.w0(i2, ewbVar), 76);
        imageView.setBackground(jwb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, b1f.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final db6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                db6 db6Var = this.b;
                switch (b) {
                    case 0:
                        am.g(db6Var.d);
                        return;
                    default:
                        am.g(db6Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = am.M(18.0f);
        int M2 = am.M(14.0f);
        int M3 = am.M(14.0f);
        int M4 = am.M(18.0f);
        xxa xxaVar = this.a;
        xxaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new cvb(obj, 0), 0, spannableStringBuilder.length(), 33);
        xxaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new kn3(runnable, (byte) 5));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = j10.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
