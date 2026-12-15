package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class v0b extends FrameLayout implements pb4, vxb {
    public final yxb a;
    public final FrameLayout b;
    public final g35 c;
    public final mf0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final on0 r;
    public boolean s;
    public t0b w;

    public v0b(Context context, yxb yxbVar) {
        super(context);
        this.r = new on0(0, this, f73.h, 320L, false);
        this.a = yxbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        g35 g35Var = new g35(yxbVar, frameLayout, true);
        this.c = g35Var;
        frameLayout.setBackground(g35Var);
        g35Var.x = true;
        addView(frameLayout, h3f.e(-1, -1, 119));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.getImageReceiver().M(0);
        addView(mf0Var, h3f.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, h3f.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(bm.M(5.0f), bm.M(1.0f), bm.M(5.0f), bm.M(1.0f));
        textView2.setBackground(cyb.Y(bm.M(10.0f), 285212671));
        addView(textView2, h3f.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    public final void a() {
        int f;
        g35 g35Var = this.c;
        g35Var.C = null;
        Integer num = this.h;
        on0 on0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = cyb.s(cyb.v0(null, cyb.X5, false), cyb.p1(bm.U1(0.15f, 1.0f, on0Var.e), this.h.intValue()));
            g35Var.C = this.h;
            this.b.invalidate();
            textView.setTextColor(hp2.f(on0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = cyb.X5;
            int v0 = cyb.v0(null, i, false);
            int i2 = cyb.A6;
            int f2 = hp2.f(on0Var.e, hp2.f(0.05f, v0, cyb.v0(null, i2, false)), cyb.v0(null, cyb.xi, false));
            textView.setTextColor(hp2.f(on0Var.e, hp2.f(0.5f, cyb.v0(null, i, false), cyb.v0(null, i2, false)), -1));
            f = f2;
        } else {
            f = hp2.f(0.5f, hp2.o(this.w.a.center_color, 255), hp2.o(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (cyb.F1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        mf0 mf0Var = this.d;
        if (document == null) {
            mf0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = wf4.x(document.thumbs, bm.M(100.0f), false, null, false);
            hqb f = ks3.f(document, cyb.U6, 0.3f, null);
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
            mf0Var.setLayoutParams(h3f.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            mf0Var.k(st5.b(document), sb2, st5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        a();
    }

    @Override
    public final void updateColors() {
        t0b t0bVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((t0bVar = this.w) != null && t0bVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void E(float f, int i) {
    }
}
