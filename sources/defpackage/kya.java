package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class kya extends FrameLayout implements sa4, evb {
    public final hvb a;
    public final FrameLayout b;
    public final h15 c;
    public final bf0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final dn0 r;
    public boolean s;
    public iya w;

    public kya(Context context, hvb hvbVar) {
        super(context);
        this.r = new dn0(0, this, j63.h, 320L, false);
        this.a = hvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        h15 h15Var = new h15(frameLayout, hvbVar, true);
        this.c = h15Var;
        frameLayout.setBackground(h15Var);
        h15Var.x = true;
        addView(frameLayout, j0f.e(-1, -1, 119));
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        bf0Var.getImageReceiver().M(0);
        addView(bf0Var, j0f.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, j0f.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(pl.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(pl.M(5.0f), pl.M(1.0f), pl.M(5.0f), pl.M(1.0f));
        textView2.setBackground(lvb.b0(pl.M(10.0f), 285212671));
        addView(textView2, j0f.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        a();
    }

    public final void a() {
        int f;
        h15 h15Var = this.c;
        h15Var.A = null;
        Integer num = this.h;
        dn0 dn0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = lvb.v(lvb.w0(null, lvb.d6, false), lvb.p1(pl.T1(0.15f, 1.0f, dn0Var.e), this.h.intValue()));
            h15Var.A = this.h;
            this.b.invalidate();
            textView.setTextColor(mo2.f(dn0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = lvb.d6;
            int w0 = lvb.w0(null, i, false);
            int i2 = lvb.G6;
            int f2 = mo2.f(dn0Var.e, mo2.f(0.05f, w0, lvb.w0(null, i2, false)), lvb.w0(null, lvb.Fi, false));
            textView.setTextColor(mo2.f(dn0Var.e, mo2.f(0.5f, lvb.w0(null, i, false), lvb.w0(null, i2, false)), -1));
            f = f2;
        } else {
            f = mo2.f(0.5f, mo2.o(this.w.a.center_color, 255), mo2.o(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (lvb.F1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        bf0 bf0Var = this.d;
        if (document == null) {
            bf0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = ze4.x(document.thumbs, pl.M(100.0f), false, null, false);
            pnb f = nr3.f(document, lvb.a7, 0.3f, null);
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
            bf0Var.setLayoutParams(j0f.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            bf0Var.k(lr5.b(document), sb2, lr5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        iya iyaVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((iyaVar = this.w) != null && iyaVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void J(float f, int i) {
    }
}
