package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class lga extends FrameLayout implements ptb, as7 {
    public final af0 a;
    public final cy0 b;
    public final gf1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public lga(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        gf1 gf1Var = new gf1();
        this.c = gf1Var;
        af0 af0Var = new af0(context);
        this.a = af0Var;
        addView(af0Var, tye.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        gf1Var.j = false;
        gf1Var.n = 1.2f;
        af0Var.setOnClickListener(new g6(this, (byte) 14));
        int i = xtb.G6;
        xtb.w0(null, i, false);
        int i2 = xtb.d6;
        xtb.w0(null, i2, false);
        int i3 = xtb.Fi;
        xtb.w0(null, i3, false);
        xtb.w0(null, i2, false);
        na6 na6Var = new na6(context, null);
        addView(na6Var, tye.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        na6Var.setGravity(1);
        vub.X(na6Var, i, null);
        na6Var.setTextSize(1, 15.0f);
        vub.G(na6Var, xtb.J6, null);
        vub.C(na6Var, xtb.K6, null);
        String M0 = pf6.M0(2131753874, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            na6Var.setMovementMethod(new kl((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new gec(pf6.M0(2131753878, null), (psb) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            na6Var.setMovementMethod(new kl((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new gec(pf6.M0(2131753868, null), (psb) null), indexOf3, indexOf4 - 1, 33);
        }
        na6Var.setText(spannableStringBuilder);
        cy0 cy0Var = new cy0((byte) 6, context, this);
        this.b = cy0Var;
        cy0Var.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        cy0Var.setGravity(17);
        cy0Var.setTextSize(1, 14.0f);
        cy0Var.setTypeface(ol.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) pf6.M0(2131748660, null));
        spannableStringBuilder3.setSpan(new mo2(0, getContext().getDrawable(2131232254)), 0, 1, 0);
        cy0Var.setText(spannableStringBuilder3);
        vub.X(cy0Var, xtb.Ji, null);
        int M = ol.M(24.0f);
        int w0 = xtb.w0(null, i3, false);
        int w02 = xtb.w0(null, xtb.Hi, false);
        cy0Var.setBackground(xtb.i0(M, M, M, M, w0, w02, w02));
        cy0Var.setOnClickListener(new xs8(this, (byte) 23));
        addView(cy0Var, tye.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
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
        TLRPC.TL_messages_stickerSet q0 = hw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            q0 = hw6.d0(i3).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        cmb cmbVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            cmbVar = mr3.d(document.thumbs, xtb.c7, 0.2f, false);
        }
        cmb cmbVar2 = cmbVar;
        if (cmbVar2 != null) {
            cmbVar2.e = 512;
            cmbVar2.f = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            hw6 d0 = hw6.d0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            d0.e1("tg_placeholders_android", false, z);
            return;
        }
        dr5 b = dr5.b(document);
        af0 af0Var = this.a;
        af0Var.o(b, "130_130", "tgs", cmbVar2, tL_messages_stickerSet);
        af0Var.getImageReceiver().M(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        es7.f(i).b(this, es7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        es7.f(i).n(this, es7.y0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = xtb.w0(null, xtb.Fi, false);
            int w02 = xtb.w0(null, xtb.Hi, false);
            cy0 cy0Var = this.b;
            if (cy0Var != null && (w0 != this.d || w02 != this.e)) {
                this.d = w0;
                this.e = w02;
                int M = ol.M(24.0f);
                cy0Var.setBackground(xtb.i0(M, M, M, M, w0, w02, w02));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
