package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class ota extends FrameLayout implements hrd, a38 {
    public final vg0 a;
    public final vz0 b;
    public final dh1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public ota(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        dh1 dh1Var = new dh1();
        this.c = dh1Var;
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        addView(vg0Var, tzg.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        dh1Var.j = false;
        dh1Var.n = 1.2f;
        vg0Var.setOnClickListener(new h6(this, (byte) 14));
        int i = ord.A6;
        ord.v0(null, i, false);
        int i2 = ord.X5;
        ord.v0(null, i2, false);
        int i3 = ord.xi;
        ord.v0(null, i3, false);
        ord.v0(null, i2, false);
        pj6 pj6Var = new pj6(context, null);
        addView(pj6Var, tzg.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        pj6Var.setGravity(1);
        qsd.X(pj6Var, i, null);
        pj6Var.setTextSize(1, 15.0f);
        qsd.G(pj6Var, ord.D6, null);
        qsd.C(pj6Var, ord.E6, null);
        String M0 = qo6.M0(2131753843, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            pj6Var.setMovementMethod(new wm((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new pce(qo6.M0(2131753847, null), (gqd) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            pj6Var.setMovementMethod(new wm((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new pce(qo6.M0(2131753837, null), (gqd) null), indexOf3, indexOf4 - 1, 33);
        }
        pj6Var.setText(spannableStringBuilder);
        vz0 vz0Var = new vz0((byte) 6, context, this);
        this.b = vz0Var;
        vz0Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        vz0Var.setGravity(17);
        vz0Var.setTextSize(1, 14.0f);
        vz0Var.setTypeface(an.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) qo6.M0(2131748556, null));
        spannableStringBuilder3.setSpan(new hr2(0, getContext().getDrawable(2131232261)), 0, 1, 0);
        vz0Var.setText(spannableStringBuilder3);
        qsd.X(vz0Var, ord.Bi, null);
        int M = an.M(24.0f);
        int v0 = ord.v0(null, i3, false);
        int v02 = ord.v0(null, ord.zi, false);
        vz0Var.setBackground(ord.h0(M, M, M, M, v0, v02, v02));
        vz0Var.setOnClickListener(new nta(this, (byte) 0));
        addView(vz0Var, tzg.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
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
        TLRPC.TL_messages_stickerSet r0 = q57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            r0 = q57.e0(i3).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        j0c j0cVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            j0cVar = bw3.d(document.thumbs, ord.W6, 0.2f, false);
        }
        j0c j0cVar2 = j0cVar;
        if (j0cVar2 != null) {
            j0cVar2.d = 512;
            j0cVar2.e = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            q57 e0 = q57.e0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            e0.f1("tg_placeholders_android", false, z);
            return;
        }
        oz5 b = oz5.b(document);
        vg0 vg0Var = this.a;
        vg0Var.o(b, "130_130", "tgs", j0cVar2, tL_messages_stickerSet);
        vg0Var.getImageReceiver().L(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        e38.f(i).b(this, e38.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        e38.f(i).n(this, e38.A0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = ord.v0(null, ord.xi, false);
            int v02 = ord.v0(null, ord.zi, false);
            vz0 vz0Var = this.b;
            if (vz0Var != null && (v0 != this.d || v02 != this.e)) {
                this.d = v0;
                this.e = v02;
                int M = an.M(24.0f);
                vz0Var.setBackground(ord.h0(M, M, M, M, v0, v02, v02));
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
