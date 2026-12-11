package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class iza extends FrameLayout implements za4, bwb {
    public final ewb a;
    public final FrameLayout b;
    public final r25 c;
    public final lf0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final on0 r;
    public boolean s;
    public gza w;

    public iza(Context context, ewb ewbVar) {
        super(context);
        this.r = new on0(0, this, r63.h, 320L, false);
        this.a = ewbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        r25 r25Var = new r25(frameLayout, ewbVar, true);
        this.c = r25Var;
        frameLayout.setBackground(r25Var);
        r25Var.x = true;
        addView(frameLayout, b1f.e(-1, -1, 119));
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.getImageReceiver().M(0);
        addView(lf0Var, b1f.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(am.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, b1f.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(am.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(am.M(5.0f), am.M(1.0f), am.M(5.0f), am.M(1.0f));
        textView2.setBackground(jwb.b0(am.M(10.0f), 285212671));
        addView(textView2, b1f.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    public final void a() {
        int f;
        r25 r25Var = this.c;
        r25Var.C = null;
        Integer num = this.h;
        on0 on0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = jwb.v(jwb.x0(null, jwb.d6, false), jwb.r1(am.U1(0.15f, 1.0f, on0Var.e), this.h.intValue()));
            r25Var.C = this.h;
            this.b.invalidate();
            textView.setTextColor(vo2.f(on0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = jwb.d6;
            int x0 = jwb.x0(null, i, false);
            int i2 = jwb.G6;
            int f2 = vo2.f(on0Var.e, vo2.f(0.05f, x0, jwb.x0(null, i2, false)), jwb.x0(null, jwb.Di, false));
            textView.setTextColor(vo2.f(on0Var.e, vo2.f(0.5f, jwb.x0(null, i, false), jwb.x0(null, i2, false)), -1));
            f = f2;
        } else {
            f = vo2.f(0.5f, vo2.o(this.w.a.center_color, 255), vo2.o(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (jwb.H1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        lf0 lf0Var = this.d;
        if (document == null) {
            lf0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = gf4.x(document.thumbs, am.M(100.0f), false, null, false);
            pob f = ur3.f(document, jwb.a7, 0.3f, null);
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append("_");
            sb.append(i);
            if (z) {
                str = "_nolimit_pcache";
            } else {
                str = "";
            }
            sb.append(str);
            String sb2 = sb.toString();
            int i2 = (80 - i) / 2;
            lf0Var.setLayoutParams(b1f.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            lf0Var.k(vs5.b(document), sb2, vs5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        a();
    }

    @Override
    public final void updateColors() {
        gza gzaVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((gzaVar = this.w) != null && gzaVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void I(float f, int i) {
    }
}
