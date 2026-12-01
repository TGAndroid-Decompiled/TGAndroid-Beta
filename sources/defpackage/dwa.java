package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class dwa extends FrameLayout implements y94, xsb {
    public final atb a;
    public final FrameLayout b;
    public final d05 c;
    public final ne0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final qm0 r;
    public boolean s;
    public bwa w;

    public dwa(Context context, atb atbVar) {
        super(context);
        this.r = new qm0(0, this, q53.h, 320L, false);
        this.a = atbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        d05 d05Var = new d05(frameLayout, atbVar, true);
        this.c = d05Var;
        frameLayout.setBackground(d05Var);
        d05Var.x = true;
        addView(frameLayout, vxe.e(-1, -1, 119));
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.getImageReceiver().M(0);
        addView(ne0Var, vxe.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, vxe.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(gl.M(5.0f), gl.M(1.0f), gl.M(5.0f), gl.M(1.0f));
        textView2.setBackground(etb.b0(gl.M(10.0f), 285212671));
        addView(textView2, vxe.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    public final void a() {
        int f;
        d05 d05Var = this.c;
        d05Var.A = null;
        Integer num = this.h;
        qm0 qm0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = etb.v(etb.w0(null, etb.d6, false), etb.p1(gl.S1(0.15f, 1.0f, qm0Var.e), this.h.intValue()));
            d05Var.A = this.h;
            this.b.invalidate();
            textView.setTextColor(yn2.f(qm0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = etb.d6;
            int w0 = etb.w0(null, i, false);
            int i2 = etb.G6;
            int f2 = yn2.f(qm0Var.e, yn2.f(0.05f, w0, etb.w0(null, i2, false)), etb.w0(null, etb.Fi, false));
            textView.setTextColor(yn2.f(qm0Var.e, yn2.f(0.5f, etb.w0(null, i, false), etb.w0(null, i2, false)), -1));
            f = f2;
        } else {
            f = yn2.f(0.5f, yn2.o(this.w.a.center_color, 255), yn2.o(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (etb.F1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        ne0 ne0Var = this.d;
        if (document == null) {
            ne0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = ud4.x(document.thumbs, gl.M(100.0f), false, null, false);
            jlb f = rq3.f(document, etb.a7, 0.3f, null);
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
            ne0Var.setLayoutParams(vxe.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            ne0Var.k(iq5.b(document), sb2, iq5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        bwa bwaVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((bwaVar = this.w) != null && bwaVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        a();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
