package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class oza extends FrameLayout implements ab4, fwb {
    public final iwb a;
    public final FrameLayout b;
    public final r25 c;
    public final lf0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final nn0 r;
    public boolean s;
    public mza w;

    public oza(Context context, iwb iwbVar) {
        super(context);
        this.r = new nn0(0, this, t63.h, 320L, false);
        this.a = iwbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        r25 r25Var = new r25(frameLayout, iwbVar, true);
        this.c = r25Var;
        frameLayout.setBackground(r25Var);
        r25Var.x = true;
        addView(frameLayout, k1f.e(-1, -1, 119));
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.getImageReceiver().M(0);
        addView(lf0Var, k1f.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, k1f.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(bm.M(5.0f), bm.M(1.0f), bm.M(5.0f), bm.M(1.0f));
        textView2.setBackground(nwb.b0(bm.M(10.0f), 285212671));
        addView(textView2, k1f.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    public final void a() {
        int f;
        r25 r25Var = this.c;
        r25Var.C = null;
        Integer num = this.h;
        nn0 nn0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = nwb.v(nwb.x0(null, nwb.d6, false), nwb.r1(bm.U1(0.15f, 1.0f, nn0Var.e), this.h.intValue()));
            r25Var.C = this.h;
            this.b.invalidate();
            textView.setTextColor(vo2.f(nn0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = nwb.d6;
            int x0 = nwb.x0(null, i, false);
            int i2 = nwb.G6;
            int f2 = vo2.f(nn0Var.e, vo2.f(0.05f, x0, nwb.x0(null, i2, false)), nwb.x0(null, nwb.Di, false));
            textView.setTextColor(vo2.f(nn0Var.e, vo2.f(0.5f, nwb.x0(null, i, false), nwb.x0(null, i2, false)), -1));
            f = f2;
        } else {
            f = vo2.f(0.5f, vo2.o(this.w.a.center_color, 255), vo2.o(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (nwb.H1(textView.getBackground(), f, false)) {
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
            TLRPC.PhotoSize x = hf4.x(document.thumbs, bm.M(100.0f), false, null, false);
            tob f = vr3.f(document, nwb.a7, 0.3f, null);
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
            lf0Var.setLayoutParams(k1f.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            lf0Var.k(ws5.b(document), sb2, ws5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        a();
    }

    @Override
    public final void updateColors() {
        mza mzaVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((mzaVar = this.w) != null && mzaVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
