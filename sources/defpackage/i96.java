package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class i96 extends FrameLayout {
    public final lva a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public i96(Context context, stb stbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        lva lvaVar = new lva(context);
        this.a = lvaVar;
        lvaVar.setPadding(ol.M(18.0f), ol.M(13.0f), ol.M(50.0f), ol.M(13.0f));
        lvaVar.setTextSize(1, 16.0f);
        lvaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        lvaVar.setSingleLine(true);
        vub.X(lvaVar, xtb.G6, stbVar);
        lvaVar.r = false;
        frameLayout.addView(lvaVar, tye.e(-2, -2, 17));
        int M = ol.M(8.0f);
        int i = xtb.e7;
        int v0 = xtb.v0(i, stbVar);
        int i2 = xtb.i6;
        int o = lo2.o(xtb.v0(i2, stbVar), 76);
        eg0 i0 = xtb.i0(M, M, M, M, v0, o, o);
        rub M2 = vub.M(i);
        rub g = vub.g(i2, 76);
        frameLayout.setBackground(i0);
        vub.j(frameLayout, i0, M2, g, stbVar);
        addView(frameLayout, tye.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final i96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i96 i96Var = this.b;
                switch (b) {
                    case 0:
                        ol.g(i96Var.d);
                        return;
                    default:
                        ol.g(i96Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231789);
        vub.s(imageView, xtb.j5, stbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        int M3 = ol.M(20.0f);
        int o2 = lo2.o(xtb.v0(i2, stbVar), 76);
        imageView.setBackground(xtb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, tye.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final i96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i96 i96Var = this.b;
                switch (b) {
                    case 0:
                        ol.g(i96Var.d);
                        return;
                    default:
                        ol.g(i96Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = ol.M(18.0f);
        int M2 = ol.M(14.0f);
        int M3 = ol.M(14.0f);
        int M4 = ol.M(18.0f);
        lva lvaVar = this.a;
        lvaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new qsb(obj, 0), 0, spannableStringBuilder.length(), 33);
        lvaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new bn3(runnable, (byte) 4));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = z00.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
