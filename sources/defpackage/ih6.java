package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ih6 extends FrameLayout {
    public final h7b a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public ih6(Context context, f6c f6cVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        h7b h7bVar = new h7b(context);
        this.a = h7bVar;
        h7bVar.setPadding(cm.M(18.0f), cm.M(13.0f), cm.M(50.0f), cm.M(13.0f));
        h7bVar.setTextSize(1, 16.0f);
        h7bVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        h7bVar.setSingleLine(true);
        m7c.X(h7bVar, j6c.A6, f6cVar);
        h7bVar.r = false;
        frameLayout.addView(h7bVar, zdf.e(-2, -2, 17));
        int M = cm.M(8.0f);
        int i = j6c.Y6;
        int u0 = j6c.u0(i, f6cVar);
        int i2 = j6c.c6;
        int o = lq2.o(j6c.u0(i2, f6cVar), 76);
        w2a g0 = j6c.g0(M, M, M, M, u0, o, o);
        i7c M2 = m7c.M(i);
        i7c g = m7c.g(i2, 76);
        frameLayout.setBackground(g0);
        m7c.j(frameLayout, g0, M2, g, f6cVar);
        addView(frameLayout, zdf.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ih6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ih6 ih6Var = this.b;
                switch (b) {
                    case 0:
                        cm.g(ih6Var.d);
                        return;
                    default:
                        cm.g(ih6Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231794);
        m7c.s(imageView, j6c.d5, f6cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        int M3 = cm.M(20.0f);
        int o2 = lq2.o(j6c.u0(i2, f6cVar), 76);
        imageView.setBackground(j6c.g0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, zdf.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ih6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ih6 ih6Var = this.b;
                switch (b) {
                    case 0:
                        cm.g(ih6Var.d);
                        return;
                    default:
                        cm.g(ih6Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = cm.M(18.0f);
        int M2 = cm.M(14.0f);
        int M3 = cm.M(14.0f);
        int M4 = cm.M(18.0f);
        h7b h7bVar = this.a;
        h7bVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new b5c(obj, 0), 0, spannableStringBuilder.length(), 33);
        h7bVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new lq3(runnable, (byte) 6));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = y40.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
