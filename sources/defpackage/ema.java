package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class ema extends FrameLayout implements h0c, tw7 {
    public final mf0 a;
    public final jy0 b;
    public final qf1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public ema(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        qf1 qf1Var = new qf1();
        this.c = qf1Var;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, o6f.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        qf1Var.j = false;
        qf1Var.n = 1.2f;
        mf0Var.setOnClickListener(new h6(this, (byte) 14));
        int i = p0c.A6;
        p0c.v0(null, i, false);
        int i2 = p0c.X5;
        p0c.v0(null, i2, false);
        int i3 = p0c.xi;
        p0c.v0(null, i3, false);
        p0c.v0(null, i2, false);
        ud6 ud6Var = new ud6(context, null);
        addView(ud6Var, o6f.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        ud6Var.setGravity(1);
        r1c.X(ud6Var, i, null);
        ud6Var.setTextSize(1, 15.0f);
        r1c.G(ud6Var, p0c.D6, null);
        r1c.C(ud6Var, p0c.E6, null);
        String M0 = wi6.M0(2131753875, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            ud6Var.setMovementMethod(new xl((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new clc(wi6.M0(2131753879, null), (gzb) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            ud6Var.setMovementMethod(new xl((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new clc(wi6.M0(2131753869, null), (gzb) null), indexOf3, indexOf4 - 1, 33);
        }
        ud6Var.setText(spannableStringBuilder);
        jy0 jy0Var = new jy0((byte) 6, context, this);
        this.b = jy0Var;
        jy0Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        jy0Var.setGravity(17);
        jy0Var.setTextSize(1, 14.0f);
        jy0Var.setTypeface(bm.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) wi6.M0(2131748586, null));
        spannableStringBuilder3.setSpan(new gp2(0, getContext().getDrawable(2131232260)), 0, 1, 0);
        jy0Var.setText(spannableStringBuilder3);
        r1c.X(jy0Var, p0c.Bi, null);
        int M = bm.M(24.0f);
        int v0 = p0c.v0(null, i3, false);
        int v02 = p0c.v0(null, p0c.zi, false);
        jy0Var.setBackground(p0c.h0(M, M, M, M, v0, v02, v02));
        jy0Var.setOnClickListener(new aw8(this, (byte) 28));
        addView(jy0Var, o6f.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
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
        TLRPC.TL_messages_stickerSet r0 = uz6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            r0 = uz6.e0(i3).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        tsb tsbVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            tsbVar = os3.d(document.thumbs, p0c.W6, 0.2f, false);
        }
        tsb tsbVar2 = tsbVar;
        if (tsbVar2 != null) {
            tsbVar2.d = 512;
            tsbVar2.e = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            uz6 e0 = uz6.e0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            e0.f1("tg_placeholders_android", false, z);
            return;
        }
        gu5 b = gu5.b(document);
        mf0 mf0Var = this.a;
        mf0Var.o(b, "130_130", "tgs", tsbVar2, tL_messages_stickerSet);
        mf0Var.getImageReceiver().L(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        xw7.f(i).b(this, xw7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        xw7.f(i).n(this, xw7.A0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = p0c.v0(null, p0c.xi, false);
            int v02 = p0c.v0(null, p0c.zi, false);
            jy0 jy0Var = this.b;
            if (jy0Var != null && (v0 != this.d || v02 != this.e)) {
                this.d = v0;
                this.e = v02;
                int M = bm.M(24.0f);
                jy0Var.setBackground(p0c.h0(M, M, M, M, v0, v02, v02));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
