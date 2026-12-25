package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class pi6 extends FrameLayout {
    public final f8b a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public pi6(Context context, z6c z6cVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        f8b f8bVar = new f8b(context);
        this.a = f8bVar;
        f8bVar.setPadding(cn.M(18.0f), cn.M(13.0f), cn.M(50.0f), cn.M(13.0f));
        f8bVar.setTextSize(1, 16.0f);
        f8bVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        f8bVar.setSingleLine(true);
        f8c.X(f8bVar, d7c.A6, z6cVar);
        f8bVar.r = false;
        frameLayout.addView(f8bVar, eff.e(-2, -2, 17));
        int M = cn.M(8.0f);
        int i = d7c.Y6;
        int u0 = d7c.u0(i, z6cVar);
        int i2 = d7c.c6;
        int p = mr2.p(d7c.u0(i2, z6cVar), 76);
        k3a h0 = d7c.h0(M, M, M, M, u0, p, p);
        b8c M2 = f8c.M(i);
        b8c g = f8c.g(i2, 76);
        frameLayout.setBackground(h0);
        f8c.j(frameLayout, h0, M2, g, z6cVar);
        addView(frameLayout, eff.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final pi6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pi6 pi6Var = this.b;
                switch (b) {
                    case 0:
                        cn.g(pi6Var.d);
                        return;
                    default:
                        cn.g(pi6Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231795);
        f8c.s(imageView, d7c.d5, z6cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        int M3 = cn.M(20.0f);
        int p2 = mr2.p(d7c.u0(i2, z6cVar), 76);
        imageView.setBackground(d7c.h0(M3, M3, M3, M3, 0, p2, p2));
        addView(imageView, eff.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final pi6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pi6 pi6Var = this.b;
                switch (b) {
                    case 0:
                        cn.g(pi6Var.d);
                        return;
                    default:
                        cn.g(pi6Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = cn.M(18.0f);
        int M2 = cn.M(14.0f);
        int M3 = cn.M(14.0f);
        int M4 = cn.M(18.0f);
        f8b f8bVar = this.a;
        f8bVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new w5c(obj, 0), 0, spannableStringBuilder.length(), 33);
        f8bVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new or3(runnable, (byte) 6));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = y50.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
