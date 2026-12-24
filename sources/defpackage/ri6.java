package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ri6 extends FrameLayout {
    public final e9b a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public ri6(Context context, h8c h8cVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        e9b e9bVar = new e9b(context);
        this.a = e9bVar;
        e9bVar.setPadding(cn.M(18.0f), cn.M(13.0f), cn.M(50.0f), cn.M(13.0f));
        e9bVar.setTextSize(1, 16.0f);
        e9bVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        e9bVar.setSingleLine(true);
        n9c.X(e9bVar, l8c.A6, h8cVar);
        e9bVar.r = false;
        frameLayout.addView(e9bVar, mgf.e(-2, -2, 17));
        int M = cn.M(8.0f);
        int i = l8c.Y6;
        int u0 = l8c.u0(i, h8cVar);
        int i2 = l8c.c6;
        int p = or2.p(l8c.u0(i2, h8cVar), 76);
        l4a h0 = l8c.h0(M, M, M, M, u0, p, p);
        j9c M2 = n9c.M(i);
        j9c g = n9c.g(i2, 76);
        frameLayout.setBackground(h0);
        n9c.j(frameLayout, h0, M2, g, h8cVar);
        addView(frameLayout, mgf.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ri6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ri6 ri6Var = this.b;
                switch (b) {
                    case 0:
                        cn.g(ri6Var.d);
                        return;
                    default:
                        cn.g(ri6Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231795);
        n9c.s(imageView, l8c.d5, h8cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        int M3 = cn.M(20.0f);
        int p2 = or2.p(l8c.u0(i2, h8cVar), 76);
        imageView.setBackground(l8c.h0(M3, M3, M3, M3, 0, p2, p2));
        addView(imageView, mgf.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ri6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ri6 ri6Var = this.b;
                switch (b) {
                    case 0:
                        cn.g(ri6Var.d);
                        return;
                    default:
                        cn.g(ri6Var.d);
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
        e9b e9bVar = this.a;
        e9bVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new d7c(obj, 0), 0, spannableStringBuilder.length(), 33);
        e9bVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new qr3(runnable, (byte) 6));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = y50.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
