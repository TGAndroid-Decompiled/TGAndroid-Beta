package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class dsa extends FrameLayout implements c6c, r18 {
    public final xf0 a;
    public final bz0 b;
    public final lg1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public dsa(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        lg1 lg1Var = new lg1();
        this.c = lg1Var;
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        addView(xf0Var, zdf.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        lg1Var.j = false;
        lg1Var.n = 1.2f;
        xf0Var.setOnClickListener(new h6(this, (byte) 14));
        int i = j6c.A6;
        j6c.v0(null, i, false);
        int i2 = j6c.X5;
        j6c.v0(null, i2, false);
        int i3 = j6c.xi;
        j6c.v0(null, i3, false);
        j6c.v0(null, i2, false);
        mi6 mi6Var = new mi6(context, null);
        addView(mi6Var, zdf.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        mi6Var.setGravity(1);
        m7c.X(mi6Var, i, null);
        mi6Var.setTextSize(1, 15.0f);
        m7c.G(mi6Var, j6c.D6, null);
        m7c.C(mi6Var, j6c.E6, null);
        String M0 = on6.M0(2131753875, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            mi6Var.setMovementMethod(new yl((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new drc(on6.M0(2131753879, null), (a5c) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            mi6Var.setMovementMethod(new yl((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new drc(on6.M0(2131753869, null), (a5c) null), indexOf3, indexOf4 - 1, 33);
        }
        mi6Var.setText(spannableStringBuilder);
        bz0 bz0Var = new bz0((byte) 6, context, this);
        this.b = bz0Var;
        bz0Var.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        bz0Var.setGravity(17);
        bz0Var.setTextSize(1, 14.0f);
        bz0Var.setTypeface(cm.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) on6.M0(2131748599, null));
        spannableStringBuilder3.setSpan(new mq2(0, getContext().getDrawable(2131232260)), 0, 1, 0);
        bz0Var.setText(spannableStringBuilder3);
        m7c.X(bz0Var, j6c.Bi, null);
        int M = cm.M(24.0f);
        int v0 = j6c.v0(null, i3, false);
        int v02 = j6c.v0(null, j6c.zi, false);
        bz0Var.setBackground(j6c.g0(M, M, M, M, v0, v02, v02));
        bz0Var.setOnClickListener(new b19(this, (byte) 28));
        addView(bz0Var, zdf.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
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
        TLRPC.TL_messages_stickerSet q0 = l47.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            q0 = l47.d0(i3).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        oyb oybVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            oybVar = av3.d(document.thumbs, j6c.W6, 0.2f, false);
        }
        oyb oybVar2 = oybVar;
        if (oybVar2 != null) {
            oybVar2.d = 512;
            oybVar2.e = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            l47 d0 = l47.d0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            d0.e1("tg_placeholders_android", false, z);
            return;
        }
        qy5 b = qy5.b(document);
        xf0 xf0Var = this.a;
        xf0Var.o(b, "130_130", "tgs", oybVar2, tL_messages_stickerSet);
        xf0Var.getImageReceiver().L(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        v18.f(i).b(this, v18.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        v18.f(i).n(this, v18.A0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = j6c.v0(null, j6c.xi, false);
            int v02 = j6c.v0(null, j6c.zi, false);
            bz0 bz0Var = this.b;
            if (bz0Var != null && (v0 != this.d || v02 != this.e)) {
                this.d = v0;
                this.e = v02;
                int M = cm.M(24.0f);
                bz0Var.setBackground(j6c.g0(M, M, M, M, v0, v02, v02));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
