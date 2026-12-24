package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class vta extends FrameLayout implements e8c, f38 {
    public final yg0 a;
    public final a01 b;
    public final jh1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public vta(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        jh1 jh1Var = new jh1();
        this.c = jh1Var;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        addView(yg0Var, mgf.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        jh1Var.j = false;
        jh1Var.n = 1.2f;
        yg0Var.setOnClickListener(new h6(this, (byte) 14));
        int i = l8c.A6;
        l8c.v0(null, i, false);
        int i2 = l8c.X5;
        l8c.v0(null, i2, false);
        int i3 = l8c.xi;
        l8c.v0(null, i3, false);
        l8c.v0(null, i2, false);
        vj6 vj6Var = new vj6(context, null);
        addView(vj6Var, mgf.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        vj6Var.setGravity(1);
        n9c.X(vj6Var, i, null);
        vj6Var.setTextSize(1, 15.0f);
        n9c.G(vj6Var, l8c.D6, null);
        n9c.C(vj6Var, l8c.E6, null);
        String M0 = xo6.M0(2131753843, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            vj6Var.setMovementMethod(new ym((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new ltc(xo6.M0(2131753847, null), (c7c) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            vj6Var.setMovementMethod(new ym((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new ltc(xo6.M0(2131753837, null), (c7c) null), indexOf3, indexOf4 - 1, 33);
        }
        vj6Var.setText(spannableStringBuilder);
        a01 a01Var = new a01((byte) 6, context, this);
        this.b = a01Var;
        a01Var.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        a01Var.setGravity(17);
        a01Var.setTextSize(1, 14.0f);
        a01Var.setTypeface(cn.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) xo6.M0(2131748553, null));
        spannableStringBuilder3.setSpan(new pr2(0, getContext().getDrawable(2131232261)), 0, 1, 0);
        a01Var.setText(spannableStringBuilder3);
        n9c.X(a01Var, l8c.Bi, null);
        int M = cn.M(24.0f);
        int v0 = l8c.v0(null, i3, false);
        int v02 = l8c.v0(null, l8c.zi, false);
        a01Var.setBackground(l8c.h0(M, M, M, M, v0, v02, v02));
        a01Var.setOnClickListener(new h29(this, (byte) 29));
        addView(a01Var, mgf.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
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
        TLRPC.TL_messages_stickerSet r0 = x57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            r0 = x57.e0(i3).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        q0c q0cVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            q0cVar = hw3.d(document.thumbs, l8c.W6, 0.2f, false);
        }
        q0c q0cVar2 = q0cVar;
        if (q0cVar2 != null) {
            q0cVar2.d = 512;
            q0cVar2.e = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            x57 e0 = x57.e0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            e0.f1("tg_placeholders_android", false, z);
            return;
        }
        xz5 b = xz5.b(document);
        yg0 yg0Var = this.a;
        yg0Var.o(b, "130_130", "tgs", q0cVar2, tL_messages_stickerSet);
        yg0Var.getImageReceiver().L(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        j38.f(i).b(this, j38.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        j38.f(i).n(this, j38.A0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = l8c.v0(null, l8c.xi, false);
            int v02 = l8c.v0(null, l8c.zi, false);
            a01 a01Var = this.b;
            if (a01Var != null && (v0 != this.d || v02 != this.e)) {
                this.d = v0;
                this.e = v02;
                int M = cn.M(24.0f);
                a01Var.setBackground(l8c.h0(M, M, M, M, v0, v02, v02));
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
