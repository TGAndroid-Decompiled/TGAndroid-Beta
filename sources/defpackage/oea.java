package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class oea extends FrameLayout implements tue, ss7 {
    public final wf0 a;
    public final ky0 b;
    public final gf1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public oea(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        gf1 gf1Var = new gf1();
        this.c = gf1Var;
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        addView(wf0Var, g2i.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        gf1Var.j = false;
        gf1Var.n = 1.2f;
        wf0Var.setOnClickListener(new i6(this, (byte) 16));
        int i = ave.A6;
        ave.v0(null, i, false);
        int i2 = ave.X5;
        ave.v0(null, i2, false);
        int i3 = ave.xi;
        ave.v0(null, i3, false);
        ave.v0(null, i2, false);
        aa6 aa6Var = new aa6(context, null);
        addView(aa6Var, g2i.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        aa6Var.setGravity(1);
        bwe.X(aa6Var, i, null);
        aa6Var.setTextSize(1, 15.0f);
        bwe.G(aa6Var, ave.D6, null);
        bwe.C(aa6Var, ave.E6, null);
        String M0 = rf6.M0(2131753843, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            aa6Var.setMovementMethod(new lm((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new eff(rf6.M0(2131753847, null), (qte) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            aa6Var.setMovementMethod(new lm((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new eff(rf6.M0(2131753837, null), (qte) null), indexOf3, indexOf4 - 1, 33);
        }
        aa6Var.setText(spannableStringBuilder);
        ky0 ky0Var = new ky0((byte) 6, context, this);
        this.b = ky0Var;
        ky0Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        ky0Var.setGravity(17);
        ky0Var.setTextSize(1, 14.0f);
        ky0Var.setTypeface(pm.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) rf6.M0(2131748553, null));
        spannableStringBuilder3.setSpan(new fn2(0, getContext().getDrawable(2131232261)), 0, 1, 0);
        ky0Var.setText(spannableStringBuilder3);
        bwe.X(ky0Var, ave.Bi, null);
        int M = pm.M(24.0f);
        int v0 = ave.v0(null, i3, false);
        int v02 = ave.v0(null, ave.zi, false);
        ky0Var.setBackground(ave.h0(M, M, M, M, v0, v02, v02));
        ky0Var.setOnClickListener(new nea(this, (byte) 0));
        addView(ky0Var, g2i.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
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
        dpd r0 = cw6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            r0 = cw6.e0(i3).p0("tg_placeholders_android");
        }
        dpd dpdVar = r0;
        ijb ijbVar = null;
        if (dpdVar != null && dpdVar.documents.size() > 6) {
            document = dpdVar.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            ijbVar = lr3.d(document.thumbs, ave.W6, 0.2f, false);
        }
        ijb ijbVar2 = ijbVar;
        if (ijbVar2 != null) {
            ijbVar2.d = 512;
            ijbVar2.e = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            cw6 e0 = cw6.e0(i2);
            if (dpdVar == null) {
                z = true;
            } else {
                z = false;
            }
            e0.f1("tg_placeholders_android", false, z);
            return;
        }
        tq5 c = tq5.c(document);
        wf0 wf0Var = this.a;
        wf0Var.o(c, "130_130", "tgs", ijbVar2, dpdVar);
        wf0Var.getImageReceiver().L(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        ws7.f(i).b(this, ws7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        ws7.f(i).n(this, ws7.A0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = ave.v0(null, ave.xi, false);
            int v02 = ave.v0(null, ave.zi, false);
            ky0 ky0Var = this.b;
            if (ky0Var != null && (v0 != this.d || v02 != this.e)) {
                this.d = v0;
                this.e = v02;
                int M = pm.M(24.0f);
                ky0Var.setBackground(ave.h0(M, M, M, M, v0, v02, v02));
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
