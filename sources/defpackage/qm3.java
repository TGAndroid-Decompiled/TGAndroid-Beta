package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class qm3 extends LinearLayout implements ss7 {
    public final int a;
    public final wf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public qm3(Context context) {
        super(context);
        this.a = zhf.w0;
        setOrientation(1);
        bwe.h(ave.U6, null, this);
        ?? linearLayout = new LinearLayout(context);
        linearLayout.a = new Path();
        Paint paint = new Paint(1);
        linearLayout.b = paint;
        paint.setColor(ave.v0(null, ave.X5, false));
        paint.setShadowLayer(pm.M(1.33f), 0.0f, pm.M(0.33f), 503316480);
        linearLayout.setWillNotDraw(false);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(32.0f), pm.M(16.0f), pm.M(32.0f), pm.M(32.0f));
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        final pl3 pl3Var = (pl3) this;
        wf0Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                pl3 pl3Var2 = pl3Var;
                switch (b) {
                    case 0:
                        pl3Var2.b.getImageReceiver().u0(false);
                        return;
                    default:
                        pl3Var2.f.L();
                        return;
                }
            }
        });
        a();
        linearLayout.addView(wf0Var, g2i.r(130, 130, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        bwe.X(textView, ave.A6, null);
        textView.setTypeface(pm.o());
        linearLayout.addView(textView, g2i.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        bwe.X(textView2, ave.s6, null);
        linearLayout.addView(textView2, g2i.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(sue.f(ave.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        bwe.X(textView3, ave.Bi, null);
        textView3.setTypeface(pm.o());
        textView3.setPadding(pm.M(14.0f), pm.M(14.0f), pm.M(14.0f), pm.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                pl3 pl3Var2 = pl3Var;
                switch (b) {
                    case 0:
                        pl3Var2.b.getImageReceiver().u0(false);
                        return;
                    default:
                        pl3Var2.f.L();
                        return;
                }
            }
        });
        linearLayout.addView(textView3, g2i.t(-1, -2, 49, 0, 18, 0, 0));
        addView((View) linearLayout, g2i.o(-1, -2));
        set(null);
    }

    public final void a() {
        TLRPC.Document document;
        int i = this.a;
        dpd r0 = cw6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = cw6.e0(i).p0("tg_placeholders_android");
        }
        dpd dpdVar = r0;
        boolean z = true;
        if (dpdVar != null && 1 < dpdVar.documents.size()) {
            document = dpdVar.documents.get(1);
        } else {
            document = null;
        }
        wf0 wf0Var = this.b;
        if (document != null) {
            ijb d = lr3.d(document.thumbs, ave.U6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            this.b.o(tq5.c(document), "130_130", "tgs", d, dpdVar);
            wf0Var.getImageReceiver().L(2);
            return;
        }
        cw6 e0 = cw6.e0(i);
        if (dpdVar != null) {
            z = false;
        }
        e0.f1("tg_placeholders_android", false, z);
        wf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(rf6.M0(2131747680, null));
            textView2.setText(rf6.M0(2131747679, null));
            textView3.setVisibility(0);
            textView3.setText(rf6.M0(2131751675, null));
        } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            textView.setText(rf6.M0(2131747678, null));
            textView2.setText(rf6.M0(2131747677, null));
            textView3.setVisibility(0);
            textView3.setText(rf6.M0(2131751669, null));
        } else {
            textView.setText(rf6.M0(2131747676, null));
            textView2.setText(rf6.M0(2131747675, null));
            textView3.setVisibility(8);
        }
    }
}
