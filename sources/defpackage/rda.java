package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class rda extends FrameLayout implements tqb, kp7 {
    public final df0 a;
    public final ey0 b;
    public final ff1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public rda(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        ff1 ff1Var = new ff1();
        this.c = ff1Var;
        df0 df0Var = new df0(context);
        this.a = df0Var;
        addView(df0Var, dve.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        ff1Var.j = false;
        ff1Var.n = 1.2f;
        df0Var.setOnClickListener(new g6(this, (byte) 14));
        int i = brb.G6;
        brb.w0(null, i, false);
        int i2 = brb.d6;
        brb.w0(null, i2, false);
        int i3 = brb.Fi;
        brb.w0(null, i3, false);
        brb.w0(null, i2, false);
        n86 n86Var = new n86(context, null);
        addView(n86Var, dve.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        n86Var.setGravity(1);
        asb.X(n86Var, i, null);
        n86Var.setTextSize(1, 15.0f);
        asb.G(n86Var, brb.J6, null);
        asb.C(n86Var, brb.K6, null);
        String M0 = nd6.M0(2131753850, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            n86Var.setMovementMethod(new dm((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new ibc(nd6.M0(2131753854, null), (spb) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            n86Var.setMovementMethod(new dm((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new ibc(nd6.M0(2131753844, null), (spb) null), indexOf3, indexOf4 - 1, 33);
        }
        n86Var.setText(spannableStringBuilder);
        ey0 ey0Var = new ey0((byte) 5, context, this);
        this.b = ey0Var;
        ey0Var.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        ey0Var.setGravity(17);
        ey0Var.setTextSize(1, 14.0f);
        ey0Var.setTypeface(hm.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) nd6.M0(2131748639, null));
        spannableStringBuilder3.setSpan(new do2(0, getContext().getDrawable(2131232252)), 0, 1, 0);
        ey0Var.setText(spannableStringBuilder3);
        asb.X(ey0Var, brb.Ji, null);
        int L = hm.L(24.0f);
        int w0 = brb.w0(null, i3, false);
        int w02 = brb.w0(null, brb.Hi, false);
        ey0Var.setBackground(brb.i0(L, L, L, L, w0, w02, w02));
        ey0Var.setOnClickListener(new uo8(this, (byte) 26));
        addView(ey0Var, dve.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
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
        TLRPC.TL_messages_stickerSet q0 = iu6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            q0 = iu6.d0(i3).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        gjb gjbVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            gjbVar = sq3.d(document.thumbs, brb.c7, 0.2f, false);
        }
        gjb gjbVar2 = gjbVar;
        if (gjbVar2 != null) {
            gjbVar2.e = 512;
            gjbVar2.f = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            iu6 d0 = iu6.d0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            d0.e1("tg_placeholders_android", false, z);
            return;
        }
        ep5 b = ep5.b(document);
        df0 df0Var = this.a;
        df0Var.o(b, "130_130", "tgs", gjbVar2, tL_messages_stickerSet);
        df0Var.getImageReceiver().M(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        op7.f(i).b(this, op7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        op7.f(i).n(this, op7.y0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = brb.w0(null, brb.Fi, false);
            int w02 = brb.w0(null, brb.Hi, false);
            ey0 ey0Var = this.b;
            if (ey0Var != null && (w0 != this.d || w02 != this.e)) {
                this.d = w0;
                this.e = w02;
                int L = hm.L(24.0f);
                ey0Var.setBackground(brb.i0(L, L, L, L, w0, w02, w02));
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
