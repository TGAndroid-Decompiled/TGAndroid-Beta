package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class n86 extends FrameLayout {
    public final oua a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public n86(Context context, vsb vsbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        oua ouaVar = new oua(context);
        this.a = ouaVar;
        ouaVar.setPadding(gl.M(18.0f), gl.M(13.0f), gl.M(50.0f), gl.M(13.0f));
        ouaVar.setTextSize(1, 16.0f);
        ouaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        ouaVar.setSingleLine(true);
        xtb.X(ouaVar, zsb.G6, vsbVar);
        ouaVar.r = false;
        frameLayout.addView(ouaVar, rxe.e(-2, -2, 17));
        int M = gl.M(8.0f);
        int i = zsb.e7;
        int v0 = zsb.v0(i, vsbVar);
        int i2 = zsb.i6;
        int o = yn2.o(zsb.v0(i2, vsbVar), 76);
        rf0 i0 = zsb.i0(M, M, M, M, v0, o, o);
        ttb M2 = xtb.M(i);
        ttb g = xtb.g(i2, 76);
        frameLayout.setBackground(i0);
        xtb.j(frameLayout, i0, M2, g, vsbVar);
        addView(frameLayout, rxe.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final n86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n86 n86Var = this.b;
                switch (b) {
                    case 0:
                        gl.g(n86Var.d);
                        return;
                    default:
                        gl.g(n86Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231789);
        xtb.s(imageView, zsb.j5, vsbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        int M3 = gl.M(20.0f);
        int o2 = yn2.o(zsb.v0(i2, vsbVar), 76);
        imageView.setBackground(zsb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, rxe.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final n86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n86 n86Var = this.b;
                switch (b) {
                    case 0:
                        gl.g(n86Var.d);
                        return;
                    default:
                        gl.g(n86Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = gl.M(18.0f);
        int M2 = gl.M(14.0f);
        int M3 = gl.M(14.0f);
        int M4 = gl.M(18.0f);
        oua ouaVar = this.a;
        ouaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new srb(obj, 0), 0, spannableStringBuilder.length(), 33);
        ouaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new im3(runnable, (byte) 4));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = m00.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
