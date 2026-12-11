package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class ria extends FrameLayout implements bwb, nu7 {
    public final lf0 a;
    public final ny0 b;
    public final pf1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public ria(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        pf1 pf1Var = new pf1();
        this.c = pf1Var;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        addView(lf0Var, b1f.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        pf1Var.j = false;
        pf1Var.n = 1.2f;
        lf0Var.setOnClickListener(new h6(this, (byte) 14));
        int i = jwb.G6;
        jwb.x0(null, i, false);
        int i2 = jwb.d6;
        jwb.x0(null, i2, false);
        int i3 = jwb.Di;
        jwb.x0(null, i3, false);
        jwb.x0(null, i2, false);
        hc6 hc6Var = new hc6(context, null);
        addView(hc6Var, b1f.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        hc6Var.setGravity(1);
        hxb.X(hc6Var, i, null);
        hc6Var.setTextSize(1, 15.0f);
        hxb.G(hc6Var, jwb.J6, null);
        hxb.C(hc6Var, jwb.K6, null);
        String M0 = jh6.M0(2131753875, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            hc6Var.setMovementMethod(new wl((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new kgc(jh6.M0(2131753879, null), (bvb) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            hc6Var.setMovementMethod(new wl((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new kgc(jh6.M0(2131753869, null), (bvb) null), indexOf3, indexOf4 - 1, 33);
        }
        hc6Var.setText(spannableStringBuilder);
        ny0 ny0Var = new ny0((byte) 6, context, this);
        this.b = ny0Var;
        ny0Var.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        ny0Var.setGravity(17);
        ny0Var.setTextSize(1, 14.0f);
        ny0Var.setTypeface(am.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) jh6.M0(2131748644, null));
        spannableStringBuilder3.setSpan(new wo2(0, getContext().getDrawable(2131232256)), 0, 1, 0);
        ny0Var.setText(spannableStringBuilder3);
        hxb.X(ny0Var, jwb.Hi, null);
        int M = am.M(24.0f);
        int x0 = jwb.x0(null, i3, false);
        int x02 = jwb.x0(null, jwb.Fi, false);
        ny0Var.setBackground(jwb.i0(M, M, M, M, x0, x02, x02));
        ny0Var.setOnClickListener(new mt8(this, (byte) 28));
        addView(ny0Var, b1f.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
        a();
    }

    public final void a() {
        int i;
        TLRPC.Document document;
        int i2;
        boolean z;
        int i3;
        SessionsActivity sessionsActivity = this.f;
        i = ((e) sessionsActivity).currentAccount;
        TLRPC.TL_messages_stickerSet q0 = rx6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            q0 = rx6.d0(i3).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        pob pobVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            pobVar = ur3.d(document.thumbs, jwb.c7, 0.2f, false);
        }
        pob pobVar2 = pobVar;
        if (pobVar2 != null) {
            pobVar2.e = 512;
            pobVar2.f = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            rx6 d0 = rx6.d0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            d0.e1("tg_placeholders_android", false, z);
            return;
        }
        vs5 b = vs5.b(document);
        lf0 lf0Var = this.a;
        lf0Var.o(b, "130_130", "tgs", pobVar2, tL_messages_stickerSet);
        lf0Var.getImageReceiver().M(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        ru7.f(i).b(this, ru7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        ru7.f(i).n(this, ru7.A0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = jwb.x0(null, jwb.Di, false);
            int x02 = jwb.x0(null, jwb.Fi, false);
            ny0 ny0Var = this.b;
            if (ny0Var != null && (x0 != this.d || x02 != this.e)) {
                this.d = x0;
                this.e = x02;
                int M = am.M(24.0f);
                ny0Var.setBackground(jwb.i0(M, M, M, M, x0, x02, x02));
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
