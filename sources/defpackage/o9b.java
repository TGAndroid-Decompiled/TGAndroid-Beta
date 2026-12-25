package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class o9b extends FrameLayout implements fg4, w6c {
    public final z6c a;
    public final FrameLayout b;
    public final r85 c;
    public final yg0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final ep0 r;
    public boolean s;
    public m9b w;

    public o9b(Context context, z6c z6cVar) {
        super(context);
        this.r = new ep0(0, this, k93.h, 320L, false);
        this.a = z6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        r85 r85Var = new r85(z6cVar, frameLayout, true);
        this.c = r85Var;
        frameLayout.setBackground(r85Var);
        r85Var.x = true;
        addView(frameLayout, eff.e(-1, -1, 119));
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.getImageReceiver().L(0);
        addView(yg0Var, eff.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, eff.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(cn.M(5.0f), cn.M(1.0f), cn.M(5.0f), cn.M(1.0f));
        textView2.setBackground(d7c.Z(cn.M(10.0f), 285212671));
        addView(textView2, eff.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    public final void a() {
        int f;
        r85 r85Var = this.c;
        r85Var.B = null;
        Integer num = this.h;
        ep0 ep0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = d7c.s(d7c.v0(null, d7c.X5, false), d7c.q1(cn.V1(0.15f, 1.0f, ep0Var.e), this.h.intValue()));
            r85Var.B = this.h;
            this.b.invalidate();
            textView.setTextColor(mr2.f(ep0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = d7c.X5;
            int v0 = d7c.v0(null, i, false);
            int i2 = d7c.A6;
            int f2 = mr2.f(ep0Var.e, mr2.f(0.05f, v0, d7c.v0(null, i2, false)), d7c.v0(null, d7c.xi, false));
            textView.setTextColor(mr2.f(ep0Var.e, mr2.f(0.5f, d7c.v0(null, i, false), d7c.v0(null, i2, false)), -1));
            f = f2;
        } else {
            f = mr2.f(0.5f, mr2.p(this.w.a.center_color, 255), mr2.p(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (d7c.G1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        yg0 yg0Var = this.d;
        if (document == null) {
            yg0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize y = mk4.y(document.thumbs, cn.M(100.0f), false, null, false);
            jzb f = fw3.f(document, d7c.U6, 0.3f, null);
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
            yg0Var.setLayoutParams(eff.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            yg0Var.k(tz5.b(document), sb2, tz5.c(y, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        m9b m9bVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((m9bVar = this.w) != null && m9bVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        a();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void u0(float f, int i) {
    }
}
