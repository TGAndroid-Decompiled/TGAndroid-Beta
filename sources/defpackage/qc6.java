package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class qc6 extends FrameLayout {
    public final j1b a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public qc6(Context context, k0c k0cVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        j1b j1bVar = new j1b(context);
        this.a = j1bVar;
        j1bVar.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(50.0f), bm.M(13.0f));
        j1bVar.setTextSize(1, 16.0f);
        j1bVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        j1bVar.setSingleLine(true);
        r1c.X(j1bVar, p0c.A6, k0cVar);
        j1bVar.r = false;
        frameLayout.addView(j1bVar, o6f.e(-2, -2, 17));
        int M = bm.M(8.0f);
        int i = p0c.Y6;
        int u0 = p0c.u0(i, k0cVar);
        int i2 = p0c.c6;
        int p = fp2.p(p0c.u0(i2, k0cVar), 76);
        tx9 h0 = p0c.h0(M, M, M, M, u0, p, p);
        n1c M2 = r1c.M(i);
        n1c g = r1c.g(i2, 76);
        frameLayout.setBackground(h0);
        r1c.j(frameLayout, h0, M2, g, k0cVar);
        addView(frameLayout, o6f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final qc6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qc6 qc6Var = this.b;
                switch (b) {
                    case 0:
                        bm.g(qc6Var.d);
                        return;
                    default:
                        bm.g(qc6Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231794);
        r1c.s(imageView, p0c.d5, k0cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        int M3 = bm.M(20.0f);
        int p2 = fp2.p(p0c.u0(i2, k0cVar), 76);
        imageView.setBackground(p0c.h0(M3, M3, M3, M3, 0, p2, p2));
        addView(imageView, o6f.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final qc6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qc6 qc6Var = this.b;
                switch (b) {
                    case 0:
                        bm.g(qc6Var.d);
                        return;
                    default:
                        bm.g(qc6Var.d);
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
        j1b j1bVar = this.a;
        j1bVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new hzb(obj, 0), 0, spannableStringBuilder.length(), 33);
        j1bVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new xn3(runnable, (byte) 6));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = o40.j("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
