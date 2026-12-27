package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class gab extends FrameLayout implements ag4, hrd {
    public final krd a;
    public final FrameLayout b;
    public final o85 c;
    public final vg0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final bp0 r;
    public boolean s;
    public eab w;

    public gab(Context context, krd krdVar) {
        super(context);
        this.r = new bp0(0, this, d93.h, 320L, false);
        this.a = krdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        o85 o85Var = new o85(krdVar, frameLayout, true);
        this.c = o85Var;
        frameLayout.setBackground(o85Var);
        o85Var.x = true;
        addView(frameLayout, tzg.e(-1, -1, 119));
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.getImageReceiver().L(0);
        addView(vg0Var, tzg.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(an.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, tzg.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(an.M(5.0f), an.M(1.0f), an.M(5.0f), an.M(1.0f));
        textView2.setBackground(ord.Z(an.M(10.0f), 285212671));
        addView(textView2, tzg.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        a();
    }

    public final void a() {
        int f;
        o85 o85Var = this.c;
        o85Var.B = null;
        Integer num = this.h;
        bp0 bp0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = ord.s(ord.v0(null, ord.X5, false), ord.q1(an.V1(0.15f, 1.0f, bp0Var.e), this.h.intValue()));
            o85Var.B = this.h;
            this.b.invalidate();
            textView.setTextColor(gr2.f(bp0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = ord.X5;
            int v0 = ord.v0(null, i, false);
            int i2 = ord.A6;
            int f2 = gr2.f(bp0Var.e, gr2.f(0.05f, v0, ord.v0(null, i2, false)), ord.v0(null, ord.xi, false));
            textView.setTextColor(gr2.f(bp0Var.e, gr2.f(0.5f, ord.v0(null, i, false), ord.v0(null, i2, false)), -1));
            f = f2;
        } else {
            f = gr2.f(0.5f, gr2.p(this.w.a.center_color, 255), gr2.p(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (ord.G1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        vg0 vg0Var = this.d;
        if (document == null) {
            vg0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize y = hk4.y(document.thumbs, an.M(100.0f), false, null, false);
            j0c f = bw3.f(document, ord.U6, 0.3f, null);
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
            vg0Var.setLayoutParams(tzg.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            vg0Var.k(oz5.b(document), sb2, oz5.c(y, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        eab eabVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((eabVar = this.w) != null && eabVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void e0(float f, int i) {
    }
}
