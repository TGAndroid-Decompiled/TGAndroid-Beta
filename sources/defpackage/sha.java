package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class sha extends FrameLayout implements evb, nt7 {
    public final bf0 a;
    public final dy0 b;
    public final gf1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public sha(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        gf1 gf1Var = new gf1();
        this.c = gf1Var;
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        addView(bf0Var, j0f.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        gf1Var.j = false;
        gf1Var.n = 1.2f;
        bf0Var.setOnClickListener(new g6(this, (byte) 14));
        int i = lvb.G6;
        lvb.w0(null, i, false);
        int i2 = lvb.d6;
        lvb.w0(null, i2, false);
        int i3 = lvb.Fi;
        lvb.w0(null, i3, false);
        lvb.w0(null, i2, false);
        ya6 ya6Var = new ya6(context, null);
        addView(ya6Var, j0f.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        ya6Var.setGravity(1);
        jwb.X(ya6Var, i, null);
        ya6Var.setTextSize(1, 15.0f);
        jwb.G(ya6Var, lvb.J6, null);
        jwb.C(ya6Var, lvb.K6, null);
        String M0 = ag6.M0(2131753874, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            ya6Var.setMovementMethod(new ll((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new vfc(ag6.M0(2131753878, null), (cub) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            ya6Var.setMovementMethod(new ll((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new vfc(ag6.M0(2131753868, null), (cub) null), indexOf3, indexOf4 - 1, 33);
        }
        ya6Var.setText(spannableStringBuilder);
        dy0 dy0Var = new dy0((byte) 6, context, this);
        this.b = dy0Var;
        dy0Var.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        dy0Var.setGravity(17);
        dy0Var.setTextSize(1, 14.0f);
        dy0Var.setTypeface(pl.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) ag6.M0(2131748660, null));
        spannableStringBuilder3.setSpan(new no2(0, getContext().getDrawable(2131232254)), 0, 1, 0);
        dy0Var.setText(spannableStringBuilder3);
        jwb.X(dy0Var, lvb.Ji, null);
        int M = pl.M(24.0f);
        int w0 = lvb.w0(null, i3, false);
        int w02 = lvb.w0(null, lvb.Hi, false);
        dy0Var.setBackground(lvb.i0(M, M, M, M, w0, w02, w02));
        dy0Var.setOnClickListener(new au8(this, (byte) 24));
        addView(dy0Var, j0f.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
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
        TLRPC.TL_messages_stickerSet q0 = sw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            q0 = sw6.d0(i3).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        pnb pnbVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            pnbVar = nr3.d(document.thumbs, lvb.c7, 0.2f, false);
        }
        pnb pnbVar2 = pnbVar;
        if (pnbVar2 != null) {
            pnbVar2.e = 512;
            pnbVar2.f = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            sw6 d0 = sw6.d0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            d0.e1("tg_placeholders_android", false, z);
            return;
        }
        lr5 b = lr5.b(document);
        bf0 bf0Var = this.a;
        bf0Var.o(b, "130_130", "tgs", pnbVar2, tL_messages_stickerSet);
        bf0Var.getImageReceiver().M(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        rt7.f(i).b(this, rt7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        rt7.f(i).n(this, rt7.A0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = lvb.w0(null, lvb.Fi, false);
            int w02 = lvb.w0(null, lvb.Hi, false);
            dy0 dy0Var = this.b;
            if (dy0Var != null && (w0 != this.d || w02 != this.e)) {
                this.d = w0;
                this.e = w02;
                int M = pl.M(24.0f);
                dy0Var.setBackground(lvb.i0(M, M, M, M, w0, w02, w02));
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
