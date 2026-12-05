package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class t96 extends FrameLayout {
    public final ywa a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public t96(Context context, hvb hvbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        ywa ywaVar = new ywa(context);
        this.a = ywaVar;
        ywaVar.setPadding(pl.M(18.0f), pl.M(13.0f), pl.M(50.0f), pl.M(13.0f));
        ywaVar.setTextSize(1, 16.0f);
        ywaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        ywaVar.setSingleLine(true);
        jwb.X(ywaVar, lvb.G6, hvbVar);
        ywaVar.r = false;
        frameLayout.addView(ywaVar, j0f.e(-2, -2, 17));
        int M = pl.M(8.0f);
        int i = lvb.e7;
        int v0 = lvb.v0(i, hvbVar);
        int i2 = lvb.i6;
        int o = mo2.o(lvb.v0(i2, hvbVar), 76);
        fg0 i0 = lvb.i0(M, M, M, M, v0, o, o);
        fwb M2 = jwb.M(i);
        fwb g = jwb.g(i2, 76);
        frameLayout.setBackground(i0);
        jwb.j(frameLayout, i0, M2, g, hvbVar);
        addView(frameLayout, j0f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final t96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                t96 t96Var = this.b;
                switch (b) {
                    case 0:
                        pl.g(t96Var.d);
                        return;
                    default:
                        pl.g(t96Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231789);
        jwb.s(imageView, lvb.j5, hvbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        int M3 = pl.M(20.0f);
        int o2 = mo2.o(lvb.v0(i2, hvbVar), 76);
        imageView.setBackground(lvb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, j0f.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final t96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                t96 t96Var = this.b;
                switch (b) {
                    case 0:
                        pl.g(t96Var.d);
                        return;
                    default:
                        pl.g(t96Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = pl.M(18.0f);
        int M2 = pl.M(14.0f);
        int M3 = pl.M(14.0f);
        int M4 = pl.M(18.0f);
        ywa ywaVar = this.a;
        ywaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new dub(obj, 0), 0, spannableStringBuilder.length(), 33);
        ywaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new bn3(runnable, (byte) 5));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = a10.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
